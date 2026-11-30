---
hide:
  - navigation
---
# 3. Duplicació, funcions massa grans i noms poc clars

> **CA treballats:** RA4.a i RA4.e · **Sessions orientatives:** 5–6

## Context i objectius

En els blocs anteriors hem après a detectar símptomes. Ara connectarem cada *code smell* amb una refactorització concreta i amb una ferramenta de l’IDE. L’objectiu no és memoritzar patrons, sinó triar el canvi més menut que faça el codi més comprensible sense alterar el contracte.

En acabar hauràs de poder:

- distingir duplicació literal de duplicació de coneixement;
- reconéixer mètodes massa grans i noms que amaguen la intenció;
- explicar la intenció, la precaució i el resultat esperat de patrons habituals;
- aplicar Rename, Extract Method i Extract Variable o Constant des d’IntelliJ IDEA;
- mantindre la signatura pública calc mentre millores l’estructura interna de DAWShop.

## 3.1. Duplicació i responsabilitats

La duplicació més visible és literal:

~~~java
double totalA = subtotalA + subtotalA * 0.21;
double totalB = subtotalB + subtotalB * 0.21;
~~~

Però també hi ha **duplicació de coneixement**: la regla «aplicar IVA del 21 %» pot estar escrita amb formes diferents en mètodes que no semblen iguals. Si la taxa canvia, cal recordar tots els llocs. Abans de centralitzar, comprova que és la mateixa regla i no una coincidència casual. Dos bucles semblants poden treballar amb contractes diferents.

Una funció massa gran obliga a conservar molts contextos alhora. Separar el càlcul del descompte i el càlcul de l’IVA dona noms als passos i facilita localitzar una prova. La separació no ha de canviar l’ordre de les operacions ni repetir efectes laterals.

~~~java
// Abans: la regla està amagada en una expressió llarga
public double calc(double p, int q) {
    double x = p * q;
    if (x >= 100) {
        x = x - x * 0.10;
    }
    return x + x * 0.21;
}
~~~

~~~java
// Després: la seqüència explica el càlcul
public double calc(double unitPrice, int quantity) {
    double subtotal = unitPrice * quantity;
    double discountedSubtotal = applyDiscount(subtotal);
    return addVat(discountedSubtotal);
}
~~~

La forma completa apareix més avall. No canviem >= per >: el cas límit forma part del contracte.

## 3.2. Patrons de refactorització

Un patró de refactorització descriu una transformació estructural recurrent. No és un patró de disseny com Factory o Observer, i no és una garantia que la nova forma siga sempre millor.

### Rename

**Problema:** p, q o calc no comuniquen prou en un context de negoci. **Intenció:** donar un nom que descriga el paper de l’element i actualitzar les referències. IntelliJ pot trobar usos dins del projecte i mostrar una previsualització.

~~~java
// Abans
double calc(double p, int q) { ... }

// Després, si l'API pública és del projecte tancat
double calc(double unitPrice, int quantity) { ... }
~~~

Canviar el nom públic calc pot trencar clients externs. Si la signatura és una API, mantín calc i renomena només paràmetres o mètodes privats, o planifica una transició explícita.

### Extract Method / Extract Function

**Problema:** un bloc té una responsabilitat i un nom implícits. **Intenció:** moure’l a un mètode amb entrades i retorn clars.

~~~java
// Abans
if (subtotal >= 100.0) {
    subtotal = subtotal - subtotal * 0.10;
}

// Després
double discountedSubtotal = applyDiscount(subtotal);

private double applyDiscount(double subtotal) {
    if (subtotal >= DISCOUNT_THRESHOLD) {
        return subtotal - subtotal * DISCOUNT_RATE;
    }
    return subtotal;
}
~~~

Comprova que les variables que abans eren locals entren com a paràmetres o ixen com a retorn, i que els efectes laterals conserven l’ordre.

### Extract Variable

**Problema:** una expressió és difícil de llegir o es repeteix dins d’un mètode. **Intenció:** donar-li un nom local.

~~~java
double discountedSubtotal = applyDiscount(unitPrice * quantity);
return discountedSubtotal + discountedSubtotal * VAT_RATE;
~~~

No extraegues una expressió amb efectes laterals si això canvia quantes vegades o en quin moment s’avalua.

### Extract Constant

**Problema:** literals sense significat (100, 0.10, 0.21). **Intenció:** documentar una regla compartida.

~~~java
private static final double DISCOUNT_THRESHOLD = 100.0;
private static final double DISCOUNT_RATE = 0.10;
private static final double VAT_RATE = 0.21;
~~~

La constant no valida entrades ni resol l’arrodoniment monetari. Per a aplicacions reals caldria valorar BigDecimal i una política d’arredoniment; no es canvia el tipus de dada sota el nom de refactorització.

### Inline Variable

**Problema:** un intermediari no aporta nom ni reutilització. **Intenció:** substituir-lo per l’expressió original.

~~~java
double subtotal = unitPrice * quantity;
return subtotal;
~~~

Pot ser raonable convertir-ho en: return unitPrice * quantity; però no si subtotal ajuda a expressar el contracte o es necessita després. Inline és l’oposat d’Extract Variable, no una obligació de compactar.

### Replace Nested Conditional with Guard Clauses

**Problema:** condicionals imbricats fan conservar molts contextos. **Intenció:** acabar prompte en els casos que no poden continuar.

~~~java
// Abans
if (order != null) {
    if (order.isPaid()) {
        sendConfirmation(order);
    }
}

// Després
if (order == null || !order.isPaid()) {
    return;
}
sendConfirmation(order);
~~~

És segura només si no hi ha efectes laterals perduts i si la prioritat de les condicions és la mateixa. La mètrica pot no baixar; la intenció es fa més visible.

### Extract Class

**Problema:** una classe barreja càlcul de preus, notificacions i accés a dades. **Intenció:** separar responsabilitats quan hi ha una frontera comprensible.

~~~java
// Després, si l'abast ho justifica
final class DiscountPolicy {
    double apply(double subtotal) {
        return subtotal >= 100.0 ? subtotal * 0.90 : subtotal;
    }
}
~~~

Crear classes perquè sí augmenta navegació i dependències. En DAWShop només aporta valor si permet aïllar una política amb contracte clar.

### Encapsulate Field (ampliació)

**Problema:** un atribut públic permet canvis sense control. **Intenció:** fer-lo privat i exposar operacions o accessors adequats.

~~~java
// Abans
public double total;

// Després
private double total;

public double total() {
    return total;
}
~~~

No és una refactorització segura si clients externs depenen d’escriure directament el camp. El canvi d’API ha d’estar identificat i pactat.

| Patró | Símptoma | Precaució principal |
| --- | --- | --- |
| Rename | Nom ambigu | API pública i referències dinàmiques. |
| Extract Method | Bloc amb responsabilitat pròpia | Paràmetres, retorn i efectes. |
| Extract Variable | Expressió opaca | Moment i nombre d’avaluacions. |
| Extract Constant | Literal de negoci | No convertir una regla en decoració. |
| Inline Variable | Intermediari innecessari | No perdre una explicació útil. |
| Guard Clauses | Imbricació difícil | Conservar prioritats i retorns. |
| Extract Class | Responsabilitats barrejades | No crear abstracció prematura. |
| Encapsulate Field | Estat públic | Canvi de contracte per als clients. |

~~~mermaid
flowchart LR
    S[Smell observat] --> Q{Quin és el problema?}
    Q -->|Nom ambigu| R[Rename]
    Q -->|Bloc amb responsabilitat| M[Extract Method]
    Q -->|Expressió opaca| V[Extract Variable]
    Q -->|Literal de negoci| K[Extract Constant]
    Q -->|Responsabilitats separades| C[Extract Class]
    R --> E[Resultat esperat: intenció visible]
    M --> E
    V --> E
    K --> E
    C --> E
~~~

## 3.3. Aplicació integrada a IntelliJ IDEA

El recorregut principal és conceptualment el mateix encara que canvie la drecera:

1. Situa el cursor sobre el símbol o selecciona l’expressió.
2. Obri el menú **Refactor** i tria **Rename**, **Extract Method**, **Extract Variable** o **Extract Constant**.
3. Llig els paràmetres que l’IDE ha inferit i revisa l’abast.
4. Usa **Preview** quan el canvi afecte molts fitxers o una API.
5. Confirma la transformació.
6. Revisa el codi i el diff; després executa les proves.

La documentació actual d’IntelliJ IDEA ofereix aquestes operacions integrades. Les dreceres depenen del sistema i del keymap, per això el menú és la via principal. Una substitució manual és acceptable quan la transformació no està automatitzada, però s’ha d’anomenar manual i revisar tots els usos.

## 3.4. DAWShop després de les refactoritzacions

La versió completa manté la signatura pública calc, l’operador >=, el càlcul amb double i l’ordre «descompte abans d’IVA»:

~~~java
package edu.iesmre.up3.dawshop;

/** Calcula imports de comandes segons les regles didàctiques de DAWShop. */
public final class OrderService {
    private static final double DISCOUNT_THRESHOLD = 100.0;
    private static final double DISCOUNT_RATE = 0.10;
    private static final double VAT_RATE = 0.21;

    /**
     * Calcula l'import final aplicant el descompte abans de l'IVA.
     * Les entrades mostrades en la unitat són preus no negatius i quantitats positives.
     */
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
}
~~~

El benefici no és que hi haja menys línies. Ara es pot llegir la seqüència subtotal → applyDiscount → addVat, i cada regla té un lloc i un nom. El mètode calc continua tenint el mateix contracte públic; si l’API fora externa, conservar el nom és especialment important.

## Síntesi

La duplicació de coneixement és més important que la simple coincidència textual. Rename, Extract Method, Extract Variable i Extract Constant són el nucli perquè fan visibles noms i responsabilitats. Guard clauses, Extract Class i Encapsulate Field requereixen més judici perquè poden alterar flux, dependències o API.

**CA coberts:** RA4.a, en identificar patrons de refactorització usuals; RA4.e, en aplicar-los amb les operacions integrades de l’IDE i revisar-ne el resultat.

Per ampliar, consulta la [guia de refactorització de JetBrains](https://www.jetbrains.com/help/idea/refactoring-source-code.html) i el [catàleg de Fowler](https://refactoring.com/catalog/).

[Bloc anterior: formatació i analitzadors](02-formatacio-inspeccions-analitzadors.md) · [Inici de la UP3](../up3-optimitzacio.md) · [Bloc següent: refactorització segura i diff](04-refactoritzacio-segura-diff.md)
