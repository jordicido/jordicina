---
hide:
  - navigation
---

# UP5.6. Serveis de transferència d'arxius integrats en servidors web

**Criteri RA4.f**

### 1. Integració amb el servidor web

Podem oferir càrrega, baixada i gestió d'arxius mitjançant protocols i aplicacions web, sense obligar els usuaris a connectar-se directament amb FTP. Això permet aprofitar tecnologies com HTTPS, l'autenticació web i les polítiques d'accés de l'aplicació.

Els avantatges són l'accessibilitat des de dispositius diferents, la facilitat d'ús i la possibilitat d'integrar la transferència amb altres components. No obstant això, la seguretat depén de la configuració i de l'aplicació: afegir una interfície web no fa que un backend FTP sense xifrat siga segur automàticament.

### 2. Tecnologies d'integració

| Tecnologia | Funcionament | Exemple d'ús |
| --- | --- | --- |
| WebDAV | Extensió d'HTTP per gestionar recursos remots | Carpeta de documents compartida |
| Interfície web amb backend FTP/SFTP | El navegador usa HTTP(S); el backend parla amb el servei de fitxers | Gestor web d'arxius |
| API REST | Operacions HTTP definides per l'aplicació | Pujar una imatge, descarregar un informe |
| GraphQL | Consultes i mutacions definides en un esquema | Gestió de metadades i obtenció d'URL de pujada/baixada |

Els materials originals mencionen Pydio i ownCloud com a exemples de gestió web de fitxers. La compatibilitat concreta amb emmagatzematge FTP o SFTP depén del producte, la versió i els connectors configurats; no s'ha de donar per suposada. Un navegador modern tampoc funciona com un client FTP/SFTP natiu complet. En una integració web, el servidor d'aplicacions actua com a intermediari o usa emmagatzematge propi.

En una API REST, una possible arquitectura seria:

```text
Navegador -- HTTPS --> API web -- permisos --> Emmagatzematge
```

Per exemple, `POST /api/arxius` podria acceptar `multipart/form-data` i `GET /api/arxius/123` retornar un document després de verificar els permisos. GraphQL no estandarditza per si mateix la càrrega de binaris: sovint es combinen mutacions de metadades amb una pujada HTTP separada o URL temporals signades.

### 3. WebDAV

WebDAV (*Web Distributed Authoring and Versioning*) amplia HTTP amb operacions de gestió de recursos, directoris, propietats i bloquejos. És compatible amb clients especialitzats com Cyberduck, el Finder de macOS o l'Explorador de Windows segons la configuració.

| Mètode HTTP / WebDAV | Funció |
| --- | --- |
| `GET` | Descarregar un recurs |
| `PUT` | Crear o substituir el contingut d'un recurs |
| `DELETE` | Eliminar un recurs |
| `PROPFIND` | Consultar propietats i llistats |
| `PROPPATCH` | Modificar propietats |
| `MKCOL` | Crear una col·lecció (directori) |
| `COPY` | Copiar un recurs |
| `MOVE` | Moure o reanomenar un recurs |
| `LOCK` / `UNLOCK` | Gestionar bloquejos |

Un navegador pot descarregar un recurs amb GET, però no oferix necessàriament una interfície per a totes estes operacions. Per administrar els arxius cal un client WebDAV compatible, una API o una aplicació web.

### 4. Configuració de WebDAV en Apache

Els PDF proposen `mod_dav`, `mod_dav_fs`, autenticació bàsica i `/var/www/webdav`. En esta ampliació conservem la ruta, però l'exposem mitjançant `Alias /webdav/` perquè no depenga del `DocumentRoot` habitual `/var/www/html`. També configurem explícitament la base de dades de bloquejos.

#### Pas 1. Instal·lar Apache i habilitar mòduls

```bash
sudo apt update
sudo apt install apache2 apache2-utils
sudo a2enmod dav dav_fs
sudo systemctl enable --now apache2
sudo apache2ctl -M | grep dav
```

Si Apache ja està instal·lat per una unitat anterior, no eliminem ni substituïm els llocs existents: configurem el virtual host de laboratori corresponent. No utilitzeu un directori amb codi PHP o contingut de producció.

#### Pas 2. Crear els directoris

```bash
sudo install -d -o www-data -g www-data -m 750 /var/www/webdav
sudo install -d -o www-data -g www-data -m 750 /var/lib/apache2/dav
```

Apache necessita permís d'escriptura en l'àrea DAV i en el directori que conté `DavLockDB`. El directori de bloquejos ha d'estar fora de la ruta publicada en la web. En Ubuntu el mòdul `dav_fs` pot incloure ja una directiva `DavLockDB` en `/etc/apache2/mods-enabled/dav_fs.conf`. Reviseu-la:

```bash
sudo grep -Rni 'DavLockDB' /etc/apache2/mods-enabled /etc/apache2/conf-enabled /etc/apache2/sites-enabled
```

Si no existix, afegiu una única directiva global, per exemple en `/etc/apache2/conf-available/up5-dav-lock.conf` i habiliteu-la amb `sudo a2enconf up5-dav-lock`:

```apache
DavLockDB /var/lib/apache2/dav/lockdb
```

Si ja hi ha una configuració adequada, reutilitzeu-la i comproveu que el seu directori és modificable per Apache. `lockdb` representa la base de dades, no un directori que hàgem de crear amb eixe nom.

#### Pas 3. Crear credencials WebDAV

```bash
sudo htpasswd -c /etc/apache2/webdav.users davuser
sudo chown root:www-data /etc/apache2/webdav.users
sudo chmod 640 /etc/apache2/webdav.users
```

L'opció `-c` crea el fitxer i pot sobreescriure'n un d'existent. Per afegir un segon usuari sense esborrar els anteriors:

```bash
sudo htpasswd /etc/apache2/webdav.users davuser2
```

Les credencials de `htpasswd` són independents dels comptes Linux d'FTP i SFTP. L'arxiu es troba fora de l'arrel pública del web.

#### Pas 4. Configurar el lloc web

En una instal·lació de laboratori amb el lloc per defecte, editem `/etc/apache2/sites-available/000-default.conf` i afegim el bloc dins del `VirtualHost` existent. Si s'utilitza un altre lloc, adaptem el fitxer corresponent.

```apache
Alias /webdav/ /var/www/webdav/

<Directory /var/www/webdav>
    Dav On
    Options None
    AllowOverride None
    AuthType Basic
    AuthName "UP5 WebDAV"
    AuthUserFile /etc/apache2/webdav.users
    Require valid-user
</Directory>
```

No habiliteu l'execució de scripts en el directori de càrrega. `Options None` desactiva opcions com `ExecCGI` i el llistat automàtic, però no és una garantia contra tots els handlers (per exemple PHP-FPM configurat globalment). En un servidor amb PHP o altres motors instal·lats, cal excloure l'àrea DAV dels handlers de contingut executable i verificar que no es puguen executar els arxius pujats. Per a esta pràctica utilitzeu un Apache aïllat dedicat a contingut estàtic i DAV.

#### Pas 5. Comprovar configuració i recarregar

```bash
sudo apache2ctl configtest
sudo systemctl reload apache2
systemctl status apache2 --no-pager
```

El resultat esperat de `configtest` és `Syntax OK`. Si UFW està actiu, autoritzem el port 80 des del laboratori únicament:

```bash
sudo ufw allow from 192.168.56.0/24 to any port 80 proto tcp
```

L'autenticació Basic només codifica les credencials, no les xifra. L'HTTP sense TLS d'este exemple és exclusiu de la xarxa de pràctiques; per a un desplegament real, configureu el VirtualHost HTTPS amb un certificat de confiança i no accepteu credencials via HTTP.

### 5. Provar WebDAV amb curl

Instal·lem `curl` en el client si és necessari. Utilitzem `-u davuser` perquè el programa demane la contrasenya en lloc de guardar-la en l'historial.

```bash
curl -i http://192.168.56.10/webdav/
curl -i -u davuser -X OPTIONS http://192.168.56.10/webdav/
curl -i -u davuser -X PROPFIND -H 'Depth: 1' http://192.168.56.10/webdav/
```

La primera petició sense autenticació hauria de rebre `401 Unauthorized`. Les següents permeten consultar les capacitats i els recursos. `PROPFIND` normalment retorna `207 Multi-Status`, amb una resposta XML.

```bash
printf '%s\n' 'Document WebDAV UP5' > webdav-prova.txt
curl --fail -u davuser -T webdav-prova.txt http://192.168.56.10/webdav/webdav-prova.txt
curl --fail -u davuser -o webdav-copia.txt http://192.168.56.10/webdav/webdav-prova.txt
sha256sum webdav-prova.txt webdav-copia.txt
```

Creem una carpeta i movem el recurs:

```bash
curl -i -u davuser -X MKCOL http://192.168.56.10/webdav/documents/
curl -i -u davuser -X MOVE \
  -H 'Destination: http://192.168.56.10/webdav/documents/webdav-prova.txt' \
  http://192.168.56.10/webdav/webdav-prova.txt
curl -i -u davuser -X PROPFIND -H 'Depth: 1' http://192.168.56.10/webdav/documents/
```

Quan acabeu, elimineu només els recursos creats per a la pràctica, si ho necessiteu:

```bash
curl -i -u davuser -X DELETE http://192.168.56.10/webdav/documents/webdav-prova.txt
```

| Codi HTTP | Interpretació en les proves |
| --- | --- |
| 200 | Petició correcta |
| 201 | Recurs creat |
| 204 | Operació correcta sense contingut de resposta |
| 207 | Estat múltiple, habitual en PROPFIND |
| 401 | Cal autenticació o és incorrecta |
| 403 | Operació no autoritzada |
| 405 | Mètode no permés, revisar ruta o configuració DAV |
| 409 | Conflicte, per exemple directori pare inexistent |
| 423 | Recurs bloquejat |
| 507 | Emmagatzematge insuficient |

### 6. Proves amb client gràfic i seguretat

Amb Cyberduck o un altre client WebDAV, configurem el protocol WebDAV HTTP per al laboratori, servidor `192.168.56.10`, port `80`, ruta `/webdav/` i usuari `davuser`. En un servei real seleccionaríem WebDAV HTTPS, port 443, i validaríem el certificat.

Els clients de fitxers del sistema operatiu poden imposar requisits addicionals per a l'autenticació Basic sense TLS. Si no admeten HTTP amb autenticació, useu un client de laboratori compatible o configureu HTTPS; no reduïu les proteccions del sistema per forçar l'accés.

Bones pràctiques en producció:

- Protegir el canal amb HTTPS i verificar la identitat del servidor.
- Separar els directoris de càrrega del codi executable i aplicar mínim privilegi.
- Aplicar autorització a cada recurs. En l'exemple, tots els comptes DAV autenticats compartixen el directori i poden modificar-ne el contingut.
- Limitar mides de peticions, consum de disc i nombre de connexions segons les necessitats; considerar quotes, còpies de seguretat i registres.
- En una API web, validar tipus i mida, generar noms segurs, evitar recorregut de rutes i aplicar els controls d'accés a cada pujada o baixada.

Per diagnosticar incidències:

```bash
sudo tail -n 30 /var/log/apache2/error.log
sudo tail -n 30 /var/log/apache2/access.log
ls -ld /var/www/webdav /var/lib/apache2/dav
```

### 7. Activitat (RA4.f)

Habilita WebDAV en Apache, configura l'autenticació, comprova que un usuari no autenticat no té accés i realitza una pujada, una baixada i una operació de gestió de directoris des d'un client WebDAV. Identifica els mètodes HTTP i els codis de resposta. Explica per què WebDAV no és FTP sobre un altre port.

---

---

[Anterior: UP5.5](05-sftp.md) · [Següent: UP5.7](07-documentacio-administracio.md)
