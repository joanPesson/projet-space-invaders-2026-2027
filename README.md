# *Space-Invaders* en JavaFX

## Description

Ce projet fournit une implémentation de base du jeu *Space-Invaders* en
*JavaFX*.

## Ouvrir et lancer le projet

### Ce qu'il faut installer

| Outil | Version | Remarque |
|-------|---------|----------|
| JDK | **25** | le projet est configuré pour Java 25. Si absent, Gradle tente de le télécharger automatiquement (plugin *foojay*), ce qui demande une connexion internet |
| Git | | pour cloner le projet |
| IntelliJ IDEA (recommandé) | récente | Community ou Ultimate ; Eclipse et VS Code fonctionnent aussi |

Il n'y a **rien d'autre à installer** :
- Gradle n'est pas à installer : le projet fournit `gradlew` / `gradlew.bat` (Gradle 9.7.1, téléchargé au premier lancement) ;
- JavaFX (25.0.4) est téléchargé automatiquement par Gradle grâce au plugin `org.openjfx.javafxplugin` ;
- le processeur d'annotations est fourni dans `lib/dp-processor.jar`.

### Récupérer le projet

```bash
git clone <url-de-votre-fork>
cd projet-space-invaders-2026-2027
```

### Avec IntelliJ IDEA (recommandé)

1. `File > Open...` puis sélectionner le dossier du projet (celui qui contient `build.gradle`), et non un sous-dossier.
2. Accepter *Trust Project* si IntelliJ le demande, puis attendre la fin de l'import Gradle (barre de progression en bas à droite).
3. Vérifier le JDK : `File > Project Structure > Project > SDK` doit être un JDK 25. Dans `Settings > Build, Execution, Deployment > Build Tools > Gradle`, mettre *Gradle JVM* sur ce même JDK 25.
4. Lancer le jeu de l'une de ces deux façons :
   - ouvrir `SpaceInvadersApplication.java` et cliquer sur la flèche verte à côté de `main` ;
   - ou ouvrir l'onglet **Gradle** à droite, puis `Tasks > application > run`.

### En ligne de commande

Depuis le dossier du projet :

```bash
# Linux / macOS / Git Bash
./gradlew run

# Windows (PowerShell ou cmd)
.\gradlew.bat run
```

Le premier lancement est plus long (téléchargement de Gradle, de JavaFX et éventuellement du JDK). Pour compiler sans lancer : `./gradlew build`.

### Jouer

| Action | Touche |
|--------|--------|
| Démarrer la partie | n'importe quelle touche |
| Déplacer le vaisseau | flèches gauche / droite |
| Tirer | barre d'espace |

### Problèmes fréquents

| Problème | Solution |
|----------|----------|
| `Cannot find a Java installation ... languageVersion=25` | installer un JDK 25 (par exemple [Temurin](https://adoptium.net/)) ou autoriser internet pour le téléchargement automatique |
| `Unsupported class file major version` / Gradle n'utilise pas le bon JDK | régler *Gradle JVM* sur le JDK 25 dans IntelliJ, ou définir `JAVA_HOME` vers ce JDK |
| Les imports `javafx...` sont en rouge | recharger le projet Gradle (icône d'éléphant / « Reload All Gradle Projects ») |
| `Error: JavaFX runtime components are missing` en lançant `main` directement | lancer avec `./gradlew run` ou via la tâche Gradle `application > run` |
| Rien ne se télécharge | vérifier la connexion / le proxy ; le premier import nécessite internet |

## Consignes

Vous pouvez retrouver ci-dessous les liens vers les sujets de TP vous guidant
dans le développement de votre projet :

- [Lancement du projet *Space-Invaders*](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP03)
- [Des patrons de conception dans *Space-Invaders* (1)](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP04)
- [Des patrons de conception dans *Space-Invaders* (2)](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP05)
- [Des patrons de conception dans *Space-Invaders* (3)](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP06)
- [Bonnes pratiques de la POO dans le projet *Space-Invaders*](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP07)

## Diagramme de classes

```plantuml
hide empty members

' --------------------------------------- '
' Gestion des images du jeu (les sprites) '
' --------------------------------------- '

abstract class Sprite {
    - imageProperty : ObjectBinding<Image>

    # Sprite(imageProperty : ObjectBinding<Image>)
    + getWidth() : int
    + getHeight() : int
    + imageProperty() : ObjectBinding<Image>
    + {abstract} destroy() : void
}

class StaticSprite extends Sprite {
    - StaticSprite(imageProperty : ObjectBinding<Image>)
    + {static} newInstance(image : Image) : Sprite
    + destroy() : void
}

class AnimatedSprite extends Sprite {
    - timeline : Timeline

    - AnimatedSprite(imageProperty : ObjectBinding<Image>, timeline : Timeline)
    + {static} newInstance(images : ObservableList<Image>, frameRate : int) : Sprite
    + destroy() : void
}

interface ISpriteStore {
    + {static} DEFAULT_SPRITE_SIZE : int
    + {static} DEFAULT_FRAME_RATE : int

    + {abstract} getSprite(identifier : String) : Sprite
    + getSprite(identifiers : String[]) : Sprite
    + getSprite(frameRate : int, identifiers : String[]) : Sprite
    + getSprite(identifiers : List<String>) : Sprite
    + {abstract} getSprite(frameRate : int, identifiers : List<String>) : Sprite
    + getSpriteSize() : int
}

class SpriteStore implements ISpriteStore {
    - spriteCache : Map<String, Sprite>

    + getSprite(identifier : String) : Sprite
    + getSprite(frameRate : int, identifiers : List<String>) : Sprite
    - loadImage(name : String) : Image
}

ISpriteStore --> Sprite : << crée >>

' -------------------- '
' Gestion de la partie '
' -------------------- '

class SpaceInvadersGame {
    - {static} SHIP_SPEED : double
    - {static} SHOT_TEMPORIZATION : long
    - {static} BONUS_TEMPORIZATION : long
    - width : int
    - height : int
    - spriteStore : ISpriteStore
    - factory : IAnimatedFactory
    - ship : IAnimated
    - wall : IAnimated
    - lastShot : long
    - lastBonusDrop : long
    - nbRemainingAliens : int
    - life : IntegerProperty
    - score : IntegerProperty
    - movingObjects : List<IAnimated>
    - animatedObjects : List<IAnimated>
    - animation : AnimationTimer
    - random : Random
    - controller : ISpaceInvadersController

    + SpaceInvadersGame(width : int, height : int, spriteStore : ISpriteStore, factory : IAnimatedFactory)
    + setController(controller : ISpaceInvadersController) : void
    + getWidth() : int
    + getLeftLimit() : int
    + getRightLimit() : int
    + getHeight() : int
    + getTopLimit() : int
    + getBottomLimit() : int
    + getShip() : IAnimated
    + prepare() : void
    + start() : void
    - createAnimated() : void
    - initStatistics() : void
    + onStep(timeDelta : long) : void
    - dropBonus() : void
    + moveLeft() : void
    + moveRight() : void
    + stopMoving() : void
    + fireShot() : void
    + alienFireShot(alien : IAnimated) : void
    + alienIsDead(alien : IAnimated) : void
    + increasePlayerLife(amount : int) : void
    + reducePlayerLife() : void
    + playerIsDead() : void
    + alienReachedPlanet() : void
    + addMoving(object : IAnimated) : void
    + addAnimated(object : IAnimated) : void
    + removeAnimated(object : IAnimated) : void
    - clearAnimated() : void
}

interface IAnimated {
    + {abstract} getWidth() : int
    + {abstract} getHeight() : int
    + {abstract} setX(xPosition : double) : void
    + {abstract} getX() : int
    + {abstract} xProperty() : DoubleProperty
    + {abstract} setY(yPosition : double) : void
    + {abstract} getY() : int
    + {abstract} yProperty() : DoubleProperty
    + {abstract} setRotate(double rotate) : void
    + {abstract} getRotate() : double
    + {abstract} rotateProperty() : DoubleProperty
    + {abstract} setHorizontalSpeed(speed : double) : void
    + {abstract} getHorizontalSpeed() : double
    + {abstract} setVerticalSpeed(speed : double) : void
    + {abstract} getVerticalSpeed() : double
    + {abstract} getGame() : SpaceInvadersGame
    + {abstract} setSprite(sprite : Sprite) : void
    + {abstract} getSprite() : Sprite
    + {abstract} spriteProperty() : ObjectProperty<Sprite>
    + {abstract} imageProperty() : ObjectProperty<Image>
    + {abstract} setDestroyed(destroyed : boolean) : void
    + {abstract} isDestroyed() : boolean
    + {abstract} destroyedProperty() : BooleanProperty
    + {abstract} onCreation() : void
    + {abstract} onSpawn() : void
    + {abstract} onStep(timeDelta : long) : boolean
    + {abstract} isCollidingWith(other : IAnimated) : boolean
    + {abstract} onCollisionWith(other : IAnimated) : void
    + {abstract} onCollisionWithShip() : void
    + {abstract} onCollisionWithAlien(other : IAnimated) : void
    + {abstract} onCollisionWithShot(other : IAnimated) : void
    + {abstract} onCollisionWithAlienShot(other : IAnimated) : void
    + {abstract} onDespawn() : void
    + {abstract} onDestruction() : void
    + {abstract} self() : IAnimated
}

interface IAnimatedFactory {
    + {abstract} setSpriteStore(spriteStore : ISpriteStore) : void
    + {abstract} setGame(game : SpaceInvadersGame) : void
    + {abstract} createAlien(x : int, y : int) : IAnimated
    + {abstract} createShip(x : int, y : int) : IAnimated
    + {abstract} createShot(x : int, y : int) : IAnimated
    + {abstract} createAlienShot(x : int, y : int) : IAnimated
    + {abstract} createAlienResistant(x : int, y : int, vie : int) : IAnimated
    + {abstract} createWall(x : int, y : int) : IAnimated
    + {abstract} createLifeBonus(x : int, y : int) : IAnimated
    + {abstract} createInvulnerabilityBonus(x : int, y : int) : IAnimated
    + {abstract} createRandomBonus(x : int, y : int) : IAnimated
}

class AnimatedFactory implements IAnimatedFactory

interface ISpaceInvadersController {
    + {abstract} setGame(game : SpaceInvadersGame) : void
    + {abstract} setSpriteStore(spriteStore : ISpriteStore) : void
    + {abstract} prepare(map : GameMap) : void
    + {abstract} bindScore(scoreProperty : IntegerExpression) : void
    + {abstract} bindLife(lifeProperty : IntegerExpression) : void
    + {abstract} addAnimated(movable : IAnimated) : void
    + {abstract} gameOver(endMessage : String) : void
    + {abstract} reset() : void
}

class GameAnimation extends AnimationTimer {
    - game : SpaceInvadersGame
    - movingObjects : List<IAnimated>
    - animatedObjects : List<IAnimated>
    - previousTimestamp : long

    + GameAnimation(game : SpaceInvadersGame, movingObjects : List<IAnimated>, animatedObjects : List<IAnimated>)
    + start(): void
    + handle(now : long) : void
    - updateObjects(delta : long) : void
    - checkCollisions() : void
}

SpaceInvadersGame o-- "1" ISpriteStore
SpaceInvadersGame *-- "1" IAnimatedFactory
SpaceInvadersGame o-- "*" IAnimated
SpaceInvadersGame *-- "1" GameAnimation
SpaceInvadersGame *-- "1" ISpaceInvadersController

IAnimatedFactory o-- "1" ISpriteStore
IAnimatedFactory *-- "1" SpaceInvadersGame
IAnimatedFactory --> IAnimated : << crée >>

GameAnimation o-- "*" IAnimated

' --------------------------------- '
' Gestion de base des objets animés '
' --------------------------------- '

abstract class AbstractAnimated implements IAnimated {
    # game : SpaceInvadersGame
    # xPosition : DoubleProperty
    # yPosition : DoubleProperty
    # rotated : DoubleProperty
    # horizontalSpeed : double
    # verticalSpeed : double
    # destroyed : BooleanProperty
    # sprite : ObjectProperty<Sprite>
    # image : ObjectProperty<Image>

    # AbstractAnimated(game : SpaceInvadersGame, xPosition : double, yPosition : double, sprite : Sprite)
    + getWidth() : int
    + getHeight() : int
    + setX(xPosition : double) : void
    + getX() : int
    + xProperty() : DoubleProperty
    + setY(yPosition : double) : void
    + getY() : int
    + yProperty() : DoubleProperty
    + setRotate(double rotate) : void
    + getRotate() : double
    + rotateProperty() : DoubleProperty
    + setHorizontalSpeed(speed : double) : void
    + getHorizontalSpeed() : double
    + setVerticalSpeed(speed : double) : void
    + getVerticalSpeed() : double
    + setSprite(sprite : Sprite) : void
    + getSprite() : Sprite
    + spriteProperty() : ObjectProperty<Sprite>
    + imageProperty() : ObjectProperty<Image>
    + setDestroyed(destroyed : boolean) : void
    + isDestroyed() : boolean
    + destroyedProperty() : BooleanProperty
    + onCreation() : void
    + onSpawn() : void
    + onStep(delta : long) : boolean
    + isCollidingWith(other : IAnimated) : boolean
    + onDespawn() : void
    + onDestruction() : void
    + self() : IAnimated
    + hashCode() : int
    + equals(obj : Object) : boolean
}

AbstractAnimated o-- "1" SpaceInvadersGame
AbstractAnimated o-- "1" Sprite

' ---------------------------------------------- '
' Objets animés concrets (vaisseaux, tirs, aliens) '
' ---------------------------------------------- '

class Ship extends AbstractAnimated {
    + Ship(game : SpaceInvadersGame, xPosition : double, yPosition : double, sprite : Sprite)
    + onCollisionWith(other : IAnimated) : void
    + onCollisionWithShip() : void
    + onCollisionWithAlien(other : IAnimated) : void
    + onCollisionWithShot(other : IAnimated) : void
    + onCollisionWithAlienShot(other : IAnimated) : void
    + isCollidingWith(other : IAnimated) : boolean
}

class Shoot extends AbstractAnimated {
    + Shoot(game : SpaceInvadersGame, xPosition : double, yPosition : double, sprite : Sprite, vitesse : double)
    + onStep(delta : long) : boolean
    + isCollidingWith(other : IAnimated) : boolean
    + onCollisionWith(other : IAnimated) : void
    + onCollisionWithAlien(other : IAnimated) : void
    + onCollisionWithAlienShot(other : IAnimated) : void
}

class AlienShoot extends Shoot {
    + AlienShoot(game : SpaceInvadersGame, x : double, y : double, sprite : Sprite, vitesse : double)
    + onCollisionWith(other : IAnimated) : void
    + onCollisionWithShip() : void
}

class AlienShipAnimated extends AbstractAnimated {
    - movement : AlienMovement
    - shooter : AlienShooter

    + AlienShipAnimated(game : SpaceInvadersGame, xPosition : double, yPosition : double, sprite : Sprite)
    + setMovementStrategy(movementStrategy : IMovementStrategy) : void
    + setShootingStrategy(shootingStrategy : IShootingStrategy) : void
    + onStep(delta : long) : boolean
    + onCollisionWithShot(other : IAnimated) : void
    + isCollidingWith(other : IAnimated) : boolean
}

AlienShipAnimated *-- "1" AlienMovement
AlienShipAnimated *-- "1" AlienShooter

' ------------------------------------------------ '
' Patron Stratégie : déplacements et tirs des aliens '
' ------------------------------------------------ '

class AlienMovement <<Context>> {
    - movementStrategy : IMovementStrategy

    + AlienMovement(movementStrategy : IMovementStrategy)
    + setMovementStrategy(movementStrategy : IMovementStrategy) : void
    + move(alien : IAnimated, moved : boolean) : void
}

interface IMovementStrategy {
    + {abstract} movement(alien : IAnimated, moved : boolean) : void
}

class HorizontalMovement implements IMovementStrategy
class RandomMovement implements IMovementStrategy
class DiagonalMovement implements IMovementStrategy

class AlienShooter <<Context>> {
    - shootingStrategy : IShootingStrategy

    + AlienShooter(shootingStrategy : IShootingStrategy)
    + setShootingStrategy(shootingStrategy : IShootingStrategy) : void
    + shoot(alien : IAnimated, game : SpaceInvadersGame, delta : long) : void
}

interface IShootingStrategy {
    + {abstract} shoot(alien : IAnimated, game : SpaceInvadersGame, delta : long) : void
}

class NoShooting implements IShootingStrategy
class RandomShooting implements IShootingStrategy
class AlignedShooting implements IShootingStrategy

AlienMovement o-- "1" IMovementStrategy
AlienShooter o-- "1" IShootingStrategy

' ------------------------------------------------------ '
' Patron Décorateur : points de vie et invulnérabilité    '
' ------------------------------------------------------ '

abstract class AbstractAnimatedDecorator implements IAnimated {
    # obj : IAnimated

    # AbstractAnimatedDecorator(obj : IAnimated)
    + {abstract} getGame() : SpaceInvadersGame
    ' toutes les autres méthodes de IAnimated sont déléguées à obj
    + self() : IAnimated
}

class AnimatedVie extends AbstractAnimatedDecorator {
    # vie : IntegerProperty

    + AnimatedVie(obj : IAnimated, vie : int)
    + AnimatedVie(obj : IAnimated)
    + getGame() : SpaceInvadersGame
    + onCollisionWithShot(other : IAnimated) : void
    + onCollisionWithAlienShot(other : IAnimated) : void
}

class InvulnerableDecorator extends AbstractAnimatedDecorator {
    - state : IShipState

    + InvulnerableDecorator(obj : IAnimated)
    + getGame() : SpaceInvadersGame
    + onStep(timeDelta : long) : boolean
    + onCollisionWithAlienShot(other : IAnimated) : void
    + becomeInvulnerable(duration : long) : void
}

AbstractAnimatedDecorator o-- "1" IAnimated : décore

' --------------------------------------------------- '
' Patron État : vulnérabilité / invulnérabilité du joueur '
' --------------------------------------------------- '

interface IShipState {
    + {abstract} onCollisionWithShot(ship : IAnimated, other : IAnimated) : IShipState
    + {abstract} nextState(ship : IAnimated) : IShipState
    + {abstract} becomeInvulnerable(ship : IAnimated, duration : long) : IShipState
}

class VulnerableState implements IShipState {
    - {static} instance : VulnerableState
    - spriteStore : ISpriteStore

    - VulnerableState()
    + {static} getInstance() : VulnerableState
    + onCollisionWithShot(ship : IAnimated, other : IAnimated) : IShipState
    + nextState(ship : IAnimated) : IShipState
    + becomeInvulnerable(ship : IAnimated, duration : long) : IShipState
}

class InvulnerableState implements IShipState {
    - delay : long
    - now : long

    + InvulnerableState(now : long, delay : long)
    + onCollisionWithShot(ship : IAnimated, other : IAnimated) : IShipState
    + nextState(ship : IAnimated) : IShipState
    + becomeInvulnerable(ship : IAnimated, duration : long) : IShipState
}

InvulnerableDecorator o-- "1" IShipState
VulnerableState ..> InvulnerableState : << crée >>
InvulnerableState ..> VulnerableState : << retourne >>

' -------- '
' Les bonus '
' -------- '

abstract class AbstractBonus extends AbstractAnimated {
    # {static} BONUS_SPEED : double

    # AbstractBonus(game : SpaceInvadersGame, xPosition : double, yPosition : double, sprite : Sprite)
    # {abstract} applyBonus() : void
    + onStep(delta : long) : boolean
    + onCollisionWithShip() : void
}

class LifeBonus extends AbstractBonus {
    - {static} LIFE_GAIN : int

    # applyBonus() : void
}

class InvulnerabilityBonus extends AbstractBonus {
    - {static} DURATION : long

    # applyBonus() : void
}

LifeBonus ..> SpaceInvadersGame : increasePlayerLife
InvulnerabilityBonus ..> InvulnerableDecorator : becomeInvulnerable

' ------------------------------------------------ '
' Patron État : les murs de protection et leur usure '
' ------------------------------------------------ '

class Wall extends AbstractAnimated {
    - state : IWallState

    + Wall(game : SpaceInvadersGame, xPosition : double, yPosition : double, spriteStore : ISpriteStore)
    + onCollisionWith(other : IAnimated) : void
    + onCollisionWithShot(other : IAnimated) : void
    + onCollisionWithAlienShot(other : IAnimated) : void
}

interface IWallState {
    + {abstract} handle(other : IAnimated, game : SpaceInvadersGame, wall : Wall) : void
    + {abstract} nextState() : IWallState
    + {abstract} updateSprite(wall : Wall) : void
}

class IntactWallState implements IWallState
class SlightlyDamagedWallState implements IWallState
class HeavilyDamagedWallState implements IWallState

Wall o-- "1" IWallState
IntactWallState ..> SlightlyDamagedWallState : << crée >>
SlightlyDamagedWallState ..> HeavilyDamagedWallState : << crée >>

IAnimatedFactory ..> Wall : << crée >>
IAnimatedFactory ..> AbstractBonus : << crée >>
IAnimatedFactory ..> AnimatedVie : << crée >>
IAnimatedFactory ..> InvulnerableDecorator : << crée >>

' ----------------- '
' Contrôleur JavaFX '
' ----------------- '

class SpaceInvadersController implements ISpaceInvadersController {
    - game : SpaceInvadersGame
    - spriteStore : ISpriteStore
    - stage : Stage
    - backgroundPane : GridPane
    - animatedPane : Pane
    - message : Label
    - score : Label
    - life : Label
    - started : boolean

    + setGame(game : SpaceInvadersGame) : void
    + setStage(stage : Stage) : void
    - addKeyListeners() : void
    + prepare(map : GameMap) : void
    - createBackground(map : GameMap) : void
    + bindScore(scoreProperty : IntegerExpression) : void
    + bindLife(lifeProperty : IntegerExpression) : void
    + addAnimated(animated : IAnimated) : void
    + gameOver(endMessage : String) : void
    + reset() : void
}

SpaceInvadersController *-- "1" SpaceInvadersGame
SpaceInvadersController o-- "1" ISpriteStore
```

## Tâches réalisées

### Jalon n°1 - TP n°3

| Fonctionnalité                             | Terminée ? | Auteur(s)      |
| ------------------------------------------ |------------|----------------|
| Représentation d'un tir                    | oui        | Théo           |
| Représentation du vaisseau du joueur       | oui        | Hortense/Rémi  |
| Représentation d'un vaisseau alien         | oui        | Joan           |
| Gestion des collisions spécifiques         | oui        | Timéo/Hortense |
| Création des différents éléments du jeu    | oui        | Théo           |
| Intégration des vaisseaux dans la partie   | oui        | Hortense/Rémi  |
| Gestion du tir allié                       | oui        | Timéo          |
| Gestion de la fin de partie                | oui        | Joan           |

### Jalon n°2 - TP n°4

| Fonctionnalité                             | Patron de Conception ?                                           | Terminée ? | Auteur(s) |
| ------------------------------------------ |------------------------------------------------------------------|------------|-----------|
| Variantes de déplacement pour les aliens   | Strategie (HorizontalMovement, RandomMovement, DiagonalMovement) | oui        | Rémi      |
| Variantes de tir pour les aliens           | Strategie (NoShooting, RandomShooting, AlignedShooting)          | oui        | Timéo     |

### Jalon n°3 - TP n°5

| Fonctionnalité                             | Patron de Conception ? | Terminée ? | Auteur(s)                                     |
| ------------------------------------------ | ---------------------- | ---------- | --------------------------------------------- |
| Gestion des points de vie des aliens       |    Décorateur                    |   oui         |  Timéo/Hortense                                                       |
| Gestion des points de vie du joueur        |        Décorateur               |       oui     |       Timéo/Hortense                                        |
| Gestion de l'invulnérabilité               |         État                |           oui |    Rémi/Joan                                           |
| Implémentation de la vulnérabilité         |          État              |            oui|   Rémi/Joan                                            |
| Implémentation de l'invulnérabilité        |          État              | oui           |   Rémi/Joan                                            |
| Gestion des bonus                          |                        |        oui    |     Timéo                                          |
| Implémentation du bonus de vie             |                        |           oui |     Timéo                                          |
| Implémentation du bonus d'invulnérabilité  |      État                  |          oui  |    Timéo                                           |
| Gestion des murs de protection             |                        |         oui   |               Théo                                |
| Implémentation des dégradations des murs   |      État                  |        oui    |       Théo                                        |

### Jalon n°4 - TP n°6

| Fonctionnalité                                         | Patron de Conception ? | Terminée ? | Auteur(s) |
| ------------------------------------------------------ |------------------------|------------|-----------|
| Définition d'un seul `SpriteStore`                     | Singleton              | oui        | Rémi      |
| Définition d'une seule instance quand c'est possible   | Singleton              | oui        | Rémi      |
| Implémentation du déplacement des aliens en escadrille | Composite              | oui        | Timéo     |
| Implémentation du changement de déplacement des aliens | Composite              | oui        | Hortense  |
| Implémentation du changement de tir des aliens         | Composite              | oui        | Joan      |
| Implémentation des différents niveau du jeu            | Abstract Factory       | oui        | Théo      |

### Jalon n°5 - TP n°7

| Fonctionnalité                             | Terminée ? | Auteur(s)                                     |
| ------------------------------------------ | ---------- | --------------------------------------------- |
| Correction des avertissements              |            |                                               |
| Correction des défauts sur *SonarQube*     |            |                                               |
| Rangement des classes en paquetages        |            |                                               |
| Modularisation du projet                   |            |                                               |
