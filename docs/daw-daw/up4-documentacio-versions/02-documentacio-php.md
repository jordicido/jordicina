---
hide:
  - navigation
---
# UP4.2. Documentació dels components de programari en PHP

**Criteri d'avaluació: CE6.b**

## 1. Documentar el codi font

Una bona documentació ajuda a entendre què fa cada component, quina informació necessita, quin resultat produïx i com s'ha d'utilitzar. Això és especialment important quan treballem amb funcions o classes creades per altres persones.

PHP permet documentar els elements del codi mitjançant **DocBlocks**, comentaris estructurats que poden ser interpretats per l'IDE i per generadors com phpDocumentor.

## 2. DocBlocks i PHPDoc

Un DocBlock comença per `/**`, cada línia interior sol començar per `*` i acaba amb `*/`. Es col·loca immediatament abans de l'element que documenta: funcions, constants, classes, interfícies, traits, constants de classe, propietats o mètodes.

La seua estructura habitual inclou:

1. Un resum breu de l'element.
2. Una descripció ampliada opcional, separada per una línia en blanc. Pot incorporar format Markdown quan la ferramenta l'admet.
3. Etiquetes amb informació estructurada, com els paràmetres o el valor retornat.

```php
<?php
/**
 * Suma dos nombres enters.
 *
 * Retorna el resultat de l'addició dels dos operands.
 *
 * @param int $a Primer operand.
 * @param int $b Segon operand.
 * @return int Resultat de la suma.
 */
function sumar(int $a, int $b): int
{
    return $a + $b;
}
```

El comentari descriu el contracte de la funció. Les declaracions de tipus de PHP i les etiquetes PHPDoc han de ser coherents. No cal repetir el codi línia per línia: interessa explicar el propòsit, les restriccions i el comportament que no resulta evident.

## 3. Etiquetes de documentació

| Etiqueta | Finalitat |
| --- | --- |
| `@param` | Tipus, nom i significat d'un paràmetre. |
| `@return` | Tipus i significat del resultat; `void` si no retorna cap valor. |
| `@package` | Agrupació lògica d'elements d'un projecte. |
| `@author` | Autoria del component. |
| `@copyright` | Informació sobre drets d'autor. |
| `@deprecated` | Indica que un element està obsolet i no es recomana utilitzar-lo. |
| `@example` | Referència a un exemple de codi. |
| `@ignore` | Indica que un element s'ha d'ometre en ferramentes compatibles. |
| `@internal` | Identifica informació o elements d'ús intern. |
| `@link` | Enllaç a un recurs extern. |
| `@see` | Referència a un altre element o recurs relacionat. |
| `@since` | Versió des de la qual està disponible un element. |
| `@version` | Versió de l'element. |
| `@access` | Etiqueta històrica de visibilitat; en PHP modern, preferim `public`, `protected` i `private`. |
| `@global` | Etiqueta històrica relacionada amb variables globals. |

El suport i la interpretació exacta de les etiquetes depén del generador i la seua versió. Com a exemple complementari, `@throws` descriu excepcions i `@var` pot aportar informació de tipus a propietats.

```php
/**
 * Calcula el preu final amb IVA.
 *
 * @param float $preu Import base, no negatiu.
 * @param float $iva Tipus d'IVA en percentatge.
 * @return float Import final.
 * @throws InvalidArgumentException Si algun argument és negatiu.
 */
function calcularPreu(float $preu, float $iva): float
{
    if ($preu < 0 || $iva < 0) {
        throw new InvalidArgumentException('Els valors han de ser positius o zero.');
    }
    return $preu * (1 + $iva / 100);
}
```

## 4. Documentació amb Visual Studio Code

En un fitxer PHP, escriu una funció sense documentar i passa el ratolí sobre una crida. A continuació, incorpora un DocBlock i torna a passar-hi el ratolí. Amb suport PHP a l'editor, es pot veure el resum, els paràmetres i el tipus de retorn sense anar a la definició.

Les presentacions originals proposen les extensions següents:

- **PHP Tools for VS Code:** autocompletat, edició, anàlisi, depuració, servidor de desenvolupament i altres funcionalitats de PHP.
- **PHP DocBlocker:** ajuda a crear l'estructura dels comentaris PHPDoc.
- **Mintlify Doc Writer:** exemple de ferramenta d'assistència amb IA per redactar documentació de diversos llenguatges citada en els materials de 2025/26. Comprova la disponibilitat abans d'instal·lar-la i revisa sempre el resultat generat.

## 5. Generació de documentació HTML amb phpDocumentor

**Ampliació pràctica del material original:** els PDF expliquen els DocBlocks i les extensions de l'editor. Per treballar explícitament el CE6.b, afegim l'execució del generador.

Una possible estructura és:

```text
projecte-php/
├── src/
│   └── calculadora.php
└── build/
    └── api-docs/        # Eixida generada
```

Instal·la PHP i descarrega la distribució PHAR de phpDocumentor des de les seues instruccions oficials. Col·loca el fitxer `phpDocumentor.phar` en l'arrel del projecte i comprova els requisits de la versió descarregada.

```bash
php --version
php phpDocumentor.phar --version
php phpDocumentor.phar -d src -t build/api-docs
```

`-d` indica el directori del codi que s'ha d'analitzar i `-t` el directori d'eixida. Obri `build/api-docs/index.html` en el navegador i comprova que apareixen els components documentats. Després, modifica un DocBlock, torna a executar el generador i verifica que la documentació s'ha actualitzat.

La documentació generada es pot publicar com a artefacte o web, però el codi i els DocBlocks continuen sent la font que s'ha de mantindre.


[Anterior: UP4.1](01-ferramentes-documentacio.md) · [Següent: UP4.3](03-documentacio-projecte.md)
