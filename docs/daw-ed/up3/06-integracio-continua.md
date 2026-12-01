---
hide:
  - navigation
---

# 3.6. Integració contínua amb GitHub Actions

> **CA relacionat:** RA4.i · **Temps de referència:** una sessió

## Del «funciona en el meu ordinador» a una comprovació repetible

Dues persones poden tindre proves verdes en local i crear una combinació que falla quan els canvis s’integren. La **integració contínua (CI)** és la pràctica d’integrar canvis amb freqüència i executar comprovacions automatitzades en un entorn conegut.

- **CI:** construir i comprovar canvis integrats.
- **Entrega contínua:** deixar una versió preparada per a lliurar, habitualment amb una aprovació.
- **Desplegament continu:** publicar automàticament quan les comprovacions ho permeten.

Aquesta UP tracta CI; no és un curs de CD ni de desplegament.

## Conceptes mínims de GitHub Actions

Un workflow és un fitxer YAML dins de .github/workflows. Quan ocorre un **event** com push o pull_request, GitHub inicia un o més **jobs**. Cada job corre en un **runner** i conté **steps**: accions reutilitzables o comandes de terminal. El resultat del job apareix com un check en la PR.

~~~mermaid
flowchart LR
    P[Push o PR] --> E[Event]
    E --> J[Job]
    J --> R[Runner]
    R --> S[Steps]
    S --> C[Check verd o fallit]
~~~

El runner obté una còpia del repositori. No és l’ordinador de l’alumne i no hereta automàticament la seua configuració, fitxers locals o credencials.

## Workflow mínim de DAWShop

El POM de l’exemple conductor usa Java 17, JUnit Jupiter i Maven. El fitxer que es guardaria en .github/workflows/ci.yml és:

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
        uses: actions/checkout@v7
      - name: Configurar Java
        uses: actions/setup-java@v6
        with:
          distribution: temurin
          java-version: '17'
      - name: Executar proves Maven
        run: mvn -B test
~~~

Les versions majors checkout@v7 i setup-java@v6 corresponen a les versions estables indicades en la documentació oficial consultada en aquesta regeneració. Les versions evolucionen: abans d’usar el workflow en un remot real, revisa les fonts oficials enllaçades i fixa versions segons la política del projecte.

Lectura línia a línia:

1. push a main i una PR amb base main activen el workflow.
2. permissions: contents: read dona només el permís necessari per llegir el repositori.
3. checkout descarrega el commit que GitHub ha seleccionat per a l’event.
4. setup-java prepara Temurin 17 i estableix JAVA_HOME.
5. mvn -B test executa Maven sense interaccions, compila les classes i corre les proves configurades per Surefire.
6. El check és verd si totes les ordres acaben correctament i fallit si una ordre retorna error.

No calen secrets ni permisos d’escriptura per compilar i provar DAWShop. Evita pull_request_target en aquest exemple.

## Què passa en una execució correcta?

~~~mermaid
flowchart LR
    P[Push o PR] --> R[Runner]
    R --> C[Checkout]
    C --> J[Configurar JDK 17]
    J --> M[Maven test]
    M --> T{Proves correctes?}
    T -- Sí --> G[Check verd]
    T -- No --> F[Logs i correcció]
    F --> M
    G --> V[Revisió humana i decisió]
~~~

En GitHub, obri la pestanya **Actions**, selecciona el workflow i després el job. Cada step mostra log. En una PR, el check també apareix al resum i prop del botó de merge.

## Escenari de fallada i correcció

Una forma didàctica de veure el check roig és canviar temporalment un valor esperat d’una prova de DAWShop o introduir una regressió en la condició del descompte. El runner hauria de mostrar la prova fallida i marcar el job com a roig. L’objectiu no és ocultar la prova ni fer que passe artificialment:

1. llegir el nom de la prova i el valor esperat/obtingut;
2. localitzar el canvi que explica la regressió;
3. corregir el codi o la prova segons el contracte;
4. executar localment mvn -B test;
5. publicar un nou commit a la mateixa branca;
6. llegir la nova execució de la PR.

Si no hi ha un remot de demostració, aquesta eixida és **esquemàtica**. No s’ha d’afirmar que el workflow s’ha executat en GitHub si només s’ha escrit el YAML o s’ha validat la comanda local.

## Límits de la CI

Un check verd només demostra que han passat els steps configurats. No certifica que no hi haja errors de negoci, que el diff siga comprensible o que la revisió humana no detecte un risc. Cobertura, matrius, cache avançada, artefactes, quality gates i desplegament són ampliacions, no requisits del flux mínim.

La protecció de branques pot exigir checks abans del merge si el pla i els permisos ho permeten. GitHub Actions no bloqueja per si sol totes les integracions.

## Síntesi

CI trasllada les mateixes comprovacions de Maven a un runner reproduïble. Un workflow té events, jobs i steps; un push o una PR pot generar un check verd o fallit. La lectura dels logs és part del coneixement tècnic, i la revisió humana continua sent necessària.

Per ampliar, consulta [Building and testing Java with Maven](https://docs.github.com/en/actions/tutorials/build-and-test-code/java-with-maven), la [sintaxi de workflows](https://docs.github.com/en/actions/writing-workflows/workflow-syntax-for-github-actions), [actions/checkout](https://github.com/actions/checkout) i [actions/setup-java](https://github.com/actions/setup-java).

[Apartat anterior: desenvolupament col·laboratiu](05-desenvolupament-collaboratiu.md) · [Apartat següent: documentació amb Markdown i Javadoc](07-documentacio-markdown-javadoc.md)
