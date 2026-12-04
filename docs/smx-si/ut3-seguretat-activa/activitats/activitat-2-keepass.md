---
hide:
  - navigation
---
# Activitat 2. Instal·lar o no instal·lar?

**UP3 – Mecanismes de seguretat activa · RA3.d · Individual**

## Context

OfiCat necessita instal·lar **KeePass 2.62** —instal·lador EXE per a Windows— en els equips de l’empresa. Han arribat quatre fitxers que es presenten com a instal·ladors de KeePass. Com a tècnic/a, has de verificar-los abans d’autoritzar cap instal·lació.

La política d’OfiCat només autoritza un instal·lador si:

- correspon a la versió sol·licitada;
- la procedència es pot justificar amb una font oficial;
- el SHA-256 coincideix amb el valor oficial;
- la signatura Authenticode és vàlida i correspon a l’editor esperat.

Si alguna comprovació falla o no es pot verificar, no s’autoritza la instal·lació fins que es resolga la incidència.

## Material

- Màquina virtual Windows amb PowerShell i navegador.
- Paquet de mostres que proporcionarà el professor: quatre carpetes **A**, **B**, **C** i **D**, amb `KeePass-Setup.exe` i `procedencia.txt` en cadascuna.
- Fitxa de treball editable.
- [Teoria UP3.3](../03-verificacio-programari.md).

!!! warning "Normes del laboratori"
    Treballa en una màquina virtual Windows. No executes cap fitxer de prova abans de l’autorització expressa del professor. No desactives l’antivirus ni SmartScreen. No introduïsques contrasenyes reals. Si una comprovació falla per falta de connexió o de confiança del certificat, registra-ho i consulta el professor.

## 1. Experiment amb hashes (15%)

Crea un fitxer de text amb una frase. Calcula el SHA-256, copia el fitxer amb un altre nom i calcula el SHA-256 de la còpia. Modifica un únic caràcter en la còpia i torna a calcular-lo.

Registra els tres valors i explica què demostren respecte al nom i al contingut del fitxer.

```powershell
Get-FileHash -LiteralPath .\original.txt -Algorithm SHA256
```

## 2. Repte: audita els quatre instal·ladors

Obri els fitxers `procedencia.txt` —no els executables— i localitza la web oficial de KeePass. Identifica l’editor, la versió sol·licitada i els SHA-256 oficials de les versions declarades. Anota les URL consultades.

Per a cada candidat:

1. Valora la procedència declarada i les evidències que la recolzen. Distingix allò que se sap d’allò que només s’afirma.
2. Calcula el SHA-256 i compara’l amb el de l’instal·lador EXE de la mateixa versió. Comprova també si correspon al de la versió requerida.
3. Verifica la signatura Authenticode i consulta el subjecte del certificat. Anota l’estat i el signant, o indica que no n’hi ha. Una signatura present no equival a una signatura vàlida.
4. Determina si el fitxer compleix tots els requisits. Justifica la decisió —**autoritzar**, **no autoritzar** o **pendent de verificació**— i indica què faries si no els compleix.

### Ajuda de PowerShell

Des de la carpeta que conté A, B, C i D, canvia **A** per la carpeta que estigues analitzant:

```powershell
Get-FileHash -LiteralPath .\A\KeePass-Setup.exe -Algorithm SHA256
$sig = Get-AuthenticodeSignature -LiteralPath .\A\KeePass-Setup.exe
$sig | Format-List Status,StatusMessage
$sig.SignerCertificate | Format-List Subject,Issuer,Thumbprint
(Get-Item -LiteralPath .\A\KeePass-Setup.exe).VersionInfo |
  Format-List ProductName,ProductVersion,FileVersion
```

La informació de versió del fitxer és una pista, no una prova d’autenticitat. Si el fitxer no conté metadades o PowerShell no pot identificar-lo com a executable, registra el resultat. No l’executes per a esbrinar la versió.

## 3. Informe d’autorització

Completa la fitxa amb les comprovacions i la decisió per a **A**, **B**, **C** i **D**. Mostra al professor l’informe abans d’instal·lar res.

Si autoritza un candidat:

1. instal·la’l només en la màquina virtual;
2. comprova la versió des del menú d’ajuda de l’aplicació;
3. aporta una captura de la comprovació final.

Si no es pot verificar, no l’instal·les i justifica-ho.

## Lliurament

Entrega la fitxa en PDF amb:

- els hashes complets;
- les URL de referència;
- les evidències de les signatures;
- les decisions justificades;
- una captura de la comprovació final, si s’ha autoritzat una instal·lació.

No cal un manual de comandes.

## Qualificació

| Ítem | Pes |
| --- | ---: |
| Experiment amb hashes | 15% |
| Verificació de l’origen | 20% |
| Comprovació de la integritat | 20% |
| Verificació de signatures | 20% |
| Decisió i justificació tècnica | 25% |
| **Total (RA3.d)** | **100%** |

## Recursos de consulta

- [Documentació de `Get-FileHash`](https://learn.microsoft.com/es-es/powershell/module/microsoft.powershell.utility/get-filehash)
- [Documentació de `Get-AuthenticodeSignature`](https://learn.microsoft.com/es-es/powershell/module/microsoft.powershell.security/get-authenticodesignature)

