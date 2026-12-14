---
hide:
  - navigation
---
# Activitat 5. Introducció a les llistes

**Mòdul:** Introducció a la programació en Python  
**Unitat:** UP6. Estructures de dades avançades i tractament de documents  
**Destinataris:** Alumnat de grau mitjà de Sistemes Microinformàtics i Xarxes (SMX)  
**Modalitat:** Treball individual  
**CA treballats:** RA6.c, RA6.d i RA6.j

## Introducció

En aquesta activitat practicaràs les operacions bàsiques amb llistes en Python. Començaràs creant i consultant una llista i acabaràs combinant llistes, condicionals i bucles en un programa senzill de reparació d’ordinadors.

Consulta la [teoria de llistes](../01-llistes.md) abans de començar. Pots recuperar també els continguts de les unitats anteriors sobre `input()`, condicionals, bucles `for` i bucles `while`.

## Objectius

- Crear llistes i consultar-ne els elements i la longitud.
- Modificar, afegir i eliminar elements.
- Recórrer una llista amb un bucle `for`.
- Comprovar si un element pertany a una llista.
- Calcular estadístiques senzilles i ordenar una llista de nombres.
- Combinar dues llistes amb condicionals i un bucle `while`.

No utilitzes funcions definides per tu, comprensions de llistes, llistes multidimensionals, diccionaris, excepcions ni bucles imbricats. No cal validar entrades incorrectes, excepte la comprovació de pertinença que es demana en l’exercici 6.

## Exercici 1. Els meus videojocs preferits

### Objectiu

Crear una llista, accedir als elements i consultar-ne la longitud.

### Enunciat

Crea una llista amb cinc videojocs. Mostra:

1. La llista completa.
2. El primer videojoc.
3. El tercer videojoc.
4. L’últim videojoc utilitzant un índex negatiu.
5. El nombre de videojocs.

Tria els videojocs que vulgues. Utilitza els índexs adequats i la funció `len()`.

### Exemple d’execució

```text
Videojocs: ['Minecraft', 'FIFA', 'Fortnite', 'GTA', 'Rocket League']
Primer videojoc: Minecraft
Tercer videojoc: Fortnite
Últim videojoc: Rocket League
Nombre de videojocs: 5
```

## Exercici 2. Inventari d’una botiga d’informàtica

### Objectiu

Modificar, afegir i eliminar elements d’una llista.

### Enunciat

Comença amb aquesta llista:

```python
productes = ["Ratolí", "Teclat", "Monitor", "Impressora"]
```

Fes les modificacions següents, mostrant la llista després de cadascuna:

1. Afig un disc dur al final.
2. Substituïx el teclat per un teclat mecànic.
3. Inserix una memòria USB en la primera posició.
4. Elimina la impressora.

El resultat final ha de ser:

```text
['Memòria USB', 'Ratolí', 'Teclat mecànic', 'Monitor', 'Disc dur']
```

### Exemple d’execució

```text
Després d’afegir el disc dur: ['Ratolí', 'Teclat', 'Monitor', 'Impressora', 'Disc dur']
Després de substituir el teclat: ['Ratolí', 'Teclat mecànic', 'Monitor', 'Impressora', 'Disc dur']
Després d’inserir la memòria USB: ['Memòria USB', 'Ratolí', 'Teclat mecànic', 'Monitor', 'Impressora', 'Disc dur']
Després d’eliminar la impressora: ['Memòria USB', 'Ratolí', 'Teclat mecànic', 'Monitor', 'Disc dur']
```

## Exercici 3. La llista de la compra

### Objectiu

Omplir una llista buida amb dades introduïdes per l’usuari i recórrer-la.

### Enunciat

1. Crea una llista buida.
2. Demana cinc productes amb un bucle `for`.
3. Afig cada producte a la llista.
4. Mostra la llista completa.
5. Mostra els productes un per un amb un bucle `for`.

### Exemple d’execució

```text
Introduïx un producte: Pa
Introduïx un producte: Llet
Introduïx un producte: Ous
Introduïx un producte: Arròs
Introduïx un producte: Pomes

Llista de la compra: ['Pa', 'Llet', 'Ous', 'Arròs', 'Pomes']
Productes que has de comprar:
- Pa
- Llet
- Ous
- Arròs
- Pomes
```

## Exercici 4. Control d’accés a un servidor

### Objectiu

Comprovar si un element pertany a una llista.

### Enunciat

Comença amb aquesta llista d’usuaris autoritzats:

```python
usuaris = ["admin", "joan", "maria", "pere", "anna"]
```

Demana un nom d’usuari i comprova si està en la llista amb l’operador `in`. Mostra `Accés permés.` si hi és i `Accés denegat.` si no hi és. És una simulació didàctica, no un sistema d’autenticació real.

### Exemples d’execució

```text
Introduïx el teu usuari: maria
Accés permés.
```

```text
Introduïx el teu usuari: carles
Accés denegat.
```

## Exercici 5. Les notes d’un alumne

### Objectiu

Realitzar operacions senzilles amb una llista de nombres.

### Enunciat

Demana cinc notes enteres entre 0 i 10 i guarda-les en una llista. Pots suposar que les dades introduïdes són vàlides; no cal implementar cap validació.

Mostra:

1. La llista de notes.
2. La nota més alta amb `max()`.
3. La nota més baixa amb `min()`.
4. La nota mitjana amb `sum()` i `len()`.
5. Les notes ordenades de menor a major amb `sort()`.

### Exemple d’execució

```text
Introduïx una nota: 7
Introduïx una nota: 4
Introduïx una nota: 9
Introduïx una nota: 6
Introduïx una nota: 8

Notes: [7, 4, 9, 6, 8]
Nota més alta: 9
Nota més baixa: 4
Nota mitjana: 6.8
Notes ordenades: [4, 6, 7, 8, 9]
```

## Exercici 6. Ordinadors pendents de reparació

### Objectiu

Integrar les operacions bàsiques amb llistes, condicionals i bucles estudiats anteriorment.

### Enunciat

Comença amb aquesta llista d’ordinadors pendents i crea també una llista buida per als ordinadors reparats:

```python
pendents = ["PC01", "PC02", "PC03", "PC04", "PC05"]
reparats = []
```

Mentre queden ordinadors pendents:

1. Mostra la llista d’ordinadors pendents.
2. Demana quin ordinador has reparat.
3. Si l’ordinador està en la llista de pendents, elimina’l d’aquesta llista i afig-lo a `reparats`.
4. Mostra un missatge de reparació correcta.
5. Si no està pendent, mostra un missatge d’error i torna a demanar un ordinador.

Quan no queden ordinadors pendents, mostra la llista de reparats i el seu total. Mantín l’exercici guiat: no afiges menús ni funcionalitats addicionals.

### Exemple d’execució

```text
Ordinadors pendents: ['PC01', 'PC02', 'PC03', 'PC04', 'PC05']
Quin ordinador has reparat? PC03
Ordinador reparat correctament.

Ordinadors pendents: ['PC01', 'PC02', 'PC04', 'PC05']
Quin ordinador has reparat? PC09
Error: l’ordinador no està pendent de reparació.
```

Després de completar totes les reparacions, l’eixida ha d’incloure informació equivalent a aquesta:

```text
No queden ordinadors pendents de reparació.
Ordinadors reparats: ['PC03', 'PC01', 'PC02', 'PC05', 'PC04']
Total d’ordinadors reparats: 5
```

## Lliurament

És una activitat individual. Crea un projecte amb sis fitxers Python independents:

```text
UP6_Activitat5/
├── exercici1.py
├── exercici2.py
├── exercici3.py
├── exercici4.py
├── exercici5.py
└── exercici6.py
```

Comprova que tots els programes funcionen, utilitza noms de variables descriptius i entrega el projecte comprimit en ZIP en la tasca corresponent d’Aules, llevat que el mòdul establisca una convenció de lliurament diferent.

## Abans de lliurar

- Hi ha exactament sis fitxers Python i cada exercici funciona de manera independent.
- Has utilitzat únicament les construccions treballades en la teoria i les unitats anteriors.
- Les llistes es modifiquen i es recorren tal com demana cada exercici.
- Has provat els exemples i has revisat que els missatges siguen comprensibles.
- El projecte està comprimit en ZIP i els fitxers tenen noms descriptius.

[Índex de la UP6](../../up6-estructures-avancades.md) · [Activitat 4](activitat-4-inventory-manager.md) · [Teoria: llistes](../01-llistes.md)
