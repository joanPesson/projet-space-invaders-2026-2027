package fr.univartois.butinfo.qdev.spaceinvaders.model.walls;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.view.ISpriteStore;

public class SlightlyDamagedWallState implements IWallState{
    private final ISpriteStore spriteStore;

    public SlightlyDamagedWallState(ISpriteStore spriteStore) {
        this.spriteStore = spriteStore;
    }

    @Override
    public void handle(IAnimated other, SpaceInvadersGame game,Wall wall) {
        game.removeAnimated(other);
    }

    @Override
    public IWallState nextState() {
        return new HeavilyDamagedWallState(spriteStore);
    }

    @Override
    public void updateSprite(Wall wall) {
        wall.setSprite(spriteStore.getSprite("cracked-bricks"));
    }
}
