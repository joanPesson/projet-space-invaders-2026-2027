package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.composite.deplacement;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.IMovementStrategy;

public class DeplacementMoitie extends DeplacementComposite {

    private IMovementStrategy current;

    @Override
    public void movement(IAnimated alien, boolean moved) {
        if (movementList.size() < 2) {
            return;
        }

        int middle = alien.getGame().getWidth() / 2;
        IMovementStrategy chosen = (alien.getX() < middle)
                ? movementList.get(0)   // moitié gauche
                : movementList.get(1);  // moitié droite

        if (chosen != current) {
            // On vient de changer de moitié : la variante reprend la main.
            current = chosen;
            current.onSelected(alien);
        }
        chosen.movement(alien, moved);
    }
}
