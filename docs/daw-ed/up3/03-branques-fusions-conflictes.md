---
hide:
  - navigation
---

# 3.3. Branques, fusions i conflictes

> **CA relacionat:** RA4.f · **Temps de referència:** dues sessions

## Una branca és una referència, no una còpia

Una branca (*branch*) és un nom mòbil que apunta a un commit. Crear feature/order-summary no duplica tot el projecte: crea una referència nova des de l’estat actual. HEAD indica on estem treballant.

~~~mermaid
gitGraph
    commit id: "C1"
    commit id: "C2"
    branch feature/order-summary
    checkout feature/order-summary
    commit id: "F1"
    checkout main
    commit id: "M3"
~~~

En la figura, main i feature/order-summary comparteixen els commits anteriors i després avancen per camins diferents. Les branques separen riscos: una millora de documentació, una correcció o una funcionalitat poden revisar-se abans d’entrar a main.

## Flux bàsic de treball

Parteix d’un arbre net i situa’t en la branca principal:

~~~bash
git status
git switch main
git switch -c feature/order-summary
git branch
~~~

git switch -c crea la branca i canvia a ella. A partir d’ara, els commits nous avancen la branca de funcionalitat, no main.

Edita, per exemple, src/main/java/edu/iesmre/up3/dawshop/OrderService.java o una secció de README.md:

~~~bash
git status
git add src/main/java/edu/iesmre/up3/dawshop/OrderService.java
git diff --staged
git commit -m "feat: add order summary"
git log --oneline --graph --all
~~~

Quan el canvi està preparat, torna a main i integra’l:

~~~bash
git switch main
git merge feature/order-summary
git status
git log --oneline --graph --all
~~~

La direcció és important: per fusionar feature/order-summary dins de main, la branca actual ha de ser main. git branch -d feature/order-summary elimina la referència local quan el canvi ja està integrat. En versions antigues, git checkout -b combina crear i canviar; git switch expressa millor la intenció.

Abans de canviar de branca, revisa git status. Git conservarà canvis compatibles en alguns casos, però pot rebutjar el canvi si sobreescriuria fitxers. Un arbre net fa la demostració comprensible.

## Dos tipus d’integració

Si main no ha avançat després de crear la funcionalitat, la fusió pot ser **fast-forward**:

~~~mermaid
flowchart LR
    A[main i feature → C2] --> B[feature → C3]
    B --> C[main avança a C3\nfast-forward]
~~~

Si les dues branques han creat commits diferents, Git pot crear un commit de fusió:

~~~mermaid
gitGraph
    commit id: "C1"
    branch feature/documentacio
    checkout feature/documentacio
    commit id: "F1"
    checkout main
    commit id: "M1"
    merge feature/documentacio id: "merge"
~~~

No cal exigir un commit de merge sempre: depén de l’historial i de la política de la PR. El squash pot resumir commits en integrar una pull request; el tractarem com una opció de GitHub, no com el centre de la unitat.

## Per què apareixen els conflictes?

Git integra automàticament canvis que pot combinar amb seguretat. Hi ha conflicte quan dues branques modifiquen la mateixa zona i Git no pot decidir quina intenció és correcta. El conflicte no significa que Git estiga avariat: significa que cal una decisió humana sobre el contingut.

### Demostració reproduïble

En un repositori de demostració amb un commit comú:

~~~bash
git switch -c feature/documentacio
git switch main
git switch -c feature/alternativa
~~~

Per fer-ho clar, una branca canvia una línia del README a Versió A i confirma; l’altra canvia la mateixa línia a Versió B i confirma. En tornar a main i fusionar una de les branques, la fusió pot mostrar:

~~~text
<<<<<<< HEAD
Versió A
=======
Versió B
>>>>>>> feature/documentacio
~~~

En aquesta demostració, HEAD representa la versió de la branca on estem fent la fusió i la part inferior la branca que intentem integrar. El text exacte depén de la direcció real de la fusió; cal llegir el nom i l’estat de git status, no memoritzar les etiquetes.

Resol una combinació correcta i elimina tots els marcadors:

~~~bash
git status
# Editar el fitxer: triar A, B o una combinació que tinga sentit
git diff
git add README.md
git status
git commit -m "merge: resolve documentation conflict"
git log --oneline --graph --all
~~~

Si la decisió no és clara o s’ha començat la demostració amb l’arbre net:

~~~bash
git merge --abort
git status
~~~

git merge --abort intenta tornar a l’estat anterior a la fusió en curs. No és una paperera per a qualsevol canvi local; per això és important començar amb l’arbre net.

## Resolució en IntelliJ IDEA

Quan IntelliJ IDEA detecta un conflicte, la finestra **Merge Conflicts** obri una vista de tres panells: la versió actual, la versió que entra i el resultat. Pots acceptar una part o editar el resultat, però has de llegir el context. Després de marcar el fitxer com a resolt, comprova el diff i executa la construcció o les proves disponibles.

Un botó **Accept Theirs** no és una explicació tècnica. En el cas de DAWShop, comprova que la regla de descompte, els noms de mètodes i els imports no s’han perdut. Un conflicte resolt sintàcticament encara pot tindre un comportament incorrecte.

## Operacions i errors freqüents

| Operació | Efecte | Precaució |
| --- | --- | --- |
| git branch | Llista branques locals | No canvia de branca. |
| git switch main | Canvia a main | Revisa canvis no confirmats. |
| git switch -c feature/x | Crea i selecciona una branca | Parteix de l’estat actual. |
| git merge feature/x | Integra feature/x en la branca actual | La direcció depén de HEAD. |
| git branch -d feature/x | Elimina la referència local | Fes-ho després d’integrar. |
| git merge --abort | Cancel·la la fusió en curs | Només durant un merge i amb revisió. |

- Fer merge estant en la branca equivocada integra en el lloc incorrecte. Executa abans git branch --show-current.
- Canviar de branca amb fitxers modificats pot bloquejar l’operació o transportar canvis confusos.
- Resoldre un conflicte i oblidar git add deixa la fusió incompleta.
- Eliminar els marcadors però no revisar el codi pot deixar una combinació que compila però no respecta el contracte.
- Reescriure historial compartit amb reset o force push dificulta que altres persones recuperen els seus commits.

## Síntesi

Una branca és una línia de treball barata de crear; una fusió integra històries; un conflicte demana una decisió sobre contingut. El flux segur és **arbre net → crear branca → commit menut → revisar gràfic → fusionar → revisar/provar → eliminar la branca quan corresponga**.

Per ampliar, consulta [git switch](https://git-scm.com/docs/git-switch), [git branch](https://git-scm.com/docs/git-branch), [git merge](https://git-scm.com/docs/git-merge) i la [resolució de conflictes en IntelliJ IDEA](https://www.jetbrains.com/help/idea/resolve-conflicts.html).

[Apartat anterior: repositoris locals, commits i historial](02-repositoris-locals-commits.md) · [Apartat següent: repositoris remots i GitHub](04-repositoris-remots-github.md)
