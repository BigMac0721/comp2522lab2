import java.io.IOException;

/**
 * Signals a checked exception when an Elf tries to cast a spell with insufficient mana.
 *
 * @author Vicente Goncalves
 * @author Giant Mak
 *
 * @version 2026.1.0
 */
public class LowManaException extends IOException
{
    public LowManaException(final String message) {
        super(message);
    }
}