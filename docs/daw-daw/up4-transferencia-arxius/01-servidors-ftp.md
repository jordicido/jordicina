---
hide:
  - navigation
---

# UP5.1. Instal·lació i configuració del servidor de transferència d'arxius

**Criteri RA4.a**

### 1. Servidor de transferència d'arxius

Un servidor de transferència d'arxius (FTS, *File Transfer Server*) és un servei de xarxa que permet als clients autenticats o autoritzats enviar, recuperar, modificar o eliminar arxius remots. En el desplegament web es pot utilitzar per publicar recursos estàtics, transferir artefactes de construcció o intercanviar documents amb altres sistemes.

L'arquitectura és client-servidor: el servidor escolta en un port, el client obri una connexió i sol·licita operacions; el servidor comprova les credencials i els permisos abans d'executar-les.

```mermaid
flowchart LR
    D["Equip de desenvolupament<br/>Client FTP / SFTP<br/>Arxius locals"] <-->|"Xarxa"| S["Servidor<br/>Servei FTP / SSH<br/>Directori de dades"]
```

La transferència no equival a executar l'aplicació. Per exemple, pujar un fitxer PHP no garanteix que Apache tinga PHP configurat ni que les dependències i variables d'entorn estiguen disponibles.

### 2. Tipus de protocols

| Protocol | Funcionament | Ports TCP habituals | Xifrat |
| --- | --- | --- | --- |
| FTP (*File Transfer Protocol*) | Connexions separades de control i dades | 21; 20 com a origen de dades actives tradicional; ports variables en passiu | No |
| FTPS | FTP protegit amb TLS | 21 en FTPS explícit; habitualment 990 en implícit; connexions de dades addicionals | Sí, si s'exigeix TLS per a control i dades |
| SFTP (*SSH File Transfer Protocol*) | Subsistema de transferència sobre SSH | 22 | Sí |

FTP transmet ordres, credencials i arxius sense xifrar. FTPS conserva el funcionament d'FTP, però incorpora TLS. SFTP és un protocol diferent: no és una variant d'FTP ni utilitza els modes actiu i passiu.

En FTPS explícit, el client negocia TLS després de connectar-se al port de control, mitjançant `AUTH TLS`. En implícit, la connexió comença directament amb TLS. En SFTP, el protocol SSH negocia una sessió xifrada que transporta les operacions de fitxers. Cap protocol és segur si el servidor està mal configurat o si el client ignora la verificació de la seua identitat.

### 3. Exemples de servidors

| Servidor | Característiques |
| --- | --- |
| vsftpd (*Very Secure FTP Daemon*) | Servidor FTP per a Linux, configurable, amb suport FTPS. |
| ProFTPD | Configuració flexible amb una sintaxi semblant a la d'Apache. |
| FileZilla Server | Administració gràfica i suport FTP/FTPS; habitual en entorns Windows. |
| OpenSSH | Proporciona SSH i un subsistema SFTP. |

Utilitzarem vsftpd per la seua estabilitat, rendiment, escalabilitat, facilitat de configuració i opcions de control de connexions, velocitat i permisos. Les quotes de disc poden gestionar-se també des del sistema de fitxers; no hem de confondre-les amb els límits d'ample de banda del servidor FTP.

### 4. Components clau de la configuració

- **Ports i interfícies:** determinen des d'on es pot establir una connexió.
- **Directori arrel i arxius compartits:** delimiten l'espai disponible per a cada usuari.
- **Autenticació:** permet identificar els comptes autoritzats; convé desactivar l'accés anònim si no és necessari.
- **Autorització:** defineix què pot fer cada compte, mitjançant permisos, grups i restriccions del servei.
- **Mode de transferència FTP:** permet operar en actiu, passiu o ambdós.
- **Xifrat i verificació de la identitat:** protegeixen la comunicació en FTPS o SFTP.
- **Límits i registres:** controlen el consum de recursos, faciliten l'auditoria i el diagnòstic.

### 5. Instal·lació de vsftpd en Ubuntu Server

*Ampliació pràctica del material UP5.1.*

Primer identifiquem la xarxa i actualitzem l'índex de paquets:

```bash
ip -br address
ip route
sudo apt update
sudo apt install vsftpd
```

Comprovem que el servei existeix, l'iniciem i configurem l'arrancada automàtica:

```bash
sudo systemctl enable --now vsftpd
systemctl status vsftpd --no-pager
sudo ss -ltnp | grep ':21 '
```

`systemctl status` informa de l'estat del procés; `ss` mostra els sockets TCP en escolta. Un servei actiu no garanteix que el client puga accedir-hi: falta comprovar xarxa, autenticació i transferència.

Fitxers i ordres útils:

| Recurs | Funció |
| --- | --- |
| `/etc/vsftpd.conf` | Configuració principal |
| `/etc/pam.d/vsftpd` | Regles d'autenticació PAM |
| `/etc/ftpusers` | Comptes denegats per la configuració PAM habitual d'Ubuntu |
| `/var/log/vsftpd.log` | Registre si s'activa i configura el log corresponent |
| `man vsftpd.conf` | Manual local de directives |
| `journalctl -u vsftpd` | Registre de la unitat systemd |

### 6. Configuració inicial

Fem una còpia del fitxer abans de modificar-lo:

```bash
sudo cp -a /etc/vsftpd.conf /etc/vsftpd.conf.original
sudoedit /etc/vsftpd.conf
```

Adaptem les directives existents a la següent configuració de laboratori. No dupliquem claus ni afegim espais al voltant del signe `=`. Conservem la resta de directives necessàries del paquet, com `pam_service_name` i `secure_chroot_dir`.

```ini
anonymous_enable=NO
local_enable=YES
write_enable=YES
local_umask=022
chroot_local_user=YES
xferlog_enable=YES
xferlog_std_format=NO
pasv_enable=YES
pasv_min_port=40000
pasv_max_port=40010
port_enable=YES
connect_from_port_20=YES
```

| Directiva | Significat |
| --- | --- |
| `anonymous_enable` | Habilita o deshabilita l'accés anònim. |
| `local_enable` | Permet l'autenticació de comptes locals. |
| `write_enable` | Autoritza operacions d'escriptura si els permisos del sistema també ho permeten. |
| `local_umask` | Màscara que limita els permisos dels arxius i directoris nous. |
| `chroot_local_user` | Restringeix els comptes locals al directori arrel de la sessió FTP. |
| `xferlog_enable` | Habilita el registre de transferències. |
| `pasv_*` | Habilita i delimita els ports de dades passives. |
| `port_enable` | Permet connexions de dades actives. |
| `connect_from_port_20` | Usa el port TCP 20 del servidor com a origen de dades actives. |

No utilitzarem encara el compte administrador per connectar-nos: en l'apartat següent crearem comptes específics i una llista de comptes autoritzats. Amb `chroot_local_user=YES` cal preparar un directori arrel que no siga modificable per l'usuari.

Si la configuració del paquet ja inclou `ssl_enable=NO`, es manté només en esta fase aïllada. Més avant es presenta FTPS com a alternativa.

```bash
sudo systemctl restart vsftpd
systemctl is-active vsftpd
sudo journalctl -u vsftpd -n 30 --no-pager
```

### 7. Tallafoc, disponibilitat i auditoria

Si s'utilitza UFW i està actiu, permetem el port de control i els ports passius únicament des de la xarxa del laboratori:

```bash
sudo ufw status verbose
sudo ufw allow from 192.168.56.0/24 to any port 21 proto tcp
sudo ufw allow from 192.168.56.0/24 to any port 40000:40010 proto tcp
```

No activeu un tallafoc a cegues des d'una sessió remota: primer assegureu-vos que la connexió d'administració SSH està autoritzada. En mode actiu, el servidor inicia la connexió de dades cap al client; un tallafoc restrictiu d'eixida del servidor o d'entrada del client pot impedir-la.

Per limitar l'abús del servei, vsftpd permet ajustar `max_clients`, `max_per_ip`, `idle_session_timeout` i `local_max_rate`. Estos ajustos s'han de definir d'acord amb la càrrega i la topologia; no substitueixen una protecció contra DDoS ni una política de seguretat de xarxa.

```bash
sudo journalctl -u vsftpd --since today
sudo tail -n 30 /var/log/vsftpd.log
```

L'última ordre només funcionarà si s'està generant eixe fitxer de log. Reviseu també l'espai disponible (`df -h`), la configuració dels permisos i l'estat de la xarxa.

### 8. Activitat de comprovació (RA4.a)

Instal·la vsftpd, configura el servei segons l'entorn i documenta la IP, la versió del paquet (`apt policy vsftpd`), el port, les directives modificades i les comprovacions d'estat. Explica per què no es considera FTP segur únicament pel fet d'utilitzar vsftpd.

---

---

[Índex de la UP5](index.md) · [Següent: UP5.2](02-usuaris-grups.md)
