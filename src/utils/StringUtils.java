package utils;

public class StringUtils {

	/** return false is string is valid, true if not **/
	public static boolean stringValidChecker(String stringToValidate) {
		return (stringToValidate == null || stringToValidate.isBlank());
	}
}
