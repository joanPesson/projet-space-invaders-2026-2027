package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

public class LifeBonus extends AbstractBonus {

    /**
     * Le nombre de vies gagnées en attrapant ce bonus.
     */
    private static final int LIFE_GAIN = 1;

    public LifeBonus(SpaceInvadersGame game, double xPosition, double yPosition,
                     Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    @Override
    protected void applyBonus() {
        game.increasePlayerLife(LIFE_GAIN);
    }
}
