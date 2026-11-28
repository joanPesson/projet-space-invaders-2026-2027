package fr.univartois.butinfo.qdev.spaceinvaders.model;

import fr.univartois.butinfo.qdev.spaceinvaders.view.ISpriteStore;
import fr.univartois.butinfo.qdev.spaceinvaders.view.SpriteStore;
import fr.univartois.dpprocessor.designpatterns.state.StateDesignPattern;
import fr.univartois.dpprocessor.designpatterns.state.StateParticipant;

@StateDesignPattern(state = IShipState.class, participant = StateParticipant.IMPLEMENTATION)
public class VulnerableState implements IShipState {

    static VulnerableState instance = new VulnerableState();

    private VulnerableState() {

    }

    public static VulnerableState getInstance() {
        return instance;
    }

    @Override
    public IShipState onCollisionWithShot(IAnimated ship, IAnimated other) {
        ship.onCollisionWithAlienShot(other);
        ship.setSprite(SpriteStore.getInstance().getSprite("invulnerable-ship"));
        return new InvulnerableState(System.currentTimeMillis(), 3000);
    }

    @Override
    public IShipState nextState(IAnimated ship) {
        return this;
    }

    @Override
    public IShipState becomeInvulnerable(IAnimated ship, long duration) {
        ship.setSprite(SpriteStore.getInstance().getSprite("invulnerable-ship"));
        return new InvulnerableState(System.currentTimeMillis(), duration);
    }
}
