/**
 * Signals an unchecked exception when an invalid damage amount is applied.
 *
 * @author Giant Mak
 * @author Vicente Goncalves
 *
 * @version 2026.1.0
 */
public class DamageException extends RuntimeException
{
    public DamageException(final String message)
    {
        super(message);
    }
}
