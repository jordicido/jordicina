---
hide:
  - navigation
---
# UP3. Control de versions, documentació i qualitat del codi

## Presentació

En aquesta unitat aprendrem a treballar com ho fa un equip de desenvolupament: guardarem un historial comprensible, compartirem el codi amb GitHub, revisarem canvis, automatitzarem comprovacions i millorarem el codi sense perdre el seu comportament.

## Dades de la unitat

| Element | Referència |
| --- | --- |
| Duració de la teoria | **15 sessions d’una hora** |
| Resultat d’aprenentatge | **RA4** |
| Pes de referència | **25 %** |
| Abast | Continguts teòrics, demostracions i exemples guiats |

## Què aprendràs

- Entendre què resol el control de versions i treballar amb Git des de la terminal i l’IDE.
- Crear commits clars, branques, fusions i resolucions de conflictes.
- Sincronitzar un repositori local amb GitHub i seguir un flux de pull request.
- Interpretar una revisió de codi i un check d’integració contínua.
- Documentar el projecte amb Markdown i les classes amb Javadoc.
- Revisar la qualitat amb les inspeccions de l’IDE i refactoritzar amb proves de regressió.

## Resultat d’aprenentatge relacionat

**RA4.** Optimitzar codi emprant les ferramentes disponibles a l’entorn de desenvolupament.

## Itinerari

1. [Introducció al control de versions i Git](up3/01-introduccio-control-versions.md).
2. [Repositoris locals, commits i historial](up3/02-repositoris-locals-commits.md).
3. [Branques, fusions i conflictes](up3/03-branques-fusions-conflictes.md).
4. [Repositoris remots i GitHub](up3/04-repositoris-remots-github.md).
5. [Desenvolupament col·laboratiu](up3/05-desenvolupament-collaboratiu.md).
6. [Integració contínua amb GitHub Actions](up3/06-integracio-continua.md).
7. [Documentació amb Markdown i Javadoc](up3/07-documentacio-markdown-javadoc.md).
8. [Qualitat i anàlisi estàtica del codi](up3/08-qualitat-analisi-estatica.md).
9. [Refactorització del codi i proves](up3/09-refactoritzacio-proves.md).

### Activitats

| Activitat | Producte |
| --- | --- |
| [1. El meu primer manual de Git](up3/activitats/activitat-manual-git.md) | Repositori local amb quatre commits, manual de Git i document de validacions. |

| Apartat | Hores | Sessions | CA principals |
| --- | ---: | ---: | --- |
| 3.1–3.3. Git local, commits, branques i conflictes | 5 | 1–5 | RA4.f |
| 3.4–3.5. GitHub i treball col·laboratiu | 4 | 6–9 | RA4.h, RA4.f |
| 3.6. Integració contínua | 1 | 10 | RA4.i |
| 3.7. Markdown i Javadoc | 2 | 11–12 | RA4.g |
| 3.8. Anàlisi estàtica | 1 | 13 | RA4.c, RA4.d |
| 3.9. Refactorització i proves | 2 | 14–15 | RA4.a, RA4.b, RA4.e |
| **Total** | **15** | **1–15** | **RA4.a–i** |

La planificació explícita d’aquesta teoria és de 15 sessions. La programació didàctica publicada conserva una referència de 16 hores per a la UP3; aquesta diferència és una dada de planificació que es comunica ací, però no modifica la programació general ni el pes del RA4.

## Resultats que has de poder explicar

Al final de la teoria hauràs de poder descriure i interpretar un flux complet: una incidència, una branca, diversos commits, una pull request, una revisió, un check de CI, documentació i un diff de refactorització. Aquestes són evidències tècniques genèriques del procés; el detall de lliuraments i instruments es defineix fora d’aquesta teoria.

## Criteris d’avaluació relacionats

| Criteri | Apartat principal |
| --- | --- |
| RA4.a | [Refactorització del codi i proves](up3/09-refactoritzacio-proves.md) |
| RA4.b | [Refactorització del codi i proves](up3/09-refactoritzacio-proves.md) |
| RA4.c | [Qualitat i anàlisi estàtica del codi](up3/08-qualitat-analisi-estatica.md) |
| RA4.d | [Qualitat i anàlisi estàtica del codi](up3/08-qualitat-analisi-estatica.md) |
| RA4.e | [Refactorització del codi i proves](up3/09-refactoritzacio-proves.md) |
| RA4.f | [Repositoris locals, commits i historial](up3/02-repositoris-locals-commits.md) i [branques, fusions i conflictes](up3/03-branques-fusions-conflictes.md) |
| RA4.g | [Documentació amb Markdown i Javadoc](up3/07-documentacio-markdown-javadoc.md) |
| RA4.h | [Repositoris remots i GitHub](up3/04-repositoris-remots-github.md) i [desenvolupament col·laboratiu](up3/05-desenvolupament-collaboratiu.md) |
| RA4.i | [Integració contínua amb GitHub Actions](up3/06-integracio-continua.md) |

## Projecte conductor

Les demostracions utilitzen **DAWShop**, un projecte Java/Maven menut amb una classe `OrderService`. El contracte didàctic és subtotal = preu unitari × quantitat, descompte del 10 % quan el subtotal és com a mínim 100 i IVA del 21 % després del descompte. L’exemple utilitza `double` per fer visible el flux; per a diners reals caldria estudiar `BigDecimal`. Les URL, noms d’usuari, issues i hashes que apareixen en la teoria són ficticis o estan marcats com a exemples.

[Començar la teoria](up3/01-introduccio-control-versions.md)

[Tornar a l’inici d’Entorns de desenvolupament](index.md) · [Consultar l’avaluació](avaluacio.md)
