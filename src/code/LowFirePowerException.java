import java.io.IOException;

/**
 * Signals a checked exception when a Dragon tries to breathe fire with insufficient firePower.
 *
 * @author Giant Mak
 * @author Vicente Goncalves
 *
 * @version 2026.1.0
 */
public class LowFirePowerException extends IOException
{
    public LowFirePowerException(final String message)
    {
        super(message);
    }
}
