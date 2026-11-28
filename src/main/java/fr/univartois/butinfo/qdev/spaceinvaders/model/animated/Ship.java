package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;
import javafx.scene.shape.Rectangle;

public class Ship extends AbstractAnimated {

    /**
     * Crée une nouvelle instance de Ship.
     *
     * @param game      Le jeu dans lequel l'objet animé évolue.
     * @param xPosition La position en x initiale de l'objet animé.
     * @param yPosition La position en y initiale de l'objet animé.
     * @param sprite    L'instance de {@link Sprite} représentant l'objet animé.
     */
    public Ship(SpaceInvadersGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }


    @Override
    public void onCollisionWithShot(IAnimated other) {

    }

    @Override
    public void onCollisionWithAlienShot(IAnimated other) {
        game.reducePlayerLife();
        game.removeAnimated(other);
    }


    @Override
    public void onCollisionWithAlien(IAnimated other) {
        game.playerIsDead();
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        other.onCollisionWithShip();
    }

    @Override
    public void onCollisionWithShip() {
    }

    @Override
    public SpaceInvadersGame getGame() {

        return game;
    }

    @Override
    public boolean isCollidingWith(IAnimated other) {

        if (isDestroyed() || other.isDestroyed()) {
            // L'un des deux objets a déjà été retiré du jeu.
            // Il ne peut donc pas y avoir de collision.
            return false;
        }

    // On regarde l'intersection entre les rectangles formés par les deux objets.
        var rectangle = new Rectangle(getX(), getY(), getWidth(),
                getHeight());
        return rectangle.intersects(other.getX(), other.getY(),
                other.getWidth(), other.getHeight());
    }
    public IAnimated self(){return this;}
}
