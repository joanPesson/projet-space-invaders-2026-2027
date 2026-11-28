package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.*;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;
import javafx.scene.shape.Rectangle;

public class AlienShipAnimated extends AbstractAnimated {

    private final AlienMovement movement;
    private final AlienShooter shooter;

    public AlienShipAnimated(SpaceInvadersGame game, double xPosition, double yPosition,
                             Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
        this.movement = new AlienMovement(new HorizontalMovement());
        this.shooter = new AlienShooter(new NoShooting());
        setHorizontalSpeed(75);
        setVerticalSpeed(1);
    }

    public void setShootingStrategy(IShootingStrategy shootingStrategy){
        this.shooter.setShootingStrategy(shootingStrategy);
    }
    public void setMovementStrategy(IMovementStrategy movementStrategy) {
        this.movement.setMovementStrategy(movementStrategy);
    }

    @Override
    public SpaceInvadersGame getGame() {
        return game;
    }

    @Override
    public boolean onStep(long delta){
        boolean moved = super.onStep(delta);
        movement.move(this, moved);
        if (!isDestroyed()) {
            shooter.shoot(this, game, delta);
        }
        if(getY() + getHeight() >=game.getBottomLimit()){
            game.alienReachedPlanet();
        }
        return moved;
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        other.onCollisionWithAlien(this);
    }

    @Override
    public void onCollisionWithShot(IAnimated other) {
        game.alienIsDead(this);
        game.removeAnimated(this);            // plus de removeAnimated(other)
    }

    @Override
    public void onCollisionWithAlienShot(IAnimated other) { }
    @Override
    public void onCollisionWithAlien(IAnimated other) { }
    @Override
    public void onCollisionWithShip() { }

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

    @Override
    public IAnimated self(){return this;}



}
