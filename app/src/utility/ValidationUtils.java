package utility;
import exceptions.InvalidInputException;

/**
 * The type Validation utils.
 */
public class ValidationUtils {
    /**
     * Validate not null.
     *
     * @param value     the value
     * @param fieldName the field name
     */
    public static void validateNotNull(Object value, String fieldName) {
        if (value == null) {
            throw new InvalidInputException(fieldName + " cannot be null");
        }
    }

    /**
     * Validate not empty.
     *
     * @param value     the value
     * @param fieldName the field name
     */
    public static void validateNotEmpty(String value, String fieldName) {
        if (value == null || value.isEmpty()){
            throw new InvalidInputException(fieldName + " cannot be empty");
        }
    }

    /**
     * Validate positive.
     *
     * @param value     the value
     * @param fieldName the field name
     */
    public static void validatePositive(long value, String fieldName) {
        if (value <= 0) {
            throw new InvalidInputException(fieldName + " cannot be less than 0");
        }
    }

    /**
     * Validate max y.
     *
     * @param value     the value
     * @param fieldName the field name
     */
    public static void validateMaxY(Long value, String fieldName) {
        if (value > 433) {
            throw new InvalidInputException(fieldName + " cannot be greater than 433");
        }
    }

}