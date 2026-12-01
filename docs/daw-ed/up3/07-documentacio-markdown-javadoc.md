---
hide:
  - navigation
---

# 3.7. Documentació amb Markdown i Javadoc

> **CA relacionat:** RA4.g · **Temps de referència:** dues sessions

## Documentar també és desenvolupar

Un projecte no és només el codi. La documentació permet que una persona nova entenga l’objectiu, prepare l’entorn, execute les proves i conega el contracte de les classes. Cal distingir:

- **documentació del projecte:** README, guies, decisions i instruccions;
- **documentació del codi:** Javadoc associat a classes, constructors i mètodes;
- **comentaris interns:** explicacions puntuals del perquè o d’una restricció.

Un comentari que tradueix el codi no ajuda:

~~~java
// Incrementa i en dos
counter = counter + 2;
~~~

Un comentari que explica la raó sí pot ajudar:

~~~java
// El lot de demostració reserva dues posicions perquè el format extern
// manté una capçalera i una fila de dades.
counter = counter + 2;
~~~

La documentació ha de canviar quan canvia el contracte. Un README desactualitzat és una incidència, no un ornament.

## Markdown: text font i representació

Markdown és un llenguatge de marques lleuger escrit com a text pla. El fitxer README.md és la font; GitHub o la previsualització de l’IDE el converteixen en una representació visual. Les taules i les caselles de verificació són extensions habituals de GitHub Flavored Markdown i poden variar en altres renderitzadors.

~~~markdown
# DAWShop

Projecte Java didàctic per calcular imports de comandes.

## Requisits

- JDK 17
- Maven 3.9 o superior

La prova ràpida és mvn -B test.

[Documentació de la classe](src/main/java/edu/iesmre/up3/dawshop/OrderService.java)

> No publiques credencials ni fitxers .env.

| Element | Funció |
| --- | --- |
| src/main | Codi de producció |
| src/test | Proves |
| pom.xml | Configuració Maven |

- [x] Proves documentades
- [ ] Workflow CI executat en un remot real
~~~

Elements essencials: capçaleres, paràgrafs, cursiva, negreta, llistes, enllaços absoluts i relatius, imatges amb text alternatiu, codi, taules i checklists. Usa rutes relatives perquè l’enllaç continue funcionant en una altra còpia. En una imatge:

~~~markdown
![Flux local i remot](docs/diagrames/git-local-remot.svg)
~~~

El text alternatiu descriu la informació per a qui no veu la imatge. En aquesta web preferim diagrames Mermaid o recursos locals; no depenem de captures externes.

## README complet i breu per a DAWShop

Aquesta versió és coherent amb el projecte existent. No promet executar una aplicació perquè l’exemple no té una classe main; documenta el que sí que es pot executar:

~~~markdown
# DAWShop

DAWShop és un exemple Java/Maven de l’UP3 per estudiar Git, documentació,
proves de regressió i refactorització. OrderService calcula un import final
amb una regla de descompte i IVA didàctics.

## Requisits

- JDK 17
- Maven 3.9 o superior

Comprova l’entorn amb java --version i mvn --version.

## Obtindre i provar el codi

En un repositori real, clona la URL que proporcione l’equip:

    git clone <URL_DEL_REPOSITORI>

Executa les proves:

    mvn -B test

L’exemple no inclou una classe main; per això no documentem una ordre
d’execució d’aplicació que no existix.

## Estructura

- src/main/java: classe OrderService.
- src/test/java: proves JUnit Jupiter.
- pom.xml: versió Java, dependència de proves i Surefire.
- target/: eixida generada, no es versiona.

## Regla de negoci

subtotal = preu unitari × quantitat

Si subtotal és com a mínim 100, s’aplica un descompte del 10 %. Després
s’aplica un IVA didàctic del 21 %. El projecte usa double només per a la
demostració.

## Contribució

Crea una branca curta, fes commits descriptius i obri una pull request.
Descriu què canvia, per què i com ho has verificat. No publiques contrasenyes,
tokens, claus ni fitxers .env.

Consulta la documentació de la classe:
src/main/java/edu/iesmre/up3/dawshop/OrderService.java
~~~

Les rutes són relatives a la carpeta on viuria el README. El marcador URL_DEL_REPOSITORI és intencionat: no inventem una URL pública.

## Javadoc: el contracte de la classe

Java diferencia comentaris de línia, comentaris de bloc i comentaris de documentació que comencen amb /** i acaben amb */. Javadoc transforma els comentaris de documentació en HTML navegable. La primera frase sol actuar com a resum. Les etiquetes habituals són:

- @param descriu un paràmetre;
- @return descriu el retorn, però no s’usa en un mètode void;
- @throws documenta una excepció que forma part del contracte;
- {@link ...} crea una referència a una classe o mètode;
- {@code ...} mostra codi curt.

El text ha de coincidir amb la implementació. No documentes una excepció que el mètode no llança ni afirmes que hi ha arredoniment si no existeix.

Fragment coherent amb OrderService:

~~~java
/**
 * Calcula imports segons les regles didàctiques de DAWShop.
 */
public final class OrderService {
    /**
     * Calcula l'import final aplicant el descompte abans de l'IVA.
     *
     * @param unitPrice preu unitari no negatiu en els casos del contracte
     * @param quantity quantitat positiva en els casos del contracte
     * @return import final amb IVA i sense arredoniment explícit
     */
    public double calc(double unitPrice, int quantity) {
        // La implementació completa és al projecte conductor.
        return 0.0;
    }
}
~~~

La versió executable és [OrderService.java](exemples/dawshop/src/main/java/edu/iesmre/up3/dawshop/OrderService.java). El fragment només explica l’estructura i no s’ha de copiar com si fora una implementació funcional.

## Generar Javadoc des de l’IDE

En IntelliJ IDEA:

1. Situa el cursor sobre la declaració i escriu /**.
2. Usa la compleció per generar l’esquelet de paràmetres i retorn.
3. Completa el contracte amb precondicions, regla i límits reals.
4. Consulta la documentació contextual per comprovar que les referències resolen.
5. Obri **Tools → Generate JavaDoc** o la ruta equivalent de la versió instal·lada.
6. Selecciona l’abast i un directori de sortida, per exemple target/site/apidocs.
7. Revisa el log i obri index.html només si la generació ha acabat correctament.

Si la versió de l’IDE no ofereix exactament el mateix diàleg, usa una execució Maven integrada o la terminal del projecte:

~~~bash
mvn javadoc:javadoc
~~~

La ruta d’eixida depén de la configuració i de la versió del plugin; confirma-la en el log. El contingut generat sota target/ normalment no es versiona. Sí que es versionen els comentaris, el pom.xml i la configuració que el projecte compartix.

## Javadoc, Markdown i revisió

~~~mermaid
flowchart LR
    R[README i guies] --> P[Persona que prepara el projecte]
    C[Codi Java + documentació] --> J[Generador Javadoc]
    J --> H[HTML navegable]
    P --> T[Execució i proves]
    H --> V[Contracte consultable]
    T --> Q[PR i revisió]
    V --> Q
~~~

Una descripció de PR també és documentació:

~~~markdown
## Motiu
OrderService tenia la regla de negoci només en el codi.

## Canvis
- Explicat el contracte en README.
- Afegit Javadoc a la classe i a calc.

## Verificacions
- Revisat el diff.
- Executat mvn -B test.
- Generada la documentació HTML des de l’IDE o Maven, si la configuració ho permet.

## Límits
No es canvia l’API ni es publica cap dada sensible.
~~~

## Síntesi

Markdown documenta el projecte i les converses de GitHub; Javadoc documenta el contracte de les classes. L’IDE pot generar esquelets, consultar referències i llançar la generació HTML, però la precisió del text és responsabilitat de qui programa. Les rutes relatives i l’exclusió de target/ mantenen el repositori portable.

Per ampliar, consulta la [especificació de GitHub Flavored Markdown](https://github.github.com/gfm/), la [guia de Javadoc d’Oracle](https://www.oracle.com/java/technologies/javase/javadoc-tool.html), [Javadocs en IntelliJ IDEA](https://www.jetbrains.com/help/idea/javadocs.html) i la [guia del plugin Javadoc de Maven](https://maven.apache.org/plugins/maven-javadoc-plugin/).

[Apartat anterior: integració contínua](06-integracio-continua.md) · [Apartat següent: qualitat i anàlisi estàtica](08-qualitat-analisi-estatica.md)
