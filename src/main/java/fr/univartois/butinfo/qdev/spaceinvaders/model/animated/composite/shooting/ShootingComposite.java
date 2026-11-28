package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.composite.shooting;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.IShootingStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class ShootingComposite implements IShootingStrategy {
    private ArrayList<IShootingStrategy> strategies;

    public ShootingComposite(){
        this.strategies = new ArrayList<>();
    }

    public void add(IShootingStrategy strategy){
        strategies.add(strategy);
    }

    public void remove(IShootingStrategy strategy){
        strategies.remove(strategy);
    }

    protected int getSize(){
        return strategies.size();
    }

    protected IShootingStrategy get(int index) {
        return strategies.get(index);
    }



    @Override
    public void shoot(IAnimated alien, SpaceInvadersGame game, long delta) {
        for (IShootingStrategy strategy : strategies){
            strategy.shoot(alien, game, delta);
        }
    }
}
