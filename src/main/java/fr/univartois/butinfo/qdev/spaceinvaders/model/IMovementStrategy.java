package fr.univartois.butinfo.qdev.spaceinvaders.model;

import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@StrategyDesignPattern(strategy = IMovementStrategy.class, participant = StrategyParticipant.INTERFACE)
public interface IMovementStrategy {

    void movement(IAnimated alien, boolean moved);

    /**
     * Appelée lorsque cette stratégie devient la stratégie active d'un alien.
     * Les stratégies règlent les vitesses de l'alien : elles doivent donc les
     * remettre dans l'état qu'elles attendent quand elles prennent la main.
     * Par défaut, elle ne fait rien.
     *
     * @param alien L'alien dont cette stratégie prend le contrôle.
     */
    default void onSelected(IAnimated alien) {
        // Par défaut, rien à faire.
    }

}
