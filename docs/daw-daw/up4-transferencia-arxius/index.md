---
hide:
  - navigation
---

-->

# UP5. Administració de servidors de transferència d'arxius

**Mòdul:** Desplegament d'Aplicacions Web · **Curs:** 2n DAW · **Resultat d'aprenentatge:** RA4

## Introducció

Quan desenvolupem una aplicació web, el codi i els recursos es troben inicialment en els equips de desenvolupament. Perquè l'aplicació estiga disponible en un servidor, cal disposar d'un mecanisme per transferir els arxius, actualitzar-los i recuperar-los de manera controlada.

En esta unitat aprendrem a instal·lar i administrar serveis de transferència d'arxius, controlar l'accés dels usuaris, comprovar les connexions, protegir les comunicacions i integrar estos serveis amb servidors web. Finalment, estudiarem com documentar i reproduir un desplegament en màquines virtuals, en el núvol i en contenidors.

Un servei de transferència no és, per si mateix, un sistema de desplegament automatitzat. Podem utilitzar-lo per publicar arxius, però en producció també cal controlar les versions, les proves, la configuració, les dependències i la recuperació davant d'errors. Esta unitat es relaciona, per tant, amb la UP5 de documentació, control de versions i integració contínua.

### Resultat d'aprenentatge

**RA4.** Administra servidors de transferència d'arxius, avaluant i aplicant criteris de configuració que garanteixen la disponibilitat del servici.

### Criteris d'avaluació

| RA | Criteri | Descripció |
| --- | --- | --- |
| RA4 | RA4.a | a) S’han instal·lat i configurat servidors de transferència d’arxius. |
| RA4 | RA4.b | b) S’han creat usuaris i grups per a l’accés remot al servidor. |
| RA4 | RA4.c | c) S’ha comprovat l’accés al servidor, tant en mode actiu com en mode passiu. |
| RA4 | RA4.d | d) S’han realitzat proves amb clients en línia d’ordres i clients en mode gràfic. |
| RA4 | RA4.e | e) S’ha utilitzat el protocol segur de transferència d’arxius. |
| RA4 | RA4.f | f) S’han configurat i utilitzat serveis de transferència d’arxius integrats en servidors web. |
| RA4 | RA4.g | g) S’ha elaborat documentació relativa a la configuració i administració del servei de transferència d’arxius. |
| RA4 | RA4.h | h) S’han utilitzat tecnologies de virtualització en el desplegament de servidors de transferència d’arxius en el núvol i en contenidors. |

### Organització de la unitat

| Apartat | Continguts | CE |
| --- | --- | --- |
| [UP5.1](01-servidors-ftp.md) | Instal·lació i configuració del servidor FTP | a |
| [UP5.2](02-usuaris-grups.md) | Usuaris, grups, permisos i aïllament | b |
| [UP5.3](03-mode-actiu-passiu.md) | FTP en mode actiu i passiu | c |
| [UP5.4](04-clients-ftp.md) | Clients FTP i proves de funcionament | d |
| [UP5.5](05-sftp.md) | Instal·lació, configuració i connexió SFTP | e |
| [UP5.6](06-webdav.md) | Integració de serveis de transferència amb servidors web | f |
| [UP5.7](07-documentacio-administracio.md) | Documentació i administració del servei | g |
| [UP5.8](08-virtualitzacio.md) | Virtualització, núvol i contenidors | h |

Els apartats 1–6 adapten els materials originals. Els procediments addicionals, les comprovacions i les activitats són ampliacions didàctiques; els apartats 7 i 8 són nous, perquè no hi ha PDF específics per als criteris g) i h). No s'estableixen ponderacions noves dels criteris.

### Entorn de treball

Els exemples utilitzen Ubuntu Server 24.04 LTS o una distribució Debian/Ubuntu compatible, un client Linux o Windows, i una xarxa de laboratori. Es pressuposa que disposem d'un compte administrador amb `sudo`.

| Element | Valor d'exemple |
| --- | --- |
| IP del servidor | `192.168.56.10` |
| IP del client | `192.168.56.20` |
| Xarxa de laboratori | `192.168.56.0/24` |
| Usuaris FTP | `ftpanna`, `ftpbernat` |
| Grup FTP | `ftpusers` |
| Usuaris SFTP | `user1` |
| Grup SFTP | `sftpusers` |
| Servidor FTP | vsftpd |
| Servidor SFTP | OpenSSH |
| Servidor web | Apache HTTP Server |
| Client gràfic | FileZilla Client |

Les adreces són exemples, no adreces assignades automàticament. Substituïu-les per les del vostre entorn. En VirtualBox es pot combinar una targeta NAT (per instal·lar paquets) i una targeta només-amfitrió (per connectar el client al servidor). En una xarxa només-amfitrió, els dispositius externs a l'amfitrió no poden accedir directament a la màquina virtual.

!!! warning "Seguretat"
    FTP sense TLS s'utilitzarà exclusivament en una xarxa de laboratori aïllada i amb credencials fictícies. En un servei real cal prioritzar SFTP, FTPS o HTTPS. No exposeu els exemples de FTP o WebDAV amb HTTP a Internet.

---

## Activitat global de la unitat (proposta)

Una empresa necessita un servei per intercanviar arxius amb el seu equip de desenvolupament. El servei ha de permetre l'accés remot als usuaris autoritzats, mantindre els seus arxius separats, oferir transferències segures i disposar de documentació que permeta administrar-lo.

En el laboratori implementarem FTP per estudiar els modes actiu i passiu; SFTP per a transferències xifrades i WebDAV per a integració web. Finalment, reproduirem SFTP en una VM del núvol i en un contenidor.

| Fase | Tasca | Evidència | Criteri |
| --- | --- | --- | --- |
| 1 | Instal·lar i configurar vsftpd | Estat, configuració, ports i connexió | RA4.a |
| 2 | Crear dos usuaris, grups i restriccions | Matriu de permisos i proves negatives | RA4.b |
| 3 | Verificar FTP actiu i passiu | Registre PORT/EPRT i PASV/EPSV amb transferència | RA4.c |
| 4 | Provar clients CLI i gràfics | Pujada, baixada, hashes i gestió d'arxius | RA4.d |
| 5 | Configurar SFTP confinat | Connexió xifrada, verificació de clau i proves de permisos | RA4.e |
| 6 | Configurar WebDAV en Apache | Operacions HTTP/WebDAV autenticades | RA4.f |
| 7 | Elaborar manual tècnic i d'administració | Documentació reproduïble i prova de recuperació | RA4.g |
| 8 | Desplegar SFTP en núvol i contenidor | Configuració, proves i persistència | RA4.h |

### Autoavaluació

1. Quina diferència hi ha entre un servidor FTP i un servidor SFTP?
2. Quina connexió canvia entre FTP actiu i passiu? Per què pot fallar l'actiu darrere de NAT?
3. Quina diferència hi ha entre `local_enable` i `write_enable` en vsftpd?
4. Per què l'arrel d'un chroot no ha de ser modificable per l'usuari confinat?
5. Què implica un error FTP 530? I un error 425 després d'autenticar-se?
6. Com verificaries que un fitxer descarregat és idèntic a l'original?
7. Quina diferència hi ha entre la clau d'identitat del servidor SSH i la clau de l'usuari?
8. Per què l'autenticació Basic d'HTTP necessita TLS en producció?
9. Quins mètodes WebDAV utilitzaries per llistar, crear una carpeta i moure un arxiu?
10. Quins elements ha d'incloure el manual d'administració per poder recuperar el servei?
11. Per què un volum Docker no és una còpia de seguretat?
12. Què passaria si eliminàrem el volum de claus d'identitat del contenidor?

### Glossari

| Terme | Definició |
| --- | --- |
| FTS | Servidor de transferència d'arxius |
| FTP | Protocol de transferència amb canals de control i dades separats |
| FTPS | FTP amb TLS |
| SSH | Protocol de connexió segura a sistemes remots |
| SFTP | Protocol de transferència sobre SSH |
| Chroot | Restricció del directori arrel visible a un procés o sessió |
| NAT | Traducció d'adreces de xarxa |
| PAM | Mecanisme modular d'autenticació en Linux |
| TLS | Protocol criptogràfic de protecció de comunicacions |
| WebDAV | Extensió d'HTTP per a gestió remota de recursos |
| CLI / GUI | Interfície de línia d'ordres / interfície gràfica |
| Hash | Empremta calculada sobre dades; permet comprovar-ne la integritat |
| Host key | Clau que identifica un servidor SSH |
| IaaS | Infraestructura com a servei |
| Volum Docker | Emmagatzematge gestionat independent del cicle de vida d'un contenidor |
| RPO / RTO | Objectius de punt de recuperació i temps de recuperació |

## Fonts i atribució

### Materials originals adaptats

Pablo Pérez González, IES Mestre Ramon Esteve, *Despliegue de Aplicaciones Web – 2º DAW*, curs 2025/26. S'han utilitzat els sis documents proporcionats pel docent:

- **UP5.1. Instalación y configuración del servidor de transferencia de archivos (CE4.a)**, 11 pàgines: definició, protocols i servidors (p. 4–6), components i seguretat (p. 7–8), vsftpd i avantatges (p. 9–10).
- **UP5.2. Creación de usuarios para acceso remoto al servidor FTP (CE4.b)**, 9 pàgines: identitats, grups i permisos (p. 4–6), chroot i accés remot (p. 7–8).
- **UP5.3. Acceso al servidor en modo activo y pasivo (CE4.c)**, 11 pàgines: esquemes dels canals (p. 5–6), comparació (p. 7), proves i directives de configuració (p. 8–10).
- **UP5.4. Pruebas de cliente FTP (CE4.d)**, 11 pàgines: objectius, clients i operacions CLI i gràfiques (p. 4–10).
- **UP5.5. Instalación, configuración y conexión de SFTP (CE4.e)**, 11 pàgines: SSH i SFTP (p. 4–5), instal·lació, permisos i configuració (p. 6–7), proves SSH, SFTP i FileZilla (p. 8–10).
- **UP5.6. Servicios de transferencia de archivos integrados en servidores web (CE4.f)**, 12 pàgines: avantatges i tecnologies (p. 4–9), configuració WebDAV en Apache (p. 10–11).

S'han adaptat els esquemes i captures a explicacions, taules i diagrames textuals. S'ha mantingut l'ordre dels sis blocs originals, amb ampliacions explícites de les pràctiques, precisions sobre FTP/FTPS/SFTP, NAT i WebDAV, i dos blocs nous per als criteris g) i h). Els pesos de qualificació dels PDF originals no s'han incorporat perquè no s'ha proporcionat una distribució actual dels huit criteris. Els exemples són orientatius i cal validar-los en l'entorn real del centre abans de publicar-los com a pràctiques definitives.

### Documentació tècnica de referència per a les ampliacions

- [Manual de vsftpd.conf en Ubuntu 24.04 (Noble)](https://manpages.ubuntu.com/manpages/noble/man5/vsftpd.conf.5.html)
- [Manual sshd_config d'OpenSSH](https://man.openbsd.org/sshd_config.5)
- [Apache HTTP Server 2.4: mod_dav](https://httpd.apache.org/docs/2.4/en/mod/mod_dav.html)
- [Docker Compose: volums](https://docs.docker.com/reference/compose-file/volumes/)
- [Docker: bind mounts](https://docs.docker.com/engine/storage/bind-mounts/)

---

[Començar UP5.1](01-servidors-ftp.md) · [Guia de l'assignatura](../guia-assignatura.md)
