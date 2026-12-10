---
hide:
  - navigation
---

# Activitat 1. El meu primer manual de Git

## 1. Introducció

En aquesta activitat crearàs el teu propi manual de Git mentre aprens a utilitzar aquesta ferramenta de control de versions.

Començaràs amb un projecte buit i aniràs incorporant, de manera progressiva, explicacions sobre les principals ordres de Git. Cada modificació del document et permetrà experimentar amb els diferents estats dels fitxers i amb el funcionament d'un repositori local.

L'objectiu no és únicament aconseguir un document final, sinó construir-lo de manera ordenada, registrant la seua evolució mitjançant commits.

**Material de referència:** [Repositoris locals i commits](../02-repositoris-locals-commits.md).

**Modalitat:** individual.  
**Duració estimada:** 2 sessions.

## 2. Objectius

- Crear i inicialitzar un repositori local.
- Identificar els diferents estats d'un fitxer.
- Comprendre el funcionament del directori de treball, l'àrea de preparació i el repositori local.
- Consultar i interpretar les modificacions realitzades.
- Seleccionar els canvis que formaran part d'un commit.
- Construir un historial de versions coherent.
- Documentar i validar les operacions realitzades.

## 3. Desenvolupament de l'activitat

Totes les operacions de Git s'hauran de realitzar des del terminal. Pots utilitzar l'editor de text o IDE que preferisques per a modificar el document.

Realitza les fases en l'ordre indicat i obtín les captures en el moment en què es demanen. Recorda guardar el fitxer després de cada modificació. Els missatges dels commits han de ser descriptius i s'han de redactar amb les teues pròpies paraules.

Si Git encara no té configurada la teua identitat, configura el nom i el correu electrònic abans de realitzar el primer commit.

### Fase 1. Creació del repositori

Crea una carpeta nova amb el nom `manual-git` i obri-la amb el teu editor.

Inicialitza un repositori local mitjançant l'ordre `git init` i consulta el seu estat amb `git status`.

Crea un fitxer de text anomenat `manual-git.txt` que continga:

- Títol del manual.
- Nom i cognoms de l'autor.
- Una breu explicació de què és Git.
- Una explicació de les ordres `git init` i `git status`, redactada amb les teues pròpies paraules.

Torna a consultar l'estat del repositori. Prepara el fitxer mitjançant `git add` i comprova l'estat del repositori abans de registrar la primera versió del manual amb `git commit`.

**Validacions:**

- **V1.** Inicialització del repositori i estat inicial.
- **V2.** Estat del repositori després de crear el fitxer.
- **V3.** Estat del repositori després de preparar el fitxer.
- **V4.** Creació del primer commit i comprovació que el repositori està net.

### Fase 2. Anàlisi de les modificacions

Modifica el document anterior incorporant un apartat dedicat a l'ordre `git diff`.

L'explicació haurà d'incloure la seua utilitat i com s'interpreten les línies afegides i eliminades.

A més d'afegir aquest apartat, modifica o elimina alguna frase que ja existia en el document.

Consulta l'estat del repositori i visualitza les diferències mitjançant les ordres:

- `git status`
- `git diff`

Prepara els canvis, comprova les diferències amb `git diff --staged` i crea un segon commit.

**Validacions:**

- **V5.** Estat del fitxer després de modificar-lo.
- **V6.** Diferències mostrades per `git diff`, on s'observen línies afegides i eliminades.
- **V7.** Diferències mostrades per `git diff --staged`.
- **V8.** Creació del segon commit.

### Fase 3. Experimentació amb l'àrea de preparació

En aquesta fase experimentaràs amb la diferència entre els canvis que estan preparats per a un commit i els que encara no ho estan.

Realitza les accions següents, respectant estrictament l'ordre indicat:

1. Afig al manual un apartat explicant l'ordre `git add`.
2. Guarda el document.
3. Executa `git add manual-git.txt`.
4. Torna a modificar el document, afegint un apartat nou que explique l'ordre `git commit`.
5. Guarda el document, però **no tornes a executar `git add`**.
6. Executa `git status`.
7. Executa `git diff`.
8. Executa `git diff --staged`.

Analitza els resultats i respon:

- Per què apareix el mateix fitxer en dos apartats diferents de `git status`?
- Quines modificacions mostra `git diff`?
- Quines modificacions mostra `git diff --staged`?
- Si executares ara un commit, quines modificacions quedarien registrades?

**Validacions:**

- **V9.** Estat del repositori amb canvis preparats i no preparats simultàniament.
- **V10.** Resultat de `git diff`.
- **V11.** Resultat de `git diff --staged`.

### Fase 4. Confirmació selectiva dels canvis

Partint de l'estat en què has deixat el repositori en la fase anterior, crea un tercer commit **sense executar prèviament `git add` i sense utilitzar l'opció `-a` ni indicar el fitxer com a argument del commit**.

Consulta l'estat del repositori i comprova quins canvis continuen pendents.

Respon les preguntes següents:

- S'han registrat totes les modificacions del document?
- Per què el repositori no està net després de crear el commit?
- Què has de fer per a registrar les modificacions pendents?

Finalment, prepara les modificacions restants i crea un quart commit.

**Validacions:**

- **V12.** Creació del tercer commit.
- **V13.** Estat del repositori després del tercer commit, amb modificacions pendents.
- **V14.** Creació del quart commit.
- **V15.** Estat final del repositori completament net.

### Fase 5. Comprovació de l'historial

Consulta l'historial del repositori mitjançant l'ordre:

```bash
git log --oneline
```

Comprova que els quatre commits apareixen correctament i que els seus missatges permeten identificar les modificacions realitzades en cadascun d'ells.

**Validació:**

- **V16.** Historial final del repositori amb els commits realitzats durant l'activitat.

## 4. Document de validacions

Durant el desenvolupament de l'activitat hauràs d'elaborar un document de validacions independent del manual de Git. Guarda aquest document fora de la carpeta `manual-git` per evitar que interferisca amb l'estat del repositori.

Per a cadascuna de les validacions indicades hauràs d'incloure:

- Identificador i títol de la validació.
- Captura de pantalla on es veja l'ordre executada i el resultat obtingut.
- Breu explicació del resultat, demostrant que entens què ha ocorregut.

També hauràs d'incloure les respostes a les preguntes plantejades durant les diferents fases.

**No serà suficient presentar captures de pantalla sense interpretar els resultats.**

## 5. Requisits del projecte final

En finalitzar l'activitat, el projecte haurà de complir els requisits següents:

- Contindre un repositori Git local funcional.
- Contindre el fitxer `manual-git.txt`.
- Incloure explicacions pròpies de les ordres `git init`, `git status`, `git diff`, `git add` i `git commit`.
- Contindre almenys quatre commits amb missatges descriptius.
- Presentar un historial coherent amb les fases de l'activitat.
- No tindre modificacions pendents de registrar ni fitxers sense seguiment.

## 6. Lliurament

Hauràs de lliurar dos fitxers:

1. **Projecte comprimit (`manual-git.zip`).** Ha de contindre la carpeta completa del projecte, incloent-hi el directori ocult `.git`, necessari per a poder comprovar l'historial de versions.
2. **Document de validacions (`validacions.pdf`).** Ha de contindre totes les captures, explicacions i respostes sol·licitades.

**Important:** abans de lliurar l'activitat, comprova que el fitxer comprimit inclou el directori `.git` i no únicament el document de text. No utilitzes `git archive` per a generar el ZIP, ja que no inclou l'historial del repositori.

## 7. Avaluació

| Aspecte | Pes |
| --- | ---: |
| Creació i gestió del repositori local | 15% |
| Ús i interpretació de les ordres de Git | 20% |
| Comprensió de l'àrea de preparació i dels diferents estats | 25% |
| Qualitat i coherència de l'historial de commits | 15% |
| Contingut del manual de Git | 10% |
| Documentació i validacions | 15% |
| **Total** | **100%** |

Es valorarà especialment la comprensió del funcionament de Git i no únicament l'execució correcta de les ordres.

[Apartat anterior: repositoris locals, commits i historial](../02-repositoris-locals-commits.md) · [Apartat següent: branques, fusions i conflictes](../03-branques-fusions-conflictes.md)
