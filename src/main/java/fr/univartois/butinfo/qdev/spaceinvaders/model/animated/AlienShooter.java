package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.IShootingStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@StrategyDesignPattern(strategy = IShootingStrategy.class, participant = StrategyParticipant.CONTEXT)
public class AlienShooter {

    private IShootingStrategy shootingStrategy;

    public AlienShooter(IShootingStrategy shootingStrategy) {
        this.shootingStrategy = shootingStrategy;
    }

    public void setShootingStrategy(IShootingStrategy shootingStrategy) {
        this.shootingStrategy = shootingStrategy;
    }

    public void shoot(IAnimated alien, SpaceInvadersGame game, long delta) {
        shootingStrategy.shoot(alien, game, delta);
    }
}