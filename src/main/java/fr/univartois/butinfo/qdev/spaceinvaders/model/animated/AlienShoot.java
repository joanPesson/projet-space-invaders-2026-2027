package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

public class AlienShoot extends Shoot {

    public AlienShoot(SpaceInvadersGame game, double x, double y,
                      Sprite sprite, double vitesse) {
        super(game, x, y, sprite, vitesse);
    }
    @Override
    public void onCollisionWith(IAnimated other) {
        other.onCollisionWithAlienShot(this);
    }

    @Override
    public void onCollisionWithShip() {
        game.removeAnimated(this);
    }

    @Override
    public void onCollisionWithShot(IAnimated other) {
        game.removeAnimated(this);
    }

    @Override
    public void onCollisionWithAlien(IAnimated other) { }      // traverse les aliens

    @Override
    public void onCollisionWithAlienShot(IAnimated other) { }  // pas d'annulation entre tirs aliens
}
