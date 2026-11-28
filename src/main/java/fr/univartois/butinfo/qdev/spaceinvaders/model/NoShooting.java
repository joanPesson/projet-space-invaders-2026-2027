package fr.univartois.butinfo.qdev.spaceinvaders.model;


import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@StrategyDesignPattern(strategy = IShootingStrategy.class, participant = StrategyParticipant.IMPLEMENTATION)
public class NoShooting implements IShootingStrategy {

    @Override
    public void shoot(IAnimated alien, SpaceInvadersGame game, long delta) {

    }
}