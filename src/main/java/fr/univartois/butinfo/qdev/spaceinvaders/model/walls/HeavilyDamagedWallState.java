package fr.univartois.butinfo.qdev.spaceinvaders.model.walls;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.view.ISpriteStore;

public class HeavilyDamagedWallState implements IWallState{
    private final ISpriteStore spriteStore;

    public HeavilyDamagedWallState(ISpriteStore spriteStore) {
        this.spriteStore = spriteStore;
    }

    @Override
    public void handle(IAnimated other, SpaceInvadersGame game, Wall wall) {
        game.removeAnimated(other);
        game.removeAnimated(wall);
    }

    @Override
    public IWallState nextState() {
        return this;
    }

    @Override
    public void updateSprite(Wall wall) {
        wall.setSprite(spriteStore.getSprite("empty-bricks"));
    }
}
