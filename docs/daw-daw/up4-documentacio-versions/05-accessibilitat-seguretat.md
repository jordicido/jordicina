---
hide:
  - navigation
---
# UP4.5. Accessibilitat i seguretat del control de versions

**Criteri d'avaluació: CE6.f**

## 1. Protecció de la informació

Els repositoris poden contindre codi font, documentació, configuracions i informació important per al funcionament d'una aplicació. Cal garantir que les persones autoritzades puguen accedir al projecte i que la informació estiga protegida davant d'accessos indeguts, modificacions accidentals i pèrdua de dades.

## 2. Accessibilitat controlada

Les plataformes com GitHub, GitLab i Bitbucket permeten assignar permisos a usuaris i equips. No totes les persones necessiten el mateix nivell d'accés:

| Perfil orientatiu | Permís necessari |
| --- | --- |
| Lector | Consultar o clonar el repositori, si té autorització. |
| Desenvolupador | Proposar i publicar canvis segons les regles del projecte. |
| Responsable de revisió | Revisar contribucions i aprovar integracions quan tinga els permisos necessaris. |
| Administrador | Gestionar permisos, configuració i polítiques del repositori. |

S'ha d'aplicar el **principi de mínim privilegi**: concedir únicament els permisos que cada persona necessita.

El caràcter distribuït de Git permet treballar amb una còpia local sense connexió. L'accés al repositori remot continua requerint les autoritzacions corresponents. Revocar un permís remot no elimina les còpies que una persona ja haja descarregat.

## 3. Seguretat de la informació i del codi

- **Autenticació:** comprova la identitat de la persona que intenta accedir. És recomanable activar l'autenticació de doble factor (2FA).
- **Autorització:** determina les operacions que pot fer un usuari autenticat.
- **Xifrat en trànsit:** utilitza HTTPS o SSH per protegir la comunicació amb el repositori remot.
- **Còpies de seguretat:** planifica còpies periòdiques independents i comprova que es poden restaurar. Una plataforma remota i l'historial Git són útils, però no substituïxen per si mateixos una política de còpies.
- **Historial de revisions:** facilita investigar canvis i recuperar revisions anteriors, o revertir canvis erronis.
- **Repositoris privats:** restringixen la visibilitat a les persones autoritzades quan el projecte no ha de ser públic.

## 4. Auditoria i supervisió

L'auditoria permet examinar les modificacions, els responsables i les decisions d'integració.

Les pull requests i les revisions de codi permeten revisar canvis abans d'incorporar-los a la branca principal. Els commits conserven dades d'autoria i dates, i les plataformes poden oferir registres addicionals d'activitat, segons les seues característiques.

```bash
git log --format=fuller
git show HEAD
git diff HEAD~1 HEAD
```

L'última instrucció pressuposa que el repositori té almenys dos commits. L'historial és útil per a la traçabilitat, però les dades d'autoria d'un commit no són una prova suficient de la identitat real de l'autor.

## 5. Ferramentes i bones pràctiques

GitHub i GitLab oferixen control d'accés, autenticació mitjançant HTTPS o SSH i mecanismes de revisió. En projectes compartits és recomanable revisar els permisos periòdicament, retirar accessos innecessaris i comprovar les còpies de seguretat.

### 5.1. Protecció de credencials i fitxers sensibles

**Ampliació pràctica:** la protecció del repositori inclou evitar que es publiquen contrasenyes, tokens, claus privades o configuracions de producció.

Exemple de `.gitignore` per a un projecte PHP:

```gitignore
.env
.env.local
*.log
/vendor/
/build/
```

Podem compartir un fitxer `.env.example` amb noms de variables i valors ficticis, sense secrets:

```dotenv
DB_HOST=localhost
DB_NAME=projecte
DB_USER=usuari_exemple
DB_PASSWORD=
```

`gitignore` no deixa de seguir automàticament els fitxers que ja es troben en l'historial. Si s'ha publicat una credencial real, cal revocar-la o rotar-la immediatament i gestionar la seua eliminació de l'historial quan siga necessari. Eliminar simplement el fitxer de l'últim commit no és suficient.

### 5.2. Protecció de la branca principal

Configura, quan el servei i el pla ho permeten, regles de protecció de `main` que exigisquen pull requests, revisions i comprovacions automàtiques, i que restringisquen modificacions forçades o eliminacions accidentals.

### 5.3. Exemple de còpia del repositori

```bash
git clone --mirror https://github.com/USUARI/PROJECTE.git projecte-backup.git
```

Emmagatzema la còpia en una ubicació segura i independent. La còpia Git no inclou necessàriament les issues, les pull requests, els secrets ni totes les dades pròpies de la plataforma; cal considerar-les per separat en la política de còpies.


[Anterior: UP4.4](04-control-versions-git.md) · [Següent: UP4.6](06-github-actions-ci.md)
