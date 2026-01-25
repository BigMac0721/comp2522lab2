/**
 * Signals an unchecked exception when an Orc cannot go berserk due to insufficient rage.
 *
 * @author Vicente Goncalves
 * @author Giant Mak
 *
 * @version 2026.1.0
 */
public class LowRageException extends RuntimeException
{
    public LowRageException(final String message) {
        super(message);
    }
}