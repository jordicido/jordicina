---
hide:
  - navigation
---

# 3.2. Repositoris locals, commits i historial

> **CA relacionat:** RA4.f · **Temps de referència:** dues sessions

## El model de les tres zones

Git no salta directament de l’editor a l’historial. Treballa amb tres zones:

1. **Working tree o directori de treball:** els fitxers que veus i edites.
2. **Index o staging area:** la selecció exacta que formarà el pròxim commit.
3. **Repositori local (.git):** els commits ja registrats.

~~~mermaid
flowchart LR
    W[Working tree\nfitxers editats] -->|git add fitxer| S[Index / staging\nselecció preparada]
    S -->|git commit| R[Repositori local\ncommit nou]
    R -->|git restore --source| W
    R -. git diff --staged .-> S
~~~

git add no publica ni confirma: prepara una instantània per al pròxim commit. git commit registra la selecció preparada; no envia res a GitHub. Un commit identifica un estat, incorpora autor, data, missatge i referència al commit pare. Git reutilitza contingut intern quan és possible; no copia físicament tota la carpeta cada vegada.

HEAD sol apuntar a la branca actual i aquesta apunta al commit actual:

~~~text
HEAD → main → C3 (docs: explain setup)
                  ↑ pare: C2 (test: add order service)
                              ↑ pare: C1 (chore: initialize project)
~~~

## Estats d’un fitxer

~~~mermaid
stateDiagram-v2
    [*] --> Untracked
    Untracked --> Staged: git add
    Modified --> Staged: git add
    Staged --> Committed: git commit
    Committed --> Modified: editar
    Modified --> Committed: git restore fitxer
    Staged --> Modified: git restore --staged
~~~

Un fitxer pot estar modificat en dues versions alhora: la part que ja està en staging i canvis nous encara no preparats. Per això git diff i git diff --staged poden mostrar coses distintes.

| Estat | Significat |
| --- | --- |
| *untracked* | Git veu el fitxer, però cap commit el segueix. |
| *modified* | El fitxer seguit ha canviat respecte de l’últim commit. |
| *staged* | El canvi està seleccionat per al pròxim commit. |
| net | La carpeta coincideix amb l’últim estat registrat. |

## Primer commit, pas a pas

Executa aquestes ordres dins de l’arrel de DAWShop:

~~~bash
git status
git add README.md
git diff --staged
git commit -m "docs: add initial project description"
git log --oneline
~~~

Interpretació:

- git status informa de la branca i dels fitxers que canviarien.
- git add README.md prepara només README.md; no prepara pom.xml ni src/.
- git diff --staged compara l’últim commit amb el que es confirmarà.
- git commit -m "..." crea un commit local amb un missatge curt i descriptiu.
- git log --oneline mostra els commits resumits; els identificadors reals varien.

Una eixida **il·lustrativa** pot ser:

~~~text
* 8f31a2c (HEAD -> main) docs: add initial project description
~~~

git add . és còmode però pot preparar fitxers generats, configuracions locals o canvis que pertanyen a un altre commit. Revisa sempre git status i git diff --staged abans de confirmar.

## Quan hi ha canvis staged i unstaged

Després del primer commit, modifica README.md en dos moments:

~~~bash
git add README.md
# Ara edita de nou README.md i afegeix una secció diferent
git status
git diff
git diff --staged
~~~

git diff mostra el segon canvi, encara només en la carpeta de treball. git diff --staged mostra el primer canvi, ja seleccionat. Guardar en l’editor no converteix cap canvi en commit; cal decidir què entra en cada unitat lògica.

## Historial, comparacions i commits de qualitat

~~~bash
git log
git log --oneline --graph --all
git show <commit>
git diff <commit1> <commit2>
~~~

Substitueix els marcadors per un identificador o prefix real que aparega en git log. En un diff:

~~~diff
- public double calc(double p, int q) {
+ public double calc(double unitPrice, int quantity) {
~~~

- indica una línia retirada i + una línia afegida. El nombre de línies no determina la qualitat: un canvi d’una línia pot corregir un error crític i cent línies poden ser només una reestructuració.

Un commit **atòmic** agrupa una decisió coherent. docs: explain setup comunica més que update o coses; fix: validate order quantity descriu una correcció. Els prefixos docs:, fix:, feat: i refactor: són una convenció útil, no una obligació de Git.

## .gitignore: què no s’ha de versionar

Per a Java/Maven, un .gitignore raonable pot ser:

~~~gitignore
target/
.idea/workspace.xml
.idea/httpRequests/
.vscode/
.env
*.log
~~~

No ignores tot .idea/ sense revisar-lo: algunes configuracions de projecte poden ser compartibles. Fonts, pom.xml, proves, README i configuracions necessàries sí que formen part del projecte. target/ és generat per Maven; .env pot contindre secrets.

Afegir un patró no deixa de seguir un fitxer que ja estava versionat. En eixe cas, cal revisar l’impacte i, si és apropiat:

~~~bash
git rm --cached fitxer-local.env
git commit -m "chore: stop tracking local configuration"
~~~

Si un token o una clau ja s’ha publicat, eliminar el fitxer no la fa segura: cal revocar-la o rotar-la i revisar l’historial i els accessos.

## Recuperació segura

~~~bash
git restore README.md
git restore --staged README.md
git revert <commit>
~~~

- git restore README.md descarta canvis locals no preparats. Pot perdre treball; revisa abans el diff.
- git restore --staged README.md lleva el fitxer de l’index, però conserva els canvis en la carpeta de treball.
- git revert <commit> crea un commit nou que desfà els efectes d’un commit existent. És apropiat per a historial compartit perquè no reescriu els commits públics.

No uses git reset --hard ni push --force com a operacions normals. Són ampliacions amb risc perquè poden ocultar o eliminar treball.

## Integració amb IntelliJ IDEA

En IntelliJ IDEA, la finestra **Commit** mostra fitxers modificats, permet obrir el diff, escriure el missatge i crear el commit. Hi ha dos models:

| Concepte | CLI | IntelliJ IDEA |
| --- | --- | --- |
| Veure canvis | git status, git diff | Finestra **Commit** i **Compare with HEAD** |
| Seleccionar canvis | git add fitxer | *Changelists* o **Enable staging area** |
| Revisar el commit | git diff --staged | Diff de canvis seleccionats |
| Confirmar | git commit -m "..." | **Commit** |
| Historial | git log, git show | **Git → Show History** |
| Desfer amb cautela | restore / revert | **Rollback** local o **Revert Commit** |

Per treballar amb l’index explícit, activa **Settings → Version Control → Git → Enable staging area**. Si no està activat, seleccionar fitxers en el diàleg de commit usa changelists i no és exactament el mateix que veure una àrea de staging. En qualsevol cas, comprova el resultat amb git status.

## Demostració completa

1. Parteix d’un arbre net: git status no ha d’indicar canvis.
2. Edita només una secció de README.md.
3. Revisa el diff des de l’IDE i amb git diff.
4. Prepara el fitxer amb la interfície o git add README.md.
5. Revisa git diff --staged; si hi ha soroll, torna a l’edició.
6. Confirma amb docs: explain local setup.
7. Consulta git log --oneline --graph --all i obri el commit en la finestra **Git**.
8. Acaba amb git status net.

El criteri és poder explicar què ha canviat, què ha entrat en el commit i com comprovar-ho, no prémer una seqüència de botons de memòria.

## Síntesi

La staging area és una frontera conscient entre editar i registrar. Un bon flux és **status → diff → add → diff staged → commit → log**. .gitignore protegeix el repositori de fitxers generats, però no neteja secrets ja publicats. IntelliJ IDEA integra el mateix model i pot mostrar tant changelists com staging explícit.

Per ampliar, consulta [git add](https://git-scm.com/docs/git-add), [git commit](https://git-scm.com/docs/git-commit), [git diff](https://git-scm.com/docs/git-diff), [git restore](https://git-scm.com/docs/git-restore), [git revert](https://git-scm.com/docs/git-revert) i la [documentació de commits d’IntelliJ IDEA](https://www.jetbrains.com/help/idea/commit-and-push-changes.html).

[Apartat anterior: introducció al control de versions](01-introduccio-control-versions.md) · [Apartat següent: branques, fusions i conflictes](03-branques-fusions-conflictes.md)
