# Remise — Équipe 13

## A. Expérimentation

### Fiche d'expérience

| Scénario | Heure simulée | En attente (bus / Uber) | Bus FULL | Attente moyenne | Trajet porte-à-porte | Prix moyen d'un trajet | Rythme du moteur en ×16 |
|----------|---------------|-------------------------|----------|-----------------|----------------------|------------------------|-------------------------|
| defaut | 6:00 → 16:14 | 30 / 3 | 1 / 14 | 28,0 min | 94,6 min | 6,02 \$ | ≈ 320 / 320 : tient |
| plus-de-bus | 6:00 → 16:02 | 15 / 1 | 0 / 28 | 13,3 min | 63,3 min | 5,78 \$ | ≈ 320 / 320 : tient |
| sans-uber | 6:00 → 16:02 | 56 / 0 | 0 / 14 | 29,8 min | 102,0 min | 3,50 \$ | ≈ 320 / 320 : tient |
| terminus-populaires | 6:00 → 16:00 | 49 / 0 | 0 / 14 | 27,9 min | 91,4 min | 5,86 \$ | ≈ 320 / 320 : tient |
| ville-dense | 6:00 → 16:26 | 37 / 0 | 0 / 14 | 27,0 min | 93,4 min | 5,25 \$ | ≈ 320 / 320 : tient |
| stress-test | 6:00 → 16:05 | 219 / 725 | 0 / 112 | 12,4 min | 80,8 min | 5,34 \$ | ≈ 320 / 320 : tient |
| correspondances-cheres | 16h46 | 32/2 | 0 | 27.9 min | 91.3 min | 6.15\$ | 320,2 ticks/s (visé 320) |
| flotte-uber.properties | 11h07 | 89/107 | 0 | 34.0 min | 84.7 min | 10.43\$ | 318,8 ticks/s (visé 320) |
| flotte-uber.properties | 11h03 | 61/77 | 0 | 32.0 min | 81.9 min | 12.42\$ | 320,3 ticks/s (visé 320) |
| flotte-uber.properties | 11h10 | 45/59 | 0 | 31.1 min | 78.3 min | 13.03\$ | 319,9 ticks/s (visé 320) |
| flotte-uber.properties | 11h05 | 31/45 | 0 | 29.0 min | 73.7 min | 13.20\$ | 320,4 ticks/s (visé 320) |
| flotte-uber.properties | 10h31 | 25/39 | 0 | 27.0 min | 67.5 min | 14.42\$ | 320,6 ticks/s (visé 320) |
| flotte-uber.properties | 10h26 | 24/39 | 0 | 26.0 min | 64.1 min | 14.17\$ | 319,3 ticks/s (visé 320) |
| flotte-uber.properties | 10h46 | 19/33 | 0 | 25.6 min | 65.2 min | 14.09\$ | 319,7 ticks/s (visé 320) |
| flotte-uber.properties | 10h53 | 8/19 | 0 | 26.0 min | 66.3 min | 13.76\$ | 320,6 ticks/s (visé 320) |
| flotte-uber.properties | 10h25 | 5/18 | 0 | 23.6 min | 66.5 min | 14.02\$ | 319,2 ticks/s (visé 320) |
| flotte-uber.properties | 11h02 | 10/29 | 0 | 24.6 min | 67.6 min | 13.53\$ | 319,6 ticks/s (visé 320) |
| grande-ville.properties | 16h32 | 117 | 0 | 26.6 min | 98.4 min | 4.57\$ | 320,8 ticks/s (visé 320) |
| gros-bus.properties | 16h34 | 21/1 | 0 | 24.6 min | 86.6 min | 6.09\$ | 320,8 ticks/s (visé 320) |
| gros-bus.properties | 16h22 | 25/1 | 0 | 24.7 min | 87.6 min | 6.37\$ | 319,9 ticks/s (visé 320) |
| gros-bus.properties | 16h27 | 21/2 | 0 | 23.4 min | 85.0 min | 5.90\$ | 319,7 ticks/s (visé 320) |
| gros-bus.properties | 16h28 | 29/6 | 0 | 24.2 min | 85.9 min | 6.09\$ | 320,9 ticks/s (visé 320) |
| gros-bus.properties | 16h20 | 25/2 | 1 | 23.7 min | 85.7 min | 6.13\$ | 319,9 ticks/s (visé 320) |
| gros-bus.properties | 16h25 | 30/3 | 1 | 28.6 min | 94.9 min | 5.83\$ | 319,8 ticks/s (visé 320) |
| heure-de-pointe-geante.properties | 16h22 | 24/2 | 0 | 23.1 min | 86.2 min | 5.26\$ | 319,7 ticks/s (visé 320) |

### Questions de discussion

#### defaut

**Les files se stabilisent-elles ?**
Oui. Le nombre de clients en attente reste presque le même toute la journée : 34 à 08:35, 33 à 12:43
et 33 à 16:14.

**Où se forment-elles : aux correspondances, aux arrêts isolés ? Pourquoi là ?**
Surtout aux correspondances. À 16:14, la plus grosse pastille de la carte (8 clients) est sur un arrêt
où se croisent deux lignes. Les arrêts simples n'ont que 1 à 3 clients. Une correspondance reçoit à
la fois les clients qui y commencent leur trajet et ceux qui changent de ligne. Chacun y attend une
ligne précise, qui ne passe que toutes les quelques dizaines de minutes.

#### plus-de-bus

**Même nombre total de places que des bus de 10 : qu'est-ce qui réduit le plus l'attente ?**
Plus de bus. Avec 20 places par ligne dans les deux cas :

| | 4 bus × 5 places | 2 bus × 10 places | Défaut (2 bus × 5 places) |
|-|------------------|-------------------|---------------------------|
| Attente moyenne à l'arrêt | **13,3 min** | 25,4 min | 28,0 min |
| Trajet porte-à-porte | **63,3 min** | 90,3 min | 94,6 min |

Doubler le nombre de bus divise l'attente par 2. Doubler la capacité ne la réduit que d'environ 10 %.

**Pourquoi la fréquence compte-t-elle autant que la capacité ?**
Un client attend surtout le prochain bus. Avec 2 fois plus de bus, ils passent 2 fois plus souvent,
donc l'attente est divisée par 2. La capacité n'aide que si les bus sont pleins, ce qui arrive
rarement : 1 bus FULL sur 14 au défaut à 16:14.

#### sans-uber

**Qui perd le plus quand l'Uber disparaît ?**
Les clients hors réseau : sans Uber, ils n'ont aucun moyen de se déplacer, et le scénario les retire.
Les clients du bus perdent aussi :

| | Défaut | sans-uber |
|-|--------|-----------|
| En attente à 8 h / 12 h / 16 h | 34 / 33 / 33 | 30 / 46 / 56 |
| Trajet porte-à-porte | 94,6 min | 102,0 min |
| Clients arrivés / apparus | 321 / 377 (85 %) | 289 / 362 (80 %) |

- La file ne se stabilise plus : elle grossit toute la journée (30 → 46 → 56), alors qu'elle reste
  stable au défaut.
- Les correspondances débordent : à 12:11, deux arrêts ont 13 et 10 clients en attente.
- Le trajet s'allonge de plus de 7 minutes, et une plus petite part des clients arrive à destination.

**Le prix moyen d'un trajet baisse : est-ce une bonne nouvelle pour tout le monde ?**
Non. Il tombe à 3,50 \$ seulement parce que les courses Uber, plus chères, ont disparu. Le service est
pire, et les recettes totales passent de 2 058 \$ (1 071 \$ bus + 987 \$ Uber) à 1 193,50 \$. Seule la
société de bus gagne un peu plus : 1 193,50 \$ contre 1 071 \$.

#### terminus-populaires

**Les bus du retour vers le centre sont-ils vides ?**
Souvent, oui. En observant après 16:00, plusieurs bus reviennent vers le centre complètement vides.
Il arrive qu'ils prennent quelques personnes pour les déposer à l'autre bout de la ligne, mais ça reste
rare. On a aussi relevé le nombre de passagers de chaque bus à 16:00 et à 16:02, et le sens dans
lequel il roulait entre ces deux observations :

| Sens du bus | Observations | Passagers en moyenne |
|-------------|--------------|----------------------|
| Vers un terminus (banlieue) | 16 | ≈ 1,5 sur 5 |
| Vers le centre | 9 | ≈ 0,7 sur 5 |

Les bus qui partent vers la banlieue transportent environ 2 fois plus de passagers que ceux qui
reviennent. Dans ce sens, ils se remplissent parfois trop vite à cause de la demande : une fois pleins
(FULL), ils ne prennent pas tout le monde, et des clients restent à l'arrêt en attendant le suivant.

Les clients s'accumulent aux correspondances proches du centre, où ils attendent un bus vers la
banlieue : à 16:00, les deux plus grosses pastilles ont 16 et 9 clients.

**Comment une vraie société de transport gérerait-elle ce déséquilibre ?**
Elle mettrait plus de bus dans le sens chargé, ferait demi-tour avant le terminus avec certains bus,
ou ajouterait des bus express vers la banlieue.

#### ville-dense

**Combien de nœuds de plus ?**
1 178 nœuds contre 811 au défaut, soit 367 de plus (+45 %). Il y a aussi 1 430 tronçons contre 917.

**Temps de chargement, rythme du moteur en ×16, durée des trajets : qu'est-ce qui change, et pourquoi ?**

| | Défaut | ville-dense |
|-|--------|-------------|
| Chargement de la carte | 309 ms | 336 ms |
| Rythme du moteur en ×16 | ≈ 320 / 320 | ≈ 320 / 320 |
| Trajet porte-à-porte | 94,6 min | 93,4 min |
| Attente moyenne à l'arrêt | 28,0 min | 27,0 min |

- **Chargement** : il ne prend que 27 ms de plus. La carte est générée une seule fois, puis gardée dans
  `transit.db`.
- **Rythme** : il ne change pas, il tient toujours la cible de 320. Le coût d'un tick dépend du nombre de véhicules et de clients, qui ne
  change pas ici, et pas du nombre de nœuds.
- **Trajets** : ils durent presque autant (93,4 min contre 94,6). Un tronçon prend toujours 1 minute
  pour 40 px, donc la durée dépend de la distance parcourue, pas du nombre d'intersections. La ville a
  la même taille et toujours 7 lignes de 2 bus.

#### stress-test

**Le rythme du moteur tient-il en ×16 ?**
Sur une journée, oui. Même après 12:00, quand la file Uber compte des centaines de clients, le rythme
reste à environ 320 ticks/s pour 320 visés. Le moteur tient, mais il travaille beaucoup plus : dans le
Gestionnaire des tâches, la charge du processeur monte jusqu'à environ 3 fois celle du début de la
journée. Sur la durée, le rythme finit toutefois par diminuer : par exemple, au jour 3 à 17:00 avec
l'option d'heure de pointe activée, il tombe à environ 170 ticks/s.

**Quelle partie du code ralentit le plus (indice : combien de demandes chaque Uber trie-t-il) ?**
`Uber.claimNearestRequest` : à chaque tick, chaque Uber libre trie toutes les demandes en attente pour
trouver la plus proche. À 16:05, la file d'attente Uber compte 725 clients : chaque Uber libre trie
donc 725 demandes pour n'en garder qu'une.

**La file Uber grossit : la mémoire aussi ?**
Oui, mais moins drastiquement que le processeur. La file d'attente Uber augmente rapidement pendant
toute la journée, sans aucun signe de baisse, alors que les 40 Uber sont tous occupés. La file Uber
passe d'environ 470 clients vers 12 h à plus de 700 vers 16 h. Aucun client n'abandonne, donc ils
restent tous en mémoire. Sur une courte durée, la hausse mémoire se remarque peu dans le Gestionnaire
des tâches : un client en attente prend très peu de place par rapport à ce que Java réserve au
départ. Sur une simulation plus longue, elle devient visible : la mémoire passe de 200 à 310 Mo
(+55 %), contre une hausse plus marquée du processeur, qui passe de 12 % à 27 % (plus du double).
C'est donc surtout le **processeur** qui souffre, car chaque Uber libre doit trier une file de plus
en plus longue, même si la mémoire finit aussi par grossir.

#### correspondances-cheres

**Les trajets porte-à-porte s'allongent-ils ? Les files se déplacent-elles d'arrêt ?**
Non, les trajets portes à porte ne s'allonge pas, car on part de 94.8 minute à 17:06 à 91.3 min à 16:46.
La différence temps d'attente est d'environ 3 minute de plus, en mode default c'est à 30.5 minute et en mode correspondances-cheres
c'est 27.9 minute. Les files ne se déplace pas tant que ca d'arrêt elle reste très clairement plus à gauche.

#### flotte-uber

**À partir de combien d'Uber la file verte arrête-t-elle de grossir ?**
Non la files n'arrête pas de grossir, car la files passe de 89 clients à 61 clients, ensuite de 61 clients à 45 clients et plus bas encore jusqu'à 10
de 45 clients à 31 clients. À chaque fois qu'on augmente le nombre de Uber la files diminue mais ils faudra continuer de l'augmenter.
Le nombre de uber nécessaire pour avoir une files à zéro est impossible à atteindre, même après avoir chosi 30 uber, elle dimimue continuellement mais ne tombe jamais
à zéro de façon permanent

Valeurs de `fleet.ubers` indiquées dans le fichier : `5`, `8`, `10`, `12`, `14`, `16`, `20`, `25`, `30` (active : `30`).

#### grande-ville

*(Aucune question ni réponse écrite dans `grande-ville.properties`.)*

#### gros-bus

**Quelle capacité minimale suffit pour que la file jaune reste stable ?**
La capacité minimal qui suffit pour que la file jaune reste stable est de 7

Valeurs de `fleet.busCapacity` indiquées dans le fichier : `40`, `20`, `10`, `7`, `6`, `5` (active : `6`).

#### heure-de-pointe-geante

**Est-ce que plusieurs bus avec 40 place c'est assez pour une grosse demande quand les ubers son occupé?**
Oui plusieurs bus avec 40 place c'est assez pour une grosse demande quand les ubers ne son pas
disponible par contre il reste 2 client dans la files

### Limites du modèle

#### 1. Il n’y a pas de trafic

Dans la simulation, les bus et les Uber roulent toujours à la même vitesse.

Quand on a ajouté des bus, le temps d’attente moyen est passé de 28 à 13,3 minutes. Dans la vraie vie, les bus peuvent rester pris dans le trafic. On gagnerait donc peut-être moins de temps.

On pourrait faire ralentir les véhicules quand il y a beaucoup de monde sur la route.

#### 2. Les clients ne peuvent pas marcher jusqu’à un arrêt

Même si un arrêt est à deux minutes de marche, un client peut devoir prendre un Uber pour tout le trajet.

Dans la vraie vie, il pourrait marcher jusqu’à l’arrêt et prendre le bus. La simulation peut donc nous faire croire qu’on a besoin de plus d’Uber et que les trajets coûtent plus cher en moyenne.

On pourrait laisser les clients marcher jusqu’à un arrêt proche et compter le temps de marche dans le trajet.

#### 3. Les clients ne peuvent pas changer d’avis

Une fois leur trajet choisi, les clients doivent le garder, même s’ils attendent longtemps.

Dans le scénario « stress-test », 219 clients attendaient le bus et 725 attendaient un Uber. Dans la vraie vie, certains clients pourraient se tanner d’attendre un Uber et prendre le bus. Il y aurait alors moins de gens qui attendent un Uber et plus de gens aux arrêts de bus.

On pourrait laisser les clients changer de trajet s’ils attendent trop longtemps ou si un bus passe et qu’il est déjà plein.

## B. Exploration

<details>
<summary><b>1. <code>model</code> — les données de la ville</b></summary>

**1.1. Comment trouve-t-on les voisins d'un nœud ? Décrivez la structure de CityMap.neighbors et expliquez les deux passes 
     de buildAdjacency. Pourquoi ne pas utiliser une List<List<Integer>> ?**

Réponse: La structure de city map c'est un tabelau 2d(int[][]), donc c'est un tableau avec deux type de colone, il y a
des lignes, des colones, chaque entrée c'est un noeud qui est son vosin par exemple Edge(a, b).
Les deux passes de buildAdjacency c'est la première c'est le compte des nodes pour l'espace alloué et le deuxième c'est
pour remplire les passes. La raison pour laquelle il ne faut pas utiliser List<List<Integer>> c'est pour la mémoire et pour 
synchroniser le moteur et l'interface graphique.


**1.2. CityMap n'a aucun setter et ses listes sont copiées avec List.copyOf. Qu'est-ce que ça garantit ? 
     Quel autre paquetage en profite, et sur quel thread ?**

Réponse: Ce que garanti le fait que citymap n'a aucun setter et ses listes son copiées avec List.copyOf c'est le fait que ça
empêche la modification, le vidage et le remplacement de tout les listes après la création de CityMap et aussi ca permet au threads de lire sans
race et condition ce qui améliore les performances. L'autre paquetage qui en profite c'est le UI et c'est sur le thread de l'interface.

**1.3. Quelle est la différence entre un arrêt, un arrêt de correspondance et un terminus ? 
    Pour chacun, quelle méthode de CityMap le reconnaît ?**

Réponse: La différence entre arrêt, arrêt de correspondance et terminus est que pour arrêt qu'au minimum une ligne de bus fait son arrêt, pour arrêt de correspondance
c'est un arrêt où un passager peut allez dans une autre ligne, le terminus c'est le point débart et le point de fin de chaque ligne de bus.
Pour l'arrêt la méthode que CityMap reconnaît est isStop(int nodeId), pour arrêt de correspondance c'est quoi isTransferStop(int nodeId) et pour terminus c'est terminals()

**1.4. Expérience : avec le débogueur, arrêtez-vous à la fin du constructeur de CityMap dans le scénario par défaut. 
     Combien de nœuds ? Quel est le degré du nœud 0 ?**

Réponse: Le nombre de Noeud est de 811 et le degré du noeud 0 est de 5 voisin qui son 80, 83, 87, 91, 95

</details>

<details>
<summary><b>2. <code>settings</code> — les réglages</b></summary>

**1. Où sont les valeurs par défaut ? Que se passe-t-il, pas à pas, quand on choisit `gros-bus` dans la fenêtre de lancement (de `ScenarioChooser` jusqu'à `Settings.from`) ?**

Les valeurs par défaut sont toutes dans `src/main/resources/simulation.properties`.

1. **`ScenarioChooser.java`** (`src/main/java/com/transit/ui/`) : la méthode `choose()` affiche la liste. Quand on clique sur « Lancer », elle appelle `Scenarios.load("gros-bus")`.
2. **`Scenarios.java`** (`src/main/java/com/transit/settings/`) : la méthode `load()` construit le chemin `/scenarios/gros-bus.properties`.
3. **`Resources.java`** (même dossier) : la méthode `open()` ouvre ce fichier avec `getResourceAsStream`.
4. **`Settings.java`** (même dossier) : la méthode `withOverrides()` appelle d'abord `readDefaults()`, qui lit `simulation.properties`. Ensuite, elle lit `src/main/resources/scenarios/gros-bus.properties` par-dessus. Seule `fleet.busCapacity` est remplacée.
5. **`Settings.java`** : la méthode `from()` lit chaque valeur avec la classe **`Keys.java`**, qui vérifie que c'est un nombre et qu'il est dans la plage permise. Elle crée ensuite l'objet `Settings`.
6. **`Main.java`** (`src/main/java/com/transit/`) reçoit ces réglages et démarre la `Simulation`.

**2. Pourquoi les scénarios sont-ils lus comme des ressources (`getResourceAsStream`) plutôt que comme des fichiers ? Qu'est-ce que ça change quand on lance avec le bouton Play ?**

Dans `Resources.java`, `getResourceAsStream` cherche le fichier avec le code compilé (dans `target/classes`), pas à un endroit précis sur le disque. Java le trouve donc peu importe d'où on lance le programme.

Avec le bouton Play, l'éditeur ne lance pas toujours le programme depuis le même dossier. Un chemin de fichier comme `src/main/resources/scenarios/...` pourrait ne pas être trouvé. Avec les ressources, ça fonctionne à tous les coups.

**3. Expérience : créez un scénario avec `fleet.busCapacity = 0`. Que se passe-t-il ? Quelle classe l'a refusé, et pourquoi est-ce mieux qu'un plantage plus tard dans la simulation ?**

On a créé un fichier `capacite-zero.properties` avec seulement `fleet.busCapacity = 0`, puis on l'a ouvert avec le bouton « Autre fichier… » de la fenêtre de lancement.

Résultat : une fenêtre « Scénario invalide » est apparue avec le message `fleet.busCapacity = 0 : hors plage [1 .. 100]`, et la simulation n'a pas démarré.

C'est la classe `Keys` (méthode `check()`) qui refuse la valeur. La plage 1 à 100 est donnée par `Settings.from()`. L'erreur est ensuite attrapée dans `ScenarioChooser`, qui affiche le message.

C'est mieux qu'un plantage plus tard, parce qu'on voit l'erreur tout de suite, avec le nom du réglage fautif. Si 0 passait, les bus ne prendraient jamais personne. La simulation tournerait avec des résultats faux ou planterait plus loin, et on aurait du mal à trouver la cause.

</details>

<details>
<summary><b>3. <code>graph</code> — Dijkstra générique</b></summary>

**3.1.Expliquez le rôle de la PriorityQueue dans ShortestPath.find. Que contient chaque entrée ?**

Réponse: Le rôle de PriorityQueue dans shortestPath.find est de sélectionner à chaque itération le prochain noeud
qui a le coût cumulé le plus petit. Chaque entré contient l'id du noeud et le coût cumulé
  
  
**3.2. Que sont les entrées « périmées » (stale) ? Pourquoi les ignorer plutôt que de les retirer de la file ?**

Réponse: Une entrées « périmées » c'est un ancien noeud qui était le meilleur mais qui maintenant ne les plus. La raison pourquoi c'est mieux de les ignorer plutôt que de les
retirer de la file est parce que ca un coût énorme pour retirer, à chaque fois il faut utiliser une notation en O(n) 
ce qui est assez long et aussi c'est plus simple et sécuritaire à faire.

    
**3.3. ShortestPath ne parle jamais de bus ni d'Uber. Trouvez ses trois utilisations dans le projet et, pour chacune, dites ce qu'est un nœud et ce que coûte un pas.**

Réponse: Les trois utilisation de ShortestPath dans le projet son map.BusLinePlanner, trip.TripPlanner et trip.Roads. L'utilisation nommer map.BusLinePlanner
c'est une intersection du réseau, un pas ça coûte la longueur de la route. L'utilisation nommer trip.TripPlanner c'est un état bording ce qui veut dire un arrêt et une ligne et le coût
c'est plusieur minute de trajet. L'utilisation nommer trip.Roads c'est chacun des noeuds de la route et le coût c'est 1 minute par trançon.

    
**3.4. Quelle est la complexité de find en fonction du nombre de nœuds et de pas ?**

Réponse: O((V + E) log V)

</details>

<details>
<summary><b>4. <code>trip</code> — les trajets</b></summary>

**4.1 Qu'est-ce qu'un Boarding ? Pourquoi le nœud du graphe de recherche est-il une paire (arrêt, ligne) et pas simplement un arrêt ? Donnez un exemple où ça change le résultat.**

Réponse: Un boarding c'est l'état d'un des passager qui est dans un arrêt sur une ligne de bus. La raison pourquoi le noeud d'un graphe de recherche est un paire(arrêt, ligne)
c'est parce que pour un arrêt changer à chaque fois de bus prend beaucoup trop de temps, donc c'est mieux de resté dans le même bus tout le long du trajet


**4.2 Comment TripPlanner.toRides transforme-t-il une suite de Boarding en une liste de BusRide ?**

Réponse: La façon dont TripPlanner.toRides transforme la suite de Boarding en une liste de BusRide c'est groupent tout ensemble par ligne consécutive
 
  
**4.3 Pourquoi Ride est-elle une interface sealed ? Où le projet profite-t-il du switch sur ses deux implémentations ?**

Réponse: La raison pourquoi Ride est une interface sealed c'est parce que ca permet de limiter explicitement les types de trajets.
Le projet profit du switch dans tout ce qui touche les coûts et tout ce qui touche l'itinéraire.

**4.4 Pourquoi les tarifs (Fares) sont-ils en cents dans un long ? Donnez un exemple d'erreur que causerait un double.**

Réponse: Pour avoir des résultats qui saute au yeux et qui son exacte.

</details>

<details>
<summary><b>5. <code>agent</code> — les acteurs</b></summary>

**5.1. Que fait un Bus quand il arrive à un terminus ? Suivez update et departToNextNode.**

Réponse: Ce que fait un Bus quand il arrive au terminus il fait son temps d'arrêt ensuite il fait un demi-tour.

**5.2  Dessinez la machine à états d'un Customer (WAITING, ASSIGNED, IN_TRANSIT, ARRIVED) : quelles méthodes font passer d'un état à l'autre, et qui les appelle (le client ou l'Uber) ?**


Réponse: WAITING -> (on assigne le bon véhicule qu'on a besoin) -> ASSIGNED -> (ca c'est pour s'occuper de ceux qui monte dans le véhicule) -> IN_TRANSIT -> (il arrive et débarque du véhicule à la destination) -> ARRIVED


**5.3  Bus et Uber possèdent un Movement au lieu d'hériter d'une classe Vehicle. Qu'est-ce que la composition apporte ici ? Qu'est-ce qu'on perdrait avec l'héritage ?**

Réponse: Bus et Uber possèdent un Movement au lieu d'hériter d'une cLasse Vehicle, cette composition apporte permet de réutiliser le code pour les déplacements.
Si on utilisait l'héritage cela serait très damagable pour le code car ca briserais les sous-classes.


**5.4  Expliquez la boucle de Bus.tryBoard(). Que se passerait-il avec if (passengers < capacity) passengers++; si deux clients montent en même temps ? Faites le scénario pas à pas.**

Réponse: La boucle Bus.tryBoard(), elle regarde si le bus est pleins, ca écrit seated + 1 quand le bus n'est pas pleins et qu'il y a un passager qui veut rentrer

**5.5  Même question pour Customer.tryClaim() et deux Uber.**

Réponse: La boucle Customer.tryClaim(), elle regarde si le uber est pleins, s'il n'est pas pleins, ca assigne la personna au uber

**5.6  À quoi servent VehicleView et CustomerView ? Pourquoi l'interface ne lit-elle pas directement les Bus ?**

Réponse: VehicleView et CustomerView servent à transporter les données de l'interface doit afficher. La raison pour laquelle
l'interface ne lit pas directement les Bus est qu'on peut changer le code sans briser tout ce qui est afficher, ca permet aussi de cacher les données sensibles,
rendre les échanges plus faciles entre chaque champs et aussi ca permet de découper l'architecture en plusieur morceaux, comme base de donner, frontend et backend

</details>

<details>
<summary><b>6. <code>metrics</code> — les compteurs</b></summary>

**1. Pourquoi `compteur++` sur un `long` perd-il des mises à jour quand plusieurs threads l'exécutent ? Décomposez l'instruction en étapes.**

`compteur++` n'est pas une seule action. Java la fait en 3 étapes :

1. **Lire** la valeur de `compteur` dans la mémoire.
2. **Ajouter 1** à cette valeur.
3. **Écrire** le résultat dans `compteur`.

Un autre thread peut passer entre ces étapes. Exemple avec `compteur = 10` :

| Étape | Thread A | Thread B | `compteur` |
|---|---|---|---|
| 1 | lit 10 | | 10 |
| 2 | | lit 10 | 10 |
| 3 | ajoute 1, donc 11 | ajoute 1, donc 11 | 10 |
| 4 | écrit 11 | | 11 |
| 5 | | écrit 11 | 11 |

Les deux threads ont fait `++`, mais le compteur vaut **11 au lieu de 12** : une mise à jour est perdue. C'est la « race n° 3 » du README de `metrics`.

**2. Pourquoi `LongAdder` plutôt que `AtomicLong` ici ? Dans quel cas `AtomicLong` serait-il meilleur ?**

Dans `Metrics`, beaucoup de threads écrivent et l'interface lit rarement. `LongAdder` répartit les écritures sur plusieurs cellules au lieu que tous les threads se battent pour une seule (Javadoc de `Metrics.java`).

`AtomicLong` est meilleur quand on lit souvent, ou quand on a besoin de la valeur exacte pour décider. Par exemple, pour garder la plus longue attente avec `accumulateAndGet` (le `TODO Q1` de `Metrics.java`).

**3. Expérience : lancez `MetricsRaceTest` et `BoardingRaceTest`. Remplacez temporairement le `LongAdder` de `delivered` par un `long` et relancez : que voyez-vous ? (Remettez le code ensuite.)**

Avec le code d'origine (`LongAdder`), les deux tests passent.

On a ensuite remplacé `delivered` par un `long` dans `Metrics.java` (`private long delivered;`, `delivered++;`, et `delivered` à la place de `delivered.sum()`), puis relancé les tests 3 fois :

- `MetricsRaceTest` échoue à chaque fois à la ligne `assertEquals(expected, metrics.delivered())`. Il attend `800000`, mais obtient seulement entre environ 400 000 et 475 000. Il manque presque la moitié des livraisons, et le nombre change à chaque essai.
- `BoardingRaceTest` reste vert, parce qu'il teste `Bus.tryBoard()` et pas `Metrics`.

C'est la perte de mises à jour de la question 1 : plusieurs threads font `delivered++` en même temps et s'écrasent. On a ensuite remis le `LongAdder`, et les deux tests repassent.

</details>

<details>
<summary><b>7. <code>engine</code> — le moteur</b></summary>

**7.1. Décrivez les 4 phases d'un tick dans Simulation.tick(). Lesquelles sont parallèles ? Pourquoi seulement celles-là ?**

Réponse: La première phases est le Bus, elle sert à montrer les bus qui avance sur leur trajet et faire la mise à jour de la liste.
La deuxième c'est le Uber, c'est la liste des clients qui son en attente d'un uber.
La troisième c'est Clients, ça c'est les gens qui attendent
Le quatrième c'est le Bilan ca c'est les clients qui on finent leur trajet qu'on enlève
Ceux qui son parallèles c'est le Uber et les clients, la raison c'est que le trajet et les arrêt des bus ne bouge jamais et le bilan c'est juste
qu'on enlève ceux qui on fini, alors que le Uber et Clien son au même moment, car ils son en compétition entre eux


**7.2. Comment la boucle de Simulation.run() garde-t-elle un rythme fixe ? Que fait-elle quand elle prend du retard (MAX_LAG_NANOS) ?**

Réponse: La façon dont la boucle Simulatio.run fonctionne pour garder le rythme fixe et qu'elle fait juste calculer l'heure de quand le prochain tick va avoir lieu
ensuite ca patiente pour voir ce qui diffèrent avec LockSupport.parkNanos. Si le lag est plus grand que 250 milliseconde elle met nextTick à l'heure actuel.

**7.3. Comment le « rythme du moteur » du tableau de bord est-il mesuré ? Que signifie un rythme sous la cible ?**

Réponse: La façon dont le rythme moteur est calculé c'est à la seconde. 
Ce que signifie rythme sous cible c'est que la demande est trop rapide pour le moteur du threads

**7.4.  Expérience : posez un point d'arrêt dans Customer.update et lancez en mode Debug. Dans le panneau Threads, quels threads voyez-vous ? Lequel exécute ce code ?**

Réponse: Le threads que nous voyons est simulation-engine

**7.5. Faites un tableau des structures partagées (Bus.passengers, Customer.state, les compteurs de Metrics, Simulation.snapshot, la vitesse et la pause) : 
     pour chacune, quels threads écrivent, quels threads lisent, et quel mécanisme rend l'accès sûr (AtomicInteger, AtomicReference, LongAdder, volatile, immuabilité) ?**

```text
Structure partagées      threads qui écrivent                threads qui lisent                                        mécanisme

Bus.passengers           Workers parallèles(ForkJoinPool)    Workers, simulation-engine et interface utilisateur       AtomiqueInteger

Customer.state           Workers parallèles(ForkJoinPool)    Workers, simulation-engine et interface utilisateur       AtomiqueReference

compteurs de Metrics     Workers parallèles(ForkJoinPool)    simulation-engine et UI                                   LongAdder

vitesse                  simulation-engine                   UI                                                        Immuabilité

pause                    UI                                  simulation-engine                                         volatile
```


**7.6. Le champ snapshot de Simulation est volatile, mais les objets Snapshot ne sont jamais verrouillés. Pourquoi est-ce suffisant ? 
     Que pourrait voir l'interface si le champ n'était pas volatile, ou si Snapshot était modifiable ?**

Réponse: Le volatile ca assure que la nouvelle référence est pour l'UI. Si nous n'avons pas de champs volatile l'ui va bug en étant retard ou il sera gelé.
Si le snapshot était modifiable cela va créer pleins de donnée qui crash, qui son mélangé, etc... Bref cela va créer un bordel monstre.

</details>

<details>
<summary><b>8. <code>ui</code> — l'interface</b></summary>

**1. Pourquoi la ville est-elle dessinée une seule fois dans une image (`MapRenderer`) ? Que se passerait-il si on redessinait les 1 000 tronçons 60 fois par seconde ?**

La carte ne bouge jamais. On la dessine **une seule fois** comme une photo (`MapRenderer.render()`). Ensuite, à chaque image, on colle seulement cette photo à l'écran.

Si on redessinait les 1 000 tronçons 60 fois par seconde, ça ferait environ 60 000 dessins par seconde pour une image qui ne change pas. Le programme travaillerait pour rien et pourrait devenir lent.

**2. Comment `SimulationPanel` rend-il le mouvement fluide alors que le moteur ne tourne qu'à 20 ticks par seconde ? Trouvez le calcul d'`alpha`.**

L'écran se redessine environ 60 fois par seconde, mais le moteur ne donne une nouvelle position que 20 fois par seconde. Entre deux positions, `SimulationPanel.drawVehicles()` place le véhicule **entre** l'ancienne et la nouvelle position.

`alpha` dit **où on en est** dans le tick :

```java
double alpha = Math.clamp(
        (double) (System.nanoTime() - snapshot.publishedAtNanos()) / snapshot.tickPeriodNanos(), 0.0, 1.0);
```

C'est le temps écoulé depuis le dernier tick, divisé par la durée d'un tick, donc un nombre entre 0 et 1 :

- `alpha = 0` : le véhicule est à l'ancienne position ;
- `alpha = 0.5` : il est à mi-chemin ;
- `alpha = 1` : il est à la nouvelle position.

Le véhicule avance donc un peu à chaque image, au lieu de sauter d'un coup.

**3. Qui appelle `DashboardPanel.refresh()`, sur quel thread, et à quelle fréquence ?**

- **Qui :** un minuteur, `javax.swing.Timer`, créé dans `MainWindow`.
- **Sur quel thread :** le thread de l'interface Swing (l'EDT).
- **À quelle fréquence :** toutes les 16 ms (`FRAME_MILLIS = 16`), donc environ 60 fois par seconde.

**4. Où afficheriez-vous une nouvelle statistique ? Suivez le chemin complet : `Metrics` → `Snapshot.capture` → `Snapshot.Stats` → `StudentPanel`.**

La statistique passe par 4 endroits :

1. **`Metrics.java`** : on **compte** la statistique, par exemple avec un `LongAdder`.
2. **`Snapshot.capture()`** (`Snapshot.java`) : à la fin de chaque tick, on **lit** ce compteur.
3. **`Snapshot.Stats`** (même fichier) : on **range** la valeur dans un nouveau champ de `Stats`.
4. **`StudentPanel.refresh()`** : on **affiche** la valeur avec une nouvelle ligne dans la boîte « Vos fonctionnalités ».

L'interface ne lit que le dernier `Snapshot` publié par le moteur. Elle ne touche jamais aux agents : elle ne peut donc pas voir un monde « à moitié mis à jour » (règle d'or du README de `ui`).

</details>

<details>
<summary><b>9. <code>map</code> — la génération et SQLite</b></summary>

**1. Expliquez l'échantillonnage de Poisson de `RoadLayout.sampleIntersections`. Pourquoi les intersections ne forment-elles pas d'amas ?**

1. On tire un point au hasard dans la carte, sans compter une marge de 150 px au bord (`MARGIN`).
2. On le garde **seulement s'il est assez loin de tous les points déjà gardés**, à au moins `city.intersectionSpacing()`.
3. Sinon, on le jette.
4. On recommence 30 000 fois (`SAMPLING_ATTEMPTS`).

Il n'y a pas d'amas, parce que deux intersections ne peuvent jamais être plus proches que `intersectionSpacing`. Un point tiré trop près d'un autre est toujours rejeté.

**2. En une phrase, quelle règle décide si deux intersections sont reliées par une route (`RoadLayout.gabrielGraph`) ? Lisez ensuite les tests `graphIsConnected` et `roadsNeverCrossOutsideIntersections` de `MapGeneratorTest` : que vérifient-ils, et comment ?**

**La règle :** A et B sont reliées si **aucune autre intersection n'est dans le cercle qui a [A, B] comme diamètre**.

**Les tests :**

- **`graphIsConnected`** vérifie qu'on peut aller de n'importe quelle intersection à n'importe quelle autre. Il part de l'intersection 0 et visite les voisines, puis leurs voisines, et ainsi de suite. À la fin, il vérifie qu'il a visité **toutes** les intersections.
- **`roadsNeverCrossOutsideIntersections`** vérifie que deux routes ne se croisent jamais en dehors d'une intersection. Il prend chaque paire de routes sans bout commun et vérifie avec `properlyIntersect` qu'elles ne se coupent pas.

**3. Quand `transit.db` est-il régénéré ? Qu'est-ce que l'« empreinte » stockée dans la table `meta` ?**

`meta` est une table de `transit.db`. Elle contient l'empreinte, la largeur et la hauteur de la carte (`MapStore.save()`).

L'**empreinte** est un texte qui contient :

- la version du schéma (`SCHEMA_VERSION`) ;
- la graine (`seed`) ;
- les réglages de la ville (`city.*`).

Au démarrage, `MapStore.loadOrGenerate` compare l'empreinte de la base avec celle des réglages actuels :

- **pareilles** : on relit la carte depuis `transit.db` ;
- **différentes**, ou base inexistante : on **régénère** la carte et on l'enregistre.

En pratique, changer la graine ou une clé `city.*` régénère la carte.

**4. Pourquoi la simulation ne fait-elle aucun accès à SQLite pendant qu'elle tourne ?**

La carte ne change jamais pendant la simulation. On la lit **une seule fois au démarrage** et on la garde en mémoire (`CityMap`). La mémoire est beaucoup plus rapide que le disque. Si le moteur lisait la base à chaque tick, jusqu'à 320 fois par seconde, la simulation serait lente.

</details>

<details>
<summary><b>10. Questions transversales</b></summary>

**1. Dessinez le graphe des dépendances entre les 9 paquetages. Pourquoi aucune flèche ne remonte-t-elle vers `ui` ?**

Une flèche A → B veut dire « A utilise B ». On les a vérifiées avec les `import` du code :

```mermaid
graph TD
  ui[ui] --> engine[engine]
  ui --> agent[agent]
  ui --> trip[trip]
  ui --> model[model]
  ui --> settings[settings]
  engine --> agent
  engine --> trip
  engine --> metrics[metrics]
  engine --> model
  engine --> settings
  agent --> trip
  agent --> metrics
  agent --> model
  trip --> graphe[graph]
  trip --> model
  trip --> settings
  carte[map] --> graphe
  carte --> model
  carte --> settings
  metrics --> model
```

`graph`, `model` et `settings` n'ont aucune dépendance, mais les autres paquetages dépendent d'eux.

**Pourquoi aucune flèche ne remonte vers `ui` :** c'est la règle « Dépendances à sens unique » de `ETUDIANTS.md`. `ui` connaît le moteur, mais le moteur ne connaît jamais `ui`. Le moteur publie un `Snapshot`, et c'est `ui` qui vient le lire. On peut donc tester le moteur sans ouvrir de fenêtre.

**2. Choisissez une classe que vous trouvez bien écrite et une que vous trouvez difficile à lire. Justifiez avec les règles de clean code de `ETUDIANTS.md`.**

**Bien écrite : `settings/Keys.java`**

- Une classe = une idée : elle fait une seule chose, lire les réglages et vérifier qu'ils sont valides. Le Javadoc le dit : « Lit dans les propriétés des valeurs typées et vérifiées (plage), avec des messages d'erreur qui nomment la clé ».
- Elle est courte (46 lignes), et ses méthodes sont petites, avec des noms clairs : `integer()`, `decimal()`, `raw()` et `check()`.
- Les messages d'erreur nomment la clé fautive et la plage permise, par exemple `fleet.busCapacity = 0 : hors plage [1 .. 100]`. On sait tout de suite quoi corriger.

**Difficile à lire : `ui/DashboardPanel.java`**

- Une classe = une idée : `refresh()` fait plusieurs choses à la fois. Elle calcule l'heure, mesure le rythme du moteur, met à jour les statistiques et rafraîchit 4 autres panneaux (`fares`, `fleet`, `uberQueue`, `student`).
- Pas de nombre magique : `1440`, `60`, `24`, `1_000_000_000L` et `1e9` n'ont pas de nom. Il faut deviner que 1440 est le nombre de minutes dans une journée, et que `1_000_000_000L` est le nombre de nanosecondes dans une seconde.

**3. Si vous deviez ajouter un troisième mode de transport (vélo en libre-service), quelles classes faudrait-il créer ou modifier ?**

**À créer :**

- `trip/BikeRide.java` : une course à vélo, comme `BusRide` et `UberRide`.
- `agent/Bike.java` : un vélo. Comme `Bus` et `Uber`, il posséderait un `Movement` pour se déplacer.

**À modifier :**

- `trip/Ride.java` : ajouter `BikeRide` à `permits BusRide, UberRide`. Sinon, Java refuse qu'une autre classe soit un `Ride`.
- `engine/CustomerSpawner.java` : décider quand un client prend le vélo. C'est là que chaque client reçoit aujourd'hui un trajet en bus ou en Uber.
- `agent/Customer.java` : gérer le cas où la course du client est un `BikeRide`.
- `engine/Simulation.java` : créer la liste des vélos et les faire avancer à chaque tick.
- `settings/Settings.java` et `simulation.properties` : ajouter le nombre de vélos et leur prix.
- `trip/Fares.java` et `metrics/Metrics.java` : calculer le prix d'une course à vélo et compter les recettes.
- `engine/Snapshot.java` : ajouter les vélos dans le `Snapshot`, pour que l'interface puisse les voir.
- `ui/VehicleRenderer.java`, `ui/Palette.java` et `ui/FaresSection.java` : dessiner les vélos, leur donner une couleur et afficher leurs recettes.

</details>


## C. Développement

<details>
<summary><b>Q5 (★) — Portrait du graphe</b> — fait par Ayoub</summary>

**Ce qui a été fait :** la méthode `CityMap.portrait()` (sous `// FAIT Q5`) renvoie un `CityMap.GraphPortrait`, un petit `record` qui regroupe les 4 résultats. Le résultat est affiché dans la console au démarrage, après la ligne `[Carte] …`.

**Structure utilisée :** les listes d'adjacence `int[][]` de `CityMap`. La méthode parcourt une seule fois les intersections. Pour chacune, le degré est la taille de son tableau de voisins (`neighbors(id).length`) : on l'ajoute au total, on garde la plus grande, et on compte celles de degré 1 (culs-de-sac). Les points de route ne sont pas comptés, car leur degré est toujours 2.

**Complexité :** O(n) en temps, avec n le nombre de nœuds : `intersectionIds()` parcourt tous les nœuds, puis la boucle passe une fois sur chaque intersection, et le degré se lit en O(1). En mémoire : O(n) au pire, pour la liste des intersections.

**Pourquoi des listes d'adjacence plutôt qu'une matrice ?** Avec 811 nœuds et 917 tronçons, une matrice aurait 811 × 811 = 657 721 cases, soit environ 2,6 Mo en `int`. La plupart des cases vaudraient 0. Les listes d'adjacence ne gardent que les vrais voisins : 2 × 917 = 1 834 entiers, soit environ 7 Ko, plus un petit tableau par nœud.

</details>

<details>
<summary><b>Q7 (★★) — Mémoriser les itinéraires</b> — fait par Ayoub</summary>

**Ce qui a été fait :** dans `TripPlanner` (sous `// FAIT Q7`), `planByBus` garde les trajets déjà calculés dans une `HashMap<StopPair, List<BusRide>>`. La clé est un `record StopPair(int origin, int destination)`. Avec `computeIfAbsent`, le premier appel pour une paire lance Dijkstra (`findRoute`), et les suivants renvoient le trajet mémorisé. La liste renvoyée est immuable (`List.copyOf`).

**Pourquoi un record comme clé :** un `record` compare son contenu dans `equals` et `hashCode`. Un `int[]` compare son adresse : deux tableaux `{3, 7}` seraient deux clés différentes.

**Complexité :** une recherche dans le cache coûte O(1) en moyenne, au lieu de relancer Dijkstra à chaque appel.

**Combien de paires et de mémoire :** avec 51 arrêts, il y a au maximum 51 × 51 = 2 601 paires. La mémoire est en O(n), avec n le nombre de paires déjà mémorisées : chaque entrée garde une clé `StopPair` et sa liste de `BusRide`. Le cache a donc au plus 2 601 entrées.

**Thread-safe ?** Dans la simulation actuelle, seul `CustomerSpawner` appelle `planByBus` sur le thread du moteur, donc la race ne se produit pas en exécution normale. Par contre, la Javadoc de `TripPlanner` garantit qu'on peut l'appeler depuis n'importe quel thread : utiliser une simple `HashMap` a donc introduit un bug de concurrence (corrigé en remplaçant `HashMap` par `ConcurrentHashMap`, voir section D et [`docs/bugs/tripplanner-cache-non-thread-safe.md`](../docs/bugs/tripplanner-cache-non-thread-safe.md)).

**Mesure du gain :** 10 000 appels à `planByBus` sur des paires d'arrêts tirées au hasard (graine 42), sur la ville par défaut :

| | Temps pour 10 000 appels |
|---|---|
| Sans cache | 107 ms |
| Avec cache | 54 ms |

Le cache rend `planByBus` environ 2 fois plus rapide. Le gain n'est pas plus grand parce qu'il y a 2 601 paires possibles : sur 10 000 tirages, Dijkstra tourne encore la première fois que chaque paire apparaît.

</details>

<details>
<summary><b>Q14 (★★★) — La route des Uber par parcours en largeur</b> — fait par Ayoub</summary>

**Ce qui a été fait :** dans `Roads` (sous `// FAIT Q14`), la nouvelle méthode `bfsRoute(map, from, to)` fait un parcours en largeur avec une `ArrayDeque`. Un tableau `int[] previous`, rempli de -1 au départ, garde le prédécesseur de chaque nœud. Un nœud est marqué quand on l'ajoute à la file, pour ne jamais l'y mettre deux fois. Dès que `to` est atteint, `pathTo` remonte les prédécesseurs jusqu'à `from` et inverse le chemin (`Collections.reverse`). Si `from == to`, le chemin est `[from]`. `fastestRoute` appelle maintenant `bfsRoute`, donc les Uber l'utilisent. L'ancien code (Dijkstra) est gardé dans `dijkstraRoute` pour comparer.

**Pourquoi le BFS trouve un plus court chemin seulement si toutes les arêtes ont le même coût :** le BFS visite les nœuds par nombre de tronçons : d'abord ceux à 1 tronçon, puis à 2, etc. Le premier chemin qui atteint `to` a donc le moins de tronçons. Quand chaque tronçon coûte 1 minute, moins de tronçons veut dire moins de temps. Si les coûts sont différents, le chemin avec le moins de tronçons n'est plus forcément le moins cher.

**Exemple où il se tromperait :** trois nœuds A, B et C, avec A → B direct qui coûte 10, et A → C puis C → B qui coûtent 1 chacun. Le BFS choisit A → B (1 tronçon, coût 10). Dijkstra choisit A → C → B (2 tronçons, coût 2).

**Complexité :**

- BFS : O(n), avec n le nombre de nœuds : chaque nœud entre une seule fois dans la file.
- Dijkstra : O(n log n), à cause de la `PriorityQueue`.

Les routes ne se croisent jamais (graphe planaire, vérifié par le test `roadsNeverCrossOutsideIntersections`), donc il y a au plus 3n tronçons : ici, 917 tronçons pour 811 nœuds. C'est pour ça que les tronçons ne changent pas l'ordre de grandeur.

**Vérifications et mesure** (ville par défaut, 811 nœuds, trajets tirés au hasard avec la graine 42) :

- Sur 100 trajets, le chemin du BFS a le même nombre de nœuds que celui de Dijkstra : 100 / 100.
- Sur `TestMaps.street()`, la route de 4 à 0 est `[4, 2, 1, 0]`.
- `UberTest` et tous les autres tests restent verts.

| | Temps pour 1 000 routes |
|---|---|
| Dijkstra | 76 ms |
| BFS | 20 ms |

Le BFS est environ 3,8 fois plus rapide ici : il n'a pas de `PriorityQueue` à trier, et il s'arrête dès qu'il atteint `to`.


</details>

Émile:

<details>
<summary><b>Q3 (★) — Le taux d'occupation des bus</b> — fait par Émile</summary>

Q3:

La raison pourquoi le calcule se fait dans Snapshot.capture est pour la cohérence et la sécurité multi-thread et pour les
performance de calcul

La raison pour laquelle la somme des passagers diviser par la somme des places est pour pouvoir connaître la vrai pondération et si 
c'est pas pour la moyenne de chaque bus c'est parce que tout les bus n'on pas la même capacité donc ca ne donne pas des chiffre arrondis

</details>

<details>
<summary><b>Q10 (★★) — La zone desservie par un arrêt</b> — fait par Émile</summary>

Q10:

La raison pourquoi la file donne les noeuds dans l'odre de leur distance est à cause du comportent l'arrayDeque qui est un FIFO et aussi parce que les distances dans la pile son en ordre croissant

La complexité est O(V + E)

</details>

<details>
<summary><b>Q13 (★★★) — Remplacer <code>parallelStream</code></b> — fait par Émile</summary>

Q13:

La raison pourquoi la fin de invokeAll est garanti que le thread du moteur voit l'écriture faite par les autres threads est pour la syncrohinsation des tâches

</details>


## D. Tests et débogage

### Test unitaire — `KeysTest` (`settings`) — fait par Ayoub

- **Comportement vérifié :** `Keys.integer` refuse une valeur non numérique et lève une `IllegalArgumentException` dont le message nomme la clé (`fleet.busCapacity`) et indique qu'un nombre entier est attendu.
- **Cas limite couvert :** une chaîne alphabétique (`"abc"`) passée pour une clé entière (`fleet.busCapacity`, plage `[1 .. 100]`).

### Bug trouvé, corrigé et documenté

- **Fiche complète :** [`docs/bugs/tripplanner-cache-non-thread-safe.md`](../docs/bugs/tripplanner-cache-non-thread-safe.md) — cache `HashMap` non thread-safe dans `TripPlanner` (introduit en Q7, commit `b6f7c93`), corrigé avec `ConcurrentHashMap` et couvert par le test de non-régression `TripPlannerTest.planByBusIsThreadSafeAcrossConcurrentCalls` (rouge avant, vert après).

