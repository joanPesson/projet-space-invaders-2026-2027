package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.IShipState;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.VulnerableState;
import fr.univartois.dpprocessor.designpatterns.decorator.DecoratorDesignPattern;
import fr.univartois.dpprocessor.designpatterns.state.StateDesignPattern;
import fr.univartois.dpprocessor.designpatterns.state.StateParticipant;

@DecoratorDesignPattern(IAnimated.class)
@StateDesignPattern(state = IShipState.class, participant = StateParticipant.CONTEXT)
public class InvulnerableDecorator extends AbstractAnimatedDecorator {

    private IShipState state = VulnerableState.getInstance();

    /**
     * Crée le décorateur pour un IAnimated
     * @param obj
     */
    public InvulnerableDecorator(IAnimated obj) {
        super(obj);
    }

    @Override
    public SpaceInvadersGame getGame() {

        return obj.getGame();
    }

    @Override
    public boolean onStep(long timeDelta) {
        state = state.nextState(obj);
        return super.onStep(timeDelta);
    }

    @Override
    public void onCollisionWithAlienShot(IAnimated other) {
        state = state.onCollisionWithShot(self(), other);
    }
    /**
     * Rend l'objet décoré invulnérable pendant une certaine durée.
     *
     * @param duration La durée de l'invulnérabilité (en millisecondes).
     */
    public void becomeInvulnerable(long duration) {
        state = state.becomeInvulnerable(obj, duration);
    }
}
