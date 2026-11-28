package fr.univartois.butinfo.qdev.spaceinvaders.model;

import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@StrategyDesignPattern(strategy = IShootingStrategy.class, participant = StrategyParticipant.INTERFACE)
public interface IShootingStrategy {
    void shoot(IAnimated alien, SpaceInvadersGame game, long delta);
}