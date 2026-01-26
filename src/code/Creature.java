import java.io.IOException;

/**
 * Creature class that stores its name, date of birth and health
 * along with some simple methods like
 * taking damage and healing
 *
 * @author Giant Mak
 * @author Vicente Goncalves
 *
 * @version 2026.1.0
 */
public class Creature
{
    private final String name;
    private final Date dateOfBirth;
    private int health;

    private static final int DEAD_HEALTH = 0;
    private static final int MIN_HEALTH = 1;
    private static final int MAX_HEALTH = 100;

    private static final int MIN_DAMAGE_AMOUNT = 0;
    private static final int MIN_HEAL_AMOUNT = 0;

    private static final int CURRENT_YEAR = 2026;
    private static final int CURRENT_MONTH = 1;
    private static final int CURRENT_DAY = 22;

    /**
     * Constructor that validates the params
     * and instantiate the Creature object
     *
     * @param name name of the Creature
     * @param dateOfBirth date of birth of the Creature
     * @param health health of the Creature
     */
    public Creature(final String name,
                    final Date dateOfBirth,
                    final int health)
    {
        validateName(name);
        validateDateOfBirth(dateOfBirth);
        validateHealth(health);

        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.health = health;
    }

    /*
     * Validate the name of the Creature
     *
     * @param name name to be validated
     * @throws IllegalArgumentException if the name is null or empty
     */
    private static void validateName(final String name)
    {
        if(name == null || name.isEmpty())
        {
            throw new IllegalArgumentException("Invalid name: " + name);
        }
    }

    /*
     * Validate the date of birth of the Creature
     *
     * @param dateOfBirth date of birth to be validated
     * @throws IllegalArgumentException if the date is in the future
     */
    private static void validateDateOfBirth(final Date dateOfBirth) {
        if (dateOfBirth.getYear() > CURRENT_YEAR) {
            throw new IllegalArgumentException(
                    "Invalid year: " + dateOfBirth.getYear()
            );
        }

        if (dateOfBirth.getYear() == CURRENT_YEAR &&
                dateOfBirth.getMonth() > CURRENT_MONTH) {
            throw new IllegalArgumentException(
                    "Invalid month: " + dateOfBirth.getMonthName()
            );
        }

        if (dateOfBirth.getYear() == CURRENT_YEAR &&
                dateOfBirth.getMonth() == CURRENT_MONTH &&
                dateOfBirth.getDay() > CURRENT_DAY) {
            throw new IllegalArgumentException(
                    "Invalid day: " + dateOfBirth.getDay()
            );
        }
    }

    /*
     * Validates the health of the creature
     *
     * @param health health to be validated
     * @throws IllegalArgumentException if the health is
     * out of the range of min and max health
     */
    private static void validateHealth(final int health) {
        if (health < MIN_HEALTH || health > MAX_HEALTH) {
            throw new IllegalArgumentException("Invalid health: " + health);
        }
    }

    /**
     * Checks whether this Creature is alive.
     *
     * @return true if the Creature is alive, false otherwise
     */
    public boolean isAlive()
    {
        return health > DEAD_HEALTH;
    }

    /**
     * Take the amount of damage by other Creature
     *
     * @param damage damage taken
     * @throws DamageException if the damage taken is below MIN_DAMAGE_AMOUNT
     */
    public void takeDamage(final int damage)
    {
        if(damage < MIN_DAMAGE_AMOUNT)
        {
            throw new DamageException("Invalid damage taken: " + damage);
        }

        health -= damage;

        if(health < DEAD_HEALTH)
        {
            health = DEAD_HEALTH;
        }
    }

    /**
     * Performs an attack on a creature.
     *
     * @param target other creature to be attacked
     * @throws IOException if attack fails
     */
    public void doAttack(final Creature target) throws IOException
    {
        target.takeDamage(MIN_DAMAGE_AMOUNT);
    }

    /**
     * Heal with the healAmount.
     *
     * @param healAmount heal amount for the Creature
     * @throws HealingException if the heal amount is below MIN_HEAL_AMOUNT
     */
    public void heal(final int healAmount)
    {
        if(healAmount < MIN_HEAL_AMOUNT)
        {
            throw new HealingException("Invalid healing amount: " + healAmount);
        }

        health += healAmount;

        if(health > MAX_HEALTH)
        {
            health = MAX_HEALTH;
        }
    }

    /**
     * Get the age in years for the Creature
     * @return age in years
     */
    public int getAgeYears()
    {
        return CURRENT_YEAR - dateOfBirth.getYear();
    }

    /**
     * Prints the name, date of birth, age in years and health of the Creature
     */
    public void getDetails()
    {
        System.out.println("Creature's name: " + name);
        System.out.println("Date of birth: " + dateOfBirth.getYYYYMMDD());
        System.out.println("Age in years: " + getAgeYears());
        System.out.println("Health: " + health);
    }
}
