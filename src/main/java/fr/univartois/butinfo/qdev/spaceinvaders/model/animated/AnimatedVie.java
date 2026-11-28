package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;
import javafx.beans.property.*;
import javafx.scene.image.Image;

public class AnimatedVie extends AbstractAnimatedDecorator {
    protected IntegerProperty vie;
    public AnimatedVie(IAnimated obj,int vie) {

        super(obj);
        this.vie = new SimpleIntegerProperty(vie);
    }
    public AnimatedVie(IAnimated obj) {

        super(obj);
        this.vie = new SimpleIntegerProperty(1);
    }

    @Override
    public SpaceInvadersGame getGame() {

        return obj.getGame();
    }


    @Override
    public void onCollisionWithShot(IAnimated other) {
        vie.set(vie.get() - 1);
        if (vie.get() <= 0) {
            obj.onCollisionWithShot(other);   // l'alien meurt normalement
        }
    }

    @Override
    public void onCollisionWithAlienShot(IAnimated other) {

    }


}
