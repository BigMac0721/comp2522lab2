/**
 * Signals an unchecked exception when an invalid healing amount is applied.
 *
 * @author Giant Mak
 * @author Vicente Goncalves
 *
 * @version 2026.1.0
 */
public class HealingException extends RuntimeException
{
    public HealingException(final String message)
    {
        super(message);
    }
}
