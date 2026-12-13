---
hide:
  - navigation
---
# UP4.6. Repositoris remots amb GitHub

**Relacionat amb el CE6.h i reforç dels CE6.d, CE6.e, CE6.f i CE6.g.** El material original associa este apartat amb el CE6.h. L'apartat UP4.7 desenvolupa la CI pròpiament dita.

## 1. Git i GitHub

Git és el sistema de control de versions. GitHub és una plataforma que allotja repositoris Git i facilita la col·laboració, les revisions, la gestió d'incidències i la publicació de projectes. No necessitem GitHub per fer commits locals, però podem utilitzar-lo per compartir-los.

GitHub permet tindre repositoris públics o privats. Un repositori públic permet la consulta pública, però la reutilització del codi està subjecta a la llicència del projecte.

| Concepte | Descripció |
| --- | --- |
| Branch | Branca de desenvolupament dins del repositori. |
| Clone | Còpia local del repositori. |
| Fork | Repositori derivat d'un altre, sota un compte o organització diferent. |
| Merge | Fusió de canvis procedents de branques diferents. |
| Pull request (PR) | Proposta per integrar canvis d'una branca en una altra, amb revisió. |
| Remote | Referència a un repositori remot, normalment `origin`. |
| Upstream | Repositori o branca de referència; en un fork, sovint fa referència al projecte original. |

## 2. Creació del repositori remot

Accedix a GitHub i selecciona **New repository**. Indica el propietari, el nom del repositori, una descripció opcional i la visibilitat (pública o privada).

També pots afegir:

- `README.md`: presentació del projecte.
- `.gitignore`: patrons de fitxers que Git ha d'ignorar quan encara no es troben sota seguiment.
- `LICENSE`: condicions de reutilització del programari.

Si vols publicar un repositori local que ja té commits, és més senzill crear el remot buit, sense inicialitzar-lo amb un README o una llicència, per evitar historials inicials independents.

## 3. Connexió i autenticació

El treball col·laboratiu es basa a publicar els commits locals en un remot perquè altres persones els puguen consultar, descarregar o actualitzar.

Es pot utilitzar l'autenticació gestionada per un client o gestor de credencials, un **personal access token (PAT)** en operacions HTTPS compatibles o una clau SSH. GitHub no admet la contrasenya del compte com a credencial per a les operacions Git per HTTPS.

Si utilitzes un token, genera'l amb els permisos mínims, limita l'accés als repositoris necessaris i assigna-li una caducitat adequada. No l'escrigues en l'URL del remot, en fitxers de codi o en la documentació. La clau privada SSH també s'ha de conservar en secret.

### 3.1. Publicar un repositori local existent

Crea abans el repositori remot buit en GitHub. Amb almenys un commit en el repositori local:

```bash
git remote add origin https://github.com/USUARI/PROJECTE.git
git branch -M main
git remote -v
git push -u origin main
```

`origin` és un nom convencional. `-u` establix la relació de seguiment amb la branca remota. `git remote add` no crea per si mateix cap repositori a GitHub.

### 3.2. Clonar un repositori existent

En la web del repositori, selecciona **Code** i copia l'URL HTTPS o SSH.

```bash
git clone https://github.com/USUARI/PROJECTE.git
cd PROJECTE
git remote -v
```

### 3.3. Sincronitzar canvis

| Comandament | Acció |
| --- | --- |
| `git remote -v` | Mostra els repositoris remots configurats. |
| `git fetch origin` | Actualitza les referències remotes locals, sense fusionar canvis amb la branca activa. |
| `git pull origin main` | Descarrega i integra `main` del remot en la branca activa; comprova que estàs en la branca adequada. |
| `git push origin main` | Publica els commits de la branca local `main`, si l'operació està autoritzada. |
| `git push -u origin nova-branca` | Publica una branca i configura el seguiment. |

Si Git rebutja un push perquè el remot conté canvis nous, consulta i integra eixos canvis. No utilitzes un push forçat com a solució rutinària.

## 4. GitHub amb Visual Studio Code

1. Comprova que Git està instal·lat i que la identitat dels commits està configurada.
2. Instal·la l'extensió **GitHub Pull Requests** per gestionar pull requests i issues des de VS Code.
3. Inicia sessió des de l'apartat de comptes i autoritza l'accés en el navegador.
4. Per clonar, obri la paleta de comandaments i busca `Git: Clone` o selecciona **Clone Repository**. Introduïx l'URL i obri la carpeta.
5. Si comences amb un projecte local, utilitza **Initialize Repository** i crea un primer commit. Pots crear el remot manualment i connectar-lo per terminal, o utilitzar **Publish to GitHub** per crear-lo i publicar-lo des de l'editor.
6. Revisa els fitxers modificats, prepara els canvis, escriu el missatge i confirma el commit en **Source Control**.
7. Utilitza les opcions Pull, Push o Sync Changes quan corresponga. La sincronització pot descarregar i publicar canvis; revisa la branca activa i l'estat del repositori.

## 5. Pull requests i treball col·laboratiu

Una pull request permet proposar canvis sense integrar-los directament a la branca principal. Altres membres poden consultar el diff, comentar, demanar modificacions i aprovar la integració.

```bash
git switch main
git pull --ff-only origin main
git switch -c docs/guia-installacio
# Edita els fitxers de documentació.
git add README.md
git commit -m "Actualitza la guia d'instal·lació"
git push -u origin docs/guia-installacio
```

En GitHub, obri una pull request amb `main` com a destinació, explica el canvi i revisa les comprovacions i els comentaris. Una vegada aprovada, integra-la si tens els permisos necessaris i sincronitza de nou el repositori local.

## 6. Conflictes de fusió

Un conflicte es produïx quan Git no pot determinar automàticament com combinar canvis, per exemple quan dos branques modifiquen de manera incompatible la mateixa línia. També hi ha conflictes relacionats amb eliminacions, reanomenaments o fitxers binaris.

Exemple de marcadors en un fitxer PHP:

```php
function saludar(): string
{
<<<<<<< HEAD
    return "Hola, món!";
=======
    return "Hello, world!";
>>>>>>> origin/main
}
```

- `<<<<<<< HEAD`: inici de la versió actual.
- `=======`: separació entre les versions.
- `>>>>>>> origin/main`: final de la versió entrant (el nom pot variar).

Per resoldre el conflicte cal decidir què ha de fer el programa. Una possible solució, si els requisits demanen els dos idiomes, seria:

```php
function saludar(): string
{
    return "Hola, món! Hello, world!";
}
```

No sempre és correcte acceptar els dos canvis. Després d'editar el fitxer, elimina els marcadors, revisa el codi, executa les proves disponibles i completa el merge:

```bash
git status
git add src/salutacio.php
git diff --staged
git commit -m "Resol el conflicte de salutació"
```

En cas de necessitar cancel·lar una fusió en curs, `git merge --abort` intenta tornar a l'estat anterior al merge. És convenient començar les fusions amb l'arbre de treball net.

## 7. Resolució de conflictes amb VS Code

L'editor reconeix els marcadors i oferix accions com **Accept Current Change**, **Accept Incoming Change**, **Accept Both Changes** i **Compare Changes**. També disposa del **3-way merge editor** (Resolve in Merge Editor).

Les tres vistes són:

- **Incoming:** canvis procedents de la branca que estem integrant.
- **Current:** canvis de la branca actual.
- **Result:** contingut final que s'incorporarà al fitxer.

Les posicions visuals poden variar segons la configuració de VS Code. El que importa és verificar el contingut de Result, no limitar-se a polsar Accept Both. Després de resoldre tots els conflictes, prepara els fitxers i completa la fusió.

## 8. Exemples de conflictes

Els materials originals presenten set situacions. Les reproduïm amb exemples textuals adaptats al valencià.

### 8.1. Canvi en la mateixa línia

Una branca canvia el missatge a `Hola, món!` i una altra a `Hello, world!`. Git pot marcar un conflicte. La resolució dependrà de l'idioma o dels idiomes requerits; l'exemple de l'apartat 6 combina els dos missatges.

### 8.2. Canvis en línies diferents

Partint d'un fitxer amb una funció `sumar()`, una persona modifica una funció de resta i una altra una de multiplicació en zones independents. Git pot combinar els canvis automàticament si els blocs modificats no se solapen.

```php
function sumar(int $a, int $b): int { return $a + $b; }
function restar(int $a, int $b): int { return $a - $b; }
function multiplicar(int $a, int $b): int { return $a * $b; }
```

Una fusió automàtica no garantix que el comportament del conjunt siga correcte. Per exemple, si els dos canvis consistixen a afegir línies exactament en el mateix lloc, també podria aparéixer un conflicte.

### 8.3. Canvis incompatibles en la lògica

Una branca modifica una funció de comprovació d'accés per acceptar `admin` i l'altra per acceptar `root`. És un conflicte funcional: no s'han de combinar permisos sense comprovar els requisits. En un exemple purament didàctic, si l'especificació autoritza expressament els dos rols, es podria combinar la condició. En una aplicació real, cal utilitzar rols i permisos validats pel sistema d'autenticació, no confiar en un nom d'usuari rebut sense verificar.

### 8.4. Canvi en l'estructura d'una funció

Una branca incorpora l'operació de suma i una altra la multiplicació. Una possible resolució que manté les dos operacions és:

```php
function calcular(int $a, int $b, string $operacio): int
{
    if ($operacio === 'sumar') {
        return $a + $b;
    } elseif ($operacio === 'multiplicar') {
        return $a * $b;
    }
    return 0;
}
```

Cal comprovar també què ha de passar si l'operació no és vàlida; en el material de partida es retorna zero. En un projecte real es podria exigir una excepció o un altre comportament.

### 8.5. Conflicte en configuració

Dos desenvolupadors tenen valors diferents de connexió a la base de dades. En lloc d'incloure les credencials locals dins del codi versionat, podem llegir la configuració des de variables d'entorn:

```php
$clau = getenv('DB_PASSWORD');
if ($clau === false || $clau === '') {
    throw new RuntimeException('Falta la configuració DB_PASSWORD');
}
return [
    'db_host' => getenv('DB_HOST') ?: 'localhost',
    'db_user' => getenv('DB_USER'),
    'db_pass' => $clau,
    'db_name' => getenv('DB_NAME'),
];
```

Cada entorn pot tindre la seua configuració. No s'ha incorporat cap contrasenya per defecte a l'exemple adaptat.

### 8.6. Classe modificada per dos persones

Si una branca modifica `getName()` perquè retorne un nom local i l'altra un nom remot, una resolució possible en l'exemple dels materials és afegir un paràmetre per seleccionar el comportament.

```php
class Usuari
{
    public function getName(string $tipus = 'local'): string
    {
        return $tipus === 'local' ? 'Usuari local' : 'Usuari remot';
    }
}
```

Cal comprovar les crides a la classe i que els requisits admeten eixe canvi de contracte. Els valors són ficticis per a l'exemple.

### 8.7. Conflictes en diversos llocs

Una branca modifica el conjunt de dades i les transforma a majúscules; l'altra canvia les dades i les transforma a minúscules. Si les dos variants s'han de mantindre, es poden parametrizar:

```php
function obtindreDades(string $tipus = 'local'): array
{
    return $tipus === 'local'
        ? ['un', 'dos', 'tres']
        : ['quatre', 'cinc', 'sis'];
}

function processarDades(array $dades, string $mode = 'majuscules'): array
{
    return array_map(
        $mode === 'majuscules' ? 'strtoupper' : 'strtolower',
        $dades
    );
}
```

La resolució implica revisar els dos punts de conflicte i provar les combinacions de comportaments esperades. En els projectes reals, cal validar els paràmetres segons el contracte de cada funció.

## 9. Com reduir els conflictes

- Sincronitza la branca amb la seua referència remota abans de començar a treballar.
- Coordina les tasques amb les altres persones i evita canvis simultanis innecessaris en les mateixes zones del codi.
- Utilitza branques separades i commits menuts amb missatges descriptius.
- Integra freqüentment canvis revisats i resol els conflictes prompte.
- Revisa les fusions i executa comprovacions encara que Git les haja resoltes automàticament.

## Ampliació didàctica: UP4.7. Integració contínua amb GitHub Actions

**Criteri d'avaluació: CE6.h. Ampliació didàctica respecte als PDF originals.** La presentació UP4.1 introduïx la integració contínua i UP4.6 explica GitHub, però no inclou la creació ni l'execució d'un pipeline de CI. Esta secció completa eixa part del criteri.

## 1. Què és la integració contínua?

La integració contínua (Continuous Integration, CI) és una pràctica de desenvolupament que promou incorporar canvis menuts al projecte de manera freqüent i validar-los amb comprovacions automatitzades. Permet detectar problemes abans que arriben a la branca principal.

Git i GitHub ens permeten compartir i revisar canvis, però fer `git push` no equival per si mateix a aplicar CI. Cal configurar un procés que execute comprovacions i permeta consultar-ne els resultats.

```text
Desenvolupador -> Commit i push -> Pull request
                                       |
                                       v
                            Workflow de CI
                          /        |        \
                    Sintaxi     Proves    Build/docs
                          \        |        /
                           Resultat de CI
                           /             \
                      Correcte           Error
                         |                 |
                       Revisió        Corregir codi
                         |                 |
                       Merge           Nou commit
```

En un projecte PHP no és imprescindible compilar el codi, però podem comprovar la sintaxi, executar proves, analitzar el codi o generar documentació automàticament.

## 2. Ferramentes de CI

| Ferramenta | Característica principal |
| --- | --- |
| GitHub Actions | Automatització integrada en GitHub, definida en fitxers YAML. |
| GitLab CI/CD | Automatització integrada en GitLab, amb fitxers de configuració de pipelines. |
| Jenkins | Servidor d'automatització configurable i extensible, que pot allotjar-se en infraestructura pròpia. |

En esta unitat utilitzarem GitHub Actions perquè ja treballem amb repositoris GitHub.

## 3. Conceptes de GitHub Actions

- **Workflow:** procés automatitzat definit en `.github/workflows/`.
- **Event:** esdeveniment que activa el procés, per exemple `push` o `pull_request`.
- **Job:** conjunt de passos que s'executen en un runner.
- **Runner:** màquina o entorn que executa un job.
- **Step:** operació dins del job; pot executar un comandament o utilitzar una acció reutilitzable.
- **Artifact:** fitxer generat durant una execució que es pot conservar o descarregar.

## 4. Primer workflow de CI per a PHP

Crearem un projecte mínim amb una funció i una prova que no depenga d'una biblioteca externa. Els fitxers han d'estar en el repositori:

```text
projecte-ci/
├── .github/
│   └── workflows/
│       └── ci.yml
├── src/
│   └── calculadora.php
├── tests/
│   └── calculadora_test.php
└── README.md
```

`src/calculadora.php`:

```php
<?php
/**
 * Suma dos nombres enters.
 *
 * @param int $a Primer operand.
 * @param int $b Segon operand.
 * @return int Resultat de la suma.
 */
function sumar(int $a, int $b): int
{
    return $a + $b;
}
```

`tests/calculadora_test.php`:

```php
<?php
require_once __DIR__ . '/../src/calculadora.php';

$casos = [
    [2, 3, 5],
    [0, 0, 0],
    [-4, 4, 0],
    [-2, -3, -5],
];

foreach ($casos as [$a, $b, $esperat]) {
    $resultat = sumar($a, $b);
    if ($resultat !== $esperat) {
        fwrite(STDERR, "Error: sumar($a, $b) = $resultat; esperat: $esperat\n");
        exit(1);
    }
}
echo "Totes les proves han passat.\n";
```

Executa les comprovacions en local:

```bash
php -l src/calculadora.php
php -l tests/calculadora_test.php
php tests/calculadora_test.php
```

Crea `.github/workflows/ci.yml`:

```yaml
name: CI PHP

on:
  push:
    branches: [main]
  pull_request:
    branches: [main]
  workflow_dispatch:

permissions:
  contents: read

jobs:
  comprovar:
    runs-on: ubuntu-latest
    steps:
      - name: Descarregar el codi
        uses: actions/checkout@v4

      - name: Configurar PHP
        uses: shivammathur/setup-php@v2
        with:
          php-version: '8.3'

      - name: Comprovar la sintaxi
        run: find src tests -type f -name '*.php' -print0 | xargs -0 -r -n 1 php -l

      - name: Executar les proves
        run: php tests/calculadora_test.php
```

Este és un exemple didàctic amb versions concretes, no una indicació que siguen les més recents. Abans d'usar-lo en producció, revisa la compatibilitat de PHP, les versions suportades de les accions i les polítiques del repositori. És recomanable fixar les accions externes a commits SHA revisats en projectes que requerisquen més garanties de seguretat.

## 5. Consultar el resultat de la integració contínua

1. Confirma el workflow i publica'l en GitHub.
2. Accedix a la pestanya **Actions** del repositori.
3. Selecciona l'execució de `CI PHP` i consulta els jobs i passos.
4. Crea una branca i una pull request amb una modificació que trenque intencionadament la funció, per exemple canviant `return $a + $b;` a `return $a - $b;`.
5. Comprova que la sintaxi continua sent vàlida, però les proves fallen. L'execució ha de finalitzar amb error perquè la prova retorna un codi d'eixida diferent de zero.
6. Corregix el canvi i publica un nou commit. Verifica que la nova execució passa totes les comprovacions.
7. Si la configuració ho permet, establix la comprovació com a obligatòria per integrar la pull request en `main`.

Així podem distingir un error sintàctic d'un error de comportament i entendre la utilitat de la CI.

## 6. CI, lliurament i desplegament continu

- **CI:** integra i valida el codi freqüentment amb comprovacions automatitzades.
- **Continuous Delivery:** manté el programari preparat per ser publicat, encara que la decisió de desplegar puga ser manual.
- **Continuous Deployment:** automatitza el desplegament a producció dels canvis que complixen els controls establits.

Un workflow de CI no ha de desplegar necessàriament l'aplicació. És preferible començar amb comprovacions sense credencials de producció.

## Proposta d'activitats de consolidació

*Ampliació didàctica opcional. No establix ponderacions ni substituïx les activitats que determine el professorat.*

| Activitat | Criteris | Evidència d'aprenentatge |
| --- | --- | --- |
| 1. Comparació de generadors de documentació | CE6.a | Taula raonada amb ferramentes, llenguatges, formats i selecció per a un projecte. |
| 2. Documentació de components PHP | CE6.b | Codi amb DocBlocks, documentació HTML generada i verificació del resultat. |
| 3. Documentació col·laborativa | CE6.c, CE6.d | README o guia Markdown, exportació PDF/HTML i evidències de contribucions o revisions de l'equip. |
| 4. Repositori local i guia Git | CE6.e, CE6.g | Repositori amb historial, branques i etiquetes; guia d'instal·lació, configuració i ús. |
| 5. Repositori segur i treball remot | CE6.f | Permisos, autenticació segura, fitxers ignorats, proposta de còpies i evidències de revisió sense exposar secrets. |
| 6. Integració contínua | CE6.h | Workflow YAML, execució fallida, correcció i execució satisfactòria. |

Una possible pràctica integradora és que l'alumnat treballe en parelles sobre un projecte PHP, documente els components, mantinga una guia d'ús versionada, utilitze branques i pull requests, resolga un conflicte controlat i incorpore una comprovació automàtica de sintaxi i proves.

## Referències i materials

## Materials originals de la unitat

Adaptació al valencià dels sis PDF de Pablo Pérez González, *Despliegue de Aplicaciones Web – 2º DAW*, curs 2025/26, IES Mestre Ramon Esteve:

- UP4.1. Herramientas para generar documentación (CE6.a), 9 pàgines.
- UP4.2. Documentación de PHP (CE6.b), 16 pàgines.
- UP4.3. Documentación del proyecto (CE6.c i CE6.d), 20 pàgines.
- UP4.4. Control de versiones con Git (CE6.e i CE6.g), 35 pàgines.
- UP4.5. Accesibilidad y seguridad del control de versiones (CE6.f), 9 pàgines.
- UP4.6. Repositorio GitHub (CE6.h), 32 pàgines.

S'ha mantingut l'estructura dels materials, adaptant les captures de pantalla i els diagrames a explicacions textuals, taules i exemples de codi. S'han aclarit algunes imprecisions tècniques (per exemple, la diferència entre fetch i push, la creació del repositori remot i la funció de l'historial Git) i s'han identificat les ampliacions pràctiques de generació de documentació, seguretat i CI. Els exemples són didàctics i no constituïxen una guia de desplegament de producció.

## Documentació de consulta

- [Git i llibre Pro Git](https://git-scm.com/)
- [GitHub Docs](https://docs.github.com/)
- [Documentació de GitHub Actions](https://docs.github.com/actions)
- [Control de versions en VS Code](https://code.visualstudio.com/docs/sourcecontrol/overview)
- [Markdown en VS Code](https://code.visualstudio.com/docs/languages/markdown)
- [Markdown Guide](https://www.markdownguide.org/)
- [phpDocumentor](https://www.phpdoc.org/)
- [Documentació de PHP](https://www.php.net/docs.php)
- [MkDocs](https://www.mkdocs.org/)
- [Overleaf](https://www.overleaf.com/learn)
- [Javadoc](https://docs.oracle.com/en/java/)
- [Sphinx](https://www.sphinx-doc.org/)
- [Doxygen](https://www.doxygen.nl/)
- [JSDoc](https://jsdoc.app/)
- [Visualizing Git](https://git-school.github.io/visualizing-git/)

[Anterior: UP4.5](05-accessibilitat-seguretat.md) · [Índex de la UP6](index.md)
