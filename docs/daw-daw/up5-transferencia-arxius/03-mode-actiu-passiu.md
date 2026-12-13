---
hide:
  - navigation
---

# UP5.3. Accés al servidor en mode actiu i passiu

**Criteri RA4.c**

### 1. Les dues connexions d'FTP

FTP manté un canal de control per enviar ordres (`USER`, `PASS`, `LIST`, `RETR`, `STOR`...) i rebre respostes. Quan cal transmetre un llistat o un arxiu, s'estableix una connexió de dades independent. Els modes actiu i passiu es diferencien en qui inicia esta segona connexió.

### 2. Mode actiu

El client inicia la connexió de control cap al port 21 del servidor. Mitjançant `PORT` (o `EPRT`), informa el servidor de l'adreça i el port del client que escoltaran per a les dades. El servidor inicia la connexió de dades cap a eixe port, tradicionalment des del seu port 20.

```mermaid
sequenceDiagram
    participant C as Client
    participant S as Servidor FTP
    C->>S: Control al port 21
    S->>C: Dades des del port 20
```

Les fletxes indiquen qui inicia la connexió TCP; el contingut pot circular en el sentit necessari per a una pujada o baixada. El problema principal apareix si el client està darrere de NAT o d'un tallafoc que impedix connexions entrants.

### 3. Mode passiu

El client inicia la connexió de control al port 21 i envia `PASV` o `EPSV`. El servidor obri un port de dades i l'anuncia al client. El client inicia també esta segona connexió.

```mermaid
sequenceDiagram
    participant C as Client
    participant S as Servidor FTP
    C->>S: Control al port 21
    S-->>C: PASV/EPSV amb port 40003
    C->>S: Connexió de dades al port passiu
```

Este mode sol ser més adequat quan el client està darrere de NAT. En canvi, el tallafoc del servidor ha de permetre el rang passiu i, si hi ha NAT davant del servidor, cal publicar o redirigir els ports i anunciar una adreça accessible.

| Aspecte | Mode actiu | Mode passiu |
| --- | --- | --- |
| Connexió de control | Client → servidor:21 | Client → servidor:21 |
| Inici de connexió de dades | Servidor → client | Client → servidor |
| Ordes FTP | PORT / EPRT | PASV / EPSV |
| Principal dificultat | Tallafoc o NAT del client | Tallafoc, NAT o IP anunciada del servidor |
| Ús habitual | Xarxa controlada que accepta la connexió entrant | Clients darrere de NAT |

Els modes no determinen el xifrat. FTP en passiu continua sent FTP sense xifrar si no utilitza TLS. En SFTP no hi ha este concepte de mode actiu/passiu.

### 4. Configuració de vsftpd

El material original proposa un rang passiu `1024–1048`. Per coherència amb la resta de la unitat, utilitzarem `40000–40010` com a rang d'exemple; qualsevol rang lliure adequadament dimensionat i autoritzat pel tallafoc pot servir.

```ini
port_enable=YES
connect_from_port_20=YES
pasv_enable=YES
pasv_min_port=40000
pasv_max_port=40010
```

Per provar només el mode actiu, el PDF proposa `pasv_enable=NO`. També hem de mantindre `port_enable=YES`. Per a una configuració només passiva, es pot establir `port_enable=NO` i `pasv_enable=YES`.

```bash
sudoedit /etc/vsftpd.conf
sudo systemctl restart vsftpd
```

No és necessari reiniciar entre proves si els dos modes estan habilitats: basta seleccionar cada mode en el client. Si modifiquem la configuració, cal comprovar de nou l'estat del servei. En una xarxa amb NAT davant del servidor, `pasv_address` permet configurar l'adreça IPv4 anunciada en la resposta PASV. No s'ha de configurar una IP pública fictícia en la xarxa de laboratori.

### 5. Prova amb FileZilla

1. Obrim el gestor de llocs i creem una connexió FTP al port 21, amb `ftpanna`.
2. En la configuració de transferència seleccionem mode actiu, connectem i fem un llistat i una pujada.
3. Revisem el registre de missatges per identificar `PORT` o `EPRT` i el resultat de la transferència.
4. Desconnectem, seleccionem mode passiu i repetim les operacions.
5. Identifiquem `PASV` o `EPSV` i les respostes del servidor. Si el client torna a un altre mode automàticament, la prova no acredita el mode seleccionat inicialment.

Els noms exactes dels menús poden variar amb la versió de FileZilla. Cal acreditar que el canal de dades funciona; un inici de sessió sense `LIST`, `get` o `put` no és una prova completa.

### 6. Prova amb lftp (ampliació pràctica)

En el client Linux:

```bash
sudo apt update
sudo apt install lftp
lftp -u ftpanna ftp://192.168.56.10
```

Introduïm la contrasenya quan es demane. En la sessió lftp:

```text
set ftp:ssl-allow no
set ftp:passive-mode false
debug 3
ls
cd upload
ls
set ftp:passive-mode true
ls
bye
```

`ftp:ssl-allow no` només és acceptable per reproduir FTP en el laboratori aïllat. El registre de depuració pot incloure informació sensible; reviseu-lo abans d'incorporar-lo a la documentació.

En Linux també podem observar les connexions del servidor durant una transferència amb `sudo ss -tnp`. Una captura autoritzada de Wireshark en la xarxa pròpia del laboratori pot mostrar qui inicia cada canal; eviteu capturar credencials reals i no compartiu contrasenyes.

### 7. Diagnòstic de problemes

| Símptoma | Causa possible | Comprovació |
| --- | --- | --- |
| No connecta al port 21 | Servei parat, IP incorrecta, tallafoc | `systemctl`, `ss`, IP i regles |
| Login correcte però `ls` falla | Canal de dades bloquejat | Mode client i ports de dades |
| Actiu falla, passiu funciona | NAT o connexió entrant al client bloquejada | Topologia i tallafoc del client |
| Passiu falla, actiu funciona | Rang passiu tancat o adreça anunciada incorrecta | `pasv_*`, NAT i registre |
| `425 Can't open data connection` | No es pot obrir el canal de dades | Ports i adreces |
| `426 Connection closed; transfer aborted` | Interrupció de la transferència | Xarxa, timeout, registres |

### 8. Activitat (RA4.c)

Realitza una transferència en cada mode, aporta els missatges del client que identifiquen la negociació i explica quin equip inicia el canal de dades. Si falla un mode, documenta la causa i corregix-la en lloc de substituir la prova per l'altre mode.

---

---

[Anterior: UP5.2](02-usuaris-grups.md) · [Següent: UP5.4](04-clients-ftp.md)
