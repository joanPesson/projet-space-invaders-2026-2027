package fr.univartois.butinfo.qdev.spaceinvaders.model;

import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@StrategyDesignPattern(strategy = IMovementStrategy.class, participant = StrategyParticipant.IMPLEMENTATION)
public class DiagonalMovement implements IMovementStrategy {

    @Override
    public void onSelected(IAnimated alien) {
        // On passe en diagonale, en gardant le sens horizontal actuel.
        double direction = alien.getHorizontalSpeed() < 0 ? -1 : 1;
        alien.setHorizontalSpeed(50 * direction);
        alien.setVerticalSpeed(10);
    }

    @Override
    public void movement(IAnimated alien, boolean moved) {
        if (alien.getVerticalSpeed() != 10) {
            // Sécurité si cette stratégie est utilisée seule, sans composite.
            onSelected(alien);
        }
        if(!moved){
            alien.setHorizontalSpeed(alien.getHorizontalSpeed() * -1);
        }
    }
}
