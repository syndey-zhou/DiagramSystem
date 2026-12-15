package app;

import java.util.Random;

public class DrawingApp {
	/*
	 * For every method remove the line with "throw ..." and implement the method.
	 * We are using "throw..." so your code does not display any compilation errors
	 * when you import the zip file. Also, if you don't implement a method you will
	 * see a white square (instead of green) in the submit server
	 */
	public static String getRectangle(int maxRows, int maxCols, char symbol) {
		if (maxRows < 1 || maxCols < 1) {
			return null;
		}
		
		String rect = "";
		for (int i = 0; i < maxRows; i++) {
			for (int j = 0; j < maxCols; j++) {
				rect += symbol;
			}
			rect += '\n';
		}
		
		return rect.substring(0, rect.length() - 1);
	}

	public static String getHorizontalBars(int maxRows, int maxCols, int bars, char color1, char color2, char color3) {
		String horizBars = "";
		boolean invalidColor = false;
		int barIndex = 0;
		int numRows = maxRows;
		
		while (numRows % bars != 0) {
			numRows--;
		}
		
		if (!isValidColor(color1) || !isValidColor(color2) || !isValidColor(color3)) {
			invalidColor = true;
		}
		if (maxCols < 1 || invalidColor) {
			return null;
		}
		
		for (int i = 0; i < numRows; i++) {
			if (i % (numRows / bars) == 0) {
				barIndex++;
			}
			if (barIndex > 3) {
				barIndex = 1;
			}

			for (int j = 0; j < maxCols; j++) {	
				if (barIndex == 1) {
					horizBars += color1; 
				} else if (barIndex == 2) {
					horizBars += color2;
				} else if (barIndex == 3) {
					horizBars += color3;
				}
			}
			horizBars += "\n";
		}
		return horizBars.substring(0, horizBars.length() - 1);
		
	}

	public static String getVerticalBars(int maxRows, int maxCols, int bars, char color1, char color2, char color3) {
		String vertBars = "";
		boolean invalidColor = false;
		int barIndex = 0;
		int numCols = maxCols;
		
		while (numCols % bars != 0) {
			numCols--;
		}
		
		if (!isValidColor(color1) || !isValidColor(color2) || !isValidColor(color3)) {
			invalidColor = true;
		}
		if (numCols < 1 || invalidColor) {
			return null;
		}
		
		for (int i = 0; i < maxRows; i++) {
			for (int j = 0; j < numCols; j++) {	
				if (j % (numCols / bars) == 0) {
					barIndex++;
				}
				if (barIndex > 3) {
					barIndex = 1;
				}
				
				if (barIndex == 1) {
					vertBars += color1;
				} else if (barIndex == 2) {
					vertBars += color2;
				} else if (barIndex == 3) {
					vertBars += color3;
				}
			}
			barIndex = 0;
			vertBars += "\n";
		}
		return vertBars.substring(0, vertBars.length() - 1);
	}

	public static char getRandomColor(Random random) { 
		int num = random.nextInt(6);
		char color;
		if (num == 0) {
			color = 'R';
		} else if (num == 1) {
			color = 'G';
		} else if (num == 2) {
			color = 'B';
		} else if (num == 3) {
			color = 'Y';
		} else if (num == 4) {
			color = '*';
		} else {
			color = '.';
		}
		
		return color;
		
	}

	private static boolean isValidColor(char color) {
		boolean valid = true;
		if (color != 'R' && color != 'G' && color != 'B' && color != 'Y' && color != '*' && color != '.') {
			valid = false;
		}
		
		return valid;
	}
}