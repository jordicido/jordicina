---
hide:
  - navigation
---
# UP4.3. Documentació del projecte

**Criteris d'avaluació: CE6.c i CE6.d**

## 1. Formats de documentació

La mateixa aplicació pot necessitar documents diferents segons el públic i l'objectiu. El format condiciona la manera de consultar, distribuir, editar i mantindre la informació.

### 1.1. Formats de text i codi

- **Markdown (`.md`):** format de text pla, llegible i fàcil de versionar. Molt utilitzat en GitHub, GitLab i generadors de webs de documentació.
- **reStructuredText (`.rst`):** llenguatge de marcatge amb possibilitats avançades, habitual en l'ecosistema Python i Sphinx.
- **Comentaris Javadoc, Doxygen i JSDoc:** sintaxi específica que permet generar documentació a partir del codi; no són formats d'eixida equivalents a un PDF o HTML.

### 1.2. Formats web i interactius

- **HTML:** es consulta des d'un navegador i permet incorporar enllaços, exemples, vídeos i recursos interactius.
- **GitBook, MkDocs i Sphinx:** generen o gestionen documentació web estructurada a partir de fitxers de text i altres fonts. Poden facilitar la navegació i la cerca.

### 1.3. Documents estandarditzats

- **PDF:** conserva la maquetació i és adequat per a distribució, consulta sense connexió i lliuraments formals.
- **DOC/DOCX:** format editable útil per a manuals, plantilles i documents que es revisen en ferramentes ofimàtiques.

### 1.4. Presentacions i visualització

- **PPT/PPTX i ODP:** diapositives per a formació, explicacions i presentacions de producte.
- **UML i diagrames de flux:** representen estructures, processos i dependències. Es poden integrar com a imatges PNG/JPG, SVG o elements HTML.

### 1.5. Selecció segons el destinatari

| Destinatari | Formats adequats | Motiu |
| --- | --- | --- |
| Usuaris finals | PDF, HTML, DOCX | Manuals clars i accessibles, amb possibilitat de consulta sense connexió en formats descarregables. |
| Desenvolupadors | Markdown, HTML, PHPDoc i altres comentaris estructurats | Facilitat d'actualització junt amb el codi. |
| Suport tècnic i clients | Web de documentació, HTML, GitBook | Navegació i cerca de procediments concrets. |
| Formació | Presentacions, diagrames, guies PDF | Representació visual i explicacions progressives. |

## 2. Ferramentes col·laboratives

| Tipus | Exemples | Característiques |
| --- | --- | --- |
| Control de versions | Git amb GitHub, GitLab o Bitbucket | Historial, comparació de canvis, revisió i treball amb branques. |
| Edició simultània en el núvol | Google Drive, Microsoft 365, Notion | Diverses persones poden editar i comentar documents compartits. |
| Documentació estructurada | Confluence, Notion | Pàgines jeràrquiques, enllaços interns i gestió del coneixement. |
| Wikis de repositori | GitHub, GitLab | Espais de documentació col·laborativa associats al projecte. |

Una documentació versionada amb el codi permet relacionar un canvi funcional amb l'actualització de la guia corresponent. Una ferramenta d'edició simultània pot ser preferible quan el document s'elabora en equip amb persones no tècniques.

## 3. Markdown

Markdown és un llenguatge de marcatge lleuger. A diferència d'un editor WYSIWYG (What You See Is What You Get), el format s'indica amb símbols dins d'un fitxer de text pla. Un visor interpreta estos símbols i mostra el resultat.

| Element | Sintaxi |
| --- | --- |
| Títols | `# Títol`, `## Apartat`, `### Subapartat` |
| Negreta | `**text**` |
| Cursiva | `*text*` |
| Llista | `- Element` o `1. Element` |
| Enllaç | `[Text](https://example.com)` |
| Imatge | `![Text alternatiu](imatge.png)` |
| Codi en línia | `` `git status` `` |
| Bloc de codi | Tres accents greus al principi i al final; es pot indicar el llenguatge. |
| Citació | `> Text citat` |
| Taula | Columnes separades amb el símbol de barra vertical i fila de capçalera amb guions. |

Les taules i altres extensions no formen part de totes les variants de Markdown; cal comprovar el suport del visor.

Exemple de documentació d'un projecte:

````markdown
# Calculadora web

Aplicació PHP per a fer operacions bàsiques.

## Requisits

- PHP 8 o superior, segons el projecte.
- Git.

## Instal·lació i execució local

```bash
php -S localhost:8000 -t public
```

Obri <http://localhost:8000> en el navegador.

## Funcionalitats

- Suma i resta.
- Validació de dades.

## Documentació tècnica

Consulta la carpeta `docs/`.
````

L'exemple d'execució pressuposa que el projecte té un directori `public/`; el servidor integrat de PHP és per a desenvolupament, no per a producció.

## 4. Markdown amb Visual Studio Code

1. Obri la carpeta del projecte en VS Code.
2. Crea `documentacio.md` i escriu el contingut amb Markdown.
3. Selecciona **Open Preview to the Side** per a visualitzar el resultat al costat del text (també disponible a la paleta de comandaments).
4. Revisa encapçalaments, taules, blocs de codi i enllaços.
5. Si necessites HTML o PDF, instal·la una extensió com **Markdown PDF**, obri la paleta de comandaments i busca l'opció d'exportació corresponent.

Conserva el fitxer Markdown original perquè siga possible editar-lo i versionar-lo.

## 5. Markdown amb GitHub

1. Crea o obri un repositori.
2. Crea un fitxer `documentacio.md` o el `README.md` del projecte.
3. Escriu la documentació amb la sintaxi Markdown.
4. Utilitza **Preview** en l'editor web per comprovar el resultat.
5. Confirma els canvis. En un projecte col·laboratiu, és preferible treballar en una branca i proposar una pull request perquè una altra persona revise la documentació.

GitHub renderitza els fitxers Markdown. El `README.md` de l'arrel és habitualment la presentació inicial del repositori.

## 6. LaTeX i Overleaf

LaTeX és un sistema de composició tipogràfica que permet elaborar documents estructurats, especialment adequats quan es requerix un format acurat. El fitxer `.tex` conté text i comandaments; un motor TeX els processa i genera un PDF.

**Overleaf** oferix un entorn web per editar, compilar, previsualitzar i compartir projectes LaTeX. No requerix instal·lar localment una distribució TeX i facilita l'edició col·laborativa.

Procediment:

1. Accedix a Overleaf i crea un projecte en blanc.
2. Crea o edita el fitxer principal, per exemple `documentacio.tex`, i selecciona'l com a document principal si és necessari.
3. Escriu el contingut LaTeX i compila'l.
4. Comprova la previsualització del PDF i corregix errors.
5. Comparteix el projecte amb altres persones amb l'opció **Share**, assignant els permisos adequats.
6. Descarrega el PDF final.

```latex
\documentclass{article}
\usepackage[utf8]{inputenc}
\title{Documentació del projecte}
\author{Equip DAW}
\begin{document}
\maketitle
\section{Introducció}
Descripció de l'aplicació web.
\section{Instal·lació}
Instruccions per a executar el projecte.
\end{document}
```


[Anterior: UP4.2](02-documentacio-php.md) · [Següent: UP4.4](04-control-versions-git.md)
