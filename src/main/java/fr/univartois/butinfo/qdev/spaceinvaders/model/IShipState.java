package fr.univartois.butinfo.qdev.spaceinvaders.model;

import fr.univartois.dpprocessor.designpatterns.state.StateDesignPattern;
import fr.univartois.dpprocessor.designpatterns.state.StateParticipant;

@StateDesignPattern(state = IShipState.class, participant = StateParticipant.INTERFACE)
public interface IShipState {

    IShipState onCollisionWithShot(IAnimated ship, IAnimated other);
    IShipState nextState(IAnimated ship);
    /**
     * Rend le vaisseau invulnérable pour une durée donnée (bonus d'invulnérabilité).
     *
     * @param ship Le vaisseau concerné.
     * @param duration La durée de l'invulnérabilité (en millisecondes).
     *
     * @return Le nouvel état du vaisseau.
     */
    IShipState becomeInvulnerable(IAnimated ship, long duration);

}
