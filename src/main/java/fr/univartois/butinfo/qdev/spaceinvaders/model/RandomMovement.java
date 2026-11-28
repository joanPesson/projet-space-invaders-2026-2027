package fr.univartois.butinfo.qdev.spaceinvaders.model;

import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

import java.util.Random;

@StrategyDesignPattern(strategy = IMovementStrategy.class, participant = StrategyParticipant.IMPLEMENTATION)
public class RandomMovement implements IMovementStrategy {

    private Random random = new Random();
    @Override
    public void movement(IAnimated alien, boolean moved) {
        if (!moved) {
            alien.setHorizontalSpeed(alien.getHorizontalSpeed() * -1);
            alien.setVerticalSpeed(alien.getVerticalSpeed() * 1.02);
        }

        if (random.nextInt(1500) < 2) {
            alien.setHorizontalSpeed(alien.getHorizontalSpeed() * -1);
            alien.setVerticalSpeed(alien.getVerticalSpeed() * 1.02);
        }
    }

}
