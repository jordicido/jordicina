---
hide:
  - navigation
---

# 3.8. Qualitat i anàlisi estàtica del codi

> **CA relacionats:** RA4.c i RA4.d · **Temps de referència:** una sessió

## Qualitat externa i interna

La qualitat **externa** és el comportament observable: el resultat d’una comanda, una pantalla o un import. La qualitat **interna** descriu com està construït el codi: llegibilitat, noms, mantenibilitat, complexitat i duplicació.

Un *code smell* és un senyal que convida a investigar, no una prova automàtica d’error. De la mateixa manera, un projecte sense avisos no està garantit lliure de defectes.

| Ferramenta | Pregunta principal |
| --- | --- |
| Formatador | El codi segueix una disposició i un estil? |
| Inspecció | Hi ha un patró sospitós en el codi? |
| Analitzador estàtic | Quins riscos detectables hi ha sense executar? |
| Prova | El comportament coincideix amb un cas esperat? |
| Depurador | Què ocorre en una execució concreta? |

## Analitzador triat: inspeccions d’IntelliJ IDEA

Per a aquesta UP usem les inspeccions integrades d’IntelliJ IDEA. No depenem d’un servidor SonarQube ni d’un plugin de pagament. L’IDE analitza el codi obert i pot executar un informe sobre un fitxer, un directori o un àmbit.

Per executar una revisió completa:

1. Obri el projecte Maven de DAWShop.
2. Selecciona **Code → Analyze Code → Run Inspection by Name** si vols una regla concreta, o l’opció d’inspecció de l’àmbit del projecte.
3. Tria el perfil d’inspecció.
4. Consulta els avisos en la finestra de resultats i navega fins al codi.
5. Llig la descripció i la severitat abans d’aplicar una correcció.

La documentació de la versió actual d’IntelliJ IDEA també permet configurar les inspeccions en **Settings → Editor → Inspections**. Els noms exactes poden variar entre versions; comprova la descripció que mostra la teua instal·lació.

## Demostració: una alerta no és un defecte confirmat

Codi deliberadament millorable:

~~~java
public double calc(double unitPrice, int quantity) {
    double subtotal = unitPrice * quantity;
    double unusedLimit = 100.0;
    return subtotal * 1.21;
}
~~~

La inspecció de declaració no utilitzada pot assenyalar unusedLimit. La interpretació és:

1. l’eina detecta una variable assignada que no participa en el resultat;
2. la severitat indica prioritat de revisió, no una fallada de negoci;
3. llegim el context: pot ser un residu accidental o una dada reservada per a una millora;
4. en aquest cas, eliminar-la és segur perquè no forma part del càlcul;
5. tornem a analitzar i revisem el diff.

Després:

~~~java
public double calc(double unitPrice, int quantity) {
    double subtotal = unitPrice * quantity;
    return subtotal * 1.21;
}
~~~

No afirmem un nombre d’avisos ni adjuntem una captura que no s’haja obtingut. L’exemple és didàctic; l’eixida real depén de la versió de l’IDE, del perfil i del codi.

## RA4.d: configurar una regla

Una inspecció té, quan l’eina ho permet, una regla, un àmbit, un perfil i una severitat. En IntelliJ IDEA:

1. entra en **Settings → Editor → Inspections**;
2. busca la inspecció de declaració no utilitzada;
3. comprova si està activa en el perfil actual;
4. revisa o canvia la severitat, per exemple Warning, en un perfil de projecte;
5. aplica el perfil i torna a executar l’anàlisi;
6. interpreta el canvi sense desactivar avisos només per maquillar el resultat.

Les configuracions poden ser locals de l’IDE o exportables/compartibles segons la versió i la política del projecte. No inventes un nom de fitxer: si una configuració és compartida, usa l’opció **Share project inspection profile** o la que ofereix la instal·lació i revisa el diff abans de versionar-la. Les exclusions de codi generat, com target/, són diferents d’ocultar una alerta sobre codi propi.

Una decisió justificable té aquesta forma:

| Observació | Regla | Decisió | Evidència |
| --- | --- | --- | --- |
| Variable sense usos | Declaració no utilitzada | Eliminar residu | Diff i anàlisi posterior |
| Avís sobre codi generat | Àmbit del projecte | Excloure target/ | Configuració d’àmbit |
| Fals positiu documentat | Regla concreta | Suprimir amb justificació | Comentari i revisió |

## Anàlisi, proves i revisió humana

L’anàlisi estàtica no executa el programa. Una prova pot detectar que el resultat és incorrecte per a 50 × 2; una inspecció pot detectar que un nom és ambigu. El depurador observa una execució. Són evidències complementàries:

~~~mermaid
flowchart LR
    C[Codi font] --> A[Analitzador + regles]
    A --> W[Avisos i severitat]
    W --> H[Revisió humana]
    H --> D[Canvi justificat]
    D --> P[Proves i diff]
    P --> A
~~~

En una PR, una alerta no s’ha de copiar com a veredicte. Cal indicar què detecta, quin risc té, si es corregeix o es justifica i quina comprovació acompanya la decisió.

## Errors freqüents

- Confondre una inspecció amb una prova de comportament.
- Corregir tots els avisos automàticament sense llegir el context.
- Desactivar una regla perquè el comptador baixe.
- Analitzar target/ i tractar fitxers generats com si foren font.
- Usar una captura antiga com si fora el resultat de la versió actual de l’IDE.
- Dir que una inspecció ha comprovat rendiment: l’anàlisi no és un benchmark.

## Síntesi

RA4.c exigeix revisar el codi amb un analitzador; RA4.d exigeix entendre que les regles, perfils, àmbits i severitats es poden configurar. IntelliJ IDEA ofereix inspeccions integrades, però l’avís és una invitació a raonar. La decisió final connecta l’alerta amb el codi, el diff i les proves.

Per ampliar, consulta [Run inspections en IntelliJ IDEA](https://www.jetbrains.com/help/idea/running-inspections.html), [perfils d’inspecció](https://www.jetbrains.com/help/idea/inspections-settings.html) i [configuració de Git en IntelliJ](https://www.jetbrains.com/help/idea/settings-version-control-git.html).

[Apartat anterior: documentació amb Markdown i Javadoc](07-documentacio-markdown-javadoc.md) · [Apartat següent: refactorització del codi i proves](09-refactoritzacio-proves.md)
