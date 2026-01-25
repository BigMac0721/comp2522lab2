import java.io.IOException;

/**
 * Orc class that extends the Creature class with new attacks and moves.
 *
 * @author Vicente Goncalves
 * @author Giant Mak
 *
 * @version 2026.1.0
 */
public class Orc extends Creature {
    // constants
    private static final int MIN_RAGE = 0;
    private static final int MAX_RAGE = 30;
    private static final int RAGE_INCREMENT = 5;
    private static final int RAGE_ULTIMATE_BOUND = 20;
    private static final int MIN_DAMAGE = 15;
    private static final int MAX_DAMAGE = 30;

    // instance variables
    private int rage;

    /**
     * Constructs an orc creature.
     *
     * @param name name of the orc
     * @param dateOfBirth date of birth of the orc
     * @param health health of the orc
     * @param rage rage power of the orc
     */
    public Orc(final String name,
               final Date dateOfBirth,
               final int health,
               final int rage)
    {
        super(name, dateOfBirth, health);

        validateRage(rage);

        this.rage = rage;
    }

    /*
     * Validates whether the rage of the orc is within range
     *
     * @param rage rage to be validated
     * @throws IllegalArgumentException if the rage is not within range of MIN_RAGE and MAX_RAGE
     */
    private void validateRage(final int mana)
    {
        if (mana > MAX_RAGE || mana < MIN_RAGE) {
            throw new IllegalArgumentException("Rage value is out of bounds!");
        }
    }

    /**
     * Attacks another Creature and increase this Orc's rage
     * and also causing damage to the target
     *
     * @param creature the Creature receiving the rage attack
     */
    public void berserk(Creature creature)
    {
        rage += RAGE_INCREMENT;
        if (rage > MAX_RAGE) {
            rage = MAX_RAGE;
        }

        if (rage < RAGE_INCREMENT) {
            throw new LowRageException("Rage is less than " + RAGE_INCREMENT);
        }

        creature.takeDamage(rage > RAGE_ULTIMATE_BOUND ? MAX_DAMAGE : MIN_DAMAGE);
    }

    /**
     * Performs an Orc attack on a creature
     *
     * @param target other creature to be attacked
     */
    @Override
    public void doAttack(final Creature target)
    {
        this.berserk(target);
    }

    /**
     * Prints the detail of the orc
     * along with its rage
     */
    @Override
    public void getDetails() {
        super.getDetails();
        System.out.println("Rage: " + rage);
    }
}