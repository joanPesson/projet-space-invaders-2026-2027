package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.composite.shooting;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.IShootingStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;

import java.util.Random;

public class ShootingSwitchPositionComposite extends ShootingComposite {

    private final Random random = new Random();

    private String position;

    private IShootingStrategy currentStrategy;

    public ShootingSwitchPositionComposite(){

    }

    @Override
    public void shoot(IAnimated alien, SpaceInvadersGame game, long delta){
        if(getSize()>0){
            int alienCenter = alien.getX() + alien.getWidth() / 2;
            int middle = game.getWidth() / 2;
            if (alienCenter < middle) {
                if (currentStrategy == null || !position.equals("left")) {
                    position = "left";
                    currentStrategy = get(random.nextInt(getSize()));
                    System.out.println("left");
                }
            } else {
                if (currentStrategy == null || !position.equals("right")) {
                    position = "right";
                    currentStrategy = get(random.nextInt(getSize()));
                    System.out.println("right");
                }
            }

            currentStrategy.shoot(alien, game, delta);
        }
    }
}
