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

**Quelle partie du code ralentit le plus ?**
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

## B. Exploration

1. model — les données de la ville 

1.1. Comment trouve-t-on les voisins d'un nœud ? Décrivez la structure de CityMap.neighbors et expliquez les deux passes 
     de buildAdjacency. Pourquoi ne pas utiliser une List<List<Integer>> ?

Réponse: La structure de city map c'est un tabelau 2d(int[][]), donc c'est un tableau avec deux type de colone, il y a
des lignes, des colones, chaque entrée c'est un noeud qui est son vosin par exemple Edge(a, b).
Les deux passes de buildAdjacency c'est la première c'est le compte des nodes pour l'espace alloué et le deuxième c'est
pour remplire les passes. La raison pour laquelle il ne faut pas utiliser List<List<Integer>> c'est pour la mémoire et pour 
synchroniser le moteur et l'interface graphique.


1.2. CityMap n'a aucun setter et ses listes sont copiées avec List.copyOf. Qu'est-ce que ça garantit ? 
     Quel autre paquetage en profite, et sur quel thread ?

Réponse: Ce que garanti le fait que citymap n'a aucun setter et ses listes son copiées avec List.copyOf c'est le fait que ça
empêche la modification, le vidage et le remplacement de tout les listes après la création de CityMap et aussi ca permet au threads de lire sans
race et condition ce qui améliore les performances. L'autre paquetage qui en profite c'est le UI et c'est sur le thread de l'interface.

1.3. Quelle est la différence entre un arrêt, un arrêt de correspondance et un terminus ? 
    Pour chacun, quelle méthode de CityMap le reconnaît ?

Réponse: La différence entre arrêt, arrêt de correspondance et terminus est que pour arrêt qu'au minimum une ligne de bus fait son arrêt, pour arrêt de correspondance
c'est un arrêt où un passager peut allez dans une autre ligne, le terminus c'est le point débart et le point de fin de chaque ligne de bus.
Pour l'arrêt la méthode que CityMap reconnaît est isStop(int nodeId), pour arrêt de correspondance c'est quoi isTransferStop(int nodeId) et pour terminus c'est terminals()

1.4. Expérience : avec le débogueur, arrêtez-vous à la fin du constructeur de CityMap dans le scénario par défaut. 
     Combien de nœuds ? Quel est le degré du nœud 0 ?

Réponse: Le nombre de Noeud est de 811 et le degré du noeud 0 est de 5 voisin qui son 80, 83, 87, 91, 95


3. graph — Dijkstra générique

3.1.Expliquez le rôle de la PriorityQueue dans ShortestPath.find. Que contient chaque entrée ?

Réponse: Le rôle de PriorityQueue dans shortestPath.find est de sélectionner à chaque itération le prochain noeud
qui a le coût cumulé le plus petit. Chaque entré contient l'id du noeud et le coût cumulé
  
  
3.2. Que sont les entrées « périmées » (stale) ? Pourquoi les ignorer plutôt que de les retirer de la file ?

Réponse: Une entrées « périmées » c'est un ancien noeud qui était le meilleur mais qui maintenant ne les plus. La raison pourquoi c'est mieux de les ignorer plutôt que de les
retirer de la file est parce que ca un coût énorme pour retirer, à chaque fois il faut utiliser une notation en O(n) 
ce qui est assez long et aussi c'est plus simple et sécuritaire à faire.

    
3.3. ShortestPath ne parle jamais de bus ni d'Uber. Trouvez ses trois utilisations dans le projet et, pour chacune, dites ce qu'est un nœud et ce que coûte un pas.

Réponse: Les trois utilisation de ShortestPath dans le projet son map.BusLinePlanner, trip.TripPlanner et trip.Roads. L'utilisation nommer map.BusLinePlanner
c'est une intersection du réseau, un pas ça coûte la longueur de la route. L'utilisation nommer trip.TripPlanner c'est un état bording ce qui veut dire un arrêt et une ligne et le coût
c'est plusieur minute de trajet. L'utilisation nommer trip.Roads c'est chacun des noeuds de la route et le coût c'est 1 minute par trançon.

    
3.4. Quelle est la complexité de find en fonction du nombre de nœuds et de pas ?

Réponse: O((V + E) log V)


4. trip — les trajets

4.1 Qu'est-ce qu'un Boarding ? Pourquoi le nœud du graphe de recherche est-il une paire (arrêt, ligne) et pas simplement un arrêt ? Donnez un exemple où ça change le résultat.

Réponse: Un boarding c'est l'état d'un des passager qui est dans un arrêt sur une ligne de bus. La raison pourquoi le noeud d'un graphe de recherche est un paire(arrêt, ligne)
c'est parce que pour un arrêt changer à chaque fois de bus prend beaucoup trop de temps, donc c'est mieux de resté dans le même bus tout le long du trajet


4.2 Comment TripPlanner.toRides transforme-t-il une suite de Boarding en une liste de BusRide ?

Réponse: La façon dont TripPlanner.toRides transforme la suite de Boarding en une liste de BusRide c'est groupent tout ensemble par ligne consécutive
 
  
4.3 Pourquoi Ride est-elle une interface sealed ? Où le projet profite-t-il du switch sur ses deux implémentations ?

Réponse: La raison pourquoi Ride est une interface sealed c'est parce que ca permet de limiter explicitement les types de trajets.
Le projet profit du switch dans tout ce qui touche les coûts et tout ce qui touche l'itinéraire.

4.4 Pourquoi les tarifs (Fares) sont-ils en cents dans un long ? Donnez un exemple d'erreur que causerait un double.

Réponse: Pour avoir des résultats qui saute au yeux et qui son exacte.


5. agent — les acteurs

5.1. Que fait un Bus quand il arrive à un terminus ? Suivez update et departToNextNode.

Réponse: Ce que fait un Bus quand il arrive au terminus il fait son temps d'arrêt ensuite il fait un demi-tour.

5.2  Dessinez la machine à états d'un Customer (WAITING, ASSIGNED, IN_TRANSIT, ARRIVED) : quelles méthodes font passer d'un état à l'autre, et qui les appelle (le client ou l'Uber) ?


Réponse: WAITING -> (on assigne le bon véhicule qu'on a besoin) -> ASSIGNED -> (ca c'est pour s'occuper de ceux qui monte dans le véhicule) -> IN_TRANSIT -> (il arrive et débarque du véhicule à la destination) -> ARRIVED


5.3  Bus et Uber possèdent un Movement au lieu d'hériter d'une classe Vehicle. Qu'est-ce que la composition apporte ici ? Qu'est-ce qu'on perdrait avec l'héritage ?

Réponse: Bus et Uber possèdent un Movement au lieu d'hériter d'une cLasse Vehicle, cette composition apporte permet de réutiliser le code pour les déplacements.
Si on utilisait l'héritage cela serait très damagable pour le code car ca briserais les sous-classes.


5.4  Expliquez la boucle de Bus.tryBoard(). Que se passerait-il avec if (passengers < capacity) passengers++; si deux clients montent en même temps ? Faites le scénario pas à pas.

Réponse: La boucle Bus.tryBoard(), elle regarde si le bus est pleins, ca écrit seated + 1 quand le bus n'est pas pleins et qu'il y a un passager qui veut rentrer

5.5  Même question pour Customer.tryClaim() et deux Uber.

Réponse: La boucle Customer.tryClaim(), elle regarde si le uber est pleins, s'il n'est pas pleins, ca assigne la personna au uber

5.6  À quoi servent VehicleView et CustomerView ? Pourquoi l'interface ne lit-elle pas directement les Bus ?

Réponse: VehicleView et CustomerView servent à transporter les données de l'interface doit afficher. La raison pour laquelle
l'interface ne lit pas directement les Bus est qu'on peut changer le code sans briser tout ce qui est afficher, ca permet aussi de cacher les données sensibles,
rendre les échanges plus faciles entre chaque champs et aussi ca permet de découper l'architecture en plusieur morceaux, comme base de donner, frontend et backend


## C. Développement

## D. Tests et débogage
