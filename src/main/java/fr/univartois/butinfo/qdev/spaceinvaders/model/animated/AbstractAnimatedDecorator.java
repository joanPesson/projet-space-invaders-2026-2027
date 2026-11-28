package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;
import fr.univartois.dpprocessor.designpatterns.decorator.DecoratorDesignPattern;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.scene.image.Image;

@DecoratorDesignPattern(IAnimated.class)
public abstract class AbstractAnimatedDecorator implements IAnimated {

    /**
     * L'objet décoré.
     */
    protected IAnimated obj;

    /**
     * Crée le décorateur pour un IAnimated.
     *
     * @param obj L'objet à décorer.
     */
    protected AbstractAnimatedDecorator(IAnimated obj) {
        this.obj = obj;
    }

    @Override
    public int getWidth() {
        return obj.getWidth();
    }

    @Override
    public int getHeight() {
        return obj.getHeight();
    }

    @Override
    public void setX(double xPosition) {
        obj.setX(xPosition);
    }

    @Override
    public int getX() {
        return obj.getX();
    }

    @Override
    public DoubleProperty xProperty() {
        return obj.xProperty();
    }

    @Override
    public void setY(double yPosition) {
        obj.setY(yPosition);
    }

    @Override
    public int getY() {
        return obj.getY();
    }

    @Override
    public DoubleProperty yProperty() {
        return obj.yProperty();
    }

    @Override
    public void setRotate(double rotate) {
        obj.setRotate(rotate);
    }

    @Override
    public double getRotate() {
        return obj.getRotate();
    }

    @Override
    public DoubleProperty rotateProperty() {
        return obj.rotateProperty();
    }

    @Override
    public void setHorizontalSpeed(double speed) {
        obj.setHorizontalSpeed(speed);
    }

    @Override
    public double getHorizontalSpeed() {
        return obj.getHorizontalSpeed();
    }

    @Override
    public void setVerticalSpeed(double speed) {
        obj.setVerticalSpeed(speed);
    }

    @Override
    public double getVerticalSpeed() {
        return obj.getVerticalSpeed();
    }

    @Override
    public void setSprite(Sprite sprite) {
        obj.setSprite(sprite);
    }

    @Override
    public Sprite getSprite() {
        return obj.getSprite();
    }

    @Override
    public ObjectProperty<Sprite> spriteProperty() {
        return obj.spriteProperty();
    }

    @Override
    public ObjectProperty<Image> imageProperty() {
        return obj.imageProperty();
    }

    @Override
    public void setDestroyed(boolean destroyed) {
        obj.setDestroyed(destroyed);
    }

    @Override
    public boolean isDestroyed() {
        return obj.isDestroyed();
    }

    @Override
    public BooleanProperty destroyedProperty() {
        return obj.destroyedProperty();
    }

    @Override
    public void onCreation() {
        obj.onCreation();
    }

    @Override
    public void onSpawn() {
        obj.onSpawn();
    }

    @Override
    public boolean onStep(long timeDelta) {
        return obj.onStep(timeDelta);
    }

    @Override
    public boolean isCollidingWith(IAnimated other) {
        return obj.isCollidingWith(other);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        obj.onCollisionWith(other);
    }

    @Override
    public void onCollisionWithShip() {
        obj.onCollisionWithShip();
    }

    @Override
    public void onCollisionWithAlien(IAnimated other) {
        obj.onCollisionWithAlien(other);
    }

    @Override
    public void onCollisionWithShot(IAnimated other) {
        obj.onCollisionWithShot(other);
    }
    @Override
    public void onCollisionWithAlienShot(IAnimated other) {
        obj.onCollisionWithAlienShot(other);
    }

    @Override
    public void onDespawn() {
        obj.onDespawn();
    }

    @Override
    public void onDestruction() {
        obj.onDestruction();
    }

    @Override
    public IAnimated self() {
        return obj.self();
    }

}
