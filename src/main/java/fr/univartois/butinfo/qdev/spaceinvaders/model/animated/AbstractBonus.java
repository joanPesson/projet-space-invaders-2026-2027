package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

public abstract class AbstractBonus extends AbstractAnimated {

    protected static final double BONUS_SPEED = 100;

    protected AbstractBonus(SpaceInvadersGame game, double xPosition,
                            double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
        this.verticalSpeed = BONUS_SPEED;
    }

    protected abstract void applyBonus();

    @Override
    public boolean onStep(long delta) {
        boolean moved = super.onStep(delta);
        if (!moved) {
            game.removeAnimated(this);
        }
        return moved;
    }

    @Override
    public void onCollisionWithShip() {
        if (!isDestroyed()) {
            applyBonus();
            game.removeAnimated(this);
        }
    }


    @Override
    public void onCollisionWith(IAnimated other) {
        // C'est l'autre objet (le vaisseau) qui déclenche l'application du bonus.
    }

    @Override
    public void onCollisionWithAlien(IAnimated other) {
        // Les bonus ignorent les aliens.
    }

    @Override
    public void onCollisionWithShot(IAnimated other) {
        // Les bonus ignorent les tirs du joueur.
    }

    @Override
    public void onCollisionWithAlienShot(IAnimated other) {
        // Les bonus ignorent les tirs des aliens.
    }

    @Override
    public SpaceInvadersGame getGame() {
        return game;
    }
}