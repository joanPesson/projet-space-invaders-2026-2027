package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.composite.shooting;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.IShootingStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;

import java.util.Random;

public class ShootingSwitchTimeComposite extends ShootingComposite {

    private final Random random = new Random();

    private IShootingStrategy currentStrategy;

    private long delay;

    private long lastSwitch;

    private long now;

    public ShootingSwitchTimeComposite(long delay){
        this.delay = delay;
    }

    @Override
    public void shoot(IAnimated alien, SpaceInvadersGame game, long delta){
        if(getSize()>0){
            now = System.currentTimeMillis();
            if ((currentStrategy == null ||now - lastSwitch > delay)){
                currentStrategy = get(random.nextInt(getSize()));
                lastSwitch = now;
            }

            currentStrategy.shoot(alien, game, delta);
        }
    }
}
