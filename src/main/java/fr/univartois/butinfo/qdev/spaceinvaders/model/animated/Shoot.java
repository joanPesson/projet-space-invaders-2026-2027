package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.walls.Wall;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;
import javafx.scene.shape.Rectangle;

public class Shoot extends AbstractAnimated {

    public Shoot(
            SpaceInvadersGame game,
            double xPosition, double yPosition,
            Sprite sprite, double vitesse) {

        super(game, xPosition, yPosition, sprite);
        this.verticalSpeed = vitesse;
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        other.onCollisionWithShot(this);      // "tu as touché un tir du joueur"
    }

    @Override
    public void onCollisionWithAlien(IAnimated other) {
        game.removeAnimated(this);            // le tir disparaît, c'est tout
    }

    @Override
    public void onCollisionWithAlienShot(IAnimated other) {
        game.removeAnimated(this);
    }

    @Override
    public void onCollisionWithShot(IAnimated other) { }

    @Override
    public void onCollisionWithShip() { }     // le tir du joueur ignore son vaisseau

    @Override
    public SpaceInvadersGame getGame() {

        return game;
    }

    @Override
    public boolean onStep(long delta) {
        // On met à jour la position de l'objet sur l'axe x.
        int limitMaxX = game.getWidth() - getWidth();
        double newX = xPosition.get() + (getHorizontalSpeed() * delta) / 1000;
        if ((newX < 0) || (newX > limitMaxX)) {
            game.removeAnimated(this);
            return false;
        }
        int limitMaxY = game.getHeight() - getHeight();
        double newY = yPosition.get() + (getVerticalSpeed() * delta) / 1000;
        if ((newY < 0) || (newY > limitMaxY)) {
            game.removeAnimated(this);
            return false;
        }

        // L'objet peut être déplacé à sa nouvelle position.
        xPosition.set(newX);
        yPosition.set(newY);
        return true;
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
