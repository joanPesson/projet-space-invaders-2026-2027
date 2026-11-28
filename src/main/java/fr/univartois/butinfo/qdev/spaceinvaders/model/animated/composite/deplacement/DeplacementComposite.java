package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.composite.deplacement;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.IMovementStrategy;

import java.util.ArrayList;

public class DeplacementComposite implements IMovementStrategy {
    protected ArrayList<IMovementStrategy> movementList;

    public DeplacementComposite() {
        super();
        movementList = new ArrayList<IMovementStrategy>();
    }

    public void add(IMovementStrategy move) {
        movementList.add(move);
    }

    public void remove(IMovementStrategy move) {
        movementList.remove(move);
    }

    public void movement(IAnimated alien, boolean moved) {
        for (IMovementStrategy move : movementList) {
            move.movement(alien, moved);
        }
    }

    @Override
    public void onSelected(IAnimated alien) {
        // Si ce composite est lui-même une variante d'un autre composite,
        // toutes ses variantes sont (ré)activées.
        for (IMovementStrategy move : movementList) {
            move.onSelected(alien);
        }
    }

}
