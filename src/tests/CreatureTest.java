public class CreatureTest {

    /**
     *
     * @param args unused
     */
    public static void main(final String[] args)
    {
        final Creature Dragon;
        final Creature Elf;
        final Creature Orc;

        Dragon = new Dragon(
            "Spyro",
            new Date(2007, 3, 14),
            100,
            50);
        Elf = new Elf(
            "Buddy",
            new Date(2003, 11, 7),
            80,
            30);
        Orc = new Orc(
            "Brute",
            new Date(1921, 8, 22),
            100,
            15);

        Dragon.getDetails();
        System.out.println();
        Elf.getDetails();
        System.out.println();
        Orc.getDetails();
        System.out.println();

        System.out.println("Class of Dragon: " + Dragon.getClass().getName());
        if (Dragon instanceof Creature) {
            System.out.println("Dragon is an instance of Creature");
        }

        System.out.println("Class of Elf: " + Elf.getClass().getName());
        if (Elf instanceof Creature) {
            System.out.println("Elf is an instance of Creature");
        }

        System.out.println("Class of Orc: " + Orc.getClass().getName());
        if (Elf instanceof Creature) {
            System.out.println("Elf is an instance of Creature");
        }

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
