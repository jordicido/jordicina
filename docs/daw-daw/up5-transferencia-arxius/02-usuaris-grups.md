---
hide:
  - navigation
---

# UP5.2. Creació d'usuaris i grups per a l'accés remot al servidor FTP

**Criteri RA4.b**

### 1. Gestió d'identitats i permisos

Un usuari és una identitat individual amb credencials i permisos. Un grup permet aplicar una política comuna a diverses identitats sense repetir la configuració per a cadascuna. Per exemple, podem distingir desenvolupadors, clients i administradors.

**Autenticació** respon a «qui eres?»; **autorització** respon a «què pots fer?». Un usuari pot autenticar-se amb èxit i no tindre permís per pujar, eliminar o modificar un arxiu. El principi de mínim privilegi consisteix a concedir només els permisos imprescindibles per a la seua funció.

En Linux, `adduser`, `groupadd` i `usermod` permeten gestionar comptes. En servidors com FileZilla Server la gestió es pot efectuar gràficament, seleccionant usuaris, grups, directoris accessibles i permisos.

### 2. Creació d'usuaris i grups en Linux

Crearem dos comptes de laboratori i un grup. Introduïu contrasenyes fictícies diferents de qualsevol contrasenya personal quan `adduser` ho sol·licite.

```bash
sudo groupadd ftpusers
sudo adduser ftpanna
sudo adduser ftpbernat
sudo usermod -aG ftpusers ftpanna
sudo usermod -aG ftpusers ftpbernat
id ftpanna
id ftpbernat
getent group ftpusers
```

`-aG` afegix el grup suplementari sense substituir els grups existents. Les sessions ja obertes poden necessitar reconnectar-se per carregar la nova pertinença.

### 3. Permisos en Linux

| Permís | En un arxiu | En un directori | Valor octal |
| --- | --- | --- | --- |
| `r` | Llegir contingut | Llistar noms | 4 |
| `w` | Modificar contingut | Crear, eliminar o reanomenar entrades, junt amb `x` | 2 |
| `x` | Executar | Travessar o accedir al directori | 1 |

Els permisos s'apliquen al propietari, al grup i a la resta d'usuaris. Per exemple, `750` representa `rwxr-x---`: el propietari pot llegir, escriure i travessar, el grup pot llegir i travessar, i la resta no té accés.

```bash
ls -ld /home/ftpanna
stat -c '%A %a %U:%G %n' /home/ftpanna
```

Eliminar un fitxer depén sobretot dels permisos del directori pare, no únicament dels permisos d'escriptura del fitxer. Per això no és suficient canviar `chmod` sobre un fitxer per impedir que un usuari l'elimine si té escriptura en el directori.

### 4. Chroot: aïllament dels usuaris

`chroot` presenta a l'usuari un directori com si fora l'arrel del sistema de fitxers. Una sessió FTP confinada no ha de poder navegar a `/etc`, `/var` o als directoris d'altres usuaris.

El PDF original il·lustra `chroot_local_user=YES` aplicat al directori personal. En esta ampliació utilitzarem una estructura separada en `/srv/ftp`, de manera que no alterem els directoris personals de Linux.

```text
/srv/ftp/
├── ftpanna/          root:root, 755 (arrel del chroot)
│   └── upload/       ftpanna:ftpusers, 750
└── ftpbernat/        root:root, 755 (arrel del chroot)
    └── upload/       ftpbernat:ftpusers, 750
```

```bash
sudo install -d -o root -g root -m 755 /srv/ftp
sudo install -d -o root -g root -m 755 /srv/ftp/ftpanna /srv/ftp/ftpbernat
sudo install -d -o ftpanna -g ftpusers -m 750 /srv/ftp/ftpanna/upload
sudo install -d -o ftpbernat -g ftpusers -m 750 /srv/ftp/ftpbernat/upload
```

L'arrel de cada sessió és de `root` i no té permís d'escriptura per a l'usuari FTP. L'escriptura es permet en `upload`. No és necessari activar `allow_writeable_chroot=YES` ni aplicar `chmod 777`.

Configurem les directives següents en `/etc/vsftpd.conf`, editant les existents si escau:

```ini
chroot_local_user=YES
user_sub_token=$USER
local_root=/srv/ftp/$USER
userlist_enable=YES
userlist_deny=NO
userlist_file=/etc/vsftpd.allowed_users
```

Creem la llista explícita de comptes autoritzats (només per a este laboratori):

```bash
printf '%s\n' ftpanna ftpbernat | sudo tee /etc/vsftpd.allowed_users
sudo chown root:root /etc/vsftpd.allowed_users
sudo chmod 644 /etc/vsftpd.allowed_users
sudo systemctl restart vsftpd
```

Amb `userlist_deny=NO`, només els noms de la llista passen este control de vsftpd. Això no anul·la les regles PAM ni els permisos del sistema. El grup `ftpusers` agrupa permisos, però la llista és la que limita l'accés FTP en este exemple.

> Els comptes creats amb `adduser` poden tindre shell i accés SSH si la política del servidor ho permet. En un entorn real, restringiu també l'accés SSH interactiu dels comptes destinats exclusivament a transferència, sense afectar l'usuari administrador. Canviar la shell a `nologin` pot requerir revisar PAM per a FTP; no ho feu sense comprovar les regles de la distribució.

### 5. Configurar un directori de només lectura

Per comprovar que les restriccions de Linux són efectives, creem un recurs de consulta dins del chroot d'Anna:

```bash
sudo install -d -o root -g ftpusers -m 750 /srv/ftp/ftpanna/lectura
printf '%s\n' 'Document de consulta' | sudo tee /srv/ftp/ftpanna/lectura/info.txt
sudo chown root:ftpusers /srv/ftp/ftpanna/lectura/info.txt
sudo chmod 640 /srv/ftp/ftpanna/lectura/info.txt
```

Resultat esperat: Anna pot descarregar `lectura/info.txt`, però no pot modificar-lo ni crear o eliminar arxius en `lectura`. Bernat no pot arribar a eixe directori a través de la seua sessió FTP, ja que el seu chroot és diferent. El fet de pertànyer al mateix grup no anul·la eixa restricció del servei.

### 6. Accés remot i comprovacions

Des del client, connectem a `192.168.56.10`, port 21, amb el compte `ftpanna`. Si fem una prova amb FileZilla, seleccionem FTP sense xifrat únicament en el laboratori. Per SFTP cal seleccionar SSH File Transfer Protocol, i per FTPS el mode TLS corresponent.

| Prova | Resultat esperat |
| --- | --- |
| Compte `ftpanna` i contrasenya correcta | Connexió acceptada |
| Compte no inclòs en la llista | Denegat |
| Escriptura en `/upload` | Permesa |
| Escriptura en `/` | Denegada |
| Escriptura en `/lectura` | Denegada |
| Accés a arxius de l'altre compte o a `/etc` real | Denegat o inexistent |

En un client FTP, `cd ..` des de l'arrel pot deixar-nos en `/` sense mostrar un error. Això és correcte: no hem d'accedir a l'arrel real del sistema.

### 7. Activitat (RA4.b)

Crea dos usuaris i un grup, assigna els permisos, configura el chroot i valida que els dos comptes estan aïllats. Crea un recurs de lectura i un d'escriptura, i registra proves positives i negatives. Justifica per què no has aplicat permisos globals `777`.

---

---

[Anterior: UP5.1](01-servidors-ftp.md) · [Següent: UP5.3](03-mode-actiu-passiu.md)
