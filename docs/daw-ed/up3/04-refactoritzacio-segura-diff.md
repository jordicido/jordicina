---
hide:
  - navigation
---
# 4. Refactorització segura i revisió del diff

> **CA treballats:** RA4.b, RA4.e, RA4.f i RA4.h · **Sessions orientatives:** 7–11

## Context i objectius

Aquest és el bloc central de la UP3. Refactoritzar no és prémer una opció i confiar que tot continua igual: és comprendre el contracte, protegir-lo amb proves, fer un canvi menut, revisar què ha canviat i deixar una traça que una altra persona puga entendre.

En acabar hauràs de poder:

- preparar una línia base i proves de regressió abans de tocar el codi;
- executar proves JUnit Jupiter des d’IntelliJ IDEA i amb Maven;
- versionar canvis amb l’IDE, branques, commits i diffs;
- explicar la diferència entre working tree, índex, repositori local i remot;
- seguir un flux de col·laboració amb GitHub i pull request;
- reaccionar a una fallada o un conflicte sense integrar canvis a cegues.

## 4.1. El procés segur

El cas DAWShop té una regla especialment útil: el subtotal de 100 € **sí** rep descompte. Aquesta frontera pot trencar-se amb un canvi aparentment innocent de >= a >. Per això el primer pas no és refactoritzar; és entendre i registrar el comportament.

~~~mermaid
flowchart TD
    A[Comprendre el contracte] --> B[Registrar estat inicial]
    B --> C[Crear branca]
    C --> D[Preparar i executar proves]
    D --> E{La línia base passa?}
    E -- No --> F[Diagnosticar abans de refactoritzar]
    F --> D
    E -- Sí --> G[Aplicar un canvi menut]
    G --> H[Executar regressió]
    H --> I{Les proves passen?}
    I -- No --> J[Revisar o desfer el canvi]
    J --> G
    I -- Sí --> K[Revisar diff i analitzador]
    K --> L[Commit atòmic]
    L --> M[Revisió i integració]
~~~

Si les proves inicials fallen, el resultat no és una línia base verda. Cal identificar si falla el codi, la prova, la configuració o una expectativa que encara no està acordada. No es modifiquen les proves només per fer-les passar.

Un commit de refactorització ha d’evitar barrejar:

- canvi funcional;
- reformatació massiva;
- actualització de dependències;
- canvi de noms;
- correcció d’un problema no relacionat.

Separar-los fa que el diff siga llegible i que una fallada tinga una causa més fàcil de localitzar.

## 4.2. Proves de regressió amb JUnit Jupiter

Una **prova unitària** executa una unitat menuda en unes condicions conegudes i compara el resultat amb una expectativa. Una **prova de regressió** es torna a executar després d’un canvi per comprovar que una conducta que ja funcionava continua funcionant.

El patró **Arrange–Act–Assert** separa tres idees:

1. **Arrange:** prepara objecte i dades.
2. **Act:** crida el mètode.
3. **Assert:** compara el resultat amb l’esperat.

Per a decimals usem una tolerància perquè double representa molts valors de manera aproximada. En una aplicació monetària real caldria valorar BigDecimal i una política d’arredoniment explícita; aquí no canviem el tipus de dada.

### Projecte Maven i fitxers

El recurs executable de la unitat és [pom.xml](exemples/dawshop/pom.xml). La seua distribució és:

~~~text
dawshop/
├── pom.xml
└── src/
    ├── main/java/edu/iesmre/up3/dawshop/OrderService.java
    └── test/java/edu/iesmre/up3/dawshop/OrderServiceTest.java
~~~

El fitxer pom descriu coordenades, versió del llenguatge i dependències. src/main/java conté el programa i src/test/java els tests. La dependència JUnit té àmbit de test perquè no forma part de l’aplicació final. El projecte usa les versions que ja apareixen en els exemples JUnit del repositori: release 17, JUnit Jupiter 5.10.2 i Surefire 3.2.5. L’entorn local comprovat per a construir-lo és JDK 25.0.5 i Maven 3.9.12; JDK 25 pot compilar codi dirigit a release 17.

~~~xml
<properties>
  <maven.compiler.release>17</maven.compiler.release>
  <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
  <junit.version>5.10.2</junit.version>
  <surefire.version>3.2.5</surefire.version>
</properties>
~~~

En IntelliJ IDEA, crea o obri un projecte Maven i comprova que l’SDK del projecte i el JRE del runner de Maven són coherents. En la finestra Maven, usa **Lifecycle → test**. Des de la terminal integrada, situa’t al directori que conté pom.xml i executa:

~~~bash
mvn test
~~~

No hi ha un Maven Wrapper en aquest recurs, per això la comanda usa Maven instal·lat. Si el teu entorn usa wrapper, la forma equivalent és ./mvnw test.

### Casos del contracte

| Preu unitari | Quantitat | Subtotal | Resultat esperat amb IVA |
| --- | ---: | ---: | ---: |
| 20.00 | 2 | 40.00 | 48.40 |
| 99.99 | 1 | 99.99 | 120.9879 |
| 50.00 | 2 | 100.00 | 108.90 |
| 60.00 | 2 | 120.00 | 130.68 |

El test complet de [OrderServiceTest.java](exemples/dawshop/src/test/java/edu/iesmre/up3/dawshop/OrderServiceTest.java) és executable i conté els quatre casos. El tercer és imprescindible: si algú canvia >= per >, el cas 100.00 passa a calcular 121.00, no 108.90, i la regressió queda visible.

Una execució verda indica que aquests quatre casos coincideixen amb l’expectativa. Una execució roja mostra expected i actual, el mètode i la línia. Si la fallada és conceptual, primer revisa el contracte; no canvies l’assertion correcta per silenciar-la. Que quatre tests passen tampoc prova tots els valors possibles ni totes les propietats del sistema.

## 4.3. Git integrat a l’IDE

Git separa tres espais:

- **Working tree:** fitxers que tens oberts i poden estar modificats, nous o no seguits (*untracked*).
- **Índex o staging area:** canvis seleccionats per al pròxim commit.
- **Repositori local:** commits i historial.

La finestra **Commit** d’IntelliJ mostra fitxers modified, untracked i staged. Seleccionar una part del fitxer permet fer un commit més atòmic. Abans de confirmar, obri la comparació i revisa cada bloc. Després consulta el log i el commit creat.

~~~mermaid
flowchart LR
    H[HEAD i commit actual] --> W[Working tree]
    W -->|seleccionar canvis| S[Staging area]
    S -->|commit| N[Nou commit]
    N --> H
~~~

Com a suport, les ordres equivalents són:

~~~bash
git status
git diff
git add src/main/java/edu/iesmre/up3/dawshop/OrderService.java
git diff --staged
git commit -m "refactor: extract discount calculation"
git log --oneline
~~~

git diff compara working tree amb l’últim commit; git diff --staged compara l’índex amb el commit. Un + en el diff és una línia afegida al costat nou i un - una línia eliminada del costat anterior; les línies de context ajuden a localitzar el canvi.

Desfer un canvi local pot eliminar treball. git revert crea un nou commit que desfà un commit anterior i és adequat per a una història compartida. Reescriure història amb reset hard o force push queda fora del nucli i pot destruir treball d’altres persones; no és el procediment normal.

## 4.4. Branques, merge i conflictes

Una branca és una referència mòbil a un commit. HEAD indica on estàs treballant, habitualment la branca actual. Mantenir main estable facilita que una altra persona puga clonar i construir el projecte.

~~~bash
git switch -c refactor/order-service
~~~

En IntelliJ IDEA, l’operació equivalent és el selector de branca de la barra d’estat o **Git → New Branch**. Treballa en la branca, fes commits menuts i integra-la només quan les proves i la revisió siguen satisfactòries.

~~~mermaid
gitGraph
    commit id: "base"
    branch refactor
    checkout refactor
    commit id: "noms"
    commit id: "descompte"
    checkout main
    commit id: "documentacio"
    merge refactor id: "integracio"
~~~

Un *fast-forward* mou main al final de la branca si no hi ha cap commit nou a main. Un merge crea una integració quan les dues línies han avançat. No cal memoritzar estratègies avançades per entendre que les branques representen històries que després es combinen.

Un conflicte apareix quan Git no pot decidir com combinar canvis, per exemple si dues persones canvien la mateixa línia de OrderService.java:

~~~text
<<<<<<< HEAD
return subtotal + subtotal * VAT_RATE;
=======
return addVat(discountedSubtotal);
>>>>>>> refactor/order-service
~~~

L’eina de merge de l’IDE mostra les versions implicades i el resultat. No tries automàticament ours o theirs: llig el contracte, resol la línia, elimina els marcadors, executa les proves, revisa el diff, prepara el fitxer i completa el merge. Un conflicte és un problema d’integració, no necessàriament un defecte del programa.

## 4.5. Remots i col·laboració amb GitHub

El repositori local és la còpia de treball amb historial. El remot és una referència compartida; origin és un nom convencional. origin/main és la referència local de l’últim main que coneixes, no una branca local on estigues treballant directament.

- **clone:** crea una còpia local a partir d’un remot.
- **fetch:** actualitza referències remotes sense integrar-les automàticament.
- **pull:** habitualment fa fetch i integra segons la configuració.
- **push:** envia commits locals al remot.
- **upstream:** relaciona una branca local amb la seua branca remota.

Des de l’IDE pots clonar un repositori, actualitzar-lo i pujar una branca. El sistema d’autenticació ha de ser el del gestor de credencials, una integració de l’IDE o SSH segons l’entorn. No uses contrasenyes de compte en HTTPS ni tokens incrustats en URL.

~~~mermaid
flowchart LR
    L[Repositori local] -->|push| R[Remot origin]
    R -->|fetch| L
    R -->|pull i integració| L
    L --> B[Branca de treball]
    B --> P[Pull request]
    P --> M[Revisió i merge]
    M --> R
~~~

Un flux GitHub Flow senzill és:

~~~mermaid
flowchart LR
    I[Issue] --> B[Branca]
    B --> C[Commits]
    C --> P[Push]
    P --> R[Pull request]
    R --> V[Revisió i checks]
    V --> M[Merge]
    M --> S[Sincronitzar main local]
~~~

Una issue descriu un problema o una necessitat; un commit registra una unitat de canvi; push comparteix commits; una PR proposa integrar una branca; merge integra històries. Per ser col·laboratiu cal revisar i respondre comentaris, no només pujar un repositori individual.

La PR ha d’incloure títol, motivació, resum, proves, límits i referència a una issue fictícia o real. En **Files changed**, el revisor comprova que el diff només toca la regla prevista, pregunta per riscos concrets i llig els checks. La revisió és una conversa sobre el canvi, no un judici sobre la persona. Evita secrets, dades personals i fitxers generats.

## 4.6. Diff i canvis atòmics

Un diff menut de Rename mostra només els noms i les referències afectades. Una reformatació de tot el projecte pot ocultar un canvi de regla i fer difícil detectar que s’ha canviat >=. Per això és preferible aplicar el format abans de la refactorització o en un commit separat.

En revisar el diff de DAWShop, pregunta:

- Continua el mètode públic calc?
- El descompte s’aplica exactament quan el subtotal és 100?
- L’IVA continua anant després del descompte?
- S’han actualitzat tots els usos i tests?
- El commit conté només fitxers de la refactorització?
- Els avisos de l’analitzador han disminuït per una correcció o només per una exclusió?

Un missatge com refactor: extract discount calculation explica la intenció. canvis no permet reconstruir-la sense obrir tots els fitxers.

## Síntesi

Una refactorització segura comença amb contracte i proves, avança en canvis menuts i acaba amb diff, commit i revisió. JUnit protegeix comportaments seleccionats; l’IDE ajuda a executar, versionar i resoldre conflictes; Git i GitHub aporten traçabilitat i col·laboració. Una PR integra persones, codi, proves i checks en un mateix flux.

**CA coberts:** RA4.b, proves associades; RA4.e, refactorització amb l’IDE; RA4.f, control de versions integrat; RA4.h, repositori remot i col·laboració real.

Per ampliar, consulta [Git Book](https://git-scm.com/book/en/v2), la [documentació de pull requests de GitHub](https://docs.github.com/en/pull-requests) i la [guia de refactorització d’IntelliJ IDEA](https://www.jetbrains.com/help/idea/refactoring-source-code.html).

[Bloc anterior: duplicació i patrons](03-duplicacio-funcions-noms.md) · [Inici de la UP3](../up3-optimitzacio.md) · [Bloc següent: mesura i documentació](05-mesura-documentacio.md)
