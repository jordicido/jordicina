---
hide:
  - navigation
---
# UP4.1. Ferramentes per a generar documentació

**Criteri d'avaluació: CE6.a**

## 1. Generadors de documentació

Un generador de documentació és una ferramenta que transforma informació del projecte en documentació tècnica organitzada. Pot obtindre informació del codi font, dels comentaris, de fitxers de text o, segons la ferramenta, d'altres artefactes, fins i tot binaris.

La documentació generada facilita el manteniment, la incorporació de nous desenvolupadors i l'escalabilitat dels projectes. L'automatització reduïx el treball repetitiu, però no garantix que les explicacions siguen correctes: els comentaris i els documents d'origen també s'han de mantindre.

## 2. Tipus de ferramentes

### 2.1. Generadors automàtics a partir del codi font

Analitzen l'estructura del programari i els comentaris amb un format determinat. Poden produir pàgines HTML, referències d'API o altres formats segons les seues possibilitats.

| Ferramenta | Llenguatge o entorn habitual | Utilitat |
| --- | --- | --- |
| Javadoc | Java | Genera referències de classes, mètodes, paràmetres i altres elements Java. |
| Sphinx | Python | Crea documentació tècnica a partir de text i, amb extensions, del codi Python; permet eixides HTML i LaTeX. |
| Doxygen | C/C++ i altres llenguatges | Genera referències tècniques i pot incorporar gràfics de relacions i diagrames. |
| phpDocumentor | PHP | Analitza el codi PHP i els comentaris PHPDoc per generar documentació. |
| JSDoc | JavaScript | Genera documentació a partir de comentaris estructurats en JavaScript. |

JSDoc apareix també entre les ferramentes de l'apartat de formats dels materials originals.

### 2.2. Sistemes de documentació col·laborativa

Permeten elaborar, consultar i organitzar informació de manera compartida. Són adequats per a decisions tècniques, notes, manuals i procediments interns.

- **Confluence:** organitza contingut en espais i pàgines i facilita la gestió del coneixement del projecte.
- **Notion:** facilita la creació de documents i pàgines compartides, amb edició col·laborativa.

### 2.3. Plataformes basades en Markdown

Ferramentes com **MkDocs** o **GitBook** permeten convertir documents Markdown en webs estructurades amb navegació i, segons la plataforma, cerca i altres funcionalitats. Resulten especialment útils si la documentació està vinculada a un repositori Git.

```text
Fitxers Markdown + configuració + recursos
                  |
                  v
         Generador de documentació
                  |
                  v
        Web HTML de documentació
```

## 3. Criteris per a seleccionar una ferramenta

No hi ha una ferramenta universal. Cal valorar el llenguatge de programació, la grandària de l'equip, els destinataris i els requisits del projecte.

| Criteri | Pregunta que ens hem de fer |
| --- | --- |
| Compatibilitat | Entén el llenguatge i l'estructura del nostre codi? |
| Facilitat d'ús | L'equip pot escriure i mantindre la documentació fàcilment? |
| Personalització | Podem adaptar-ne el disseny i l'organització? |
| Formats d'eixida | Permet obtindre HTML, PDF o els formats requerits? |
| Col·laboració | Diverses persones poden proposar, revisar o editar canvis? |
| Integració | Es pot incorporar a Git o a un procés d'integració contínua? |

Per exemple, un projecte PHP pot utilitzar phpDocumentor per a la referència de funcions i classes i MkDocs per a les guies d'instal·lació i ús. Les dos ferramentes resolen necessitats diferents i es poden complementar.


[Índex de la UP6](index.md) · [Següent: UP4.2](02-documentacio-php.md)
