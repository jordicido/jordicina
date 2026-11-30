---
hide:
  - navigation
---
# 6. Lliurament de l’informe i defensa de les decisions

> **CA treballats:** síntesi de RA4.a–i · **Sessió orientativa:** 15

## Finalitat i context

L’últim bloc tanca el cicle de qualitat. L’objectiu no és afegir una pràctica ni un format obligatori de lliurament, sinó entendre com es comunica una decisió tècnica perquè una altra persona puga reconstruir-la.

Una afirmació com «he millorat el codi» és massa ampla. Una afirmació comprovable identifica el problema, la transformació, el contracte que s’havia de conservar i l’evidència disponible. DAWShop ens permet fer-ho sense inventar dades: el llindar del descompte, les quatre proves, el diff i la seqüència de commits formen una història coherent.

## 6.1. Justificar una decisió tècnica

Una decisió sòlida respon:

1. **Quin problema hi havia?** Per exemple, literals i noms que amagaven la regla de negoci.
2. **Quina decisió s’ha pres?** Extract Constant i Extract Method.
3. **Per què aquesta decisió?** Fa visible la regla amb un canvi intern limitat.
4. **Quin contracte es conserva?** Descompte a partir de 100 €, després IVA del 21 %.
5. **Quines evidències existeixen?** Tests, diff, informe de l’analitzador i commits.
6. **Quines limitacions queden?** No s’han cobert totes les entrades ni s’ha fet un benchmark.

Distingix:

- **Fet mesurat:** quatre casos de regressió han passat, si s’han executat i registrat.
- **Hipòtesi:** els noms descriptius facilitaran manteniments futurs.
- **Limitació:** no s’ha verificat el rendiment amb una metodologia de benchmark.

No presentes una hipòtesi com un resultat. Si una inspecció no s’ha pogut executar per falta de plugin, indica-ho i explica quin procediment seria reproduïble.

## 6.2. Estructura conceptual d’un informe de qualitat

Un informe professional sol poder reconstruir el canvi amb aquestes parts:

| Part | Pregunta que respon |
| --- | --- |
| Context i abast | Quin projecte i quins fitxers s’han considerat? |
| Diagnòstic inicial | Quins smells, avisos o riscos s’han observat? |
| Línia base | Amb quin commit, ferramenta i configuració es compara? |
| Decisions | Quin patró s’ha triat i per què? |
| Proves | Quins comportaments protegeixen la refactorització? |
| Comparativa | Què ha canviat abans/després i com s’interpreta? |
| Documentació | Quins contractes i intencions queden explícits? |
| Historial i revisió | Qui pot reconstruir el canvi a partir de Git i la PR? |
| CI | Quines comprovacions automàtiques s’han configurat? |
| Conclusions i limitacions | Què es pot afirmar i què continua pendent? |

Aquest esquema no és un enunciat ni una rúbrica. És un model de comunicació que ajuda a no confondre un resultat local amb una garantia total.

### Exemple resolt sobre DAWShop

**Problema.** El mètode calc usava els literals 100, 0.10 i 0.21, i els noms p, q i x no explicaven el càlcul.

**Decisió.** S’han aplicat Extract Constant, Rename als paràmetres i Extract Method per separar applyDiscount i addVat. S’ha conservat l’operador >=, el càlcul amb double i l’ordre de les operacions.

**Evidència.** El diff mostra els canvis de OrderService. El test conté quatre casos, inclòs el llindar de 100 €. Un commit amb missatge refactor: extract discount calculation identifica la unitat de canvi. Si el projecte no s’ha executat en un entorn concret, aquests elements s’han de presentar com a evidència il·lustrativa, no com a resultat real.

**Resultat.** El codi comunica millor les regles i els casos comprovats conserven els resultats.

**Limitacions.** No s’han provat totes les entrades, no s’ha avaluat rendiment i no s’ha canviat double per BigDecimal perquè això canviaria l’abast i el comportament numèric.

## 6.3. Traçabilitat i revisió col·laborativa

La traçabilitat relaciona artefactes que, separats, expliquen només una part:

~~~mermaid
flowchart LR
    I[Issue o problema] --> B[Branca]
    B --> C[Commit]
    C --> D[Diff]
    D --> P[Pull request]
    P --> R[Comentaris de revisió]
    P --> Q[Check de CI]
    Q --> M[Merge]
    M --> N[Documentació i informe]
~~~

Una issue pot explicar la motivació; la branca aïlla el treball; el commit agrupa un canvi; el diff mostra línies; la PR contextualitza i permet comentaris; CI repeteix comprovacions; el merge integra la història; l’informe resumeix la decisió. Cap element substitueix tots els altres.

Una descripció de PR ja resolta podria ser:

~~~text
Títol: refactor: fer explícita la regla de descompte

Motivació:
La regla de DAWShop estava expressada amb literals i noms ambigus.

Canvis:
- Renombrats els paràmetres de calc.
- Extrets els percentatges i el llindar com a constants.
- Extret applyDiscount sense modificar la signatura pública.

Comprovacions:
- Casos de 40, 99.99, 100 i 120 euros de subtotal.
- Revisió del diff i de les referències de calc.
- Check de CI verd, si el workflow està configurat.

Límits:
No s'ha avaluat rendiment ni s'han introduït validacions noves.

Referència: issue fictícia #12.
~~~

No inventes hashes, resultats de CI ni comentaris com si foren reals. Quan una URL o una issue és fictícia, marca-la.

## 6.4. Defensa tècnica de les decisions

Una defensa breu i sòlida pot seguir aquest ordre:

- quin problema es va observar;
- quin patró es va aplicar;
- quina part del contracte es va protegir;
- quines proves i eines aporten evidència;
- quin risc continua o quina comprovació falta.

Justificació feble: «He separat el mètode perquè queda millor.»

Justificació sòlida: «El càlcul barrejaven el subtotal, el descompte i l’IVA amb literals sense significat. He extret constants i dos mètodes privats, mantenint calc, >= i l’ordre descompte–IVA. Els quatre casos de regressió inclouen el llindar de 100 €; el diff només afecta OrderService i els tests. No puc concloure res sobre rendiment perquè no he executat un benchmark.»

La revisió de codi és una conversa sobre el canvi: «Aquesta extracció conserva el nombre d’avaluacions?» és una pregunta millor que «No m’agrada aquesta classe». Si s’ha usat una suggerència automàtica o d’IA, cal entendre-la, revisar-la i poder explicar-ne el resultat; acceptar-la sense llegir no és evidència.

## 6.5. Síntesi integradora de la UP3

El procés complet és iteratiu:

~~~mermaid
flowchart LR
    A[Detectar] --> B[Analitzar]
    B --> C[Planificar i versionar]
    C --> D[Provar]
    D --> E[Refactoritzar]
    E --> F[Tornar a provar]
    F --> G[Revisar i integrar]
    G --> H[Documentar i justificar]
    F --> I[CI]
    I --> G
    G --> A
~~~

La fletxa final recorda que una revisió pot revelar un problema nou. CI és una validació automatitzada de les aportacions configurades; no converteix el procés en una seqüència rígida ni substitueix el criteri tècnic.

En un equip júnior, aquest hàbit es transfereix a qualsevol projecte: llegir abans de tocar, fer canvis petits, protegir comportaments, revisar el diff i explicar els límits. El projecte intermodular pot tindre una altra arquitectura, però la traçabilitat continua sent útil.

## Síntesi

Comunicar qualitat és connectar diagnòstic, decisió, canvi i evidència. Un informe no ha de prometre més del que s’ha comprovat. La defensa tècnica ha de demostrar comprensió del codi, de les ferramentes i de les limitacions.

**Síntesi dels CA:** RA4.a, patrons identificats; RA4.b, proves de regressió; RA4.c i RA4.d, analitzador i configuració; RA4.e, refactorització amb l’IDE; RA4.f, Git; RA4.g, Javadoc; RA4.h, remot i PR; RA4.i, CI.

Per ampliar, consulta la [documentació de GitHub sobre pull requests](https://docs.github.com/en/pull-requests), la [guia de Git](https://git-scm.com/book/en/v2) i la [documentació de GitHub Actions](https://docs.github.com/en/actions).

[Bloc anterior: mesura i documentació](05-mesura-documentacio.md) · [Inici de la UP3](../up3-optimitzacio.md)
