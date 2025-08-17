package utils;

public class IntUtils {

	/** checks if a given int is below a given range **/
	public static boolean isIntBelowRange(int number, int range) {
		if(number < range) {
			return true;
		}
		return false;
	}
	
	public static boolean isIntBelowRange(int number) {
		return isIntBelowRange(number,0);
	}
}
