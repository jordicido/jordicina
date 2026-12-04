---
hide:
  - navigation
---
# Activitat 2. Instal·lar o no instal·lar?

**UP3 – Mecanismes de seguretat activa · RA3.d · Individual · Ubuntu**

## Context

OfiCat necessita instal·lar **VeraCrypt 1.26.31**, una aplicació de xifratge, en els equips Ubuntu del departament. Han arribat quatre fitxers que es presenten com a paquets d’instal·lació. Com a tècnic/a, has de verificar-los abans d’autoritzar cap instal·lació.

La política de l’empresa exigix una font oficial contrastada, un SHA-256 coincident amb la referència de la versió i plataforma correctes, una signatura PGP vàlida de la clau oficial i la versió requerida compatible amb el sistema. Si falla alguna comprovació, no autoritzes el paquet.

## Material

- Màquina virtual Ubuntu —referència: 24.04 LTS, amd64—, amb instantània i terminal.
- `Mostres_Activitat_2_Linux.zip` del professor: quatre carpetes **A**, **B**, **C** i **D** amb `veracrypt.deb`, un tiquet `procedencia.txt` i, si està disponible, `veracrypt.deb.sig`.
- Clau pública i referències de consulta incloses al ZIP; contrasta-les amb fonts oficials.
- Fitxa de treball editable.

!!! warning "Normes del laboratori"
    No instal·les cap mostra sense permís del professor. No executes scripts ni binaris dels paquets. Usa dades fictícies, no desactives proteccions i no forces la confiança de GPG. Els tiquets són simulats.

## 1. Experiment amb hashes (15%)

Crea un fitxer de text, calcula el SHA-256, copia’l amb un altre nom i calcula el hash de la còpia. Modifica un caràcter en la còpia i torna a calcular-lo. Registra els tres hashes complets i explica què demostren respecte al nom i al contingut.

```bash
sha256sum original.txt
cp original.txt copia.txt
sha256sum copia.txt
# Edita un caràcter de copia.txt i guarda-la.
sha256sum copia.txt
```

## 2. Repte: audita els quatre paquets

Obri els tiquets i consulta la [web oficial de VeraCrypt](https://veracrypt.io/en/Downloads.html) i les [releases oficials](https://github.com/veracrypt/VeraCrypt/releases). Comprova la versió i arquitectura de la MV (`lsb_release -rs`, `dpkg --print-architecture`). Localitza els hashes dels paquets gràfics `.deb` corresponents a les versions declarades, no els de les signatures, AppImage o altres plataformes.

Prepara un clauer de laboratori separat, des de la carpeta de mostres:

```bash
mkdir -p .gpg-oficat
chmod 700 .gpg-oficat
gpg --homedir "$PWD/.gpg-oficat" --show-keys --with-fingerprint VeraCrypt_PGP_public_key.asc
```

Compara l’empremta completa de la clau amb la publicada independentment pel fabricant. Importa-la només si coincideix:

```bash
gpg --homedir "$PWD/.gpg-oficat" --import VeraCrypt_PGP_public_key.asc
```

Per a cada candidat, canviant **A** per la carpeta corresponent:

```bash
file A/veracrypt.deb
dpkg-deb -f A/veracrypt.deb Package Version Architecture
sha256sum A/veracrypt.deb
gpg --homedir "$PWD/.gpg-oficat" --verify A/veracrypt.deb.sig A/veracrypt.deb
echo $?
```

L’última comanda mostra el codi d’eixida de GPG —**0** indica èxit de la verificació, però cal comprovar també la clau—. Si falta la signatura, anota-ho. Una bona signatura pot anar acompanyada d’un avís de confiança local: no ignores l’avís; comprova l’empremta oficial. Si hi ha una signatura incorrecta, un error o metadades absents, registra el resultat i no executes el paquet. Les metadades del paquet no són proves d’autenticitat.

Per a cada mostra registra:

- procedència i URL de referència;
- versió declarada i observada;
- hash complet i comparació amb la versió declarada i la requerida;
- resultat GPG i signant;
- decisió argumentada.

## 3. Informe d’autorització

Mostra les decisions al professor. Només amb la seua autorització, i substituint **X** per la carpeta acceptada:

```bash
sudo apt install ./X/veracrypt.deb
veracrypt --version
```

No instal·les versions antigues ni mostres no verificades. Si no es pot instal·lar per dependències, compatibilitat o falta de confiança, documenta-ho.

## Lliurament

Entrega la fitxa en PDF amb hashes complets, fonts, evidències de les signatures —captures o eixida textual—, decisions i comprovació final. No cal un manual de comandes.

## Qualificació

| Ítem | Pes |
|---|---:|
| Experiment amb hashes | 15% |
| Verificació de l’origen | 20% |
| Comprovació de la integritat | 20% |
| Verificació de signatures | 20% |
| Decisió i justificació tècnica | 25% |
| **Total (RA3.d)** | **100%** |

