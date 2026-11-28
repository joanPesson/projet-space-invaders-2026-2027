package fr.univartois.butinfo.qdev.spaceinvaders.model.walls;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.AbstractAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.AlienShoot;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.Shoot;
import fr.univartois.butinfo.qdev.spaceinvaders.view.ISpriteStore;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;
public class Wall extends AbstractAnimated {
    private IWallState state;

    public Wall(SpaceInvadersGame game,double xPosition, double yPosition, ISpriteStore spriteStore) {
        super(game, xPosition, yPosition, spriteStore.getSprite("bricks"));
        this.state = new IntactWallState(spriteStore);
    }

    @Override
    public SpaceInvadersGame getGame() {
        return this.game;
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        if (other.self() instanceof Shoot) {
            onCollisionWithShot(other);
        }
    }

    @Override
    public void onCollisionWithShip() {

    }

    @Override
    public void onCollisionWithAlien(IAnimated other) {

    }

    @Override
    public void onCollisionWithShot(IAnimated other) {
        if (isDestroyed() || other.isDestroyed()){
            return;
        }
        state.handle(other, game, this);

        if (!isDestroyed()) {
            state = state.nextState();
            state.updateSprite(this);
        }
    }

    @Override
    public void onCollisionWithAlienShot(IAnimated other) {
        if (isDestroyed() || other.isDestroyed()){
            return;
        }
        state.handle(other, game, this);

        if (!isDestroyed()) {
            state = state.nextState();
            state.updateSprite(this);
        }
    }

}
