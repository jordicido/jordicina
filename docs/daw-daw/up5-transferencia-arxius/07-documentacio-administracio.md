---
hide:
  - navigation
---

# UP5.7. Documentació de la configuració i administració del servei

**Criteri RA4.g — ampliació didàctica (sense PDF específic).**

### 1. Per què documentar un servei?

Un servei no està completament desplegat fins que una altra persona autoritzada és capaç d'entendre'l, verificar-ne el funcionament, administrar-lo i recuperar-lo davant d'una incidència. La documentació no ha de ser únicament una col·lecció de captures: ha d'explicar les decisions, els procediments i els resultats.

La documentació tècnica facilita la incorporació de nous administradors, la resolució d'incidències, les actualitzacions, les auditories i la recuperació davant de pèrdues de dades. Igual que en la UP5, es pot versionar amb Git, sempre que no continga secrets.

### 2. Tipus de documentació

| Document | Finalitat |
| --- | --- |
| Arquitectura | Identificar equips, xarxes, ports, protocols i dependències |
| Guia d'instal·lació | Reproduir el desplegament des d'un sistema inicial |
| Guia de configuració | Explicar directives, permisos i decisions |
| Manual d'usuari | Connectar-se, pujar i descarregar arxius |
| Manual d'administració (*runbook*) | Alta i baixa d'usuaris, logs, còpies, recuperació i manteniment |
| Pla de proves | Verificar requisits funcionals i de seguretat |
| Registre de canvis | Saber què ha canviat, per què, quan i qui ho ha fet |

Una estructura possible per al repositori de documentació és:

```text
servei-transferencia/
├── README.md
├── docs/
│   ├── arquitectura.md
│   ├── instal-lacio.md
│   ├── usuaris-i-permisos.md
│   ├── manual-usuari.md
│   ├── administracio.md
│   ├── proves.md
│   └── incidencies.md
├── config/
│   ├── vsftpd.conf.example
│   ├── sshd-sftp.conf.example
│   └── webdav.conf.example
├── contenidor/
│   ├── Dockerfile
│   ├── compose.yaml
│   ├── sshd_config
│   └── entrypoint.sh
└── .gitignore
```

Els arxius `.example` són configuracions d'exemple sense dades sensibles. No copiem `/etc/shadow`, claus privades, fitxers reals de contrasenyes, logs amb secrets ni documents dels usuaris al repositori.

### 3. Plantilla del manual tècnic

Es proposa la següent estructura per elaborar la documentació del servei. Els valors d'exemple no són resultats verificats: cada alumne ha d'omplir-los amb el seu entorn i proves.

```markdown
# Administració del servei de transferència d'arxius

## 1. Identificació
- Responsable:
- Sistema operatiu i versió:
- Versió dels paquets:
- Data de desplegament:

## 2. Arquitectura i xarxa
- Adreça del servidor i del client:
- Tipus de xarxa:
- Protocols, ports i tallafocs:
- Esquema de connexions:

## 3. Instal·lació i configuració
- Prerequisits:
- Ordes executades:
- Fitxers modificats i directives:
- Justificació de les decisions:
- Comprovació de sintaxi i estat:

## 4. Usuaris i permisos
- Comptes i grups:
- Directoris accessibles i propietaris:
- Restriccions de shell i chroot:
- Política d'autenticació:

## 5. Manual de connexió
- CLI:
- Client gràfic:
- Comprovació de la identitat del servidor:
- Pujada i baixada d'arxius:

## 6. Pla de proves
| Prova | Resultat esperat | Resultat real | Evidència |
| --- | --- | --- | --- |
| P01 | Connexió correcta | Pendent | Pendent |

## 7. Administració i manteniment
- Alta, baixa i revocació d'usuaris:
- Logs, monitoratge i espai de disc:
- Còpies i procediment de restauració:
- Actualitzacions i reversió de canvis:

## 8. Incidències i conclusions
- Problema, causa, solució i revalidació:
- Limitacions detectades:
- Millores futures:
```

### 4. Comprovacions d'administració

Les ordes següents s'executen en el servidor. No tots els serveis han d'estar actius alhora: la documentació ha d'indicar quins s'han desplegat realment.

```bash
cat /etc/os-release
ip -br address
ip route
apt policy vsftpd openssh-server apache2
systemctl status vsftpd ssh apache2 --no-pager
sudo ss -ltnp
sudo ufw status verbose
df -h
df -i
```

Per identificar problemes, consultem els registres del servei corresponent:

```bash
sudo journalctl -u vsftpd --since today --no-pager
sudo journalctl -u ssh --since today --no-pager
sudo journalctl -u apache2 --since today --no-pager
```

Apache manté habitualment els seus registres d'accés i errors en `/var/log/apache2/`. Els registres poden contindre adreces IP, noms de comptes o rutes sensibles. El personal administrador ha d'aplicar una política de retenció i protegir l'accés; en una entrega acadèmica, cal ocultar les dades no necessàries.

### 5. Alta i baixa d'usuaris

L'alta d'un compte no consistix únicament a executar `adduser`. Cal definir la finalitat del compte, el grup, el directori, els permisos, el mètode d'autenticació i la data o condició de revocació.

Per donar de baixa un usuari FTP de l'exemple, podem retirar-lo de `/etc/vsftpd.allowed_users`, recarregar o reiniciar el servei quan corresponga, i comprovar que una nova connexió és rebutjada. Si també té accés SSH, cal revocar-lo en eixe servei. Les sessions ja obertes poden requerir una actuació específica; l'eliminació de la llista no les tanca necessàriament.

Per donar de baixa un usuari SFTP que utilitza claus, retirem les claus autoritzades, revisem les altres vies d'autenticació i comprovem que ja no pot connectar-se. Cal decidir què fer amb els seus arxius segons la política de conservació. No s'han d'eliminar dades automàticament sense una autorització i una còpia quan siga necessària.

### 6. Còpies de seguretat i recuperació

Una còpia de seguretat ha d'incloure les dades necessàries per restaurar el servei: configuració, dades dels usuaris, permisos i metadades, i material d'identitat del servidor quan es vol conservar la mateixa identitat. Les claus i els arxius d'autenticació s'han de custodiar de manera xifrada i amb accés restringit.

Exemple de còpia local de dades del laboratori amb `tar`, executat com a administrador:

```bash
sudo install -d -o root -g root -m 700 /var/backups/up5
sudo tar --numeric-owner -czf /var/backups/up5/ftp-dades.tar.gz -C /srv ftp
sudo chmod 600 /var/backups/up5/ftp-dades.tar.gz
sudo tar -tzf /var/backups/up5/ftp-dades.tar.gz
```

Esta còpia és només un exemple de dades FTP: no inclou configuració ni claus ni dades SFTP/WebDAV. Una còpia en el mateix disc tampoc protegix contra la seua avaria. Cal copiar-la a un destí segur independent i comprovar la recuperació. Per a dades que canvien durant la còpia, cal garantir la consistència amb un snapshot de sistema de fitxers o una finestra de manteniment.

Una restauració de prova en una ubicació buida i controlada:

```bash
sudo install -d -o root -g root -m 700 /var/tmp/up5-restauracio
sudo tar --numeric-owner -xzf /var/backups/up5/ftp-dades.tar.gz -C /var/tmp/up5-restauracio
sudo ls -l /var/tmp/up5-restauracio/ftp
```

Compareu les dades i els permisos amb l'original. En producció, no restaureu directament sobre el directori actiu sense una planificació i una comprovació prèvia de la còpia. Definiu RPO (quantitat màxima de dades que es pot perdre, expressada en temps) i RTO (temps objectiu de recuperació).

### 7. Disponibilitat i gestió de canvis

La disponibilitat no és només que un procés estiga en execució. És que els clients autoritzats puguen transferir els arxius quan els necessiten. Els indicadors bàsics són el temps de resposta, percentatge de proves correctes, espai lliure, errors d'autenticació, errors de transferència i estat dels certificats o claus quan corresponga.

Abans de canviar una configuració:

1. Identifiquem la incidència o necessitat i fem una còpia de la configuració.
2. Apliquem el canvi en un entorn de proves.
3. Verifiquem la sintaxi si el servei disposa d'una orde de validació (`sshd -t`, `apache2ctl configtest`).
4. Apliquem el canvi durant una finestra adequada i verifiquem l'estat i una transferència completa.
5. Si falla, revertim la configuració i documentem la causa.

Per a vsftpd, on no disposem del mateix mecanisme general de comprovació de sintaxi, revisem el manual, el resultat del reinici, els logs i les proves funcionals. Mai afirmem que un servei funciona únicament perquè no hi ha errors visibles.

### 8. Activitat (RA4.g)

Elabora el manual tècnic de les pràctiques UP5.1–UP5.6. Inclou l'arquitectura, els comandaments, els fitxers de configuració comentats, el procediment de gestió d'usuaris, la matriu de proves amb resultats reals, les incidències i una prova de recuperació en un directori separat. Entrega la documentació en Markdown, amb captures contextualitzades i sense secrets. Una altra persona ha de poder reproduir la configuració a partir del manual.

---

---

[Anterior: UP5.6](06-webdav.md) · [Següent: UP5.8](08-virtualitzacio.md)
