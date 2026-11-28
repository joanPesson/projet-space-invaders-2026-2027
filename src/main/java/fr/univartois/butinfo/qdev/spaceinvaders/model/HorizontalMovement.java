package fr.univartois.butinfo.qdev.spaceinvaders.model;

import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@StrategyDesignPattern(strategy = IMovementStrategy.class, participant = StrategyParticipant.IMPLEMENTATION)
public class HorizontalMovement implements IMovementStrategy {

    @Override
    public void onSelected(IAnimated alien) {
        // On retrouve les vitesses de départ, en gardant le sens actuel.
        double direction = alien.getHorizontalSpeed() < 0 ? -1 : 1;
        alien.setHorizontalSpeed(75 * direction);
        alien.setVerticalSpeed(1);
    }

    @Override
    public void movement(IAnimated alien, boolean moved) {
        if(!moved){
            alien.setHorizontalSpeed(alien.getHorizontalSpeed() * -1);
            alien.setVerticalSpeed(alien.getVerticalSpeed() * 1.02);
        }
    }
}
