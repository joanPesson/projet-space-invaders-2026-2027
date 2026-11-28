package fr.univartois.butinfo.qdev.spaceinvaders.model;
import fr.univartois.butinfo.qdev.spaceinvaders.view.SpriteStore;
import fr.univartois.dpprocessor.designpatterns.state.StateDesignPattern;
import fr.univartois.dpprocessor.designpatterns.state.StateParticipant;

@StateDesignPattern(state = IShipState.class, participant = StateParticipant.IMPLEMENTATION)
public class InvulnerableState implements IShipState{
    private long delay;
    private long now;

    public InvulnerableState(long now, long delay) {
        this.now=now;
        this.delay=delay;
    }

    @Override
    public IShipState onCollisionWithShot(IAnimated ship, IAnimated other) {
        return this;
    }

    @Override
    public IShipState nextState(IAnimated ship) {
        long delta=System.currentTimeMillis() - now;
        if (delta < delay) return this;
        ship.setSprite(SpriteStore.getInstance().getSprite("ship"));
        return VulnerableState.getInstance();
    }

    @Override
    public IShipState becomeInvulnerable(IAnimated ship, long duration) {
        return new InvulnerableState(System.currentTimeMillis(), duration);
    }


}
