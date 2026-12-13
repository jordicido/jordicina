---
hide:
  - navigation
---
# Activitat final. SecureOffice VLC II: Pla de seguretat activa

## Criteris d'avaluació treballats

**RA3.** Aplica mecanismes de seguretat activa descrivint les seues característiques i relacionant-les amb les necessitats d'ús del sistema informàtic.

| Criteri | Què es treballa | Evidència en el projecte |
| --- | --- | --- |
| **RA3.a** | Plans de contingència i actuació davant de fallades de seguretat. | Aplicació del pla a situacions de crisi simulades. |
| **RA3.b** | Classificació dels principals tipus de programari maliciós. | Anàlisi argumentada de les amenaces i dels incidents reals. |
| **RA3.c** | Actualitzacions periòdiques dels sistemes. | Disseny i justificació d'una política d'actualitzacions. |
| **RA3.d** | Verificació de l'origen i l'autenticitat de les aplicacions. | Procediment de verificació i exemple aplicat a una aplicació real. |
| **RA3.e** | Ferramentes de detecció i eliminació de programari maliciós. | Comparativa, selecció i proposta de configuració d'una solució antimalware. |
| **RA3.f** | Tècniques de recuperació de dades. | Proposta de recuperació davant de diferents situacions de pèrdua d'informació. |

Aquesta activitat té un caràcter principalment teòric i d'aplicació a un cas professional. Les evidències pràctiques d'actualització, verificació, instal·lació i prova de ferramentes i recuperació efectiva de dades es podran completar mitjançant activitats pràctiques posteriors.

## El repte

Han passat sis mesos des que **Mediterrània Tech, SL** va inaugurar les seues oficines a València. Les mesures de seguretat passiva que vau proposar en el projecte [SecureOffice VLC](../../ut1/activitats/activitat-3-pla-microempresa.md) estan en funcionament i la direcció està satisfeta amb el resultat.

No obstant això, durant els últims mesos s'han produït diverses incidències:

- Un treballador ha instal·lat una aplicació descarregada d'una pàgina web poc fiable.
- Alguns ordinadors porten mesos sense actualitzar-se.
- S'han eliminat accidentalment documents importants de l'empresa.
- Un treballador ha rebut un fitxer sospitós per correu electrònic.
- Cada treballador gestiona la protecció antivirus del seu equip de manera independent.
- No existeix un procediment clar d'actuació davant d'un incident informàtic.

La direcció està preocupada:

> «Hem invertit molts diners a protegir físicament els nostres sistemes, però no sabem si estem preparats per afrontar un ciberatac. Necessitem saber què hem de fer abans, durant i després d'un incident.»

Per això, Mediterrània Tech torna a contractar els vostres serveis com a empresa de consultoria informàtica.

La vostra missió és dissenyar un **pla integral de seguretat activa**, seleccionar les solucions més adequades, elaborar un pressupost realista i defensar la vostra proposta davant de la direcció de l'empresa.

No guanya necessàriament la proposta més cara ni la que incloga més tecnologia. Guanya la proposta que millor respon a les necessitats reals de l'empresa i que està millor justificada.

## L'empresa

Es manté l'escenari del projecte anterior: Mediterrània Tech té 20 treballadors i preveu arribar a uns 30 durant els pròxims anys. Treballa amb documentació de clients i necessita garantir la confidencialitat, la integritat i la disponibilitat de la informació.

L'equipament disponible és el següent:

- 24 ordinadors de sobretaula.
- 6 ordinadors portàtils.
- 2 servidors físics.
- 1 NAS.
- 1 firewall/router.
- 2 switches.
- 3 punts d'accés Wi-Fi.
- 1 rack de comunicacions.
- Impressores i altres dispositius de xarxa.

Per a aquest encàrrec, considereu que l'empresa utilitza sistemes Windows i Linux, aplicacions d'ofimàtica, navegadors web, correu electrònic i documents compartits. Podeu concretar la distribució dels sistemes operatius i altres detalls que necessiteu, sempre que indiqueu les hipòtesis adoptades.

No cal tornar a dissenyar la sala de servidors ni les mesures de seguretat passiva. Aprofiteu les decisions del projecte anterior sempre que siga possible, així com els coneixements sobre còpies de seguretat de la UP2.

## Pressupost

La direcció estableix un pressupost màxim de **5.000 € anuals + IVA** per al nou pla de seguretat activa.

Aquest pressupost pot incloure llicències, servicis externs, manteniment, formació i altres costos associats a les mesures proposades. No heu de tornar a comprar els equips informàtics de l'empresa.

No és obligatori gastar tot el pressupost. Els preus han de ser raonablement reals i s'ha d'indicar la font. Si un fabricant no publica el preu, indiqueu que és una estimació o que cal sol·licitar un pressupost; no inventeu una tarifa oficial.

## Què heu de dissenyar?

### 1. Anàlisi d'amenaces i programari maliciós

**RA3.b**

Investigueu els principals tipus de programari maliciós: virus, cucs, troians, ransomware, spyware, keyloggers, adware i bots, entre altres que considereu rellevants.

Per a cada tipus, expliqueu breument com funciona, com pot arribar a un equip, quines conseqüències podria tindre per a Mediterrània Tech, quins indicis permetrien sospitar d'una infecció i quines mesures podrien reduir el risc.

Podeu organitzar l'anàlisi en una taula com aquesta:

| Tipus de malware | Via d'entrada | Conseqüències | Indicis | Probabilitat | Impacte | Mesures preventives |
| --- | --- | --- | --- | --- | --- | --- |
| ... | ... | ... | ... | ... | ... | ... |

Seleccioneu les tres amenaces que considereu prioritàries per a l'empresa i justifiqueu la vostra elecció. Tingueu en compte que un mateix incident pot combinar diferents tipus de malware i que un símptoma no demostra necessàriament una infecció.

Investigueu també **dos incidents reals de ciberseguretat** que hagen afectat empreses. Expliqueu què va ocórrer, quines conseqüències va tindre i què podria aprendre Mediterrània Tech d'aquests casos. Indiqueu les fonts consultades i distingiu els fets confirmats de les hipòtesis.

### 2. Política d'actualització dels sistemes

**RA3.c**

La direcció vol evitar que els equips es queden desactualitzats, però tampoc vol interrompre constantment el treball dels empleats.

Dissenyeu una política d'actualitzacions que determine:

- Quins sistemes operatius, aplicacions i dispositius s'han d'actualitzar.
- Amb quina freqüència es comprovaran i aplicaran les actualitzacions.
- Quines actualitzacions es poden automatitzar i quines necessiten una revisió prèvia.
- Com es prioritzaran les vulnerabilitats crítiques.
- Qui serà responsable del manteniment.
- Com es planificaran els reinicis i les finestres de manteniment.
- Com es verificarà que les actualitzacions s'han aplicat correctament.
- Què es farà si una actualització provoca problemes.

Investigueu una vulnerabilitat real que afecte algun programari que podria utilitzar Mediterrània Tech. Identifiqueu el seu codi CVE, si en té, els productes o versions afectats, les possibles conseqüències i la solució publicada pel fabricant.

No n'hi ha prou amb dir que «cal actualitzar tots els ordinadors». Heu de proposar un procediment que l'empresa puga aplicar de manera regular.

### 3. Política d'instal·lació i verificació del programari

**RA3.d**

Actualment, els treballadors poden descarregar i instal·lar aplicacions lliurement. La direcció vol reduir aquest risc sense dificultar innecessàriament el treball diari.

Definiu una política que establisca qui pot instal·lar programari, quines fonts de descàrrega s'autoritzen, com se sol·licita una aplicació nova i què cal fer davant d'un fitxer sospitós.

Dissenyeu un procediment de verificació que permeta comprovar l'origen i l'autenticitat del programari abans d'autoritzar-ne la instal·lació. Expliqueu el paper dels hashes, les signatures digitals i les fonts de confiança, així com les limitacions de cada mecanisme.

Trieu **una aplicació real** que podria necessitar Mediterrània Tech i mostreu, amb informació del fabricant, com aplicaríeu el vostre procediment. Indiqueu l'origen oficial, la versió i els mecanismes de verificació disponibles. Podeu incloure captures o una comprovació real si disposeu dels mitjans necessaris; en cas contrari, indiqueu clarament que es tracta d'una proposta de verificació.

### 4. Selecció d'una solució antimalware

**RA3.e**

La direcció vol implantar una solució de protecció adequada per als ordinadors i servidors de l'empresa.

Investigueu almenys **tres solucions antimalware reals**. Podeu considerar alternatives gratuïtes, comercials o empresarials, sempre que valoreu si són adequades per a aquest entorn.

| Característica | Solució A | Solució B | Solució C |
| --- | --- | --- | --- |
| Cost anual i tipus de llicència | | | |
| Compatibilitat amb Windows i Linux | | | |
| Compatibilitat amb servidors | | | |
| Protecció en temps real | | | |
| Protecció contra ransomware | | | |
| Gestió centralitzada | | | |
| Actualització de signatures i del motor | | | |
| Quarantena i eliminació d'amenaces | | | |
| Alertes i informes | | | |
| Limitacions | | | |

Seleccioneu la solució o combinació de solucions que considereu més adequada. Justifiqueu quins equips quedaran protegits, quantes llicències necessitareu i per què heu triat aquesta alternativa en lloc de les altres.

Definiu també com es configuraria, com es mantindria actualitzada, amb quina freqüència es realitzarien anàlisis, qui revisaria les alertes i com es comprovaria que funciona correctament. Expliqueu com faríeu una prova segura amb EICAR, sense utilitzar programari maliciós real ni desactivar les proteccions.

### 5. Pla de contingència i resposta a incidents

**RA3.a**

L'empresa necessita un protocol que permeta saber què fer quan es produeix un incident de seguretat, encara que el tècnic habitual no estiga disponible.

Elaboreu un pla de contingència que incloga, com a mínim:

- Responsables i funcions dels treballadors, tècnics i direcció.
- Canals de comunicació i registre de les incidències.
- Nivells de gravetat i criteris per a escalar un incident.
- Procediments de detecció, identificació, contenció, anàlisi i erradicació.
- Recuperació dels sistemes i verificació abans de tornar-los a posar en servici.
- Documentació de l'incident i mesures per a evitar que es repetisca.
- Situacions en què serà necessari recórrer a ajuda externa especialitzada.

Representeu el procediment general mitjançant un **diagrama de flux** que ajude a prendre decisions durant un incident.

El pla ha de ser concret i utilitzable: ha de quedar clar qui actua, què ha de fer i en quines condicions pot donar l'incident per resolt.

### 6. Pla de recuperació de dades

**RA3.f**

Tot i disposar de còpies de seguretat, l'empresa pot patir situacions de pèrdua d'informació.

Investigueu diferents tècniques i ferramentes de recuperació de dades, valorant les seues possibilitats i limitacions. Podeu considerar la restauració de còpies de seguretat, versions anteriors, imatges del sistema, TestDisk, PhotoRec, Recuva o servicis especialitzats, segons el cas.

Determineu com actuaria Mediterrània Tech davant de les situacions següents:

| Situació | Actuació proposada | Ferramenta o tècnica | Limitacions |
| --- | --- | --- | --- |
| Eliminació accidental d'un fitxer. | | | |
| Formatatge accidental d'un disc. | | | |
| Fallada física d'un disc dur. | | | |
| Fitxers xifrats per ransomware. | | | |
| Sistema operatiu que no arranca. | | | |
| Còpia de seguretat corrupta. | | | |

Justifiqueu quan és preferible restaurar una còpia i quan té sentit intentar recuperar dades del suport original. Indiqueu quines precaucions cal prendre per a no empitjorar la situació, com es verificaria la informació recuperada i quan seria necessari recórrer a especialistes.

No pressuposeu que sempre serà possible recuperar totes les dades. Expliqueu què faria l'empresa si la recuperació no fora possible.

### 7. Formació i conscienciació dels treballadors

La seguretat de l'empresa no depén únicament de les ferramentes instal·lades. Els treballadors també han de saber identificar conductes de risc i comunicar incidències.

Proposeu un pla breu de conscienciació que indique quins continguts es treballaran, amb quina freqüència i com es comprovarà que la formació resulta útil.

Com a material per als treballadors, dissenyeu un **cartell informatiu d'una pàgina amb deu normes bàsiques de ciberseguretat** adaptades a Mediterrània Tech. Ha de ser clar, visual i comprensible per a personal no tècnic.

### 8. Pressupost i manteniment

Elaboreu el pressupost anual del pla de seguretat activa.

| Element o servici | Quantitat | Cost unitari | Cost anual | Font | Justificació |
| --- | --- | --- | --- | --- | --- |
| Llicències antimalware | | | | | |
| Manteniment | | | | | |
| Formació | | | | | |
| ... | | | | | |
| **Total sense IVA** | | | | | |

Distingiu els costos recurrents dels costos inicials, si n'hi ha. Si proposeu una ferramenta gratuïta, tingueu en compte el possible cost de configuració i manteniment. Eviteu comptabilitzar dues vegades un mateix servici.

Prepareu també un calendari de manteniment preventiu que arreplegue les actuacions periòdiques previstes en els apartats anteriors, la seua freqüència i les persones responsables.

## Quatre situacions de crisi

La direcció vol comprovar si el vostre pla funcionaria quan apareguera un problema real. Apliqueu les decisions i els procediments del vostre projecte als quatre casos següents.

### Situació A. Ransomware

Un treballador informa que no pot obrir els documents compartits. Alguns fitxers apareixen xifrats i es mostra un missatge que demana diners per recuperar-los.

### Situació B. Aplicació sospitosa

Un treballador ha instal·lat una aplicació gratuïta per convertir documents PDF, descarregada d'una web no oficial. L'antivirus ha generat una alerta i l'equip presenta un comportament anòmal.

### Situació C. Vulnerabilitat crítica

Es publica una vulnerabilitat crítica que afecta el sistema operatiu de 24 ordinadors de l'empresa. El fabricant ha publicat una actualització de seguretat, però una part dels equips s'utilitza per a tasques que no es poden interrompre fàcilment.

### Situació D. Pèrdua d'informació

Un treballador elimina accidentalment una carpeta amb documentació important dels clients. La còpia de seguretat més recent disponible no conté tots els documents perduts.

Per a cadascun dels casos, expliqueu:

1. Quin és el problema i quins riscos presenta per a l'empresa.
2. Quines comprovacions necessiteu abans de prendre una decisió.
3. Qui ha d'actuar i a qui s'ha d'informar.
4. Quines actuacions realitzaríeu i en quin ordre, seguint el vostre pla de contingència.
5. Quines ferramentes o mesures del vostre pla utilitzaríeu.
6. Com comprovaríeu que el problema està resolt i que es pot reprendre l'activitat amb seguretat.
7. Què canviaríeu per a reduir la probabilitat que torne a ocórrer.

No es tracta de copiar quatre protocols genèrics d'Internet, sinó d'aplicar **el vostre propi pla de seguretat** a les necessitats de Mediterrània Tech.

## Ús d'intel·ligència artificial

Podeu utilitzar ferramentes d'intel·ligència artificial per a investigar, generar idees, comparar solucions, preparar esquemes o millorar la presentació.

La IA pot proposar. **Vosaltres heu de decidir.**

Una resposta generada per IA no és una font tècnica. Cal contrastar els preus, les característiques dels productes, les vulnerabilitats, els procediments i les altres dades rellevants amb fonts fiables, preferiblement documentació oficial dels fabricants o organismes especialitzats.

Incloeu al final de l'informe un apartat breu que indique quines ferramentes d'IA heu utilitzat, amb quina finalitat, un exemple d'una proposta acceptada, un exemple d'una proposta modificada o descartada i com heu verificat la informació.

Totes les investigacions han de ser defensives. No heu de descarregar ni executar malware real ni utilitzar dades personals o sistemes de tercers per a fer proves.

## Lliuraments

### 1. Informe tècnic

Entregueu un document professional en PDF que continga:

- Portada i resum executiu.
- Anàlisi d'amenaces i incidents reals.
- Política d'actualitzacions.
- Política d'instal·lació i verificació del programari.
- Comparativa i selecció de la solució antimalware.
- Pla de contingència i diagrama de flux.
- Pla de recuperació de dades.
- Pla de conscienciació i cartell informatiu.
- Pressupost i calendari de manteniment.
- Resolució de les quatre situacions de crisi.
- Fonts consultades i ús de la IA.

No hi ha un nombre mínim de pàgines. L'informe ha de ser complet, clar i professional, sense informació de farciment. Podeu utilitzar taules, esquemes i diagrames per a sintetitzar la informació.

### 2. Presentació i defensa de la proposta

Imagineu que el professor representa la direcció de Mediterrània Tech i que vosaltres sou l'empresa de consultoria que ha de presentar i defensar la proposta.

Disposeu de **10 minuts de presentació i 5 minuts de preguntes**, amb un màxim de **12 diapositives**.

La presentació no ha de ser una lectura de l'informe ni una recopilació de definicions. Ha de permetre a la direcció entendre els riscos principals, les decisions que heu pres, el funcionament del pla, el seu cost i els avantatges de la vostra proposta.

Podeu seguir aquesta estructura orientativa:

1. Presentació de la proposta i situació actual de l'empresa.
2. Amenaces prioritàries i riscos.
3. Política d'actualitzacions i instal·lació de programari.
4. Solució antimalware seleccionada i justificació.
5. Pla de contingència i resposta a incidents.
6. Estratègia de recuperació de dades.
7. Exemple d'aplicació del pla a una situació de crisi.
8. Pressupost, manteniment i conclusions.

Durant la defensa, el professor podrà plantejar una **situació de crisi nova** que no aparega en l'enunciat. Haureu de respondre aplicant el vostre pla i justificant les decisions que prengueu. Si el treball es realitza en equip, tots els membres hauran de participar i demostrar que comprenen la proposta.

## Avaluació

Es valorarà especialment l'adequació de les mesures a Mediterrània Tech, el rigor tècnic, la justificació de les decisions, la coherència entre les diferents parts del pla, la viabilitat del pressupost, la qualitat de les fonts i la capacitat de defensar la proposta.

La qualificació s'associarà als criteris d'avaluació treballats. La presentació i les preguntes serviran per a comprovar la comprensió individual dels continguts i la capacitat d'aplicar-los a situacions noves.

Recordeu: l'objectiu no és dissenyar el pla de seguretat més extens, sinó un pla **realista, coherent i aplicable** a les necessitats de l'empresa.

[6. Tècniques de recuperació de dades](../06-recuperacio-dades.md) · [Pàgina principal de la UP3](../../ut3-seguretat-activa.md)
