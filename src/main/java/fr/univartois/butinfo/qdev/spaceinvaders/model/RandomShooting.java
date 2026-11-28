package fr.univartois.butinfo.qdev.spaceinvaders.model;

import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

import java.util.Random;

@StrategyDesignPattern(strategy = IShootingStrategy.class, participant = StrategyParticipant.IMPLEMENTATION)
public class RandomShooting implements IShootingStrategy {

    private final Random random = new Random();
    private final int n=300;
    private final long cooldown=1000;
    private long lastShot = 0;

    public RandomShooting() {


    }

    @Override
    public void shoot(IAnimated alien, SpaceInvadersGame game, long delta) {
        long now = System.currentTimeMillis();
        if (now - lastShot < cooldown) {
            return;
        }
        if (random.nextInt(n) == 0) {
            lastShot = now;
            game.alienFireShot(alien);
        }
    }
}