---
hide:
  - navigation
---

# UP5.5. Instal·lació, configuració i connexió de SFTP

**Criteri RA4.e**

### 1. Introducció a SFTP i SSH

SSH (*Secure Shell*) és un protocol que permet administrar equips de manera remota a través d'una connexió xifrada. SFTP (*SSH File Transfer Protocol*) és un subsistema de SSH destinat a la gestió d'arxius. Normalment utilitza el port TCP 22 i la mateixa connexió transporta tant les peticions com les dades.

```text
Client SFTP ===== connexió SSH xifrada (TCP 22) ===== Servidor OpenSSH
```

vsftpd pot oferir FTPS mitjançant certificats TLS, però no proporciona SFTP pel fet de ser un servidor FTP segur. SSH utilitza claus de servidor per acreditar-ne la identitat i pot autenticar l'usuari amb contrasenya o clau pública. La sessió negocia claus simètriques per xifrar el trànsit; la clau privada de l'usuari no s'envia al servidor.

| Aspecte | FTP | FTPS | SFTP |
| --- | --- | --- | --- |
| Xifrat | No | TLS | SSH |
| Autenticació servidor | No fiable per defecte | Certificat TLS | Clau de servidor SSH |
| Connexions de dades | Separades | Separades | Dins de SSH |
| Mode actiu/passiu | Sí | Sí | No |
| Servidor de referència | vsftpd | vsftpd amb TLS | OpenSSH |

### 2. Instal·lació d'OpenSSH

En Ubuntu Server instal·lem el paquet de servidor de manera explícita (`openssh-server`, equivalent funcional a instal·lar el servei amb el metapaquet `ssh` del PDF):

```bash
sudo apt update
sudo apt install openssh-server
sudo systemctl enable --now ssh
systemctl status ssh --no-pager
sudo ss -ltnp | grep ':22 '
```

Algunes versions d'Ubuntu utilitzen activació per socket (`ssh.socket`); si el servei no apareix actiu com s'esperava, consulteu també `systemctl status ssh.socket`. Si el tallafoc està actiu, autoritzeu l'accés SSH des de la xarxa de laboratori sense eliminar les regles d'administració ja existents:

```bash
sudo ufw allow from 192.168.56.0/24 to any port 22 proto tcp
```

### 3. Usuari SFTP i confinament

El material original crea `user1`, amb un arrel `/var/sftp` propietat de `root` i un directori interior modificable per l'usuari. Mantindrem eixa estructura. Afegim un grup per facilitar l'administració de la política SFTP:

```bash
sudo groupadd sftpusers
sudo adduser user1
sudo usermod -aG sftpusers user1
sudo install -d -o root -g root -m 755 /var/sftp
sudo install -d -o user1 -g sftpusers -m 750 /var/sftp/directory
ls -ld /var/sftp /var/sftp/directory
```

```text
/var/sftp/           root:root       755
└── directory/      user1:sftpusers 750
```

OpenSSH exigeix que tots els components de la ruta del `ChrootDirectory` siguen propietat de `root` i no siguen modificables pel grup o per altres usuaris. El directori interior sí que ha de permetre l'escriptura. Este exemple compartix una arrel per a un únic usuari; si hi ha més usuaris i cal aïllament individual, dissenyeu un chroot per compte, per exemple `/var/sftp/%u`, amb el seu subdirectori `upload`.

### 4. Configuració de sshd_config

Abans de canviar la configuració, manteniu oberta una sessió d'administració o la consola de la màquina virtual. Una errada podria impedir noves connexions.

```bash
sudo cp -a /etc/ssh/sshd_config /etc/ssh/sshd_config.original
sudoedit /etc/ssh/sshd_config
```

Reviseu que el subsistema `sftp` estiga definit en una directiva global `Subsystem sftp ...` (normalment ja existix). No dupliqueu-la. Afegiu al final el bloc següent per a un únic usuari, com proposa el material original. L'opció `-d /directory` és una ampliació per fixar el directori inicial dins del chroot.

```sshconfig
Match User user1
    ChrootDirectory /var/sftp
    ForceCommand internal-sftp -d /directory
    PasswordAuthentication yes
    PermitTunnel no
    AllowAgentForwarding no
    AllowTcpForwarding no
    X11Forwarding no
```

| Directiva | Funció |
| --- | --- |
| `Match User user1` | Aplica les directives del bloc a eixe compte |
| `ChrootDirectory` | Confina el compte al directori seleccionat |
| `ForceCommand internal-sftp` | Impedix iniciar una shell interactiva i força SFTP |
| `-d /directory` | Establix un directori inicial dins del confinament |
| `PasswordAuthentication yes` | Permet contrasenya en esta fase didàctica |
| `PermitTunnel no` | Desactiva túnels |
| `AllowAgentForwarding no` | Desactiva el reenviament d'agent SSH |
| `AllowTcpForwarding no` | Desactiva reenviament TCP |
| `X11Forwarding no` | Desactiva reenviament gràfic X11 |

En una política per a diversos comptes es pot usar `Match Group sftpusers`, sempre que el disseny de directoris i permisos siga coherent. Les directives globals han d'anar abans dels blocs `Match`; reviseu també els fitxers inclosos per `Include`.

```bash
sudo sshd -t
sudo sshd -T -C user=user1,host=client,addr=192.168.56.20 | grep -E 'chrootdirectory|forcecommand|passwordauthentication'
```

Si `sshd -t` no mostra errors, apliquem la configuració:

```bash
sudo systemctl reload ssh
sudo journalctl -u ssh -n 30 --no-pager
```

El PDF utilitza `restart ssh`; `reload` és suficient per aplicar molts canvis de configuració i evita un reinici complet. No tanqueu la sessió administrativa fins que hàgeu comprovat l'accés amb una altra sessió.

### 5. Primera connexió: verificar la identitat i la restricció

En el servidor podem consultar l'empremta de la clau pública d'identitat:

```bash
sudo ssh-keygen -lf /etc/ssh/ssh_host_ed25519_key.pub
```

En el client:

```bash
ssh user1@192.168.56.10
```

En la primera connexió, comparem l'empremta que mostra el client amb la que hem obtingut del servidor per un canal de confiança. Si l'algoritme mostrat és diferent, consulteu la clau pública corresponent en el servidor. No accepteu una clau desconeguda sense verificar-la.

L'autenticació de `user1` pot ser correcta, però el servidor ha de rebutjar la shell interactiva, ja que hem aplicat `ForceCommand internal-sftp`. És la primera prova proposada pel material original.

Si una clau d'identitat coneguda canvia, no elimineu automàticament l'entrada de `known_hosts`: verifiqueu abans si el servidor ha sigut reinstal·lat o si hi ha una incidència.

### 6. Segona connexió: transferència amb SFTP

Des del directori local on es troba `prova.txt`:

```bash
sftp user1@192.168.56.10
```

Ordes dins del client interactiu:

```text
pwd
ls
cd /directory
put prova.txt
get prova.txt copia-sftp.txt
cd /
ls
bye
```

La sessió ha de mostrar `/` com a arrel del chroot, no l'arrel real del servidor. Proveu també a crear un arxiu en `/` (ha de fallar), i a consultar `/etc` (no ha d'estar accessible si no forma part del chroot).

Ordes addicionals: `lpwd` i `lcd` consulten o canvien el directori local; `mkdir`, `rm` i `rename` gestionen els arxius remots, segons els permisos disponibles. `get -r` i `put -r` permeten transferir directoris en clients OpenSSH compatibles.

### 7. Connexió amb FileZilla

| Camp | Valor |
| --- | --- |
| Protocol | SFTP - SSH File Transfer Protocol |
| Servidor | `192.168.56.10` |
| Port | `22` |
| Usuari | `user1` |
| Contrasenya | Introduïda quan la sol·licite el client |

També podem introduir `sftp://192.168.56.10` en la connexió ràpida. Verifiquem l'empremta del servidor, naveguem al directori `directory` i repetim la pujada i la baixada de l'arxiu de prova. No hem de configurar cap mode actiu o passiu en SFTP.

### 8. Autenticació amb clau pública SSH

*Ampliació pràctica.* L'autenticació amb contrasenya facilita la primera prova, però en producció es recomanen claus SSH, revocació individual i, quan corresponga, mecanismes addicionals d'autenticació.

En el client, generem una clau dedicada (no sobreescrivim claus existents):

```bash
ssh-keygen -t ed25519 -f ~/.ssh/up5_sftp -C 'up5-laboratori'
```

Introduïu una frase de pas. La clau privada és `~/.ssh/up5_sftp` i la pública és `~/.ssh/up5_sftp.pub`. No compartiu la privada ni la pugeu a Git.

Com que `user1` no disposa d'una shell interactiva, no pressuposem que `ssh-copy-id` funcionarà. Copiem el contingut de la clau pública al servidor mitjançant una sessió administrativa autoritzada i la desem temporalment, per exemple en `/tmp/up5_sftp.pub`. En el servidor:

```bash
sudo install -d -o user1 -g user1 -m 700 /home/user1/.ssh
sudo install -o user1 -g user1 -m 600 /tmp/up5_sftp.pub /home/user1/.ssh/authorized_keys
```

Este últim comandament és per a un compte nou de laboratori: si ja hi ha un `authorized_keys`, afegiu la clau sense eliminar les existents. SSH consulta habitualment eixe arxiu abans d'aplicar el chroot. Comproveu la directiva `AuthorizedKeysFile` efectiva i els permisos del directori personal. Elimineu la còpia temporal quan acabeu.

En el client:

```bash
sftp -i ~/.ssh/up5_sftp -o IdentitiesOnly=yes user1@192.168.56.10
```

Per acreditar que no s'ha utilitzat una contrasenya del compte, feu també una prova amb `-o PasswordAuthentication=no -o KbdInteractiveAuthentication=no`. Una vegada confirmada l'autenticació amb clau pública, canvieu el bloc `Match User user1`:

```sshconfig
    PubkeyAuthentication yes
    PasswordAuthentication no
    KbdInteractiveAuthentication no
```

Valideu amb `sudo sshd -t` i recarregueu SSH. No desactiveu l'autenticació del compte administrador ni bloquegeu l'accés abans de provar la nova clau. Revocar una clau consistix a eliminar només la seua entrada autoritzada del servidor.

### 9. Transferències automatitzades amb SFTP

Podem preparar un fitxer `transferencia.sftp` amb ordres:

```text
cd /directory
put prova.txt
get prova.txt copia-automatica.txt
bye
```

Després, amb la clau carregada en un agent SSH si cal i la identitat del servidor ja verificada:

```bash
sftp -b transferencia.sftp -i ~/.ssh/up5_sftp -o IdentitiesOnly=yes -o BatchMode=yes user1@192.168.56.10
```

El mode batch permet automatitzar la sessió. `BatchMode=yes` evita preguntes interactives de contrasenya. Si la clau té frase de pas i no està disponible mitjançant un agent, la connexió fallarà. No desactiveu la verificació de la clau del servidor per fer funcionar l'automatització.

### 10. FTPS com a alternativa (ampliació conceptual)

Si una aplicació antiga necessita FTP però exigix xifrat, vsftpd permet FTPS. Les directives rellevants inclouen `ssl_enable`, `rsa_cert_file`, `rsa_private_key_file`, `force_local_logins_ssl` i `force_local_data_ssl`. Cal disposar d'un certificat vàlid per al nom del servei i configurar la clau privada amb permisos restringits.

Exemple orientatiu de directives (no aplicar sense els arxius de certificat corresponents):

```ini
ssl_enable=YES
force_local_logins_ssl=YES
force_local_data_ssl=YES
rsa_cert_file=/etc/ssl/certs/ftp-cert.pem
rsa_private_key_file=/etc/ssl/private/ftp-key.pem
```

El client ha de seleccionar FTP amb TLS explícit i validar el certificat. FTPS continua necessitant un canal de dades i les regles de tallafoc associades. No s'ha de confondre amb SFTP. Si les aplicacions són compatibles amb SFTP, este sol simplificar el desplegament de xarxa.

### 11. Diagnòstic i activitat (RA4.e)

| Símptoma | Revisió |
| --- | --- |
| `Connection refused` | IP, port, ssh/ssh.socket i tallafoc |
| `Permission denied` | Credencials, clau pública, política `Match`, PAM i logs |
| Connexió tancada després de l'autenticació | Propietari/permisos de tots els components del chroot |
| `Couldn't open local file` | Ruta local i permisos del client |
| `Permission denied` en pujar a `/` | Restricció esperada; usar `/directory` |
| Advertència de canvi de host key | Verificar identitat abans d'acceptar canvis |

Instal·la SFTP, crea un compte confinat, comprova que no té shell i transfereix arxius des de CLI i FileZilla. Com a ampliació, configura una clau pública i acredita que la transferència funciona sense contrasenya del compte. Compara els ports i la seguretat amb FTP.

---

---

[Anterior: UP5.4](04-clients-ftp.md) · [Següent: UP5.6](06-webdav.md)
