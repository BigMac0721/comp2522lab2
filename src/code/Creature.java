import java.lang.StringBuilder;

public class Creature
{
    private final String name;
    private final Date dateOfBirth;
    private int health;

    private static final int DEAD_HEALTH = 0;
    private static final int CURRENT_YEAR = 2026;
    private static final int CURRENT_MONTH = 1;
    private static final int CURRENT_DAY = 22;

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

    private void validateName(final String name)
    {
        if(name == null || name.isEmpty())
        {
            throw new IllegalArgumentException("Invalid name: " + name);
        }
    }

    private void validateDateOfBirth(final Date dateOfBirth) {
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


    private void validateHealth(final int health) {
        if (health < 1 || health > 100) {
            throw new IllegalArgumentException("Invalid health: " + health);
        }
    }

    public boolean isAlive()
    {
        return health > DEAD_HEALTH;
    }

    public void takeDamage(final int damage)
    {
        if(damage < 0)
        {
            throw new DamageException("Invalid damage taken: " + damage);
        }

        health -= damage;

        if(health < 0)
        {
            health = 0;
        }
    }

    public void heal(final int healAmount)
    {
        if(healAmount < 0)
        {
            throw new HealingException("Invalid healing amount: " + healAmount);
        }

        health += healAmount;

        if(health > 100)
        {
            health = 100;
        }
    }

    public int getAgeYears()
    {
        return CURRENT_YEAR - dateOfBirth.getYear();
    }

    public String getDetails()
    {
        StringBuilder sb = new StringBuilder();

        sb.append("Creature's name: ").append(name).append("\n");
        sb.append("Date of birth: ").append(dateOfBirth.getYYYYMMDD()).append("\n");
        sb.append("Age in years: ").append(getAgeYears()).append("\n");
        sb.append("Health: ").append(health);

        return sb.toString();
    }


    public static void main(final String args[])
    {
        Creature test = new Creature("test", new Date(2016, 5, 24), 20);

        IO.println(test.getDetails());
    }
}
