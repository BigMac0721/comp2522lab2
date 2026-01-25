import java.io.IOException;

/**
 * Elf class that extends the Creature class with new attacks and moves.
 *
 * @author Vicente Goncalves
 * @author Giant Mak
 *
 * @version 2026.1.0
 */
public class Elf extends Creature {
    // constants
    private static final int MIN_MANA = 0;
    private static final int MAX_MANA = 50;
    private static final int MANA_DECREMENT = 5;
    private static final int MAX_DAMAGE = 10;

    // instance variables
    private int mana;

    /**
     * Constructs an elf creature.
     *
     * @param name name of the elf
     * @param dateOfBirth date of birth of the elf
     * @param health health of the elf
     * @param mana mana energy of the elf
     */
    public Elf(final String name,
               final Date dateOfBirth,
               final int health,
               final int mana)
    {
        super(name, dateOfBirth, health);

        validateMana(mana);

        this.mana = mana;
    }

    /*
     * Validates whether the mana of the elf is within range
     *
     * @param mana mana to be validated
     * @throws IllegalArgumentException if the mana is not within range of MIN_MANA and MAX_MANA
     */
    private void validateMana(final int mana)
    {
        if (mana > MAX_MANA || mana < MIN_MANA) {
            throw new IllegalArgumentException("Mana value is out of bounds!");
        }
    }

    /**
     * Casts a harming spell onto another Creature and reduce this Elf's mana power
     * while also causing damage to the target
     *
     * @param creature the Creature receiving the spell attack
     * @throws LowManaException if this Elf's mana falls below MANA_DECREMENT before attacking
     */
    public void castSpell(Creature creature) throws LowManaException
    {
        if (mana < MANA_DECREMENT) {
            throw new LowManaException("Mana is less than " + MANA_DECREMENT);
        }
        mana -= MANA_DECREMENT;

        creature.takeDamage(MAX_DAMAGE);
    }

    /**
     * Performs an Elf attack on a creature
     *
     * @param target other creature to be attacked
     * @throws IOException if attack fails
     */
    @Override
    public void doAttack(final Creature target) throws IOException
    {
        this.castSpell(target);
    }

    /**
     * Restores this elf's mana power by a specified value.
     *
     * @param amount the amount of mana to restore
     */
    public void restoreMana(final int amount)
    {
        mana += amount;

        if (mana > MAX_MANA) {
            mana = MAX_MANA;
        }
        if (mana < MIN_MANA) {
            mana = MIN_MANA;
        }
    }

    /**
     * Prints the detail of the elf
     * along with its mana
     */
    @Override
    public void getDetails() {
        super.getDetails();
        System.out.println("Mana: " + mana);
    }
}
