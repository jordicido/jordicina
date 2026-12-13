---
hide:
  - navigation
---

# UP5.4. Proves amb clients FTP

**Criteri RA4.d**

### 1. Objectiu de les proves

Les proves permeten verificar que un servidor funciona en diferents escenaris i amb clients diferents. Cal comprovar connectivitat, autenticació, transferència bidireccional, permisos i gestió d'errors. Una prova positiva confirma una operació autoritzada; una negativa confirma que una operació prohibida és rebutjada.

La línia d'ordres facilita l'automatització i el diagnòstic, mentre que la interfície gràfica resulta més còmoda per navegar per carpetes, observar les cues i gestionar transferències manualment.

### 2. Clients disponibles

| Client | Interfície | Protocols rellevants |
| --- | --- | --- |
| `ftp` | CLI | FTP tradicional |
| `lftp` | CLI | FTP, FTPS, SFTP, entre altres |
| `sftp` (OpenSSH) | CLI | SFTP |
| FileZilla Client | Gràfica | FTP, FTPS i SFTP |
| Cyberduck | Gràfica | FTP, SFTP, WebDAV i altres serveis |
| WinSCP | Gràfica, Windows | FTP, FTPS, SFTP, SCP i WebDAV, entre altres |

En Linux es poden instal·lar els clients des del gestor de paquets. En Windows es disposa del client FTP clàssic en determinats entorns i d'OpenSSH Client per a `sftp`. No s'ha de confondre FileZilla Client amb FileZilla Server.

### 3. Prova des de la línia d'ordres

Preparem un arxiu de prova des del client Linux:

```bash
mkdir -p ~/proves-ftp
cd ~/proves-ftp
printf '%s\n' 'Prova de transferència UP5' > prova.txt
sha256sum prova.txt
sudo apt install ftp
ftp 192.168.56.10
```

Introduïm el nom `ftpanna` i la contrasenya de laboratori quan el client ho demane. A partir d'ací, les ordres pertanyen a la sessió interactiva FTP, no a Bash:

```text
pwd
ls
cd upload
binary
put prova.txt
ls
get prova.txt copia.txt
rename prova.txt prova-renomenada.txt
ls
delete prova-renomenada.txt
cd /
cd lectura
get info.txt info-local.txt
put prova.txt
bye
```

La penúltima operació ha de fallar perquè `lectura` no és modificable per Anna. En acabar, verifiquem la integritat dels arxius des de Bash:

```bash
sha256sum prova.txt copia.txt
cmp prova.txt copia.txt
```

Els dos hashes han de coincidir. `cmp` no mostra res si el contingut és idèntic i retorna el codi d'eixida 0. El mode binari evita transformacions de finals de línia pròpies del mode ASCII.

### 4. Ordes bàsiques del client FTP

| Orde interactiva | Funció |
| --- | --- |
| `open HOST` | Establir una connexió |
| `user NOM` | Autenticar un compte |
| `pwd` | Mostrar el directori remot |
| `ls` o `dir` | Llistar arxius remots |
| `cd DIRECTORI` | Canviar de directori remot |
| `lcd DIRECTORI` | Canviar de directori local |
| `get REMOT LOCAL` | Descarregar un arxiu |
| `put LOCAL REMOT` | Pujar un arxiu |
| `mget` / `mput` | Transferir diversos arxius |
| `mkdir` / `rmdir` | Crear o eliminar un directori remot |
| `rename` | Reanomenar un arxiu remot |
| `delete` | Eliminar un arxiu remot |
| `binary` / `ascii` | Seleccionar representació de transferència |
| `passive` | Alternar mode passiu en clients compatibles |
| `help` o `?` | Consultar les ordres disponibles |
| `bye` o `quit` | Tancar la sessió |

La sintaxi pot variar segons el client instal·lat. `lftp` oferix ordres més avançades, com `mirror`, per sincronitzar carpetes. Cal revisar les opcions abans d'automatitzar una eliminació o sobreescriptura.

### 5. Codis de resposta FTP

Els codis de tres xifres ajuden a interpretar el resultat. Els `1xx` indiquen una resposta preliminar; els `2xx`, èxit; els `3xx`, que cal informació addicional; els `4xx`, un error temporal; i els `5xx`, un error permanent per a l'operació actual.

| Codi | Interpretació habitual |
| --- | --- |
| 220 | Servei preparat |
| 331 | Nom d'usuari acceptat, cal contrasenya |
| 230 | Sessió iniciada |
| 150 | Preparant connexió de dades |
| 226 | Transferència completada |
| 227 | Resposta a PASV |
| 229 | Resposta a EPSV |
| 425 | No es pot obrir connexió de dades |
| 530 | Autenticació necessària o denegada |
| 550 | Arxiu no disponible, ruta incorrecta o permís denegat |

Exemple orientatiu de registre (no és una captura real):

```text
220 (vsFTPd ...)
331 Please specify the password.
230 Login successful.
227 Entering Passive Mode (192,168,56,10,156,64).
150 Here comes the directory listing.
226 Directory send OK.
```

En el format de la resposta `227`, els quatre primers números representen l'adreça IPv4 i els dos últims codifiquen el port: `156 × 256 + 64 = 40000`. Això permet comprovar si el port correspon al rang configurat.

### 6. Proves gràfiques amb FileZilla

Instal·lem FileZilla Client en l'equip client. En el gestor de llocs, configurem una entrada amb les dades següents:

| Camp | Valor de laboratori |
| --- | --- |
| Protocol | FTP - File Transfer Protocol |
| Servidor | `192.168.56.10` |
| Port | `21` |
| Xifrat | FTP sense xifrat, només per a esta prova aïllada |
| Tipus d'accés | Preguntar contrasenya, si està disponible |
| Usuari | `ftpanna` |
| Mode | Passiu o actiu, segons la prova |

La interfície mostra habitualment el registre de missatges, el sistema de fitxers local, el sistema remot i la cua de transferències. El panell local permet triar què es vol pujar; el remot mostra els directoris que l'usuari pot veure.

```text
+----------------------------------------------------------+
| Connexió i registre de missatges                         |
+---------------------------+------------------------------+
| Equip local               | Servidor remot               |
| ~/proves-ftp              | /                            |
| prova.txt                 | upload/      lectura/        |
+---------------------------+------------------------------+
| Cua de transferències | fallides | correctes            |
+----------------------------------------------------------+
```

Transferim `prova.txt` a `upload`, el descarreguem a un directori local diferent, el reanomenem i l'eliminem. Repetim una operació prohibida en `lectura`. La cua de transferències i el registre han de permetre identificar si l'operació ha funcionat.

### 7. Automatització i gestió d'errors

Un client de terminal es pot utilitzar en scripts per a transferències repetitives. En producció és preferible fer-ho mitjançant SFTP amb claus SSH, sense incrustar contrasenyes en els scripts, arguments de línia d'ordres o repositoris Git. En la secció UP5.5 es mostra un exemple de transferència no interactiva.

Un procés automatitzat ha de comprovar el codi d'eixida, registrar els errors sense dades sensibles i evitar donar per completada una operació que ha fallat. Si es reintenta una transferència, cal considerar si sobreescriu un arxiu vàlid o deixa un arxiu incomplet.

### 8. Matriu de proves (RA4.d)

| ID | Acció | Client | Resultat esperat |
| --- | --- | --- | --- |
| P01 | Login amb credencial correcta | CLI | Acceptat |
| P02 | Login amb contrasenya errònia de prova | CLI | Denegat |
| P03 | Llistat de directoris | CLI i GUI | Correcte |
| P04 | Pujar arxiu a `/upload` | CLI i GUI | Correcte |
| P05 | Descarregar i comparar SHA-256 | CLI i GUI | Hash idèntic |
| P06 | Reanomenar i eliminar en `/upload` | GUI | Correcte |
| P07 | Pujar a `/lectura` | CLI i GUI | Denegat |
| P08 | Consultar arxius d'un altre usuari | CLI i GUI | Denegat |
| P09 | Provar actiu i passiu | GUI o CLI compatible | Ambdós funcionen |

Anota el resultat real i l'evidència de cada prova. Si hi ha una discrepància amb el resultat esperat, explica la causa, aplica una correcció i repetix la prova. No provoques una interrupció d'un servei compartit o de producció per comprovar errors; usa un laboratori propi.

---

---

[Anterior: UP5.3](03-mode-actiu-passiu.md) · [Següent: UP5.5](05-sftp.md)
