package fr.univartois.butinfo.qdev.spaceinvaders.model;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.AlienShoot;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.composite.deplacement.DeplacementTemps;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.composite.shooting.ShootingSwitchPositionComposite;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.composite.shooting.ShootingSwitchTimeComposite;
import fr.univartois.butinfo.qdev.spaceinvaders.model.walls.Wall;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.*;
import fr.univartois.butinfo.qdev.spaceinvaders.view.ISpriteStore;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.Shoot;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.Ship;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.AlienShipAnimated;
import java.util.Random;

public class AnimatedFactory implements IAnimatedFactory{

    private ISpriteStore spriteStore;
    private SpaceInvadersGame game;
    private final Random random = new Random();
    @Override
    public void setSpriteStore(ISpriteStore spriteStore) {
        this.spriteStore = spriteStore;
    }

    @Override
    public void setGame(SpaceInvadersGame game) {
        this.game = game;
    }

    @Override
    public IAnimated createAlien(int x, int y) {
        AlienShipAnimated alien = new AlienShipAnimated(game, x, y, spriteStore.getSprite("alien"));
        ShootingSwitchTimeComposite composite = new ShootingSwitchTimeComposite(5000);
        //ShootingSwitchPositionComposite composite = new ShootingSwitchPositionComposite();
        composite.add(new AlignedShooting());
        composite.add(new NoShooting());
        composite.add(new RandomShooting());
        alien.setShootingStrategy(composite);
        return alien;
    }
    public IAnimated createShip(int x, int y) {
        return new InvulnerableDecorator(new Ship(game, x,y, spriteStore.getSprite("ship")));
    }
    @Override
    public IAnimated createShot(int x, int y) { return new Shoot(game,x,y, spriteStore.getSprite("shot"), -300);}

    @Override
    public IAnimated createAlienShot(int x, int y) {
        IAnimated shot = new AlienShoot(game, x, y, spriteStore.getSprite("alien-shot"), 200);
        return shot;
    }
   public IAnimated createAlienResistant(int x, int y, int vie){return new AnimatedVie(createAlien(x,y),vie);
    }

    public IAnimated createAlienChangeMovement(int x, int y) {
        AlienShipAnimated alien = new AlienShipAnimated(game, x, y, spriteStore.getSprite("alien"));
        DeplacementTemps composite = new DeplacementTemps();
        //ShootingSwitchPositionComposite composite = new ShootingSwitchPositionComposite();
        composite.add(new HorizontalMovement());
        composite.add(new DiagonalMovement());
        alien.setMovementStrategy(composite);
        return alien;
    }

    @Override
    public IAnimated createWall(int x, int y) {
        return new Wall(game, x, y, spriteStore);
    }

    @Override
    public IAnimated createLifeBonus(int x, int y) {
        return new LifeBonus(game, x, y, spriteStore.getSprite("ufo"));
    }

    @Override
    public IAnimated createInvulnerabilityBonus(int x, int y) {
        return new InvulnerabilityBonus(game, x, y, spriteStore.getSprite("ufo"));
    }

    @Override
    public IAnimated createRandomBonus(int x, int y) {
        return random.nextBoolean() ? createLifeBonus(x, y) : createInvulnerabilityBonus(x, y);
    }
    @Override
    public IAnimated createSquadronAlien(int x, int y, int vie) {
        AlienShipAnimated alien = new AlienShipAnimated(game, x, y, spriteStore.getSprite("alien"));
//        alien.setMovementStrategy(new HorizontalMovement());
        return new AnimatedVie(alien, vie);
    }

}
