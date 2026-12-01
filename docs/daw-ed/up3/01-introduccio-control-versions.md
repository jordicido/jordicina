---
hide:
  - navigation
---

# 3.1. Introducció al control de versions i Git

> **CA relacionat:** RA4.f · **Temps de referència:** una sessió

## Per què necessitem un historial?

Imagina que tres persones treballen en DAWShop i comparteixen fitxers amb correu, memòries USB o còpies comprimides:

~~~text
projecte-final.zip
projecte-final-v2.zip
projecte-final-definitiu.zip
projecte-final-definitiu-bo.zip
projecte-final-definitiu-bo-ara-si.zip
~~~

Aquest sistema no respon preguntes bàsiques: qui va canviar el càlcul del descompte?, quina versió tenia les proves correctes?, podem recuperar el codi d’ahir?, dues persones han editat la mateixa línia? El problema no és només perdre fitxers. També és perdre el context del canvi.

Un **sistema de control de versions** registra l’evolució d’un conjunt de fitxers. Permet comparar estats, saber quins canvis formen una unitat, recuperar una versió anterior i coordinar aportacions.

~~~mermaid
flowchart LR
    A[Carpeta de treball] -->|Git local| B[Historial del repositori]
    B -->|push / pull| C[GitHub o altre remot]
    C -->|clone / fetch| D[Historial d'un altre clon]
~~~

Git és la ferramenta local; GitHub allotja repositoris Git i afegeix issues, pull requests, revisions, permisos i GitHub Actions. GitHub no és Git, i Git no necessita un compte de GitHub. Git tampoc és una sincronització automàtica ni una política completa de còpies de seguretat.

## El repositori i .git

Un **repositori** és el conjunt de fitxers versionats i l’historial que descriu els seus canvis:

~~~text
DAWShop/
├── README.md
├── pom.xml
├── src/
└── .git/       ← directori intern que gestiona Git
~~~

.git conté conceptualment objectes, referències a branques i commits, configuració i informació interna de l’historial. No s’ha d’editar manualment. Si copies només README.md, pom.xml i src/ sense .git, copies els fitxers però no l’historial.

## Configuració mínima

Obri una terminal dins de la carpeta que vols versionar:

~~~bash
git --version
git config --global user.name "Nom Exemple"
git config --global user.email "alumne@example.com"
git config --list
~~~

L’opció --global aplica la identitat a l’usuari de l’equip. Sense --global, la configuració queda limitada al repositori actual. Configurar user.email no inicia sessió i no dona permisos per a fer push.

> **Important:** no escrigues contrasenyes, tokens ni claus dins de la configuració, de la URL del remot o de la documentació del projecte.

## Inicialitzar el projecte

Partim d’una carpeta que encara no és repositori:

~~~bash
cd ruta/al/DAWShop
git init -b main
git status
git branch --show-current
~~~

git init -b main crea .git i demana que la branca inicial es diga main; no crea cap commit ni modifica els fitxers. En versions antigues:

~~~bash
git init
git branch -M main
~~~

Una eixida **il·lustrativa** de git status pot ser:

~~~text
On branch main

No commits yet

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        README.md
        pom.xml
        src/

nothing added to commit but untracked files present
~~~

La paraula *untracked* indica que Git veu fitxers que encara no formen part de cap commit.

~~~mermaid
flowchart TB
    M[Còpies manuals] --> X[Versions contradictòries]
    X --> P[Pèrdua de context]
    G[Canvis menuts] --> C[Commit amb autor i missatge]
    C --> H[Historial comparable]
    H --> R[Recuperació i col·laboració]
~~~

## La mateixa operació des de l’IDE

En IntelliJ IDEA, obri DAWShop i usa **VCS → Enable Version Control Integration**, seleccionant Git, si el directori encara no té .git. La comprovació fiable continua sent executar git status en la terminal integrada. En VS Code, la vista **Source Control** detecta Git quan el repositori està inicialitzat.

## Demostració guiada

1. Situa la terminal en la carpeta arrel, on viuen pom.xml i src/.
2. Executa git init -b main i comprova que ha aparegut .git.
3. Executa git status: encara no hi ha cap commit.
4. Obri el projecte en IntelliJ IDEA i comprova que la vista **Commit** detecta els fitxers.
5. No publiques res: el repositori és local i pot funcionar sense cap compte.

## Errors típics

- Executar git init en la carpeta pare i acabar amb un repositori que conté diversos projectes.
- Pensar que guardar un fitxer és crear una versió.
- Confondre user.email amb les credencials de GitHub.
- Copiar una carpeta sense .git i esperar veure l’historial.
- Editar .git a mà.

## Síntesi

Git dona un historial local distribuït; GitHub allotja i coordina repositoris, però no és necessari per començar. Un repositori naix amb git init i el commit serà la unitat de canvi que estudiarem a continuació.

Per ampliar, consulta la [documentació oficial de Git](https://git-scm.com/docs), el [llibre Pro Git](https://git-scm.com/book/en/v2) i la [introducció de GitHub a Git](https://docs.github.com/en/get-started/learning-to-code/getting-started-with-git).

[Tornar a la presentació de la UP3](../up3-optimitzacio.md) · [Apartat següent: repositoris locals, commits i historial](02-repositoris-locals-commits.md)
