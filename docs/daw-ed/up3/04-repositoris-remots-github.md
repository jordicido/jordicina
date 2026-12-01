---
hide:
  - navigation
---

# 3.4. Repositoris remots i GitHub

> **CA relacionat:** RA4.h i RA4.f · **Temps de referència:** dues sessions

## Del repositori local al remot

Un **remot** és un altre repositori Git accessible per una xarxa. GitHub allotja el remot i proporciona interfície web, permisos i col·laboració. El repositori local manté una referència de seguiment com origin/main, que és una dada local i pot quedar desactualitzada.

| Element | Què és |
| --- | --- |
| main local | Branca on treballes en el teu ordinador. |
| origin/main | Referència local de l’última main que Git ha conegut al remot. |
| main remot | Branca real allotjada a GitHub. |
| origin | Nom convencional del remot; es pot canviar. |

~~~mermaid
flowchart LR
    A[Ordinador A\nmain local] <--> |fetch / pull / push| R[GitHub\norigin/main]
    B[Ordinador B\nmain local] <--> |fetch / pull / push| R
~~~

origin no és sinònim de GitHub: és només un àlies. Un projecte pot tindre remots anomenats upstream, escola o qualsevol altre nom.

## Escenari 1: publicar un repositori local existent

Si DAWShop ja té commits locals, crea en GitHub un repositori buit. Per evitar dos històries inicials, no marques README, llicència ni .gitignore en la creació remota si aquests fitxers ja existeixen localment:

~~~bash
git remote add origin https://github.com/organitzacio/DAWShop.git
git remote -v
git push -u origin main
~~~

remote add només guarda el nom i la URL; no puja fitxers. remote -v permet revisar l’adreça. push -u envia els commits de main i estableix l’upstream; les pròximes vegades, git push pot saber a quina branca enviar.

Si origin ja existeix:

~~~bash
git remote -v
git remote get-url origin
~~~

No substituïsques la URL sense entendre qui usa el remot. En aquest material, les URL de l’organització i d’usuari són marcadors.

## Escenari 2: clonar un repositori existent

Si el remot ja existeix:

~~~bash
git clone https://github.com/organitzacio/DAWShop.git
cd DAWShop
git status
git remote -v
git log --oneline --all
~~~

git clone crea una carpeta, descarrega l’historial conegut i configura origin. No és equivalent a baixar un ZIP: el clon conserva la relació amb el repositori. No cal tornar a executar git init dins d’un clon.

## Autoria i autenticació

La identitat del commit (user.name i user.email) descriu l’autoria declarada. L’**autenticació** permet demostrar que la connexió té dret a llegir o escriure. GitHub pot usar el gestor de credencials de l’IDE, el navegador o SSH segons la configuració del centre.

No uses la contrasenya del compte com si fora una credencial Git HTTPS, no poses tokens en una URL i no els publiques en un fitxer. Si hi ha un error:

1. revisa la URL amb git remote -v;
2. comprova si el repositori existeix i si el compte té permisos;
3. inicia sessió de manera segura en l’IDE o configura el mètode aprovat;
4. torna a provar sense mostrar credencials en captures o logs.

Un error authentication failed no es resol canviant user.email, i repository not found pot ser una URL incorrecta o manca de permisos.

## Fetch, pull i push

~~~mermaid
flowchart TB
    R[Branca del remot] -->|git fetch| O[Referència local origin/main]
    O -->|revisió i integració| L[main local]
    L -->|git push| R
    O -->|git pull = fetch + integració| L
~~~

- **git fetch** actualitza les referències remotes locals i no modifica per si sol la branca actual ni els fitxers.
- **git pull** fa fetch i integra els canvis segons l’estratègia configurada. No sempre crea un merge.
- **git push** envia commits locals i actualitza la branca del remot si tens permisos i la història és acceptada.

Una seqüència prudent abans d’integrar:

~~~bash
git status
git fetch origin
git branch -vv
git log --oneline main..origin/main
git diff main origin/main
~~~

main..origin/main mostra commits que coneix origin/main i encara no té main local. branch -vv ajuda a veure l’upstream i indicacions ahead/behind.

Quan només és possible avançar sense divergència:

~~~bash
git pull --ff-only origin main
~~~

Si falla, cal investigar i decidir una integració conscient.

## Dos ordinadors, una divergència

Suposa dos clons ficticis, Alice i Biel:

~~~bash
# Alice
git clone <URL> DAWShop-alice
cd DAWShop-alice
git switch -c docs/readme
# edita README.md
git add README.md
git commit -m "docs: explain project setup"
git push -u origin docs/readme

# Biel, després d’haver publicat un canvi sobre main
git clone <URL> DAWShop-biel
cd DAWShop-biel
git switch main
# edita una secció del projecte
git add pom.xml
git commit -m "build: document Java release"
git push origin main
~~~

Si Alice intenta enviar una main antiga, GitHub pot rebutjar-la amb non-fast-forward. No s’ha de solucionar amb force push:

~~~bash
git switch main
git fetch origin
git status
git log --oneline main..origin/main
git pull --ff-only origin main
# si hi ha divergència, integrar-la de manera explícita i revisar
git push origin main
~~~

En un equip amb PR, Alice envia la branca de feina i el mantenidor integra a main; així no cal fer push directe a la branca protegida.

## Operacions en IntelliJ IDEA

En la finestra **Git**, **Clone Repository** equival a git clone. El selector de branques permet canviar entre branques locals i remotes. **Fetch** actualitza informació sense barrejar-la; **Pull** obté i integra; **Push** obri el diàleg de publicació.

Abans de prémer **Push**, obri el diff i comprova que no hi ha target/, secrets o fitxers de l’IDE. Després, en GitHub, comprova l’historial del repositori: veure la pàgina web no demostra que el commit haja arribat si no apareix en la branca correcta.

## Errors freqüents

- Crear el remot amb README quan el local ja té un commit inicial.
- Fer pull sense mirar canvis locals.
- Pensar que fetch actualitza els fitxers de main.
- Confondre origin/main amb main.
- Fer push --force per superar un rebuig.
- Publicar una URL amb un token. Revoca immediatament el token si ha passat.

## Síntesi

El remot és una història compartida, però cada clon manté còpies locals i referències de seguiment. Clone inicia una relació; fetch actualitza informació; pull integra; push publica. Revisar status, branch -vv i el diff evita confondre una còpia antiga amb la branca real de GitHub.

Per ampliar, consulta [remotes de Git](https://git-scm.com/book/en/v2/Git-Basics-Working-with-Remotes), [GitHub sobre repositoris](https://docs.github.com/en/repositories/creating-and-managing-repositories/about-repositories) i [clonar un repositori](https://docs.github.com/en/repositories/creating-and-managing-repositories/cloning-a-repository).

[Apartat anterior: branques, fusions i conflictes](03-branques-fusions-conflictes.md) · [Apartat següent: desenvolupament col·laboratiu](05-desenvolupament-collaboratiu.md)
