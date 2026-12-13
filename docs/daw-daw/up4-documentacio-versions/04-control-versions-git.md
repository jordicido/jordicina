---
hide:
  - navigation
---
# UP4.4. Control de versions amb Git

**Criteris d'avaluació: CE6.e i CE6.g**

## 1. Control de versions

Un sistema de control de versions (VCS, Version Control System) registra l'evolució dels fitxers d'un projecte. Permet consultar canvis, identificar qui els ha registrat, recuperar revisions i coordinar el treball de diferents desenvolupadors.

El **repositori** és l'espai on es conserva el projecte i el seu historial. Cada confirmació registra una revisió. En Git, els commits s'identifiquen amb un hash, no necessàriament amb un número de versió comercial.

## 2. Conceptes fonamentals

| Concepte | Significat |
| --- | --- |
| Repositori | Emmagatzematge de fitxers, revisions i metadades del projecte. |
| Branca (*branch*) | Línia de desenvolupament independent. |
| Tronc (*trunk*) | Línia principal del desenvolupament, normalment `main` o `master` en Git. |
| `HEAD` | Referència a la posició actual; habitualment apunta a la branca activa. |
| Còpia o arbre de treball | Fitxers locals que podem llegir i editar. |
| Canvi | Modificació d'un o més fitxers. |
| Revisió / versió | Estat del projecte en un moment determinat. |
| Commit | Instantània registrada amb metadades i missatge descriptiu. |
| Tag | Nom associat habitualment a un commit, per exemple `v1.0.0`. |
| Checkout | Operació per canviar de revisió o branca, entre altres usos. |
| Fork | Còpia del repositori en una plataforma, gestionada de manera independent; pot conservar la relació amb l'original. |
| Clone | Creació d'una còpia local d'un repositori i del seu historial, habitualment amb una referència remota. |
| Fetch | Descàrrega de canvis i referències remotes, sense integrar-los en la branca de treball. |
| Pull | Descàrrega i integració de canvis remots. |
| Push | Enviament de commits i actualització de referències del repositori remot. |
| Sync | Sincronització del treball local i remot. |
| Lock | Bloqueig d'edició emprat en alguns sistemes per evitar modificacions simultànies. |
| Merge | Fusió de línies de desenvolupament. |
| Conflicte | Situació en què els canvis no es poden combinar automàticament i requerixen una decisió. |

Un merge pot integrar el treball d'altres desenvolupadors o incorporar una funcionalitat desenvolupada en una branca separada. No tots els merges generen conflictes ni tots necessiten crear un commit de fusió.

## 3. Classificació dels sistemes de control de versions

| Tipus | Funcionament | Avantatges i limitacions |
| --- | --- | --- |
| Local | L'historial es conserva en un únic equip. | Simplicitat; dificultat per compartir i risc de pèrdua si falla l'equip. |
| Centralitzat | Un servidor manté el repositori principal; els clients hi accedixen. | Administració centralitzada; dependència més gran del servidor per registrar o compartir canvis. |
| Distribuït | Cada desenvolupador pot tindre una còpia del repositori i l'historial. | Treball sense connexió, commits locals, flexibilitat i sincronització entre repositoris. |

Git és distribuït, encara que molts equips utilitzen un repositori remot com a punt comú de sincronització. Podem crear branques de prova localment sense publicar-les fins que siga necessari.

## 4. Git: instantànies i estats

Git, creat per Linus Torvalds, registra el projecte conceptualment com una successió d'instantànies. Si un fitxer no canvia, Git pot reutilitzar l'objecte existent en lloc de duplicar-lo.

Els tres estats principals dels canvis són:

- **Modified:** el fitxer s'ha modificat, però el canvi encara no està preparat per al pròxim commit.
- **Staged:** el contingut seleccionat està en l'àrea de preparació.
- **Committed:** el contingut s'ha registrat en l'historial local.

També cal distingir **untracked** (fitxer encara no seguit) i **unmodified** (fitxer seguit que no té modificacions respecte a la versió corresponent).

Git organitza el treball en tres zones:

```text
Arbre de treball       Àrea de preparació          Repositori local
(working tree)         (staging area / index)      (.git)
       |                         |                      |
       +-------- git add ------->+---- git commit ----->+
       |                         |                      |
       +------ git diff ---------+                      |
                                 +-- git diff --staged -+
```

- L'arbre de treball conté els fitxers que editem.
- L'índex registra el contingut que volem incorporar al pròxim commit.
- El directori `.git` conserva els objectes, les referències i les metadades del repositori.

El flux bàsic és editar, revisar, seleccionar canvis i confirmar-los. Si tornem a editar un fitxer després de `git add`, el canvi nou no entrarà en el commit fins que el preparem també.

## 5. Models de flux de treball

### 5.1. Centralitzat

Tots els desenvolupadors treballen amb un repositori remot compartit. Si dos persones publiquen canvis incompatibles amb l'estat del remot, la segona ha d'integrar els canvis de la primera abans de fer el push.

### 5.2. Integration Manager

Cada desenvolupador té el seu repositori i pot consultar els dels altres. Un responsable d'integració revisa les contribucions i les incorpora al repositori oficial o canònic. És un model habitual en projectes de codi obert.

### 5.3. Dictator-Lieutenants

Variant jeràrquica per a projectes grans. Diversos responsables (lieutenants) coordinen parts del projecte i un responsable final (dictator) integra les contribucions en el repositori de referència. Els materials posen com a exemple el desenvolupament del nucli Linux.

## 6. Instal·lació i configuració

En Debian o Ubuntu:

```bash
sudo apt update
sudo apt install git
```

En Windows es pot instal·lar Git des del seu web oficial. En macOS es pot utilitzar l'instal·lador corresponent o un gestor de paquets disponible.

Comprova la instal·lació i configura la identitat:

```bash
git --version
git config --global user.name "Nom Cognoms"
git config --global user.email "alumne@example.com"
git config --global user.name
git config --global user.email
```

La configuració global s'aplica al compte local. Si necessites una identitat diferent per a un projecte, executa `git config user.name` i `git config user.email` dins del repositori, sense `--global`.

El nom i correu registrats en un commit no constituïxen per si mateixos autenticació en GitHub. Si cal protegir el correu personal, utilitza el correu privat de commits que facilite la plataforma.

## 7. Comandaments bàsics de Git

| Comandament | Funció |
| --- | --- |
| `git init` | Inicialitza un repositori local. |
| `git status` | Mostra l'estat dels fitxers i de la branca. |
| `git diff` | Compara els canvis no preparats amb l'índex. |
| `git diff --staged` | Mostra els canvis preparats respecte a `HEAD` (o a un arbre buit abans del primer commit). |
| `git add fitxer` | Prepara el contingut del fitxer. |
| `git commit -m "missatge"` | Registra els canvis preparats. |
| `git log --oneline` | Consulta l'historial resumit. |
| `git log --oneline --graph --all` | Representa l'historial de branques. |
| `git branch` | Enumera les branques locals. |
| `git switch -c nova-branca` | Crea i selecciona una branca. |
| `git switch main` | Selecciona la branca principal. |
| `git merge nova-branca` | Integra la branca indicada en l'actual. |
| `git branch -d nova-branca` | Elimina una branca local si Git considera que està fusionada. |
| `git tag -a v1.0.0 -m "Versió 1.0.0"` | Crea una etiqueta anotada. |
| `git tag` | Mostra les etiquetes. |
| `git show v1.0.0` | Consulta la revisió associada a l'etiqueta. |
| `git switch --detach v1.0.0` | Consulta una revisió antiga sense situar-se en una branca. |

`git checkout` també permet canviar de branca o consultar revisions; en els exemples s'utilitza `git switch` per diferenciar eixa operació de la restauració de fitxers.

### 7.1. Exemple de treball local

```bash
mkdir projecte-daw
cd projecte-daw
git init -b main
printf '# Projecte DAW\n' > README.md
git status
git add README.md
git diff --staged
git commit -m "Crea el README inicial"
```

Modifica el README i comprova què ha canviat:

```bash
printf '\nDocumentació de la primera versió.\n' >> README.md
git status
git diff
git add README.md
git diff --staged
git commit -m "Descriu la primera versió"
git log --oneline
```

Els exemples de terminal utilitzen Bash (Linux o Git Bash en Windows).

### 7.2. Branques i fusions

```bash
git switch -c test1
printf 'Prova 1\n' > prova1.txt
git add prova1.txt
git commit -m "Afig la primera prova"
git switch main
git merge --no-ff test1 -m "Integra test1"

git switch -c test2
printf 'Prova 2\n' > prova2.txt
git add prova2.txt
git commit -m "Afig la segona prova"
git switch main
git merge --no-ff test2 -m "Integra test2"
git log --oneline --graph --all
git branch
git branch -d test1 test2
```

Representació esquemàtica (els punts són commits):

```text
main  A --- B -------- M1 -------- M2
             \        /  \        /
              C ------    D ------
             test1       test2
```

Els materials originals proposen reproduir un graf amb `master`, `test1` i `test2` en Visualizing Git, consultar l'historial i eliminar les branques de prova. L'exemple anterior adapta l'exercici a `main` i a un repositori real amb dos fusions explícites.

### 7.3. Etiquetes i versions semàntiques

Una etiqueta facilita identificar una revisió concreta sense memoritzar el hash. Una versió semàntica té l'estructura `MAJOR.MINOR.PATCH`:

- **MAJOR:** canvis incompatibles en l'API pública.
- **MINOR:** funcionalitats noves compatibles amb la versió anterior.
- **PATCH:** correccions compatibles d'errors.

Per exemple, `v1.0.0`, `v1.1.0` i `v1.1.1`.

```bash
git tag -a v1.0.0 -m "Primera versió estable"
git tag
git switch --detach v1.0.0
git switch main
```

Consultar una versió antiga no elimina els commits posteriors. Si es vol desfer un commit publicat, `git revert` permet crear un commit invers sense reescriure l'historial compartit.

## 8. Git amb Visual Studio Code

VS Code integra Git a través de la vista **Source Control**. Cal tindre Git instal·lat i configurat.

| Operació | Procediment habitual a VS Code |
| --- | --- |
| Inicialitzar | Obri la carpeta, executa `git init` en el terminal o selecciona Initialize Repository. |
| Preparar canvis | Polsa `+` al costat d'un fitxer o utilitza Stage All Changes. |
| Commit inicial | Escriu un missatge i selecciona Commit Staged. |
| Revisar modificacions | Selecciona el fitxer modificat per vore el diff: línies eliminades i afegides. |
| Historial | Consulta Source Control Graph, si està disponible en la versió instal·lada. |
| Crear branca | Branch > Create Branch; selecciona la branca des de la barra d'estat. |
| Crear etiqueta | Tags > Create Tag, amb nom i missatge. |
| Consultar una revisió | Checkout to… i selecciona la branca o etiqueta. |
| Fusionar branques | Situa't en la branca de destinació i selecciona Branch > Merge…. |

Els noms de menús poden variar amb l'idioma o la versió. La paleta de comandaments permet buscar les operacions Git.

Indicadors habituals: `U` (untracked), `A` (added) i `M` (modified). Revisa si un fitxer està en Changes o en Staged Changes abans de confirmar-lo.

## 9. Documentar la instal·lació, configuració i ús de Git

Per al CE6.g, cal elaborar una guia que una altra persona puga seguir. Com a mínim ha d'incloure el sistema operatiu, el procediment d'instal·lació, la versió comprovada, els comandaments de configuració, la creació del repositori, el flux add/commit, les branques, les etiquetes i la manera de sincronitzar amb el remot, si n'hi ha.

Inclou exemples de comandaments, la seua finalitat, el resultat esperat i les possibles incidències. No inclogues contrasenyes, tokens ni claus privades en les captures o en els documents.


[Anterior: UP4.3](03-documentacio-projecte.md) · [Següent: UP4.5](05-accessibilitat-seguretat.md)
