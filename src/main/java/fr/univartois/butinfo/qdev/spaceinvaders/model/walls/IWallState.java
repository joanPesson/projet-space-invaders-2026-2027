package fr.univartois.butinfo.qdev.spaceinvaders.model.walls;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;

public interface IWallState {
    void handle(IAnimated other, SpaceInvadersGame game, Wall wall);
    IWallState nextState();
    void updateSprite(Wall wall);
}
