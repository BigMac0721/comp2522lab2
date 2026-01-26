import java.io.IOException;
import java.util.Random;

public class CreatureTest {

    /**
     *
     * @param args unused
     */
    public static void main(final String[] args)
    {
        final Creature dragon;
        final Creature elf;
        final Creature orc;

        dragon = new Dragon(
            "Spyro",
            new Date(2007, 3, 14),
            100,
            50);
        elf = new Elf(
            "Buddy",
            new Date(2003, 11, 7),
            80,
            30);
        orc = new Orc(
            "Brute",
            new Date(1921, 8, 22),
            100,
            15);

        dragon.getDetails();
        System.out.println();
        elf.getDetails();
        System.out.println();
        orc.getDetails();
        System.out.println();

        System.out.println("Class of Dragon: " + dragon.getClass().getName());
        if (dragon instanceof Creature) {
            System.out.println("Dragon is an instance of Creature");
        }

        System.out.println("Class of Elf: " + elf.getClass().getName());
        if (elf instanceof Creature) {
            System.out.println("Elf is an instance of Creature");
        }

        System.out.println("Class of Orc: " + orc.getClass().getName());
        if (orc instanceof Creature) {
            System.out.println("Elf is an instance of Creature");
        }

        System.out.println("Fight Start!!");

        final Creature[] fighters = { dragon, elf, orc };
        final Random rng = new Random();

        while (dragon.isAlive() && elf.isAlive() && orc.isAlive()) {

            Creature attacker;
            Creature target;

            // pick a living attacker
            do {
                attacker = fighters[rng.nextInt(fighters.length)];
            } while (!attacker.isAlive());

            // pick a different living target
            do {
                target = fighters[rng.nextInt(fighters.length)];
            } while (target == attacker || !target.isAlive());

            System.out.println(
                    attacker.getClass().getSimpleName()
                            + " attacks "
                            + target.getClass().getSimpleName()
            );

            try {
                attacker.doAttack(target);
            }
            catch (LowFirePowerException e) {
                System.out.println("Dragon is too low on fire power!");
            }
            catch (LowManaException e) {
                System.out.println("Elf is out of mana!");
            }
            catch (LowRageException e) {
                System.out.println("Orc lacks rage!");
            }
            catch (IOException e) {
                System.out.println("Attack failed (IO issue).");
            }
            catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }

            System.out.println();
        }

        System.out.println("Fight over!!");

        if (!dragon.isAlive()) System.out.println("Dragon has fallen.");
        if (!elf.isAlive())    System.out.println("Elf has fallen.");
        if (!orc.isAlive())    System.out.println("Orc has fallen.");
        /*
        TODO finish this part
        Dragon
        Elf
        Orc
        */
        /*
        Checked Exceptions:
        - LowFirePowerException: Thrown when a Dragon tries to breathe fire with insufficient firePower.
        - LowManaException: Thrown when an Elf tries to cast a spell with insufficient mana.

Use substitution (polymorphism) to:
Use exception handling to ensure no unchecked exceptions crash the program. Catch and print a
friendly message for each.
- Try to make the creatures fight each other using breatheFire(), castSpell(), and berserk()
         */
    }
}
