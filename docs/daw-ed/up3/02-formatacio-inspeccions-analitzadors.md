---
hide:
  - navigation
---
# 2. Formatació, inspeccions i analitzadors

> **CA treballats:** RA4.c i RA4.d · **Sessions orientatives:** 3–4

## Context i objectius

Quan DAWShop Legacy ja està registrat, podem observar el codi amb ferramentes que ajuden a trobar problemes. Cada ferramenta respon una pregunta diferent: el formatador pregunta com s’ha d’ordenar visualment el text; l’analitzador estàtic busca patrons sospitosos sense executar-lo; el compilador comprova si es pot traduir; una prova executa una situació i compara el resultat.

En acabar hauràs de poder:

- distingir formatació, inspecció, compilació, anàlisi estàtica i prova;
- executar una inspecció de fitxer i una inspecció de projecte des de l’IDE;
- interpretar un avís sense confondre’l amb un defecte demostrat;
- usar SonarQube for IDE (abans SonarLint) amb criteri, sense necessitat d’un servidor;
- explicar com les regles, la severitat, l’àmbit i les exclusions canvien l’informe.

## 2.1. Quina pregunta respon cada ferramenta?

```mermaid
flowchart TB
    C[Codi font]
    C --> F[Formatador\nespais i indentació]
    C --> A[Analitzador estàtic\nregles i riscos potencials]
    C --> K[Compilador\nsintaxi i tipus]
    C --> P[Proves\nexecució amb dades]
    F --> RF[Text coherent]
    A --> RA[Avisos interpretables]
    K --> RK[Classes compilades o errors]
    P --> RP[Pass o fail del contracte]
```

Un formatador pot convertir:

```java
import java.util.List; import java.util.ArrayList;

public double calc(double p,int q){ double x=p*q; if(x>=100){x=x-x*0.10;} return x+x*0.21; }
```

en un codi amb salts i indentació coherents, però no sap si el descompte és la regla correcta. **Reformat Code** reorganitza l’espai; **Optimize Imports** elimina imports sobrants i ordena els que queden. Una correcció automàtica és un canvi real: s’ha de revisar el diff, especialment si s’aplica a molts fitxers.

Un analitzador estàtic pot detectar una variable local no utilitzada, un import sobrant, una condició redundant o una construcció que la regla considera arriscada. No coneix necessàriament totes les dades d’execució. El compilador pot trobar un tipus incompatible, però una compilació correcta no demostra que el descompte siga correcte.

Una prova és diferent perquè executa el programa. El test de DAWShop amb 50 € i dues unitats pot demostrar què passa en el llindar, però només cobreix el cas que s’ha triat.

## 2.2. Inspeccions de l’IDE

IntelliJ IDEA incorpora inspeccions de Java i del projecte. Amb el cursor damunt d’un avís, l’editor pot oferir una **quick fix**. Executar una quick fix no equival a revisar el problema: primer cal llegir què detecta, valorar si és aplicable i mirar el diff després.

Un recorregut verificable és:

1. Obri `OrderService.java` i deixa una variable local que no s’utilitze o un import sobrant.
2. Observa el ressaltat en l’editor i l’explicació que mostra l’IDE.
3. Usa **Code → Inspect Code** per analitzar el fitxer o l’abast de projecte. El nom exacte pot variar lleugerament amb la versió.
4. Selecciona l’àmbit i el perfil d’inspeccions; executa l’anàlisi.
5. Obri la finestra de resultats, navega fins a la línia i llig la regla.
6. Aplica la correcció només si entens el canvi.
7. Executa les proves i revisa **Git → Show Diff**.

La inspecció de projecte usa el perfil seleccionat i pot generar molts avisos. És útil començar pel codi que canviaràs, registrar el context i separar avisos d’estil de problemes amb impacte de fiabilitat o seguretat.

En VS Code, la vista **Problems** i les extensions de Java ofereixen una experiència semblant, però les regles i les opcions depenen de les extensions instal·lades. La idea transferible és anar de l’avís a la regla, de la regla al codi i del codi al diff.

## 2.3. Anàlisi estàtica i dinàmica

L’**anàlisi estàtica** inspecciona el codi, l’arbre de sintaxi o els seus patrons sense executar l’aplicació. És ràpida i pot alertar abans d’escriure una prova, però no pot observar una dada que no coneix ni garantir que tots els camins siguen correctes.

L’**anàlisi dinàmica** observa el programa mentre s’executa: una prova unitària, un depurador, un perfilador o un mesurament amb `System.nanoTime()` són exemples de tècniques dinàmiques amb objectius diferents. Pot confirmar què va passar amb unes dades concretes, però no cobreix camins que no s’han executat.

Els falsos positius són avisos que no representen un problema en l’abast concret. També hi ha falsos negatius: absència d’avisos no significa absència de defectes, vulnerabilitats o errors de requisits.

## 2.4. SonarQube for IDE

**SonarQube for IDE** és el nom actual de l’extensió que abans es coneixia com a SonarLint. Analitza codi mentre es treballa en l’IDE i mostra problemes amb explicació i, en alguns casos, una correcció ràpida. És una eina gratuïta i no obliga a desplegar un servidor SonarQube per a l’itinerari bàsic.

Hi ha dos modes que no s’han de confondre:

| Mode | Què aporta | Límit important |
| --- | --- | --- |
| Autònom (*standalone*) | Regles locals i resposta immediata en l’IDE. | El perfil pot no coincidir amb el del projecte remot. |
| Connectat (*connected mode*) | Vinculació amb SonarQube Server, Cloud o Community Build i configuració compartida quan l’equip la té. | Requereix un projecte remot, permisos i una connexió configurada. |

Per a DAWShop és suficient el mode autònom. Instal·la l’extensió des del Marketplace de l’IDE, obri el fitxer Java i espera que acabe l’anàlisi. En el panell de problemes, comprova la línia, la regla, la justificació i el suggeriment. Si el projecte està vinculat, revisa també l’àmbit i l’exclusió que venen de la configuració compartida.

Les categories poden aparéixer com **reliability**, **maintainability** i **security**. Són una manera d’ordenar l’impacte; no s’han d’interpretar com una equivalència perfecta amb totes les classificacions històriques de *bugs*, *vulnerabilities* i *code smells*.

### Avisos realistes i interpretació

Els avisos següents són exemples didàctics; la regla exacta i la disponibilitat depenen de la versió, el llenguatge i el perfil actiu:

```java
public double calc(double unitPrice, int quantity) {
    double unusedSubtotal = unitPrice * quantity;
    return unitPrice * quantity + unitPrice * quantity * 0.21;
}
```

- `unusedSubtotal` pot ser un avís de variable no utilitzada: el problema és clar i el canvi és local.
- La mateixa expressió repetida pot fer pensar en duplicació o en una oportunitat d’extraure una variable; cal comprovar que l’expressió no té efectes laterals.
- El literal `0.21` pot ser una oportunitat de documentar una regla de negoci, però convertir-lo en constant no resol per si sol un error funcional.

No afegim deliberadament un error al contracte per fer aparéixer un avís. Un analitzador és una ajuda per examinar el programa, no una excusa per deteriorar-lo.

## 2.5. Configurar l’analitzador amb criteri

La configuració pot afectar:

- **Regles actives:** quines famílies de problemes s’avaluen.
- **Severitat:** com es prioritza un avís quan la ferramenta ho permet.
- **Perfil d’inspeccions:** conjunt d’inspeccions de l’IDE aplicat a un àmbit.
- **Àmbit:** fitxer, mòdul, projecte o només fitxers modificats.
- **Exclusions:** directoris generats com `target/` poden excloure’s amb una raó; excloure `src/main/java` per reduir el nombre d’avisos és aparentar una millora.
- **Falsos positius:** es poden marcar o documentar segons la ferramenta, però no s’han d’amagar sense justificar-los.

Una demostració concreta amb les inspeccions d’IntelliJ és reproduïble sense servidor:

1. Executa **Inspect Code** sobre `OrderService.java` amb el perfil actual i registra el recompte per categoria.
2. Obri **Settings → Editor → Inspections** i localitza la inspecció concreta.
3. Canvia només la severitat o l’abast que vulgues estudiar; no desactives tot el perfil.
4. Torna a analitzar el mateix fitxer i compara el resultat.
5. Restaura la configuració o registra-la com una decisió compartida.

Si uses SonarQube for IDE en mode autònom i l’opció no permet editar una regla concreta, no inventes el control: explica aquesta limitació i usa el perfil d’inspeccions de l’IDE com a demostració addicional. Desactivar un avís canvia el que veus; no repara el programa.

## 2.6. De detectar a decidir

```mermaid
flowchart LR
    D[Detectar avís] --> I[Interpretar regla i context]
    I --> P[Prioritzar impacte i risc]
    P --> C[Corregir o justificar]
    C --> T[Executar proves]
    T --> R[Reanalitzar i revisar diff]
    R --> D
```

Una priorització raonable pregunta si l’avís pot canviar resultats, ocultar un defecte, introduir risc de seguretat o dificultar una modificació pròxima. El nombre d’avisos no és una nota de qualitat. Deu avisos trivials no necessàriament pesen més que un de crític.

## Síntesi

El formatador, el compilador, l’analitzador estàtic i les proves són complementaris. Les inspeccions de l’IDE permeten navegar i corregir, però cal revisar automàticament proposats i diff. SonarQube for IDE ajuda a detectar problemes en local; el mode connectat pot compartir configuració, però no és obligatori. Una configuració de qualitat ha de ser explicable, reproduïble i proporcional.

**CA coberts:** RA4.c, en revisar codi font amb inspeccions i analitzadors; RA4.d, en interpretar regles, perfils, severitats, àmbits i exclusions.

Per ampliar, consulta [Run inspections d’IntelliJ IDEA](https://www.jetbrains.com/help/idea/running-inspections.html), [Project analysis](https://www.jetbrains.com/help/idea/project-analysis.html) i la [documentació de SonarQube for IDE](https://docs.sonarsource.com/sonarqube-for-ide/).

[Bloc anterior: qualitat interna](01-qualitat-interna.md) · [Inici de la UP3](../up3-optimitzacio.md) · [Bloc següent: duplicació, funcions massa grans i noms](03-duplicacio-funcions-noms.md)
