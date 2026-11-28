package fr.univartois.butinfo.qdev.spaceinvaders.model;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;


@StrategyDesignPattern(strategy = IShootingStrategy.class, participant = StrategyParticipant.IMPLEMENTATION)
public class AlignedShooting implements IShootingStrategy {

    private static final int TOLERANCE = 20;
    private final long cooldown=1000;
    private long lastShot = 0;

    public AlignedShooting() {

    }

    @Override
    public void shoot(IAnimated alien, SpaceInvadersGame game, long delta) {
        IAnimated ship = game.getShip();
        int alienCenter = alien.getX() + alien.getWidth() / 2;
        int shipCenter = ship.getX() + ship.getWidth() / 2;

        if(lastShot + cooldown < System.currentTimeMillis()&& Math.abs(alienCenter - shipCenter) <= TOLERANCE) {
            lastShot = System.currentTimeMillis();
            game.alienFireShot(alien);
        }
    }
}