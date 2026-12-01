---
hide:
  - navigation
---

# 3.9. Refactorització del codi i proves

> **CA relacionats:** RA4.a, RA4.b i RA4.e · **Temps de referència:** dues sessions

## Què és i què no és refactoritzar?

**Refactoritzar** és modificar l’estructura interna del codi sense canviar el comportament observable que el contracte promet. No és necessàriament corregir un error de negoci, afegir una funcionalitat, formatar tot el projecte o optimitzar el rendiment.

Extraure un mètode pot fer el codi més llegible, però no garanteix que la JVM l’execute més ràpid. Si una modificació canvia el llindar del descompte o l’ordre descompte–IVA, és un canvi de comportament, no una refactorització pura.

## Contracte de DAWShop

Per a les demostracions usem:

1. subtotal = preu unitari × quantitat;
2. descompte del 10 % si subtotal és igual o superior a 100;
3. IVA didàctic del 21 % sobre l’import després del descompte;
4. preus no negatius i quantitats positives.

L’ús de double simplifica la teoria i pot introduir particularitats de representació decimal. No és una recomanació per a facturació real; BigDecimal és una ampliació possible sense canviar el contracte d’aquest exemple.

| Preu unitari | Quantitat | Subtotal | Resultat esperat | Motiu |
| ---: | ---: | ---: | ---: | --- |
| 20 | 2 | 40 | 48,40 | Sense descompte |
| 99 | 1 | 99 | 119,79 | Just per davall del llindar |
| 50 | 2 | 100 | 108,90 | Al llindar, amb descompte |
| 60 | 2 | 120 | 130,68 | Per damunt del llindar |

## Patrons essencials

| Patró | Problema que resol | Prioritat |
| --- | --- | --- |
| Rename | Identificadors ambigus | Imprescindible |
| Extract Method | Mètodes llargs o lògica repetida | Imprescindible |
| Extract Variable | Expressions difícils de llegir | Imprescindible |
| Extract Constant | Números màgics i literals repetits | Imprescindible |
| Inline Variable | Intermediaris que no aporten claredat | Breu |
| Encapsulate Field | Accés directe als atributs | Ampliació POO |
| Extract Class | Massa responsabilitats | Ampliació |

No confongues patrons de refactorització amb patrons de disseny. El senyal, la transformació i el motiu són més importants que memoritzar els noms.

Codi inicial deliberadament millorable:

~~~java
public double calc(double p, int q) {
    double x = p * q;
    if (x >= 100) {
        x = x - x * 0.10;
    }
    return x + x * 0.21;
}
~~~

Problemes: p, q i x són ambigus; 100, 0.10 i 0.21 són literals sense nom; el mètode barreja subtotal, descompte i IVA.

Versió existent i funcional del projecte conductor:

~~~java
private static final double DISCOUNT_THRESHOLD = 100.0;
private static final double DISCOUNT_RATE = 0.10;
private static final double VAT_RATE = 0.21;

public double calc(double unitPrice, int quantity) {
    double subtotal = unitPrice * quantity;
    double discountedSubtotal = applyDiscount(subtotal);
    return addVat(discountedSubtotal);
}

private double applyDiscount(double subtotal) {
    if (subtotal >= DISCOUNT_THRESHOLD) {
        return subtotal - subtotal * DISCOUNT_RATE;
    }
    return subtotal;
}

private double addVat(double amount) {
    return amount + amount * VAT_RATE;
}
~~~

S’ha mantingut la signatura pública calc. Si un consumidor extern depén d’ella, canviar-la només per fer Rename trencaria l’API; és preferible renombrar paràmetres, mètodes privats i referències internes amb una operació conscient.

## Escriure proves abans de modificar

Una prova de regressió és una xarxa de seguretat: captura el comportament que volem conservar. En aquest apartat no fem un curs complet de proves; connectem JUnit Jupiter amb Maven i la CI de l’apartat 3.6.

La prova segueix Arrange–Act–Assert:

~~~java
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderServiceTest {
    private final OrderService service = new OrderService();

    @Test
    void appliesVatWithoutDiscount() {
        assertEquals(48.40, service.calc(20.0, 2), 0.000001);
    }

    @Test
    void appliesDiscountAtThreshold() {
        assertEquals(108.90, service.calc(50.0, 2), 0.000001);
    }
}
~~~

El tercer argument de assertEquals és la tolerància per a double. El projecte conductor ja inclou també els casos 99,99 i 120; la taula anterior usa 99 exactament per fer visible el límit.

Executa localment:

~~~bash
mvn -B test
~~~

o usa la finestra **Maven** i la finestra **Run** de IntelliJ IDEA. Les proves han d’estar escrites i passar abans de refactoritzar. Si el codi inicial falla el contracte, primer cal establir un estat base correcte i distingir la correcció d’error de la refactorització.

Passar aquestes proves no demostra l’absència de tots els errors: demostra que els casos seleccionats coincideixen amb els resultats esperats.

## Refactoritzar amb IntelliJ IDEA

Demostració completa:

1. Parteix d’una branca pròpia i un arbre net.
2. Revisa la implementació, les inspeccions i el contracte.
3. Escriu les proves de cas normal i de llindar.
4. Executa Maven test i confirma que l’estat base és correcte.
5. Fes un commit amb les proves: test: protect order total contract.
6. Situa el cursor sobre p o q i usa **Refactor → Rename** per donar noms comprensibles a paràmetres o a un mètode privat.
7. Selecciona el literal 100 i usa **Refactor → Extract → Constant**.
8. Selecciona el càlcul del descompte i usa **Refactor → Extract Method**.
9. Llig la previsualització o el diff i revisa totes les referències afectades.
10. Executa les mateixes proves després de cada canvi.
11. Documenta la decisió i confirma un commit: refactor: clarify order calculation.
12. En una PR, mostra el diff, la prova base i el check de CI.

Rename i Extract Method entenen símbols i referències Java; un Find/Replace global pot canviar textos que no són el símbol. Si la versió de l’IDE mostra una previsualització, usa-la. No afirmes que una transformació és automàtica si has editat manualment.

~~~mermaid
flowchart LR
    V[Proves verdes] --> R[Refactorització menuda]
    R --> T[Mateixes proves]
    T --> D[Revisar diff]
    D --> C[Commit]
    C --> T
    T --> P[PR i revisió]
~~~

## Seqüència d’extracció de mètode

~~~mermaid
sequenceDiagram
    participant Dev as Desenvolupador
    participant IDE as IntelliJ IDEA
    participant Code as OrderService
    participant Test as JUnit
    Dev->>IDE: Selecciona lògica del descompte
    IDE->>Code: Proposa applyDiscount
    Dev->>IDE: Revisa previsualització i referències
    IDE->>Code: Aplica l’extracció
    Dev->>Test: Executa mvn -B test
    Test-->>Dev: Mateix comportament o fallada a investigar
~~~

La comparativa abans/després ha de connectar problema, transformació, proves i justificació:

| Abans | Després | Evidència |
| --- | --- | --- |
| p, q, x | unitPrice, quantity, subtotal | Diff i revisió de símbols |
| 100, 0.10, 0.21 | Constants amb noms | Inspecció i lectura del contracte |
| Un mètode barrejat | applyDiscount i addVat | Proves verdes i diff |
| Cap explicació | Javadoc/README | Documentació revisada |

No inventes mètriques de complexitat o rendiment. Si mesures alguna cosa, indica la ferramenta, la configuració i el context. Una PR menuda és més fàcil de revisar que una reescriptura massiva.

## Connexió dels nou apartats

~~~mermaid
flowchart LR
    I[Issue] --> B[Branca]
    B --> C[Commits]
    C --> P[PR]
    P --> Q[Check CI]
    Q --> R[Revisió]
    R --> D[Documentació]
    D --> F[Diff de millora]
    F --> M[Merge i historial]
~~~

La unitat completa parteix d’un problema, crea una línia de treball, deixa commits, obri una PR, executa CI, rep una revisió, documenta el contracte i aplica una millora protegida per proves. No és una activitat independent: és un model mental de desenvolupament professional.

## Síntesi

RA4.a demana identificar patrons; RA4.b, elaborar proves abans del canvi; RA4.e, usar les ferramentes de refactorització de l’IDE. La seguretat ve de canvis menuts, proves de regressió, diff llegible, commits explicatius i revisió. El resultat desitjat és el mateix comportament amb una estructura més comprensible, no una afirmació de rendiment que no s’ha mesurat.

Per ampliar, consulta la [guia de refactorització d’IntelliJ IDEA](https://www.jetbrains.com/help/idea/refactoring-source-code.html), la [guia d’assertions de JUnit](https://docs.junit.org/current/api/org.junit.jupiter.api/org/junit/jupiter/api/Assertions.html), [Maven Surefire](https://maven.apache.org/surefire/maven-surefire-plugin/usage.html) i la [guia de Maven](https://maven.apache.org/guides/getting-started/).

[Apartat anterior: qualitat i anàlisi estàtica](08-qualitat-analisi-estatica.md) · [Tornar a la presentació de la UP3](../up3-optimitzacio.md)
