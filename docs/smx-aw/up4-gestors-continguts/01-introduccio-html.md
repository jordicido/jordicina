---
hide:
  - navigation
---

# UP4.1. Introducció a HTML: l'estructura d'una pàgina web

**Finalitat:** comprendre què interpreta el navegador i crear una primera pàgina sense un editor visual. Aquest bloc prepara la personalització que després farem en WordPress.

## 1.1. Què ocorre quan obrim una web?

Quan escrivim una adreça en un navegador, aquest sol·licita recursos a un servidor mitjançant HTTP o HTTPS. El servidor respon amb documents i altres recursos. El navegador interpreta el **HTML** i el **CSS** i representa visualment la pàgina. Si hi ha JavaScript, també pot executar-lo.

Habitualment el navegador rep primer el document HTML i, quan troba referències a altres fitxers, sol·licita també aquests recursos (fulles d'estils, imatges, etc.).

```mermaid
sequenceDiagram
    participant U as Usuari
    participant N as Navegador
    participant S as Servidor web
    U->>N: Escriu una URL
    N->>S: Petició HTTP GET
    S-->>N: Document HTML
    N->>S: Peticions de CSS i imatges
    S-->>N: Recursos sol·licitats
    N-->>U: Mostra la pàgina
```

- **HTML (HyperText Markup Language):** descriu l'estructura i el significat del contingut.
- **CSS (Cascading Style Sheets):** defineix la presentació: colors, espais i distribució.
- **JavaScript:** permet afegir comportament i interactivitat; no el programarem en aquesta UP.

!!! example "Una analogia útil"
    En una casa, HTML seria l'estructura i la distribució de les habitacions; CSS, els colors i l'aspecte de cada espai. No són llenguatges amb la mateixa funció.

## 1.2. Preparació de l'entorn

Per a la primera pàgina necessitem un editor com **Visual Studio Code** i un navegador. Crea una carpeta `byteacademy-html` amb aquesta estructura:

```text
byteacademy-html/
├── index.html
├── css/
│   └── estils.css
└── img/
    └── (les teues imatges)
```

Un document `index.html` pot obrir-se directament amb el navegador. Més avant utilitzarem un servidor perquè les aplicacions web dinàmiques necessiten un entorn d'execució al servidor.

Per a treballar en local:

1. Obri la carpeta completa del projecte amb Visual Studio Code.
2. Edita `index.html` i guarda els canvis (`Ctrl+S`).
3. Obri el fitxer al navegador i actualitza la pàgina (`Ctrl+R`) després de cada modificació.

En l'A4.1 ja disposaràs d'un projecte inicial amb aquesta organització. No cal crear-lo de nou: obri la carpeta que has descomprimit.

!!! tip "Treballa sempre dins del projecte"
    Guarda les imatges dins de `img/` i mantín els noms de les carpetes. Si copies la carpeta a un altre ordinador, la pàgina ha de continuar funcionant. No utilitzes rutes com `C:\Users\Alumne\Downloads\foto.jpg`.

## 1.3. Estructura mínima d'un document HTML

```html
<!DOCTYPE html>
<html lang="ca">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>ByteAcademy | Formació en informàtica</title>
    <link rel="stylesheet" href="css/estils.css">
</head>
<body>
    <h1>Benvinguts a ByteAcademy</h1>
    <p>Formació tecnològica per a tots els nivells.</p>
</body>
</html>
```

**Què significa cada element?**

| Element | Funció |
|---|---|
| `<!DOCTYPE html>` | Indica que utilitzem HTML modern. |
| `<html lang="ca">` | Element arrel i idioma del document. |
| `<head>` | Metadades i referències, no el contingut principal visible. |
| `<meta charset="UTF-8">` | Codificació de caràcters. |
| `<meta name="viewport" ...>` | Ajuda a mostrar correctament la pàgina en mòbils. |
| `<title>` | Títol de la pestanya del navegador. |
| `<link rel="stylesheet">` | Connecta la fulla d'estils externa. L'atribut `href` n'indica la ruta. |
| `<body>` | Contingut que es representa en la pàgina. |

!!! note "El títol de la pestanya i el títol visible"
    `<title>` es troba dins de `head` i identifica el document en la pestanya del navegador. `<h1>` es troba dins de `body` i és el títol principal que l'usuari llig a la pàgina. Canviar-ne un no modifica automàticament l'altre.

### Etiquetes, elements i atributs

Un element HTML habitual està format per una etiqueta d'obertura, el contingut i una etiqueta de tancament. Els **atributs** proporcionen informació addicional o configuren el comportament de l'element. S'escriuen dins de l'etiqueta d'obertura.

```html
<a href="cursos.html">Consulta els cursos</a>
```

```text
<a href="cursos.html">  Consulta els cursos  </a>
└─ Obertura ─────────┘  └── Contingut ────┘  └ Tancament
   href="cursos.html"
   └─ atribut i valor
```

En l'exemple, `a` és el nom de l'etiqueta, `href` és l'atribut i `cursos.html` és el seu valor. Podem posar diversos atributs en una mateixa etiqueta, separats per espais. Alguns atributs, com `required`, són booleans: la seua presència activa una característica.

Alguns elements, com `<img>`, `<meta>`, `<link>`, `<br>` o `<input>`, no tenen contingut intern ni etiqueta de tancament. Es coneixen com a elements buits.

### Imbricació i jerarquia

Els elements poden contindre altres elements. Quan un element està dins d'un altre, cal tancar primer el que s'ha obert en últim lloc.

```html
<!-- Correcte -->
<p>Aprén <strong>informàtica</strong> amb nosaltres.</p>

<!-- Incorrecte: les etiquetes es creuen -->
<p>Aprén <strong>informàtica</p></strong>
```

La indentació (espais al principi de cada línia) ens ajuda a veure quins elements estan dins d'altres. El navegador interpreta la jerarquia a partir de les etiquetes, no de la indentació.

```mermaid
flowchart TD
    H[html] --> HE[head]
    H --> B[body]
    HE --> T[title]
    HE --> L[link]
    B --> H1[h1]
    B --> P[p]
    P --> ST[strong]
```

Aquesta estructura en forma d'arbre és una representació simplificada del **DOM** (Document Object Model), el model del document que crea el navegador quan interpreta el HTML.

Els comentaris HTML (`<!-- comentari -->`) servixen per a deixar anotacions en el codi sense mostrar-les en la pàgina. No s'han d'utilitzar per a guardar contrasenyes o dades privades, perquè es poden consultar en el codi font.

## 1.4. Etiquetes bàsiques de contingut

### Títols i paràgrafs

```html
<h1>Els nostres cursos</h1>
<h2>Programació</h2>
<p>Aprén a crear les teues primeres aplicacions.</p>
<h2>Sistemes</h2>
<p>Descobreix com funcionen els ordinadors i les xarxes.</p>
```

`h1` identifica el títol principal, i `h2`–`h6` representen nivells inferiors. **No triem un `h3` perquè el text aparega més menut**, sinó per la jerarquia del contingut: la grandària es controla amb CSS.

Una pàgina senzilla hauria de tindre un títol principal `h1`, els títols dels apartats en `h2` i els subapartats (per exemple, els títols de targetes dins d'un apartat) en `h3`.

### Destacar fragments de text

```html
<p>La matrícula és <strong>gratuïta</strong> durant el període de prova.</p>
<p>És un curs pensat <em>especialment</em> per a principiants.</p>
```

`strong` indica importància i habitualment es veu en negreta; `em` indica èmfasi i habitualment es veu en cursiva. `<br>` introdueix un salt de línia dins d'un contingut, però no s'ha d'utilitzar repetidament per a separar seccions.

### Llistes

```html
<ul>
    <li>HTML i CSS</li>
    <li>Python</li>
    <li>Ciberseguretat</li>
</ul>

<ol>
    <li>Inscriure's</li>
    <li>Accedir al curs</li>
    <li>Completar les activitats</li>
</ol>
```

`ul` crea una llista no ordenada; `ol`, una llista ordenada; `li`, cada element. Utilitzem `ul` quan l'ordre no importa (característiques, materials o serveis) i `ol` quan l'ordre és rellevant (instruccions o passos).

### Enllaços

```html
<a href="cursos.html">Consulta els cursos</a>
<a href="https://wordpress.org/">Web oficial de WordPress</a>
```

L'atribut `href` indica la destinació. Els enllaços poden ser **relatius** (a una pàgina del mateix projecte) o **absoluts** (amb una URL completa).

#### Navegació dins de la mateixa pàgina

Una web d'una sola pàgina pot tindre diferents apartats sense necessitat de crear diversos fitxers HTML. Per a desplaçar-nos a un apartat concret, utilitzem un enllaç intern o **àncora**.

```html
<a href="#horaris">Consulta els horaris</a>

<!-- Altres continguts de la pàgina -->

<section id="horaris">
    <h2>Horaris dels cursos</h2>
    <p>Disposem de cursos de matí i de vesprada.</p>
</section>
```

El símbol `#` indica que la destinació és un identificador de la mateixa pàgina. Quan fem clic en l'enllaç, el navegador busca l'element amb `id="horaris"` i es desplaça fins a ell, si és necessari. No es carrega un altre fitxer HTML.

```mermaid
flowchart LR
    A[Enllaç href='#horaris'] --> B[Busca l'identificador horaris]
    B --> C[section id='horaris']
```

- El valor de `href` ha de coincidir exactament amb l'`id`, precedit de `#`.
- Un `id` no es pot repetir dins del mateix document.
- Un menú pot estar format per diversos enllaços a diferents apartats.
- Per a tornar a la part superior, podem assignar `id="principi"` a la capçalera i crear un enllaç amb `href="#principi"`.

!!! example "Enllaç o botó?"
    Un element `<a>` servix per a navegar a una destinació. Un `<button>` servix per a executar una acció, com enviar un formulari. Si volem que un enllaç cap a una secció tinga aparença de botó, utilitzarem `<a>` i després li donarem estil amb CSS. No cal substituir-lo per un `<button>`.

### Imatges

```html
<img src="img/aula.jpg" alt="Alumnes treballant en una aula d'informàtica">
```

`src` indica la ruta de la imatge; `alt` proporciona una alternativa textual útil quan la imatge no es pot veure i per a tecnologies d'assistència. Evita textos com «imatge» que no descriuen el contingut. Si la imatge és purament decorativa, `alt=""` pot ser adequat.

#### Rutes relatives i recursos locals

Una ruta relativa s'interpreta a partir de la ubicació del document que fa referència al recurs. Per exemple, si `index.html` està a l'arrel del projecte:

```text
byteacademy-html/
├── index.html
├── css/
│   └── estils.css
└── img/
    ├── aula.jpg
    └── ordinador.svg
```

| Ruta des de `index.html` | Significat |
|---|---|
| `img/aula.jpg` | Entra en `img/` i busca `aula.jpg`. |
| `img/ordinador.svg` | Entra en `img/` i busca `ordinador.svg`. |
| `css/estils.css` | Entra en `css/` i busca la fulla d'estils. |
| `../foto.jpg` | Busca `foto.jpg` en la carpeta superior; en aquest exemple queda fora del projecte. |

Podem utilitzar fitxers JPG, PNG, SVG o WebP, entre altres formats. Guarda la imatge dins de `img/`, escriu el seu nom real amb l'extensió correcta i utilitza `/` per a separar les carpetes.

!!! warning "Una imatge que funciona només al teu ordinador"
    Si el valor de `src` conté una ruta absoluta del teu disc, la imatge pot desaparéixer quan entregues el projecte. Utilitza rutes relatives i inclou totes les imatges dins del ZIP.

## 1.5. HTML semàntic: donar significat a l'estructura

Una pàgina podria estar formada només per `div`, però seria més difícil d'interpretar. HTML proporciona etiquetes que descriuen la funció de les zones:

| Etiqueta | Ús habitual |
|---|---|
| `<header>` | Capçalera de la pàgina o d'una secció. |
| `<nav>` | Navegació principal o secundària. |
| `<main>` | Contingut principal del document. |
| `<section>` | Conjunt temàtic de continguts, habitualment amb títol. |
| `<article>` | Contingut amb sentit propi, com una notícia o targeta de curs. |
| `<footer>` | Peu de pàgina o de secció. |
| `<div>` | Contenidor genèric sense significat semàntic concret. |

```mermaid
flowchart TD
    P[Pàgina HTML] --> H[header: identitat]
    H --> N[nav: enllaços]
    P --> M[main]
    M --> S[section: cursos]
    S --> A1[article: Python]
    S --> A2[article: Xarxes]
    P --> F[footer: contacte]
```

En general, una pàgina senzilla té un únic `main` visible, amb diverses seccions si el contingut tracta temes diferents. La capçalera i el peu poden quedar fora de `main`. No és necessari que cada part siga una pàgina HTML independent.

### Exemple complet d'una secció de cursos

```html
<header id="principi">
  <h1>ByteAcademy</h1>
  <nav aria-label="Navegació principal">
    <a href="#principi">Inici</a>
    <a href="#cursos">Cursos</a>
    <a href="#informacio">Informació</a>
  </nav>
</header>

<main>
  <section id="cursos" aria-labelledby="titol-cursos">
    <h2 id="titol-cursos">Els nostres cursos</h2>
    <div class="graella-cursos">
      <article class="targeta-curs">
        <h3>Introducció a Python</h3>
        <p>Aprén variables, condicions i bucles.</p>
        <a href="cursos.html">Més informació sobre Python</a>
      </article>
      <article class="targeta-curs">
        <h3>Fonaments de xarxes</h3>
        <p>Descobreix protocols i dispositius.</p>
        <a href="cursos.html">Més informació sobre xarxes</a>
      </article>
    </div>
  </section>
</main>

<footer id="informacio">
  <p>Contacte: info@exemple.invalid</p>
  <a href="#principi">Torna a l'inici</a>
</footer>
```

En aquest exemple, `id="cursos"` crea un punt de destinació per a l'enllaç `href="#cursos"`, mentre que `class="targeta-curs"` permet identificar diferents targetes per aplicar-los el mateix CSS. Els enllaços a `cursos.html` il·lustren la navegació entre fitxers; només funcionaran si existeix aquest fitxer. En una web d'una sola pàgina utilitzarem principalment àncores.

Els atributs `aria-label` i `aria-labelledby` proporcionen noms accessibles a les zones de navegació i contingut. `aria-labelledby` apunta a l'`id` de l'element que conté el títol. Són un complement a l'HTML semàntic, no un requisit addicional de l'activitat.

## 1.6. Atributs `id` i `class`

- **`id`:** identificador únic dins del document; útil per a enllaços interns o per identificar un element concret.
- **`class`:** nom reutilitzable per classificar diversos elements i aplicar-los el mateix estil.

```html
<h2 id="cursos">Oferta formativa</h2>
<p class="destacat">Matrícula oberta.</p>
<p class="destacat">Places limitades.</p>
```

Un element pot tindre un `id` i una o més classes al mateix temps. Si té diverses classes, els noms se separen per espais:

```html
<p id="avis" class="destacat important">Inscripcions obertes.</p>
```

!!! tip "Bona pràctica"
    Utilitza classes amb noms que indiquen **la funció** (`targeta-curs`, `boto-principal`) i no només el color (`text-blau`), perquè el disseny pot canviar.

### Contenidors: `div` i `span`

`div` és un contenidor genèric que agrupa diversos elements en un bloc. `span` permet identificar un fragment de text dins d'una línia sense donar-li un significat especial. Els utilitzem quan no hi ha una etiqueta semàntica més adequada.

```html
<div class="avis">
    <h2>Nova convocatòria</h2>
    <p>Queden <span class="places">5 places</span> disponibles.</p>
</div>
```

Per si mateixos, aquests contenidors no creen un disseny especial. Les classes ens permetran donar-los estil més avant.

### Agrupar contingut en targetes

Una **targeta** és una agrupació visual d'informació sobre un element: un curs, un producte o una notícia. No existeix una etiqueta HTML anomenada `card` o `targeta`. Podem construir una targeta amb un `article` i posar-hi una imatge, un títol i una descripció.

```html
<div class="llista-recursos">
    <article class="recurs">
        <img src="img/ordinador.svg" alt="Ordinador de sobretaula">
        <h3>Ordinadors de pràctiques</h3>
        <p>Equips preparats per a instal·lar sistemes operatius.</p>
    </article>
    <article class="recurs">
        <img src="img/xarxa.svg" alt="Dispositius connectats en xarxa">
        <h3>Laboratori de xarxes</h3>
        <p>Material per a configurar i comprovar connexions.</p>
    </article>
</div>
```

Les imatges de l'exemple han d'existir dins de `img/` per a mostrar-se correctament.

```mermaid
flowchart TD
    D[div: llista-recursos] --> A[article: recurs]
    D --> B[article: recurs]
    A --> I1[img]
    A --> T1[h3]
    A --> P1[p]
    B --> I2[img]
    B --> T2[h3]
    B --> P2[p]
```

El contenidor exterior agrupa les targetes; cadascuna és un element fill directe i té la mateixa classe. Això ens permetrà aplicar un mateix estil a totes i distribuir-les amb Flexbox en el següent bloc.

En l'A4.1 es demanen els noms `graella-targetes` per al contenidor i `targeta` per als articles. Els noms de classe no tenen un significat especial per al navegador: han de coincidir amb els que utilitzarem en el CSS. Pots preparar el contenidor des de la fase HTML, encara que visualment les targetes apareguen una davall de l'altra.

## 1.7. Taules HTML: organitzar informació en files i columnes

Una taula permet mostrar dades relacionades perquè es puguen llegir i comparar fàcilment. Per exemple, horaris, preus, característiques d'equips o resultats.

No utilitzarem taules per a distribuir el menú, les targetes o les altres parts de la web. Per a això tenim HTML semàntic i CSS.

### Elements d'una taula

| Etiqueta | Funció |
|---|---|
| `<table>` | Conté la taula completa. |
| `<caption>` | Títol descriptiu de la taula (opcional). |
| `<thead>` | Agrupa les files d'encapçalament. |
| `<tbody>` | Agrupa les files de dades. |
| `<tr>` | Representa una fila de la taula. |
| `<th>` | Cel·la d'encapçalament. |
| `<td>` | Cel·la de dades. |

Les columnes apareixen quan col·loquem diverses cel·les dins de cada fila. No cal crear una etiqueta per a cada columna. Per a una taula senzilla, totes les files han de tindre el mateix nombre de cel·les.

### Exemple: horaris de ByteAcademy

```html
<table>
    <caption>Horaris del laboratori</caption>
    <thead>
        <tr>
            <th scope="col">Dia</th>
            <th scope="col">Hora</th>
            <th scope="col">Aula</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <td>Dilluns</td>
            <td>10:00</td>
            <td>Aula 1</td>
        </tr>
        <tr>
            <td>Dimecres</td>
            <td>12:00</td>
            <td>Aula 2</td>
        </tr>
    </tbody>
</table>
```

El navegador mostrarà una estructura equivalent a aquesta (l'aspecte exacte dependrà del CSS):

**Horaris del laboratori**

| Dia | Hora | Aula |
|---|---|---|
| Dilluns | 10:00 | Aula 1 |
| Dimecres | 12:00 | Aula 2 |

Hi ha tres columnes, una fila d'encapçalaments i dues files de dades. `scope="col"` indica que l'encapçalament descriu la columna corresponent i ajuda les tecnologies d'assistència a interpretar la taula.

```mermaid
flowchart TD
    T[table] --> H[thead]
    T --> B[tbody]
    H --> R0[tr: encapçalaments]
    R0 --> C1[th: Dia]
    R0 --> C2[th: Hora]
    R0 --> C3[th: Aula]
    B --> R1[tr: registre 1]
    B --> R2[tr: registre 2]
    R1 --> D1[td: Dilluns]
    R1 --> D2[td: 10:00]
    R1 --> D3[td: Aula 1]
```

### Com afegim files o columnes?

Per a afegir un registre, introduïm un nou `tr` dins de `tbody`, amb un `td` per cada columna. Per a afegir una columna, en canvi, cal afegir un `th` en la fila d'encapçalaments i un `td` en cadascuna de les files de dades.

!!! example "Prova ràpida"
    Copia la taula d'horaris en un fitxer de prova. Afig un registre per al divendres i comprova que apareix sota els altres dos. Després prova a afegir una columna anomenada «Professor» a totes les files.

!!! warning "Errors habituals"
    - Posar un `td` directament dins de `table` sense un `tr`.
    - Utilitzar `td` per a tots els encapçalaments, en lloc de `th`.
    - Confondre el nombre de files de dades amb el nombre total de files (la d'encapçalaments no compta com a registre).
    - Afegir una cel·la a una única fila quan es vol afegir una columna a tota la taula.

Les vores, els colors alternatius i l'amplària de les columnes es treballaran en el bloc de CSS. Que la taula encara no tinga vores visibles no vol dir que estiga mal construïda.

## 1.8. Formularis HTML: introduir informació en una web

Els formularis permeten que l'usuari introduïsca informació: iniciar sessió, fer una reserva, enviar una consulta o realitzar una cerca.

HTML permet crear els camps, identificar-los i aplicar algunes comprovacions bàsiques. Però per a guardar les dades en una base de dades o enviar un correu cal un sistema que les processe, habitualment al servidor. En aquesta UP començarem amb un **formulari visual de prova**, sense programar cap enviament real.

### El contenidor `form`

```html
<form action="#" method="get">
    <!-- Ací van les etiquetes, els camps i el botó -->
</form>
```

- `form` agrupa tots els controls que formen part del formulari.
- `action` indica la destinació de les dades quan s'envia. En una pràctica local, `#` actua com a marcador de posició i no identifica un servei que processe les dades.
- `method` indica com s'envien. Amb `get`, els valors s'incorporen habitualment a la URL; amb `post`, s'envien en el cos de la petició. No cal programar-ne la recepció en aquesta pràctica.

### Etiquetes i camps d'una línia

```html
<label for="usuari">Nom d'usuari</label>
<input type="text" id="usuari" name="usuari" required>
```

| Element o atribut | Funció |
|---|---|
| `label` | Text que identifica el camp per a l'usuari. |
| `for` | Identificador del camp al qual correspon l'etiqueta. |
| `input` | Control d'introducció de dades. No té etiqueta de tancament. |
| `type` | Tipus de camp: text, correu electrònic, etc. |
| `id` | Identificador únic del camp; permet associar-lo amb `label`. |
| `name` | Nom amb què s'identifica la dada en enviar el formulari. |
| `required` | Indica que el camp és obligatori. |
| `placeholder` | Pista opcional dins del camp quan està buit. No substitueix `label`. |

És important distingir `id` de `name`: l'`id` identifica l'element dins de la pàgina; `name` identifica la dada durant l'enviament. Poden tindre el mateix valor, però no són el mateix atribut.

```mermaid
flowchart LR
    L["label for='usuari'"] -->|Coincidència exacta| I["input id='usuari'"]
    I --> D["name='usuari': nom de la dada"]
```

Quan `for` i `id` coincidixen, fer clic sobre el text de l'etiqueta activa el camp corresponent i les tecnologies d'assistència poden identificar-lo. Cada camp ha de tindre el seu propi identificador i la seua etiqueta.

### Tipus de camps

Un `input` pot canviar de comportament segons el valor de `type`:

| Tipus | Utilitat |
|---|---|
| `text` | Text breu, com un nom o un assumpte. |
| `email` | Adreça de correu electrònic. El navegador comprova que el format siga vàlid en termes bàsics. |
| `number` | Valors numèrics. |
| `password` | Oculta visualment els caràcters escrits; no implica xifratge. |

En aquesta activitat ens centrarem en `text` i `email`.

```html
<label for="correu-prova">Correu electrònic de prova</label>
<input type="email" id="correu-prova" name="correu" required>
```

### Camps de diverses línies: `textarea`

Quan la informació pot ocupar diverses línies, com unes observacions, utilitzem `textarea` en lloc d'`input`.

```html
<label for="observacions">Observacions</label>
<textarea id="observacions" name="observacions" rows="4" required></textarea>
```

`rows` indica l'altura inicial aproximada en línies. A diferència d'`input`, `textarea` necessita etiqueta de tancament. Si volem que el camp comence buit, no hi escriurem contingut entre les etiquetes.

### Botó d'enviament

```html
<button type="submit">Enviar consulta</button>
```

`type="submit"` indica que, quan es prem el botó, el navegador intenta enviar el formulari al qual pertany. Primer comprova els camps amb restriccions com `required` i `type="email"`. Un botó amb `type="button"` no envia el formulari per defecte.

### Exemple: sol·licitud de material del laboratori

```html
<form action="#" method="get">
    <div class="camp">
        <label for="material">Material sol·licitat</label>
        <input type="text" id="material" name="material" required>
    </div>

    <div class="camp">
        <label for="motiu">Motiu de la sol·licitud</label>
        <textarea id="motiu" name="motiu" rows="3"></textarea>
    </div>

    <button type="submit">Sol·licitar material</button>
</form>
```

Cada `div` agrupa una etiqueta i el seu camp. Hem utilitzat una classe comuna (`camp`) perquè després puguem donar-los la mateixa separació i aparença amb CSS. El formulari no necessita CSS per a mostrar els controls o comprovar camps obligatoris.

**Representació orientativa del resultat:**

```text
Material sol·licitat
┌────────────────────────────────┐
│                                │
└────────────────────────────────┘
Motiu de la sol·licitud
┌────────────────────────────────┐
│                                │
│                                │
│                                │
└────────────────────────────────┘
[ Sol·licitar material ]
```

### Què passa quan premem el botó?

```mermaid
flowchart TD
    A[Usuari prem el botó submit] --> B{Camps vàlids?}
    B -->|No| C[El navegador mostra un avís]
    B -->|Sí| D[El navegador intenta enviar les dades]
    D --> E[Destinació indicada en action]
    E --> F[Cal un sistema receptor per a processar-les]
```

En el nostre exemple local amb `action="#"` i `method="get"`, el navegador pot navegar de nou al document i incorporar els valors a l'adreça. No hi ha cap servei que els guarde ni que envie un correu. La validació de HTML no comprova si una bústia de correu existeix ni si les dades són certes; en un sistema real també cal validar-les al servidor.

!!! example "Prova la validació del navegador"
    Prem el botó sense omplir un camp `required` i observa el missatge. Afig el camp de correu de l'exemple anterior al formulari de prova i escriu `correu-sense-arrova`. El navegador hauria de detectar que el format no és correcte. Després prova amb `alumne@exemple.invalid`.

!!! warning "Només dades fictícies"
    No introduïsques informació personal real en aquests formularis de prova. No connectarem el formulari a cap servidor ni configurarem l'enviament de correus. Un camp amb `required` no és una mesura de seguretat.

## 1.9. Comprovacions i errors freqüents

- Si no apareix una imatge, revisa **la ruta** i el nom del fitxer, incloses les majúscules i minúscules.
- Si un enllaç no va on toca, comprova `href` i si la pàgina o l'identificador de destinació existeix.
- Si l'estructura es comporta de manera estranya, revisa l'obertura i el tancament d'elements.
- Obri les **eines de desenvolupador** (normalment amb F12) per inspeccionar el HTML interpretat.
- No utilitzes `<br>` repetits per fer espais: després ho resoldrem amb CSS.
- Comprova que els enllaços tenen textos descriptius i que les imatges tenen alternatives adequades.
- Revisa que les classes compartides de les targetes estan escrites exactament igual i que cada identificador és únic.
- En una taula senzilla, comprova que tots els registres tenen el mateix nombre de cel·les que els encapçalaments.
- En el formulari, comprova que cada `label` està associat al seu camp, que els camps tenen `name` i que el botó està dins de `form`.

### Inspeccionar i validar el HTML

Els navegadors intenten recuperar-se dels errors del HTML. Per això, una pàgina pot mostrar-se aparentment bé encara que el codi no siga correcte.

1. Guarda el fitxer i actualitza el navegador.
2. Obri les eines de desenvolupador amb F12 i busca la pestanya **Elements** o **Inspector**.
3. Selecciona un element de la pàgina i comprova les etiquetes, els atributs i la seua posició dins de l'arbre del document.
4. Fixa't en les diferències entre el codi que has escrit i el DOM que interpreta el navegador.
5. Si vols comprovar la sintaxi, pots utilitzar el [validador HTML del W3C](https://validator.w3.org/nu/) amb el fitxer local o enganxant el codi (sense dades personals).

El validador comprova la sintaxi i altres regles de l'HTML, però no substitueix les proves de navegació ni la comprovació visual de la pàgina.

### Abans de passar al CSS

Utilitza aquesta llista de comprovació per a preparar la primera validació pràctica de l'A4.1:

- [ ] El títol de la pestanya i el títol principal identifiquen la meua web.
- [ ] La capçalera, les seccions i el peu de pàgina estan organitzats amb HTML semàntic.
- [ ] Tots els enllaços del menú i el de tornar a l'inici funcionen.
- [ ] Les imatges són locals, tenen `alt` i es mostren correctament.
- [ ] He agrupat les targetes i els seus continguts amb una estructura coherent i classes comunes.
- [ ] La taula conté els encapçalaments i les files de dades que es demanen.
- [ ] El formulari conté tots els camps, les etiquetes associades i el botó d'enviament.
- [ ] Puc afegir una fila, modificar un enllaç o canviar un camp sense copiar una pàgina completa.

Aquesta comprovació és per a orientar el treball, no és un document que hages d'entregar.

!!! question "Comprova que ho has entés"
    1. Quina part d'una pàgina controla HTML i quina controla CSS?
    2. Per què `header` i `nav` aporten més informació que diversos `div` sense estructura?
    3. Quina diferència hi ha entre `class` i `id`?
    4. Per què una imatge hauria de tindre l'atribut `alt`?
    5. Quina relació hi ha entre `href="#horaris"` i `id="horaris"`?
    6. Com afegiries una nova fila de dades a una taula?
    7. Què ha de coincidir entre `label` i `input` perquè estiguen associats?
    8. Per què un formulari HTML de prova no envia un correu electrònic real?

## 1.10. Relació amb els gestors de continguts

Quan treballem amb WordPress, l'editor de blocs generarà HTML per a representar títols, paràgrafs, imatges, llistes i altres components. El tema aplicarà CSS per a donar-los una aparença coherent.

Entendre com es construïx una pàgina manualment ens permetrà reconéixer els elements que genera un CMS, inspeccionar-los i comprendre com personalitzar-los. No necessitem memoritzar totes les etiquetes d'HTML: el més important és entendre quina funció té cadascuna i saber construir una estructura coherent.

**Relació amb l'activitat:** posa aquests conceptes en pràctica a l'[A4.1](activitats/activitat-4-1-html-css.md).
