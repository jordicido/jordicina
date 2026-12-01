---
hide:
  - navigation
---

# 3.5. Desenvolupament col·laboratiu

> **CA relacionat:** RA4.h i RA4.f · **Temps de referència:** dues sessions

## Per què no treballar tots sobre main?

Si tothom modifica directament main, els canvis es barregen abans de revisar-los, una correcció pot ocultar una altra i no hi ha un lloc clar per discutir una decisió. Un flux col·laboratiu separa el problema, la branca, els commits, la pull request, els checks i la integració.

GitHub Flow és un model senzill: branca curta per tasca, canvis petits, push, PR, revisió, correccions, comprovacions i merge. Una PR és una proposta de canvi a GitHub; no és una comanda Git ni és el mateix que git pull.

~~~mermaid
flowchart LR
    M[main estable] --> B[Branca curta de tasca]
    B --> C[Commits descriptius]
    C --> P[Pull request]
    P --> Q[Checks i revisió]
    Q -->|preparada| I[Merge a main]
    Q -->|canvis| B
~~~

## Issue, branca i context

Una issue fictícia pot ser:

~~~text
#12 Documentar l’ús d’OrderService

Context:
Una persona nova no sap quines regles aplica calc.

Criteri tècnic:
El README explica requisits, proves i la regla descompte → IVA.

Assignació:
Alice
~~~

La issue dona un lloc per parlar del què i del per què. Alice actualitza primer la seua còpia local i crea una branca expressiva:

~~~bash
git switch main
git fetch origin
git pull --ff-only origin main
git switch -c docs/12-order-service
# edita README.md
git status
git diff
git add README.md
git commit -m "docs: explain OrderService contract"
git push -u origin docs/12-order-service
~~~

## Cas complet amb dos participants

Alice obri GitHub i selecciona **New pull request**. Configura base main, compare docs/12-order-service, un títol que resumeix el canvi i una descripció amb problema, canvis i verificacions. Pot referenciar la issue amb la convenció Closes #12, si el projecte vol tancar-la quan el canvi s’integre.

Abans de publicar, Alice revisa Files changed en GitHub i també el diff en IntelliJ IDEA. La PR mostra línies, però Alice ha d’explicar la intenció i el límit del canvi.

Biel obri **Files changed** i deixa un comentari concret:

> En el README indiquem que el descompte s’aplica a partir de 100. Pots enllaçar aquesta frase amb la classe o amb una secció de regles perquè no quede separada del contracte?

És millor que «No m’agrada el README» perquè assenyala una ubicació, un risc i una millora possible. Una revisió pot ser comentari, suggeriment, aprovació o petició de canvis. Una aprovació no garanteix que les proves passen ni que no existisquen riscos.

Alice respon, modifica README.md i crea un nou commit en la mateixa branca:

~~~bash
git status
git diff
git add README.md
git commit -m "docs: link order rules from README"
git push
~~~

La PR s’actualitza automàticament. Biel pot marcar el comentari com a resolt després de comprovar el nou diff.

Quan la revisió i els checks estan preparats, el mantenidor tria merge commit, squash o rebase segons la política acordada. En aquest flux didàctic triem **squash** si els commits són iteracions de la mateixa documentació.

Després del merge:

~~~bash
git switch main
git fetch origin
git pull --ff-only origin main
git branch -d docs/12-order-service
git push origin --delete docs/12-order-service
~~~

L’última ordre només s’executa quan l’equip vol eliminar la branca remota i ha confirmat que ja no cal.

## Si la PR entra en conflicte

Main pot avançar mentre la PR està oberta. Alice pot incorporar main en la seua branca:

~~~bash
git switch docs/12-order-service
git fetch origin
git merge origin/main
# resoldre, eliminar marcadors i provar
git status
git add fitxer-conflictiu.md
git commit -m "merge: update branch with main"
git push
~~~

La mateixa PR rep el nou commit. No s’ha de forçar l’historial compartit.

## Polítiques i fork

Una organització pot protegir main exigint PR, revisió o checks, si el pla i els permisos ho permeten. Si no hi ha protecció disponible, l’equip pot acordar que ningú fa push directe a main.

En un repositori extern, un **fork** és una còpia sota un altre compte i una PR pot anar del fork al repositori original. És una nota opcional: per al projecte intermodular, el flux amb un remot compartit és més senzill.

## Descripció de PR en Markdown

~~~markdown
## Motiu
La regla de DAWShop no quedava explicada per a una persona nova.

## Canvis
- Documentada la regla de subtotal, descompte i IVA.
- Afegits requisits de Java i la comanda de proves.
- Enllaçada la classe OrderService amb ruta relativa.

## Comprovacions
- Revisat el diff local.
- Executat mvn -B test en l’exemple.
- Check de CI pendent o verd segons l’execució real.

## Límit
No es modifica la lògica de càlcul ni es publiquen credencials.

Closes #12
~~~

Closes #12 és una convenció de GitHub i només tanca la issue quan es compleixen les condicions del repositori i la integració es fa a la branca per defecte.

## Síntesi

Una issue dona context, una branca aïlla la feina, els commits expliquen els passos i la PR permet comparar i dialogar. La revisió és específica i respectuosa; CI aporta comprovacions repetibles, però no substitueix la lectura del diff.

Per ampliar, consulta la [documentació de GitHub sobre pull requests](https://docs.github.com/en/pull-requests/collaborating-with-pull-requests), [GitHub Flow](https://docs.github.com/en/get-started/using-github/github-flow) i [revisions de pull requests](https://docs.github.com/en/pull-requests/collaborating-with-pull-requests/reviewing-changes-in-pull-requests).

[Apartat anterior: repositoris remots i GitHub](04-repositoris-remots-github.md) · [Apartat següent: integració contínua](06-integracio-continua.md)
