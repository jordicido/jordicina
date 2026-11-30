---
hide:
  - navigation
---
# 1. Qualitat interna, llegibilitat i complexitat

> **CA treballats:** RA4.a i introducció a RA4.f · **Sessions orientatives:** 1–2

## Context i objectius

Un programa pot donar el resultat esperat i, al mateix temps, ser difícil de llegir, provar o modificar. En aquesta primera part de la UP3 aprendrem a distingir el comportament que veu la persona usuària de la qualitat interna del codi. També començarem a registrar els canvis amb Git perquè cada millora puga explicar-se i revisar-se.

En acabar aquest bloc hauràs de poder:

- descriure diferències entre qualitat externa i interna;
- detectar noms ambigus, números màgics, duplicació i decisions massa imbricades;
- interpretar de manera introductòria la complexitat ciclomàtica i cognitiva;
- separar una refactorització d’un canvi funcional, una correcció d’errors o una optimització de rendiment;
- entendre el model bàsic de Git i fer un primer commit des de l’IDE.

El cas conductor és **DAWShop Legacy**, una petita aplicació Java que calcula l’import d’una comanda. Les regles de l’exemple són: subtotal igual a preu unitari per quantitat, descompte del 10 % quan el subtotal és igual o superior a 100 € i IVA del 21 %. Són regles didàctiques; no representen una política fiscal real.

## 1.1. Qualitat externa i qualitat interna

La **qualitat externa** es relaciona amb allò que es pot observar des de fora: el resultat d’una operació, el compliment d’un requisit, la fiabilitat, el temps de resposta o l’ús de memòria. Si DAWShop calcula 48,40 € per a una comanda de 20 € i dues unitats, està complint una part del contracte observable.

La **qualitat interna** descriu com està construït el programa: noms comprensibles, responsabilitats separades, dependències controlables, facilitat per a provar-lo i absència de complexitat innecessària. Aquesta qualitat no és decoració. Quan una segona persona ha de canviar el percentatge de descompte, el temps que tarda a entendre la regla és un cost real.

```mermaid
flowchart LR
    U[Persona usuària] --> E[Qualitat externa]
    E --> R[Resultats i comportament observable]
    C[Codi font] --> I[Qualitat interna]
    I --> M[Mantenibilitat i testabilitat]
    I --> E
```

Considerem aquestes dues versions:

```java
// Versió difícil d'interpretar
public double calc(double p, int q) {
    double x = p * q;
    if (x >= 100) {
        x = x - x * 0.10;
    }
    return x + x * 0.21;
}
```

```java
// Versió expressiva, amb el mateix contracte
private static final double DISCOUNT_THRESHOLD = 100.0;
private static final double DISCOUNT_RATE = 0.10;
private static final double VAT_RATE = 0.21;

public double calc(double unitPrice, int quantity) {
    double subtotal = unitPrice * quantity;
    if (subtotal >= DISCOUNT_THRESHOLD) {
        subtotal = subtotal - subtotal * DISCOUNT_RATE;
    }
    return subtotal + subtotal * VAT_RATE;
}
```

Amb `unitPrice = 50.0` i `quantity = 2`, totes dues implementacions retornen 108,90. La segona, però, fa visible què significa cada dada. Aquesta és una observació sobre mantenibilitat, no una prova que el programa siga correcte per a totes les entrades.

El codi es llig moltes més vegades de les que s’escriu: durant una revisió, una incidència, una refactorització, una incorporació a l’equip o una actualització de dependències. Per això l’ordre, els noms i les decisions visibles són part del producte.

## 1.2. Deute tècnic i decisions proporcionades

El **deute tècnic** és el cost futur d’una decisió que facilita una entrega actual però fa més car el canvi posterior. Copiar una regla ràpidament pot ajudar a lliurar una versió, però si el 21 % d’IVA apareix en quatre llocs, cada canvi exigirà buscar-los i comprovar que cap quede desactualitzat.

No tot el deute és un error i no tot el codi antic és dolent. Una decisió pot ser raonable si és explícita, limitada i registrada. El problema és acumular compromisos sense una raó ni una revisió. També refactoritzar té cost: consumeix temps, pot generar conflictes i pot introduir regressions si no hi ha contracte i proves suficients.

Una decisió proporcionada respon a tres preguntes:

1. Quin problema observable o de manteniment volem reduir?
2. Quina evidència indica que el problema existeix?
3. Quin és el canvi més menut que aporta valor sense ampliar l’abast?

Canviar tots els paquets d’un projecte perquè una classe té dos noms curts no és una resposta proporcionada. Renomenar un paràmetre local que confon la regla de negoci sí que pot ser-ho.

## 1.3. Llegibilitat i pràctiques útils

La llegibilitat no consisteix a complir una llista mecànica. Consisteix a reduir l’esforç que necessita una altra persona per construir un model mental del codi.

### Noms expressius i coherents

`p`, `q` i `x` poden ser adequats en una fórmula matemàtica molt local, però no expliquen la regla de negoci d’una comanda. `unitPrice`, `quantity` i `subtotal` indiquen el paper de cada valor. La coherència també importa: no convé anomenar `unitPrice` en un mètode i `pricePerUnit` en un altre si representen exactament el mateix concepte.

### Funcions amb una responsabilitat clara

Una funció és més fàcil de comprendre quan el seu nom pot resumir la seua feina i les seues entrades i eixides són clares. No hi ha una longitud màgica: una funció de quinze línies pot ser confusa i una de trenta pot ser directa. El senyal d’alerta és barrejar càlcul, persistència, missatges i decisions que es podrien raonar per separat.

### DRY, KISS i constants amb significat

**DRY** (*Don’t Repeat Yourself*) demana evitar repetir coneixement que després ha de canviar en conjunt. No vol dir eliminar qualsevol línia semblant. **KISS** (*Keep It Simple*) recorda que una solució senzilla i explicable sol ser millor que una abstracció prematura. Una constant com `VAT_RATE` documenta una decisió; tres capes de classes només per amagar `0.21` no aporten necessàriament valor.

La formatació —espais, salts i indentació— ajuda a veure l’estructura, però no canvia el comportament. Un canvi de formatació s’ha de distingir d’un canvi en la regla `>= 100`, que sí que pot alterar el resultat del cas límit.

## 1.4. Complexitat i *code smells*

La **complexitat ciclomàtica** estima quants camins independents de decisió hi ha en el flux. Amb un únic `if` simple, la convenció habitual dona 2: el camí en què la condició és falsa i el camí en què és certa. Amb dos `if` independents simples, dona 3. Les ferramentes poden aplicar convencions diferents i els operadors lògics compostos poden canviar el còmput.

La **complexitat cognitiva** intenta aproximar l’esforç de comprensió: imbricacions, salts de context i decisions difícils de seguir pesen més que una simple seqüència. Les dues mètriques són útils com a senyals, però no són equivalents ni substitueixen la lectura.

```java
// Dos nivells d'imbricació: el lector ha de conservar dos contextos
if (order != null) {
    if (order.isPaid()) {
        sendConfirmation(order);
    }
}
```

Una *guard clause* pot fer explícit el cas que acaba abans:

```java
if (order == null || !order.isPaid()) {
    return;
}
sendConfirmation(order);
```

Això pot millorar la lectura, però no garanteix que baixen totes les mètriques ni que el comportament siga idèntic si hi havia efectes laterals. Per això una refactorització necessita comprovacions.

Un **code smell** és un símptoma que justifica investigar: duplicació, mètode llarg, número màgic, paràmetres difícils d’interpretar, noms ambigus o responsabilitats barrejades. No és una prova automàtica de defecte.

| Situació | Què és | Primera resposta útil |
| --- | --- | --- |
| El descompte s’aplica per davall de 100 € | Defecte funcional | Confirmar contracte i escriure una prova que el reproduïsca. |
| `0.21` no explica què representa | *Code smell* | Valorar `Extract Constant` si aporta significat. |
| Una classe accepta dades sense autorització | Vulnerabilitat potencial | Analitzar l’abast i la política de seguretat. |
| Un fitxer usa espais irregulars | Problema de format | Aplicar el formatador i revisar el diff. |

Les línies de codi indiquen volum, no qualitat. Extraure un mètode pot augmentar el nombre total de línies i, alhora, reduir la dificultat de comprendre una regla.

## 1.5. Refactoritzar no és optimitzar-ho tot

Una **refactorització** canvia l’estructura interna sense modificar el comportament observable que forma part del contracte. Renomenar un paràmetre privat, extraure `applyDiscount` o convertir un literal en una constant poden ser refactoritzacions.

- **Correcció d’un error:** canvia el comportament perquè abans no complia el requisit. Canviar `>` a `>=` per corregir el cas de 100 € és una correcció, no una refactorització pura.
- **Nova funcionalitat:** afegeix una capacitat, com calcular costos d’enviament.
- **Optimització de rendiment:** busca menys temps o menys memòria i necessita mesuraments. Extraure un mètode no implica que la JVM execute més ràpid.

Anomenar correctament el canvi ajuda a revisar-lo. Si es presenta una correcció funcional com una refactorització, es pot perdre la discussió sobre el requisit que ha canviat.

## 1.6. Introducció a Git com a registre

Un arxiu com `projecte-final-v2-definitiu.zip` no explica quina línia va canviar, per què ni qui la va revisar. **Git** és un sistema distribuït de control de versions: cada repositori local manté una història de commits. **GitHub** és un servei que pot allotjar un repositori remot i oferir col·laboració; no és Git ni substitueix el repositori local.

El model bàsic és:

```mermaid
flowchart LR
    W[Working tree\nfitxers modificats] --> S[Staging area\ncanvis seleccionats]
    S --> C[Commit\ninstant coherent]
    C --> H[Historial local]
```

Un **commit** no puja automàticament el codi a Internet. Per compartir-lo caldrà un repositori remot i una operació `push`, que estudiarem al bloc 4.

### Primer commit des d’IntelliJ IDEA

En un projecte obert, activa Git si el directori encara no és un repositori i comprova el fitxer `.gitignore`. IntelliJ IDEA mostra els fitxers modificats en la finestra **Commit**. Selecciona només els fitxers que formen part de l’estat inicial, escriu un missatge com `chore: register DAWShop baseline` i confirma el commit. Després obri **Git → Show History** o el log equivalent per comprovar que el commit existeix.

`target/` i fitxers locals de l’IDE solen ser candidats a `.gitignore`, però no s’ha d’ignorar una configuració compartida només perquè prové de l’IDE. Ignorar un fitxer nou impedeix que aparega com a canvi no seguit; no elimina una versió que ja s’haja registrat. No guardes credencials, tokens ni dades personals en el repositori.

## Síntesi

La qualitat externa diu si el programa compleix el comportament observable; la interna fa sostenible el canvi. Els noms, les constants, la simplicitat i una complexitat raonable ajuden, però són indicadors que cal interpretar. Una refactorització no és una correcció ni una optimització automàtica. Git proporciona el registre que permet comparar i revisar cada pas.

**Comprova que pots explicar:** què diferencia un *smell* d’un defecte, per què `>= 100` és un cas de contracte i quina diferència hi ha entre fitxer modificat, *staging area* i commit.

Per ampliar, consulta la [documentació de Git](https://git-scm.com/doc), la [guia de refactorització d’IntelliJ IDEA](https://www.jetbrains.com/help/idea/refactoring-source-code.html) i el [catàleg de refactoritzacions](https://refactoring.com/catalog/).

[Inici de la UP3](../up3-optimitzacio.md) · [Bloc següent: formatació, inspeccions i analitzadors](02-formatacio-inspeccions-analitzadors.md)
