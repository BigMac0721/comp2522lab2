import java.io.IOException;

public class Dragon extends Creature
{
    private int firePower;

    private static final int MIN_FIRE_POWER = 1;
    private static final int MAX_FIRE_POWER = 100;

    private static final int BREATHE_FIRE_DAMAGE = 20;
    private static final int BREATHE_FIRE_FIRE_POWER_SPENT = 10;
    private static final int LOW_FIRE_POWER = 10;

    /**
     * Constructor for Dragon that use its parent's constructor
     * and validate the firepower of Dragon
     *
     * @param name name of the Dragon
     * @param dateOfBirth date of birth of Dragon
     * @param health health of Dragon
     * @param firePower firepower of Dragon
     */
    public Dragon(final String name,
                  final Date dateOfBirth,
                  final int health,
                  final int firePower)
    {
        super(name, dateOfBirth, health);

        validateFirePower(firePower);

        this.firePower = firePower;
    }

    /*
     * Validates the firepower of the Dragon
     *
     * @param firePower firepower to be validated
     * @throws IllegalArgumentException if the firepower is not
     * in between MIN_FIRE_POWER and MAX_FIRE_POWER
     */
    private static void validateFirePower(final int firePower)
    {
        if(firePower < MIN_FIRE_POWER || firePower > MAX_FIRE_POWER)
        {
            throw new IllegalArgumentException("Invalid fire power: " + firePower);
        }
    }

    /**
     * Prints the detail of the dragon
     * along with the dragon-specific firepower
     */
    @Override
    public void getDetails()
    {
        super.getDetails();
        System.out.println("Fire power: " + firePower);
    }

    /**
     * Breaths fire on another Creature and reduce this Dragon's firepower
     * and also causing damage to the target
     *
     * @param target the Creature receiving the fire damage
     * @throws LowFirePowerException if this Dragon's firepower falls below MIN_FIRE_POWER after attacking
     */
    public void breatheFire(final Creature target) throws LowFirePowerException
    {
        firePower -= BREATHE_FIRE_FIRE_POWER_SPENT;

        target.takeDamage(BREATHE_FIRE_DAMAGE);

        if(firePower < LOW_FIRE_POWER)
        {
            throw new LowFirePowerException("Low fire power: " + firePower);
        }
    }

    /**
     * Performs a Dragon attack on a creature
     *
     * @param target other creature to be attacked
     * @throws IOException if attack fails
     */
    @Override
    public void doAttack(final Creature target) throws IOException
    {
        this.breatheFire(target);
    }

    public void restoreFirePower(final int amount)
    {
        firePower += amount;

        if(firePower > MAX_FIRE_POWER)
        {
            firePower = MAX_FIRE_POWER;
        }
    }
}