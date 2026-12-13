---
hide:
  - navigation
---

# UP5.8. Virtualització i desplegament en el núvol i en contenidors

**Criteri RA4.h — ampliació didàctica (sense PDF específic).**

### 1. Virtualització aplicada a la transferència d'arxius

Podem desplegar un servei directament en un servidor físic, dins d'una màquina virtual o en un contenidor. L'elecció afecta l'aïllament, la configuració de xarxa, el manteniment, la persistència i la recuperació.

| Entorn | Característiques | Avantatges | Aspectes a controlar |
| --- | --- | --- | --- |
| Servidor físic | Sistema operatiu directament sobre el maquinari | Control directe | Recursos, avaries, manteniment |
| Màquina virtual | Sistema operatiu convidat sobre un hipervisor | Aïllament, entorn complet, snapshots | Consum de recursos, xarxa, còpies |
| Contenidor | Procés o conjunt de processos aïllats que compartixen el nucli de l'amfitrió | Reproductibilitat, desplegament ràpid | Imatge, privilegis, ports, volums |
| VM en el núvol (IaaS) | Màquina virtual proporcionada per un proveïdor | Accés remot, recursos configurables | Costos, firewall del núvol, IP, persistència |
| Servei gestionat | El proveïdor administra part de la infraestructura de transferència | Menys càrrega operativa | Preu, límits, dependència del proveïdor |

El núvol és un model de provisió de recursos, no un tipus de protocol. Podem desplegar màquines virtuals o contenidors en el núvol. Un contenidor tampoc és necessàriament una frontera d'aïllament equivalent a una màquina virtual.

### 2. Desplegament en una màquina virtual local

Utilitzarem VirtualBox o un hipervisor equivalent amb Ubuntu Server. És recomanable partir d'una instal·lació neta o d'un snapshot del laboratori abans d'aplicar canvis.

Una configuració orientativa per a la pràctica és 1–2 vCPU, 2 GB de RAM i 20 GB de disc, ajustant els recursos a la disponibilitat de l'equip. Estes xifres són una proposta de laboratori, no requisits mínims universals.

```mermaid
flowchart TB
    H["Equip amfitrió<br/>(client)"] -->|"Xarxa només-amfitrió<br/>192.168.56.0/24"| V["Ubuntu Server VM<br/>192.168.56.10"]
    V --> F["vsftpd<br/>21 + 40000–40010/TCP"]
    V --> S["OpenSSH<br/>22/TCP"]
    V --> W["Apache WebDAV<br/>80/TCP"]
    V --> N["Adaptador NAT<br/>actualitzacions"]
```

| Mode de xarxa | Efecte pràctic |
| --- | --- |
| NAT | La VM pot eixir habitualment a Internet; per a connexions entrants des de fora pot caldre redirecció de ports |
| Només-amfitrió | Connexió directa entre amfitrió i VM sense publicar-la a la LAN física |
| Adaptador pont | La VM apareix com un equip més de la xarxa física, subjecte a les restriccions de la LAN |
| Xarxa interna | Connecta les VM que compartixen la mateixa xarxa interna, sense accés directe de l'amfitrió |

Si la xarxa Wi-Fi o institucional impedix l'adaptador pont, una combinació NAT i només-amfitrió és una bona opció per a la pràctica. No activeu FTP sense xifrat en una xarxa pont compartida.

Procediment:

1. Crear la VM, instal·lar Ubuntu Server i configurar la xarxa.
2. Verificar les adreces amb `ip -br address` i la ruta amb `ip route`.
3. Instal·lar i configurar OpenSSH/SFTP seguint UP5.5 (i vsftpd si és necessari per a les proves FTP aïllades).
4. Comprovar la connexió des de l'amfitrió.
5. Reiniciar la VM i verificar que el servei torna a estar disponible i que els arxius persistixen.
6. Documentar la topologia i una incidència de configuració, si n'hi ha.

Un snapshot pot facilitar tornar a un estat de laboratori, però no substituïx una còpia independent de les dades. En restaurar un snapshot, es poden perdre tots els canvis posteriors.

### 3. Desplegament SFTP en una màquina virtual del núvol

El procediment és independent del proveïdor (AWS EC2, Azure Virtual Machines, Google Compute Engine o un VPS equivalent). No és imprescindible contractar un servei comercial si el centre oferix una infraestructura de núvol privada. Cal autorització abans de crear recursos que generen costos.

#### Fase 1. Provisionament

- Crear una VM Linux en una xarxa autoritzada, amb recursos i disc adequats.
- Associar una clau SSH d'administració i evitar compartir la clau privada.
- Configurar el firewall del proveïdor (security group, NSG o equivalent) perquè el port TCP 22 siga accessible només des de l'adreça o xarxa de confiança del client. Quan siga possible, utilitzar una VPN o accés privat.
- Identificar la IP o nom DNS real de la VM i controlar el cost del còmput, disc i trànsit.

#### Fase 2. Configuració del servei

Des del client, substituïm `IP_SERVIDOR_NUVOL` i `ADMIN` pels valors reals que proporcione l'entorn:

```bash
ssh -i ~/.ssh/clau-admin ADMIN@IP_SERVIDOR_NUVOL
```

Verifiquem la clau de servidor a través d'un canal fiable (consola del proveïdor o registre d'aprovisionament). Instal·lem OpenSSH si cal i apliquem el model d'usuaris confinats de UP5.5. Per a un servidor exposat a Internet, configurem des del principi l'autenticació del compte de transferència amb clau pública, i no amb contrasenya. No reutilitzem la clau administrativa com a clau del compte SFTP.

El tallafoc de la màquina virtual i el del proveïdor són controls independents. Una regla correcta en un no compensa una regla incorrecta en l'altre. Manteniu un accés d'administració de recuperació.

#### Fase 3. Validació i persistència

```bash
sftp -i ~/.ssh/up5_sftp -o IdentitiesOnly=yes user1@IP_SERVIDOR_NUVOL
```

Fem una pujada i una baixada, comprovem la integritat, verifiquem el confinament i reiniciem el servei o la VM en un moment autoritzat. Si l'entorn utilitza disc persistent separat, documentem com es munta i com es recuperen les dades. Una IP pública dinàmica pot canviar en determinades operacions; si el servei necessita un nom estable, planifiquem DNS i adreçament.

#### Fase 4. Retirada del laboratori

Si el recurs només és temporal, salvem les evidències i dades necessàries, revocem les claus temporals i eliminem els recursos que ja no es necessiten amb autorització. Parar una VM no sempre elimina els costos de disc, snapshots, IP reservada o altres recursos. No elimineu un servidor compartit o que continga dades que s'han de conservar.

### 4. Per què SFTP resulta més senzill en contenidors?

Docker publica ports del contenidor a l'amfitrió. FTP requerix un port de control i ports de dades addicionals; en mode passiu cal coordinar el rang de ports, l'adreça anunciada, NAT i tallafocs. SFTP utilitza un únic port de transport SSH, fet que simplifica la publicació.

Si es desplegara FTP en un contenidor, caldria configurar un rang passiu com `40000–40010`, publicar el 21 i el rang complet amb el mateix mapatge i assegurar que PASV anuncia una adreça accessible per al client. El mode actiu pot requerir configuracions addicionals de xarxa. No exposarem FTP sense xifrat en el núvol.

### 5. Pràctica: crear un contenidor SFTP propi amb Docker Compose

Construirem una imatge basada en Ubuntu 24.04 amb OpenSSH. Este exemple evita dependències d'una imatge SFTP de tercers i permet veure què passa dins del contenidor. No és una imatge de producció certificada. Requerix Docker Engine i el plugin Docker Compose v2 en un equip autoritzat.

#### 5.1. Arquitectura de la pràctica

```text
Client SFTP
    |
    | 127.0.0.1:2222 (port publicat en l'amfitrió Docker)
    v
Contenidor sftp:22
    |
    +-- /srv/sftp            -> arrel chroot, root:root
    +-- /srv/sftp/upload     -> volum de dades, usuari alumne
    +-- /var/lib/ssh-hostkeys -> volum de claus d'identitat del servidor
    +-- /run/student.pub    -> muntatge de la clau pública, només lectura
```

La publicació en `127.0.0.1` limita l'accés al mateix amfitrió Docker. Si Docker està dins d'una VM, la connexió es fa inicialment des de la mateixa VM; si necessitem accés des d'un altre equip, podem publicar només sobre la IP de la xarxa aïllada i aplicar el tallafoc corresponent (tenint en compte les regles de Docker). No publiqueu el port en totes les interfícies per defecte.

#### 5.2. Preparació dels fitxers

```bash
mkdir -p ~/up5-sftp-container
cd ~/up5-sftp-container
ssh-keygen -t ed25519 -f ~/.ssh/up5_container -C 'up5-container'
cp ~/.ssh/up5_container.pub student.pub
```

Introduïu una frase de pas. La clau privada roman fora del projecte. La clau pública sí que és la que copiarà el servidor per autoritzar l'accés. Creem els fitxers següents en el directori del projecte:

```text
up5-sftp-container/
├── Dockerfile
├── compose.yaml
├── sshd_config
├── entrypoint.sh
├── student.pub
└── .dockerignore
```

#### 5.3. Dockerfile

```dockerfile
FROM ubuntu:24.04

RUN apt-get update \
    && DEBIAN_FRONTEND=noninteractive apt-get install -y --no-install-recommends openssh-server openssl \
    && rm -rf /var/lib/apt/lists/* \
    && useradd --create-home --shell /usr/sbin/nologin alumne \
    && usermod -p "$(openssl passwd -6 "$(openssl rand -hex 32)")" alumne \
    && rm -f /etc/ssh/ssh_host_*_key /etc/ssh/ssh_host_*_key.pub \
    && install -d -o root -g root -m 755 /srv/sftp /etc/ssh/authorized_keys \
    && install -d -o alumne -g alumne -m 750 /srv/sftp/upload \
    && install -d -o root -g root -m 700 /var/lib/ssh-hostkeys

COPY sshd_config /etc/ssh/sshd_config
COPY entrypoint.sh /usr/local/bin/entrypoint.sh
RUN chmod 755 /usr/local/bin/entrypoint.sh

EXPOSE 22
ENTRYPOINT ["/usr/local/bin/entrypoint.sh"]
```

El compte `alumne` té un hash de contrasenya aleatòria que no es guarda com a credencial utilitzable. És una manera de no deixar el compte bloquejat per OpenSSH en este laboratori amb `UsePAM no`; la configuració de SSH desactiva l'autenticació per contrasenya. El compte utilitza `nologin` i el subsistema SFTP intern. No s'inclouen claus privades de l'usuari ni una contrasenya fixa en la imatge. Les claus d'identitat generades durant la instal·lació del paquet s'eliminen perquè cada instància puga generar la seua pròpia identitat en un volum.

#### 5.4. Configuració de SSH del contenidor

Fitxer `sshd_config`:

```sshconfig
Port 22
HostKey /var/lib/ssh-hostkeys/ssh_host_ed25519_key
PermitRootLogin no
PubkeyAuthentication yes
PasswordAuthentication no
KbdInteractiveAuthentication no
AuthenticationMethods publickey
UsePAM no
AuthorizedKeysFile /etc/ssh/authorized_keys/%u
AllowUsers alumne
Subsystem sftp internal-sftp

Match User alumne
    ChrootDirectory /srv/sftp
    ForceCommand internal-sftp -d /upload
    DisableForwarding yes
    PermitTunnel no
```

Només s'autoritza el compte `alumne` amb clau pública. No pot iniciar una shell ni reenviar connexions. El directori arrel continua sent propietat de `root` i el directori `upload` és l'única àrea d'escriptura. El procés mestre `sshd` necessita privilegis dins del contenidor per gestionar el chroot i canviar d'usuari; no donem al contenidor el mode `privileged` ni muntem el socket de Docker.

#### 5.5. Script d'inicialització

Fitxer `entrypoint.sh` (amb finals de línia LF):

```bash
#!/bin/sh
set -eu

install -d -o root -g root -m 755 /run/sshd /srv/sftp /etc/ssh/authorized_keys
install -d -o root -g root -m 700 /var/lib/ssh-hostkeys
install -d -o alumne -g alumne -m 750 /srv/sftp/upload

# La clau de servidor es genera una sola vegada per volum.
if [ ! -s /var/lib/ssh-hostkeys/ssh_host_ed25519_key ]; then
    ssh-keygen -q -t ed25519 -N '' -f /var/lib/ssh-hostkeys/ssh_host_ed25519_key
fi

# La clau pública autoritzada arriba des de l'amfitrió.
test -s /run/student.pub
install -o root -g root -m 644 /run/student.pub /etc/ssh/authorized_keys/alumne

/usr/sbin/sshd -t
exec /usr/sbin/sshd -D -e
```

`-D` manté el procés en primer pla, i `-e` envia els logs a l'eixida d'error. `exec` fa que el procés principal del contenidor siga `sshd`. Si falta la clau pública o falla la validació, el contenidor no ha d'arrancar com si tot funcionara correctament.

#### 5.6. Docker Compose i persistència

Fitxer `compose.yaml`:

```yaml
services:
  sftp:
    build: .
    ports:
      - "127.0.0.1:2222:22"
    volumes:
      - sftp-data:/srv/sftp/upload
      - sftp-hostkeys:/var/lib/ssh-hostkeys
      - type: bind
        source: ./student.pub
        target: /run/student.pub
        read_only: true
        bind:
          create_host_path: false
    restart: unless-stopped

volumes:
  sftp-data:
  sftp-hostkeys:
```

El volum `sftp-data` conserva els arxius dels usuaris quan es recrea el contenidor. El volum `sftp-hostkeys` conserva la identitat SSH del servidor perquè el client no haja de tornar a confiar en una clau nova cada vegada. El muntatge `student.pub` és de només lectura; el script copia la clau pública al fitxer autoritzat.

Fitxer `.dockerignore`:

```text
**
!Dockerfile
!sshd_config
!entrypoint.sh
```

Amb esta llista, el context de construcció només inclou els fitxers necessaris; ni la clau pública del client ni altres fitxers locals formen part del context. Compose utilitza `student.pub` en temps d'execució. Cal afegir claus privades, còpies de seguretat i arxius de dades a `.gitignore` si es versiona el projecte.

#### 5.7. Construcció i arrancada

```bash
docker compose config
docker compose up -d --build
docker compose ps
docker compose logs --tail=50 sftp
```

Si la construcció falla, revisem la connexió a Internet del motor Docker, els repositoris de paquets i les versions. Si el contenidor no arranca, revisem la configuració, els permisos del volum, el muntatge `student.pub` i si el port 2222 ja està ocupat.

Consultem l'empremta del servidor des del mateix amfitrió Docker:

```bash
docker compose exec sftp ssh-keygen -lf /var/lib/ssh-hostkeys/ssh_host_ed25519_key.pub
```

Des de l'amfitrió Docker connectem amb el port publicat:

```bash
printf '%s\n' 'Dades persistents de la UP5' > persistent.txt
sftp -P 2222 -i ~/.ssh/up5_container -o IdentitiesOnly=yes alumne@127.0.0.1
```

Atenció: `sftp -P` usa P majúscula per indicar el port. En `ssh`, l'opció equivalent és `-p` minúscula.

Compareu l'empremta del client amb la del contenidor. Dins de la sessió SFTP:

```text
pwd
ls
put persistent.txt
get persistent.txt copia-container.txt
bye
```

```bash
sha256sum persistent.txt copia-container.txt
```

#### 5.8. Verificar persistència i disponibilitat

Recreem el contenidor sense eliminar els volums:

```bash
docker compose down
docker compose up -d
docker compose ps
docker compose logs --tail=20 sftp
```

Tornem a connectar-nos i verifiquem que `persistent.txt` continua disponible i que la clau del servidor no ha canviat. No useu `docker compose down -v` en esta comprovació: l'opció `-v` elimina els volums declarats en el projecte i pot destruir les dades i la identitat del servidor.

La política `restart: unless-stopped` ajuda a recuperar un contenidor després d'alguns reinicis, però no equival a alta disponibilitat. També cal comprovar que el procés respon, que el disc està disponible i que les transferències són correctes.

#### 5.9. Comprovacions de seguretat

- La clau privada de l'usuari no ha d'existir dins del contenidor ni en el repositori.
- Només un compte i una clau autoritzada han de poder establir la sessió.
- Una connexió amb `ssh -p 2222 ...` no ha d'oferir shell interactiva.
- La pujada en `/upload` ha de funcionar i en `/` ha de fallar.
- L'arrel real del contenidor no ha d'estar accessible a través de SFTP.
- Una clau no autoritzada ha de ser rebutjada. No desactiveu les comprovacions d'identitat del servidor.

Per revocar una clau en este exemple, modifiqueu el fitxer `student.pub` amb una nova clau pública autoritzada i recreeu el contenidor mantenint els volums. Això tancarà les sessions existents quan es pare el contenidor. En un servei compartit es necessita una política de múltiples claus i una gestió de revocacions individualitzada.

#### 5.10. Consideracions per a producció

Cal revisar les actualitzacions de la imatge base, fixar i registrar la versió o digest aprovat, aplicar una política de reconstrucció, limitar recursos, protegir els volums i revisar els logs. Els volums no són còpies de seguretat. Protegiu especialment el volum de claus del servidor; si es copia a un altre servei independent, pot duplicar-se la identitat SSH.

Si es trasllada el contenidor a una VM del núvol, es pot mantindre el port publicat en loopback i accedir-hi mitjançant una VPN o una connexió administrativa autoritzada, o publicar-lo sobre una interfície privada amb les regles pertinents. No és suficient canviar `127.0.0.1` per `0.0.0.0` i deixar el port obert a tot Internet.

### 6. Comparació dels desplegaments i activitat (RA4.h)

| Aspecte | VM local | VM en núvol | Contenidor |
| --- | --- | --- | --- |
| Instal·lació | Paquets del sistema | Paquets del sistema i aprovisionament | Dockerfile i Compose |
| Xarxa | VirtualBox o equivalent | Xarxa virtual i firewall del proveïdor | Publicació de ports i xarxa Docker |
| Dades | Disc de la VM | Disc persistent o servei d'emmagatzematge | Volums o muntatges |
| Identitat SSH | Fitxers de l'amfitrió convidat | Fitxers de la VM | Volum de claus del contenidor |
| Recuperació | Còpies i snapshots | Còpies i snapshots del proveïdor | Reconstrucció de la imatge i restauració dels volums |
| Administració | systemd i logs | systemd, logs i consola del proveïdor | Docker Compose i logs del contenidor |

Desplega un servidor SFTP en una VM i en un contenidor. Utilitza també una VM o una plataforma de núvol autoritzada pel centre per acreditar el desplegament en el núvol. Si no hi ha infraestructura disponible, documenta la simulació local com a tal: una simulació no és evidència d'haver desplegat un servei en un núvol real.

En cada entorn, aporta proves de connexió, transferència, permisos, identitat del servidor i recuperació després d'un reinici. En el contenidor, inclou els fitxers Dockerfile, Compose, configuració SSH i script d'inicialització. Justifica quina opció utilitzaries per a un servei real i quines limitacions té el teu desplegament.

---

---

[Anterior: UP5.7](07-documentacio-administracio.md) · [Índex de la UP5](index.md)
