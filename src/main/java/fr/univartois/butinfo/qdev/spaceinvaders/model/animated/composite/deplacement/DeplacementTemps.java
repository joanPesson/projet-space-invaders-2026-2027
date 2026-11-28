package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.composite.deplacement;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.IMovementStrategy;

import java.util.Random;

public class DeplacementTemps extends DeplacementComposite {

    private static final long DUREE_MS = 3000; // 3 s

    private final Random random = new Random();
    private int currentIndex = -1;
    private long lastChange;

    @Override
    public void movement(IAnimated alien, boolean moved) {
        if (movementList.isEmpty()) {
            return;
        }

        long now = System.currentTimeMillis();
        if (currentIndex < 0 || now - lastChange >= DUREE_MS) {
            currentIndex = random.nextInt(movementList.size());
            // La nouvelle variante règle les vitesses de l'alien à son goût.
            movementList.get(currentIndex).onSelected(alien);
            lastChange = now;
        }
        movementList.get(currentIndex).movement(alien, moved);
    }

}
