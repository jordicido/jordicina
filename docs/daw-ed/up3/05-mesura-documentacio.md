---
hide:
  - navigation
---
# 5. Mesura abans/després i documentació

> **CA treballats:** RA4.c, RA4.g i RA4.i · **Sessions orientatives:** 12–14

## Context i objectius

Una millora tècnica no es demostra només perquè el codi “sembla més net”. Cal comparar un abans i un després amb el mateix context: mateix conjunt de fitxers, mateixa configuració, casos equivalents i referències concretes de Git.

En acabar hauràs de poder:

- preparar una línia base i interpretar mètriques sense convertir-les en una nota automàtica;
- distingir rendiment mesurat de llegibilitat millorada;
- documentar classes i mètodes amb Javadoc i ferramentes de l’IDE;
- explicar la diferència entre CI, entrega contínua i desplegament continu;
- llegir i adaptar un workflow de GitHub Actions per a Maven.
  
## 5.1. Línia base i evidències

La **línia base** és el registre de l’estat abans d’intervindre. Inclou la versió de codi, el commit, la configuració de l’analitzador, els fitxers inclosos, els casos executats i els resultats. Sense línia base, una baixada d’avisos pot significar que s’ha exclòs un directori i no que el codi haja millorat.

Una comparació correcta conserva el context:

~~~mermaid
flowchart LR
    B[Commit abans] --> A[Mateixa ferramenta i configuració]
    A --> M[Mesures inicials]
    C[Commit després] --> D[Mateixa ferramenta i configuració]
    D --> N[Mesures finals]
    M --> X[Interpretació]
    N --> X
~~~

Indicadors que poden ajudar:

- avisos per categoria o regla;
- duplicació si la ferramenta la mesura;
- complexitat ciclomàtica i longitud de mètodes;
- nombre de proves executades, fallades i errors;
- usos afectats en el diff;
- observacions qualitatives sobre noms i responsabilitats.

Una mètrica és una dada. “La llegibilitat ha millorat” és una conclusió que cal justificar amb el canvi de noms, la seqüència del mètode i una revisió. Les línies totals poden augmentar en extraure mètodes; això no invalida la millora.

La taula següent és il·lustrativa, no un resultat mesurat del repositori:

| Indicador | Abans | Després | Interpretació |
| --- | --- | --- | --- |
| Proves de regressió correctes | 4/4 | 4/4 | Els casos comprovats conserven el resultat. |
| Números màgics en calc | 3 | 0 | Les regles tenen noms explícits. |
| Complexitat de calc | 2 | 1 | La decisió s’ha desplaçat a applyDiscount; no ha desaparegut. |
| Llegibilitat | Noms ambigus | Noms descriptius | La intenció es pot explicar amb menys context. |

Si executes una inspecció, registra el nom de la ferramenta, la versió, l’àmbit i la data. No compares la complexitat de dues ferramentes diferents com si usaren la mateixa definició.

## 5.2. Rendiment: una introducció curta

Optimitzar rendiment vol dir reduir temps d’execució, consum de memòria o cost d’una operació, i s’ha de demostrar amb mesures comparables. Canviar noms o extraure un mètode és una millora de mantenibilitat; no permet afirmar que la JVM serà més ràpida.

System.nanoTime() mesura temps transcorregut en un interval, però una execució única està afectada per l’escalfament de la JVM, el JIT, la càrrega del sistema, la mida de l’entrada i l’optimització. Un benchmark útil necessita repeticions i un context controlat. En aquesta UP no cal introduir JMH en profunditat ni presentar un percentatge inventat.

## 5.3. Documentació de classes amb l’IDE

Els comentaris expliquen una intenció local; **Javadoc** documenta una API Java amb una sintaxi que pot convertir-se en HTML; un README explica com usar el projecte; l’historial explica per què es va prendre una decisió. El codi expressa el què i el com, mentre que la documentació ha d’aportar contracte, restriccions i motius que no siguen obvis.

Un comentari que repeteix el codi aporta poc. Una precondició escrita en Javadoc tampoc significa que el programa la valide:

~~~java
/**
 * Calcula imports de comandes segons les regles de descompte i IVA.
 */
public final class OrderService {
    /**
     * Calcula l’import final aplicant el descompte abans de l’IVA.
     * El descompte s’aplica a partir d’un subtotal de 100 euros.
     *
     * @param unitPrice preu unitari no negatiu en els casos del contracte
     * @param quantity quantitat positiva en els casos del contracte
     * @return import final amb IVA i sense arredoniment explícit
     */
    public double calc(double unitPrice, int quantity) {
        // Implementació completa en el bloc 3 i en l'exemple Maven.
        return 0.0;
    }
}
~~~

Aquest fragment és deliberadament incomplet: no s’ha de copiar com si fora la implementació funcional. La versió executable és [OrderService.java](exemples/dawshop/src/main/java/edu/iesmre/up3/dawshop/OrderService.java).

Les etiquetes habituals són:

- @param per descriure una entrada;
- @return per descriure el valor retornat;
- @throws només quan una excepció forma part del contracte;
- {@code ...} per mostrar codi curt;
- {@link ...} per relacionar classes o mètodes.

### Generar i consultar Javadoc

En IntelliJ IDEA, situa el cursor sobre la declaració i comença un comentari amb /**; la compleció pot generar l’esquelet de paràmetres. Revisa el text, perquè l’IDE no coneix la intenció de negoci. Per generar HTML, usa l’opció de documentació del menú **Tools → Generate JavaDoc** o la ruta equivalent de la versió instal·lada. Selecciona l’abast, el nivell de visibilitat i el directori de sortida, que en un projecte Maven pot ser target/site/apidocs o el directori que indique el diàleg.

Com a alternativa reproduïble es pot usar el JDK:

~~~bash
javadoc -d target/apidocs \
  src/main/java/edu/iesmre/up3/dawshop/OrderService.java
~~~

L’entrada HTML és target/apidocs/index.html. Si el projecte ja té configurat el Maven Javadoc Plugin, també es pot executar el goal javadoc:javadoc; cal fixar la versió del plugin en el pom i consultar el log per confirmar la ruta. No s’ha de donar per generada una documentació si el procés ha fallat per una referència o una etiqueta incorrecta.

Un README tècnic ha de comunicar objectiu, requisits, com compilar i provar, estructura, decisions rellevants i enllaços a documentació. No és necessari convertir aquesta UP en un curs de Markdown.

## 5.4. Integració contínua

Dos desenvolupadors poden tindre proves verdes en local i crear una combinació que falla quan els canvis s’integren. La **integració contínua (CI)** és la pràctica d’integrar canvis sovint i verificar-los automàticament. GitHub Actions és una ferramenta que pot implementar CI; no és sinònim de CI.

Cal distingir:

- **CI:** construir i comprovar canvis integrats.
- **Entrega contínua:** deixar una versió preparada per a lliurar, habitualment amb una aprovació.
- **Desplegament continu:** publicar automàticament quan les comprovacions ho permeten.

Conceptes de GitHub Actions:

- **workflow:** fitxer YAML dins de .github/workflows;
- **event:** esdeveniment com push o pull_request;
- **job:** conjunt de passos que corre en un runner;
- **step:** una acció o una comanda;
- **runner:** màquina que executa el job;
- **artifact:** fitxer conservat com a resultat del workflow.

Una prova executada a l’IDE és local. Un check de PR és una comprovació automàtica en un servei remot. Una revisió humana és una decisió col·laborativa. Una pipeline verda només certifica els passos configurats.

## 5.5. Workflow Java amb Maven

El workflow següent és un exemple teòric per a un repositori amb pom.xml a l’arrel i proves Maven. La documentació oficial actual de GitHub mostra checkout v6 i setup-java v4; en el workflow de desplegament existent d’aquest repositori es manté checkout v5 perquè aquesta intervenció no modifica la configuració global.

~~~yaml
name: Java CI

on:
  push:
    branches: [main]
  pull_request:
    branches: [main]

permissions:
  contents: read

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - name: Obtindre el codi
        uses: actions/checkout@v6
      - name: Configurar Java
        uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: '25'
          cache: maven
      - name: Compilar i executar les proves
        run: mvn --batch-mode test
~~~

Lectura pas a pas:

1. push a main i pull_request cap a main activen el workflow. Un push a una branca sense PR no activa necessàriament aquest fitxer.
2. contents: read limita els permisos necessaris per llegir el repositori.
3. checkout descarrega el codi en el runner.
4. setup-java instal·la Temurin 25 i activa la memòria cau de Maven.
5. mvn test compila codi principal i de test i executa les proves configurades.
6. El check queda verd o fallit segons el procés. No es genera necessàriament un JAR final; verify o package serien una ampliació segons el POM.

Si pom.xml està en un subdirectori, usa working-directory o adapta la comanda. Si hi ha Maven Wrapper, es pot usar ./mvnw --batch-mode test. Una anàlisi local de SonarQube for IDE no és una anàlisi automàtica en CI: afegir-la requereix configurar una ferramenta específica i credencials, i queda fora del nucli d’aquesta UP.

~~~mermaid
flowchart LR
    P[Push o PR] --> R[Runner]
    R --> C[Checkout]
    C --> J[Configurar JDK]
    J --> T[Maven test]
    T --> Q{Correcte?}
    Q -- Sí --> G[Check verd i revisió]
    Q -- No --> F[Logs i correcció]
    F --> T
~~~

En la pestanya **Actions**, llig l’estat del workflow, obri el job i entra en el step que ha fallat. Una regressió de >= 100 a > 100 ha de fallar en el cas límit 50 × 2. El commit corrector genera una nova execució; no s’elimina la prova correcta per obtenir un check verd. Exigir checks abans del merge necessita regles de protecció o rulesets amb permisos i pla compatibles; una pipeline sola no impedeix automàticament un merge.

## Síntesi

Mesurar vol dir comparar amb el mateix context i explicar què pot i què no pot demostrar cada indicador. Javadoc comunica contractes i IntelliJ ajuda a generar i consultar documentació. CI integra proves automàtiques en el repositori, però no substitueix la revisió humana ni garanteix una qualitat que no s’haja configurat.

**CA coberts:** RA4.c, lectura d’avisos i mesures; RA4.g, documentació de classes amb Javadoc i IDE; RA4.i, workflow de CI amb Maven i GitHub Actions. També es reforcen RA4.b i RA4.e.

Per ampliar, consulta [Building and testing Java with Maven](https://docs.github.com/en/actions/tutorials/build-and-test-code/java-with-maven), [Javadocs d’IntelliJ IDEA](https://www.jetbrains.com/help/idea/javadocs.html), la [documentació de GitHub Actions](https://docs.github.com/en/actions) i la [guia de JUnit](https://docs.junit.org/).

[Bloc anterior: refactorització segura](04-refactoritzacio-segura-diff.md) · [Inici de la UP3](../up3-optimitzacio.md) · [Bloc següent: informe i defensa](06-lliurament-defensa.md)
