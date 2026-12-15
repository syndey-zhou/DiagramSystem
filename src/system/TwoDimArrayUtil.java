package system;

import java.util.Arrays;

public class TwoDimArrayUtil {
	public TwoDimArrayUtil() {
		
	}
	/*
	 * Returns a new two-dimensional array of characters where rows with the same index 
	 * in the left and right arrays have been combined (row from right array appended to 
	 * corresponding row from left array). The arrays do not need to have the same 
	 * number of rows or columns.
	 * Parameters: char[][] left, char[][] right
	 * 
	 */
	public static char[][] appendLeftRight(char[][] left, char[][] right) {
		int maxRows = Math.max(left.length, right.length);
		char[][] combined = new char[maxRows][];
		
		for (int r = 0; r < combined.length; r++) {
			if (r >= left.length) {
				combined[r] = right[r];
			} else if (r >= right.length) {
				combined[r] = left[r];
			} else {
				combined[r] = leftRight(left[r], right[r]);
			}
		}
		
		return combined;
	}
	
	/*
	 * Returns a new one-dimensional array of characters that combines the left and
	 * right arrays. The arrays do not need to have the same length.
	 * Parameters: char[] left, char[] right
	 */
	public static char[] leftRight(char[] left, char[] right) {
		if (left == null && right != null) {
			return right;
		}
		
		if (right == null && left != null) {
			return left;
		}
		
		char[] combined = new char[left.length + right.length];
		
		int counter = 0;
		for (int i = 0; i < combined.length; i++) {
			if (i < left.length) {
				combined[i] = left[i];
			} else {
				combined[i] = right[counter];
				counter++;
			}
		}
		
		return combined;
	}
	
	/*
	 * Returns a new two-dimensional array of characters where columns with the same index 
	 * in the top and bottom arrays have been combined (column from top array appended to 
	 * corresponding column from bottom array). The arrays do not need to have the same 
	 * number of rows or columns.
	 * Parameters: char[][] top, char[][] bottom
	 */
	public static char[][] appendTopBottom(char[][] top, char[][] bottom) {
		int maxRows = top.length + bottom.length;
		char[][] combined = new char[maxRows][];
		
		int counter = 0;
		for (int r = 0; r < combined.length; r++) {
			if (r < top.length) {
				combined[r] = copyArray(top[r]);
			} else {
				combined[r] = copyArray(bottom[counter]);
				counter++;
			}
		}
		
		return combined;
	}
	
	/*
	 * Returns a new one-dimensional array deep copy of the parameter array
	 * Parameters: char[] arr
	 */
	public static char[] copyArray(char[] arr) {
		char[] copy = new char[arr.length];
		
		for (int i = 0; i < arr.length; i++) {
			copy[i] = arr[i];
		}
		
		return copy;
	}
	
	
	/*
	 * Returns true if the parameter array is ragged, and returns
	 * false if it isn't.
	 * Parameters: char[][] array
	 * Throws: IllegalArgumentException if array is null or empty.
	 */
	public static boolean isRagged(char[][] array) {
		if (array == null || array.length == 0) {
			throw new IllegalArgumentException("Invalid Parameters");
		}
		for (int i = 0; i < array.length; i++) {
			if (array[0].length != array[i].length) {
				return true;
			}
		}
		return false;
	}
	
	/*
	 * Rotates the 2D parameter array one column to the left. Throws an exception if the 
	 * array is ragged or null.
	 * Parameters: char[][] array
	 * Throws: IllegalArgumentException if null or ragged
	 */
	public static void rotateLeftOneColumn(char[][] array) {
		if (array == null || isRagged(array)) {
			throw new IllegalArgumentException("Invalid Parameters");
		}
		
		for (int r = 0; r < array.length; r++) {
			char firstChar = array[r][0];
			
			for (int c = 0; c < array[0].length - 1; c++) {
				array[r][c] = array[r][c + 1];
				
			}
			
			array[r][array[r].length - 1] = firstChar;
		}
	}
	
	/*
	 * Rotates the 2D parameter array one row to the top. Throws an exception if the 
	 * array is ragged or null.
	 * Parameters: char[][] array
	 * Throws: IllegalArgumentException if null or ragged
	 */
	public static void rotateTopOneRow(char[][] array) {
		if (array == null || isRagged(array)) {
			throw new IllegalArgumentException("Invalid Parameters");
		}
		
		char[] firstRow = array[0];
		
		for (int i = 0; i < array.length - 1; i++) {
			array[i] = array[i + 1];
		}
		
		array[array.length - 1] = firstRow;
	}
	
}
