
package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.composite.alien;

import java.util.ArrayList;
import java.util.List;

import fr.univartois.butinfo.qdev.spaceinvaders.model.*;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.AlienMovement;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.AlienShooter;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.scene.image.Image;

/**
 * La classe AlienComposite représente une escadrille d'aliens (patron Composite).
 * <p>
 * Elle se manipule comme un seul {@link IAnimated}, mais délègue le travail aux aliens
 * qui la composent. Les règles de déplacement de l'escadrille sont, elles, déléguées à
 * une stratégie de déplacement (par défaut {@link HorizontalMovement}) appliquée à
 * l'escadrille entière : les aliens, eux, utilisent une stratégie qui ne touche jamais
 * à leur vitesse.
 */
public class AlienComposite implements IAnimated {

    /**
     * Les aliens encore présents dans l'escadrille.
     */
    private final List<IAnimated> aliens = new ArrayList<>();

    /**
     * Le jeu auquel appartient cette escadrille.
     */
    private final SpaceInvadersGame game;

    /**
     * Le contexte de la stratégie qui décide de la vitesse de toute l'escadrille.
     */
    private final AlienMovement movement = new AlienMovement(new DiagonalMovement());

    /**
     * Le contexte de la stratégie qui décide le mode de tir de l'escadrille.
     */
    private final AlienShooter shooter = new AlienShooter(new NoShooting());
    /**
     * L'objet avec lequel la dernière recherche de collision a été faite.
     */
    private IAnimated collidedWith;

    /**
     * L'alien qui est entré en collision avec {@link #collidedWith} (ou {@code null}).
     */
    private IAnimated collidedAlien;

    /**
     * Crée une nouvelle escadrille (vide).
     *
     * @param game Le jeu auquel appartient l'escadrille.
     */
    public AlienComposite(SpaceInvadersGame game) {
        this.game = game;
    }

    /**
     * Modifie la stratégie qui décide de la vitesse de toute l'escadrille.
     *
     * @param strategy La nouvelle stratégie de déplacement.
     */
    public void setMovementStrategy(IMovementStrategy strategy) {
        movement.setMovementStrategy(strategy);
    }

    public void setShootingStrategy(IShootingStrategy strategy) {
        shooter.setShootingStrategy(strategy);
    }

    /**
     * Ajoute un alien dans cette escadrille.
     *
     * @param alien L'alien à ajouter.
     */
    public void addAlien(IAnimated alien) {
        aliens.add(alien);
    }

    /**
     * Retire un alien de cette escadrille.
     *
     * @param alien L'alien à retirer.
     */
    public void removeAlien(IAnimated alien) {
        aliens.remove(alien);
    }

    /**
     * Retire de l'escadrille les aliens qui ont été détruits.
     */
    private void removeDestroyedAliens() {
        aliens.removeIf(IAnimated::isDestroyed);
    }

    /*
     * Géométrie : celle de l'escadrille est le plus petit rectangle contenant tous ses
     * aliens.
     */

    @Override
    public int getX() {
        return aliens.stream().mapToInt(IAnimated::getX).min().orElse(0);
    }

    @Override
    public int getY() {
        return aliens.stream().mapToInt(IAnimated::getY).min().orElse(0);
    }

    @Override
    public int getWidth() {
        return aliens.stream().mapToInt(a -> a.getX() + a.getWidth()).max().orElse(0) - getX();
    }

    @Override
    public int getHeight() {
        return aliens.stream().mapToInt(a -> a.getY() + a.getHeight()).max().orElse(0) - getY();
    }

    @Override
    public void setX(double xPosition) {
        // Déplace toute l'escadrille, pour que son bord gauche soit en xPosition.
        double shift = xPosition - getX();
        for (IAnimated alien : aliens) {
            alien.setX(alien.getX() + shift);
        }
    }

    @Override
    public void setY(double yPosition) {
        // Déplace toute l'escadrille, pour que son bord haut soit en yPosition.
        double shift = yPosition - getY();
        for (IAnimated alien : aliens) {
            alien.setY(alien.getY() + shift);
        }
    }

    @Override
    public void setRotate(double rotate) {
        for (IAnimated alien : aliens) {
            alien.setRotate(rotate);
        }
    }

    @Override
    public double getRotate() {
        return aliens.isEmpty() ? 0 : aliens.get(0).getRotate();
    }

    /*
     * Vitesses : tous les aliens partagent la même vitesse (celle de l'escadrille).
     */

    @Override
    public void setHorizontalSpeed(double speed) {
        for (IAnimated alien : aliens) {
            alien.setHorizontalSpeed(speed);
        }
    }

    @Override
    public double getHorizontalSpeed() {
        return aliens.isEmpty() ? 0 : aliens.get(0).getHorizontalSpeed();
    }

    @Override
    public void setVerticalSpeed(double speed) {
        for (IAnimated alien : aliens) {
            alien.setVerticalSpeed(speed);
        }
    }

    @Override
    public double getVerticalSpeed() {
        return aliens.isEmpty() ? 0 : aliens.get(0).getVerticalSpeed();
    }

    @Override
    public void setSprite(Sprite sprite) {
        for (IAnimated alien : aliens) {
            alien.setSprite(sprite);
        }
    }

    @Override
    public Sprite getSprite() {
        return aliens.isEmpty() ? null : aliens.get(0).getSprite();
    }

    @Override
    public SpaceInvadersGame getGame() {
        return game;
    }

    /*
     * Les propriétés JavaFX ne peuvent pas être agrégées : une escadrille n'a pas de
     * position, de rotation, d'image ou d'état de destruction uniques à afficher.
     * Les aliens sont ajoutés individuellement au contrôleur pour l'affichage.
     */

    @Override
    public DoubleProperty xProperty() {
        throw new UnsupportedOperationException("Une escadrille n'est pas affichée directement");
    }

    @Override
    public DoubleProperty yProperty() {
        throw new UnsupportedOperationException("Une escadrille n'est pas affichée directement");
    }

    @Override
    public DoubleProperty rotateProperty() {
        throw new UnsupportedOperationException("Une escadrille n'est pas affichée directement");
    }

    @Override
    public ObjectProperty<Sprite> spriteProperty() {
        throw new UnsupportedOperationException("Une escadrille n'est pas affichée directement");
    }

    @Override
    public ObjectProperty<Image> imageProperty() {
        throw new UnsupportedOperationException("Une escadrille n'est pas affichée directement");
    }

    @Override
    public BooleanProperty destroyedProperty() {
        throw new UnsupportedOperationException("Une escadrille n'est pas affichée directement");
    }

    /*
     * Cycle de vie.
     */

    @Override
    public void setDestroyed(boolean destroyed) {
        for (IAnimated alien : aliens) {
            alien.setDestroyed(destroyed);
        }
    }

    /**
     * Une escadrille est détruite lorsque tous ses aliens le sont (ou s'il n'y en a plus).
     */
    @Override
    public boolean isDestroyed() {
        return aliens.stream().allMatch(IAnimated::isDestroyed);
    }

    @Override
    public void onCreation() {
        for (IAnimated alien : aliens) {
            alien.onCreation();
        }
    }

    @Override
    public void onSpawn() {
        for (IAnimated alien : aliens) {
            alien.onSpawn();
        }
    }

    @Override
    public void onDespawn() {
        for (IAnimated alien : aliens) {
            if (!alien.isDestroyed()) {
                alien.onDespawn();
            }
        }
    }

    @Override
    public void onDestruction() {
        for (IAnimated alien : aliens) {
            if (!alien.isDestroyed()) {
                alien.onDestruction();
            }
        }
    }

    /**
     * Fait se déplacer tous les aliens, puis met à jour la vitesse de toute l'escadrille
     * si l'un d'eux est bloqué.
     */
    @Override
    public boolean onStep(long timeDelta) {

        // Une nouvelle image commence : on oublie la dernière collision.
        collidedWith = null;
        collidedAlien = null;
        removeDestroyedAliens();

        // Tous les aliens doivent être mis à jour, même si l'un d'eux est bloqué : on
        // n'utilise donc pas && (qui arrêterait d'appeler onStep).
        boolean moved = true;
        List<IAnimated> alreadyMoved = new ArrayList<>();
        for (IAnimated alien : aliens) {
            if (alien.onStep(timeDelta)) {
                alreadyMoved.add(alien);
            } else {
                moved = false;
                break;
            }
            shooter.shoot(alien,game,timeDelta);
        }

        // La stratégie est appliquée UNE seule fois pour toute l'escadrille. Si elle était
        // appliquée alien par alien, plusieurs aliens bloqués en même temps (une colonne
        // contre le bord) inverseraient la vitesse plusieurs fois, et s'annuleraient.
        movement.move(this, moved);
        return moved;
    }

    /*
     * Collisions.
     */

    /**
     * Vérifie si l'un des aliens de l'escadrille est entré en collision avec l'objet
     * donné. L'alien heurté est mémorisé : c'est lui (et lui seul) qui recevra ensuite
     * les notifications de collision avec cet objet.
     */
    @Override
    public boolean isCollidingWith(IAnimated other) {
        if (isDestroyed() || other.isDestroyed()) {
            return false;
        }
        return identifyCollidedAlien(other) != null;
    }

    /**
     * Cherche le premier alien qui touche l'objet donné, et le mémorise.
     *
     * @param other L'objet avec lequel chercher une collision.
     *
     * @return L'alien heurté, ou {@code null} si aucun alien ne touche {@code other}.
     */
    private IAnimated identifyCollidedAlien(IAnimated other) {
        collidedWith = other;
        collidedAlien = null;
        for (IAnimated alien : aliens) {
            if (alien.isCollidingWith(other)) {
                collidedAlien = alien;
                break;
            }
        }
        return collidedAlien;
    }

    /**
     * Donne l'alien heurté par l'objet donné. Si la collision n'a pas déjà été
     * calculée par {@link #isCollidingWith(IAnimated)}, elle est calculée ici.
     * <p>
     * Ce cas arrive lorsque l'escadrille est "l'autre" objet d'une collision : le jeu
     * a alors testé la collision depuis l'objet (par exemple un tir) en utilisant le
     * rectangle englobant de l'escadrille, qui peut contenir des trous entre les aliens.
     *
     * @param other L'objet entré en collision avec l'escadrille.
     *
     * @return L'alien heurté, ou {@code null} si aucun alien n'est réellement touché.
     */
    private IAnimated collidedAlienWith(IAnimated other) {
        if ((collidedWith != null) && (collidedWith.self() == other.self())) {
            return collidedAlien;
        }
        return identifyCollidedAlien(other);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        IAnimated alien = collidedAlienWith(other);
        if (alien != null) {
            alien.onCollisionWith(other);
        }
    }

    @Override
    public void onCollisionWithShot(IAnimated other) {
        IAnimated alien = collidedAlienWith(other);
        if (alien != null) {
            alien.onCollisionWithShot(other);
        }
    }

    @Override
    public void onCollisionWithAlien(IAnimated other) {
        IAnimated alien = collidedAlienWith(other);
        if (alien != null) {
            alien.onCollisionWithAlien(other);
        }
    }

    @Override
    public void onCollisionWithAlienShot(IAnimated other) {
        IAnimated alien = collidedAlienWith(other);
        if (alien != null) {
            alien.onCollisionWithAlienShot(other);
        }
    }

    @Override
    public void onCollisionWithShip() {
        // Cette méthode ne reçoit pas l'objet heurté : impossible d'identifier l'alien.
        // Les aliens ne réagissent de toute façon pas à cette notification.
    }

    @Override
    public IAnimated self() {
        return this;
    }
}

