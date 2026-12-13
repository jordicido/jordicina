---
hide:
  - navigation
title: "UP5. Administració de servidors de transferència d'arxius"
description: "Material autosuficient del RA4 sobre FTP, FTPS, SFTP, WebDAV, usuaris, permisos, proves, documentació i desplegament virtualitzat."
---

# UP5. Administració de servidors de transferència d'arxius

Aquesta unitat desenvolupa el **RA4: administrar servidors de transferència d'arxius, avaluant i aplicant criteris de configuració que garantisquen la disponibilitat del servei**.

Començarem instal·lant i configurant un servidor FTP amb **vsftpd**. Després crearem usuaris i grups, estudiarem els modes actiu i passiu, farem proves amb clients de terminal i gràfics i configurarem transferències segures amb **SFTP**. Finalment, integrarem la transferència amb **Apache i WebDAV**, documentarem l'administració del servei i reproduirem el desplegament en màquines virtuals, en el núvol i en contenidors.

!!! info "Enfocament semipresencial"
    El material està pensat perquè es puga seguir de manera autònoma. En cada apartat trobaràs explicacions, taules, exemples de configuració, diagrames, procediments pràctics, comprovacions i activitats relacionades amb els criteris d'avaluació.

    Els comandaments són exemples per a una màquina de laboratori. No utilitzes credencials reals ni publiques els serveis sense autorització. En producció, prioritza SFTP, FTPS o HTTPS.

## Resultat d'aprenentatge

**RA4.** Administra servidors de transferència d'arxius, avaluant i aplicant criteris de configuració que garantisquen la disponibilitat del servei.

| Criteri | Què has de saber fer |
|---|---|
| **RA4.a** | Instal·lar i configurar servidors de transferència d'arxius. |
| **RA4.b** | Crear usuaris i grups per a l'accés remot al servidor. |
| **RA4.c** | Comprovar l'accés al servidor en mode actiu i en mode passiu. |
| **RA4.d** | Realitzar proves amb clients de línia d'ordres i clients gràfics. |
| **RA4.e** | Utilitzar un protocol segur de transferència d'arxius. |
| **RA4.f** | Configurar i utilitzar serveis de transferència integrats en servidors web. |
| **RA4.g** | Elaborar la documentació de configuració i administració del servei. |
| **RA4.h** | Utilitzar virtualització per desplegar servidors de transferència en el núvol i en contenidors. |

## Itinerari de la unitat

1. [Instal·lació i configuració del servidor de transferència](01-servidors-ftp.md)
2. [Creació d'usuaris i grups per a l'accés remot](02-usuaris-grups.md)
3. [Accés al servidor en mode actiu i passiu](03-mode-actiu-passiu.md)
4. [Proves amb clients FTP](04-clients-ftp.md)
5. [Instal·lació, configuració i connexió de SFTP](05-sftp.md)
6. [Serveis de transferència integrats en servidors web](06-webdav.md)
7. [Documentació de la configuració i administració](07-documentacio-administracio.md)
8. [Virtualització, núvol i contenidors](08-virtualitzacio.md)

## Arquitectura de referència

```mermaid
flowchart LR
    D["Equip de desenvolupament<br/>Client FTP / SFTP"] -->|"Xarxa de laboratori"| T["Servidor de transferència<br/>vsftpd / OpenSSH"]
    T -->|"Artefactes i fitxers"| W["Servidor web<br/>Apache / WebDAV"]
    T -->|"Registres i proves"| A["Administració<br/>logs i comprovacions"]
```

La idea central de la unitat és separar la transferència d'arxius de l'administració del servidor. Un usuari pot pujar un artefacte o un recurs, però no ha d'obtenir més permisos dels necessaris per publicar-lo o validar-lo.

## Entorn de laboratori

Els exemples utilitzen Ubuntu Server 24.04 LTS o una distribució Debian/Ubuntu compatible, un client Linux o Windows i una xarxa de laboratori.

| Element | Valor d'exemple |
|---|---|
| IP del servidor | `192.168.56.10` |
| IP del client | `192.168.56.20` |
| Xarxa de laboratori | `192.168.56.0/24` |
| Servidor FTP | vsftpd |
| Servidor SFTP | OpenSSH |
| Servidor web | Apache HTTP Server |
| Client gràfic | FileZilla Client |

Substitueix les adreces pels valors del teu entorn. En VirtualBox es pot combinar una targeta NAT per instal·lar paquets i una targeta només-amfitrió per connectar el client amb el servidor.

## Activitat global de la unitat

Una empresa necessita un servei per intercanviar arxius amb el seu equip de desenvolupament. El servei ha de permetre l'accés remot als usuaris autoritzats, mantindre els seus arxius separats, oferir transferències segures i disposar de documentació que permeta administrar-lo.

| Fase | Tasca | Evidència | Criteri |
|---|---|---|---|
| 1 | Instal·lar i configurar vsftpd | Estat, configuració, ports i connexió | RA4.a |
| 2 | Crear usuaris, grups i restriccions | Matriu de permisos i proves negatives | RA4.b |
| 3 | Verificar FTP actiu i passiu | Registre de les connexions i transferència | RA4.c |
| 4 | Provar clients CLI i gràfics | Pujada, baixada, hashes i gestió d'arxius | RA4.d |
| 5 | Configurar SFTP confinat | Connexió xifrada i proves de permisos | RA4.e |
| 6 | Configurar WebDAV en Apache | Operacions HTTP/WebDAV autenticades | RA4.f |
| 7 | Elaborar el manual tècnic | Documentació reproduïble i recuperació | RA4.g |
| 8 | Desplegar SFTP en núvol i contenidor | Configuració, proves i persistència | RA4.h |

!!! success "Objectiu final"
    En acabar hauries de poder instal·lar i administrar un servei de transferència, crear accessos amb mínim privilegi, diagnosticar els problemes de connexió, protegir les comunicacions, documentar el servei i reproduir-lo en una màquina virtual o un contenidor.

## Autoavaluació

1. Quina diferència hi ha entre un servidor FTP i un servidor SFTP?
2. Quina connexió canvia entre FTP actiu i passiu? Per què pot fallar l'actiu darrere de NAT?
3. Quina diferència hi ha entre `local_enable` i `write_enable` en vsftpd?
4. Per què l'arrel d'un chroot no ha de ser modificable per l'usuari confinat?
5. Què implica un error FTP 530? I un error 425 després d'autenticar-se?
6. Com verificaries que un fitxer descarregat és idèntic a l'original?
7. Quina diferència hi ha entre la clau del servidor SSH i la clau de l'usuari?
8. Per què l'autenticació Basic d'HTTP necessita TLS en producció?
9. Quins mètodes WebDAV utilitzaries per llistar, crear una carpeta i moure un arxiu?
10. Per què un volum Docker no és una còpia de seguretat?

## Fonts i atribució

Els apartats 1–6 adapten materials de Pablo Pérez González, IES Mestre Ramon Esteve, *Despliegue de Aplicaciones Web – 2º DAW*, curs 2025/26. Els apartats 7 i 8 són ampliacions didàctiques per als criteris RA4.g i RA4.h.

Per a les ampliacions s'han consultat la [documentació de vsftpd](https://manpages.ubuntu.com/manpages/noble/man5/vsftpd.conf.5.html), el [manual d'OpenSSH](https://man.openbsd.org/sshd_config.5), la documentació d'[Apache mod_dav](https://httpd.apache.org/docs/2.4/en/mod/mod_dav.html) i la documentació de [Docker Compose](https://docs.docker.com/reference/compose-file/volumes/).

---

[Començar UP5.1](01-servidors-ftp.md) · [Guia de l'assignatura](../guia-assignatura.md)
