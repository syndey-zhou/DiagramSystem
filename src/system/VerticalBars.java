package system;

import app.DrawingApp;

public class VerticalBars implements Diagram {
	private char[][] board;
	private int animationType;
	
	/*
	 * Constructor that that takes a number of maximum rows and columns, bars, colors, and an
	 * animation type. Initializes the board and animationType.
	 * Parameters: int maxRows, int maxCols, int bars, char color1, char color2, char color3,
	 * 			   int animationType
	 */
	public VerticalBars(int maxRows, int maxCols, int bars, char color1, char color2, char color3, int animationType) {
		this.animationType = animationType;
		
		// CALCULATE MAX POSSIBLE COLS --------------------------------------------------------------
		int numCols = maxCols;
		while (numCols % bars != 0) {
			numCols--;
		}
		
		// CREATE BOARD -----------------------------------------------------------------------------
		board = new char[maxRows][numCols];
		
		String pattern = DrawingApp.getVerticalBars(maxRows, maxCols, bars, color1, color2, color3);
		int pointer = 0;
		for (int r = 0; r < maxRows; r++) {
			for (int c = 0; c < numCols; c++) {
				board[r][c] = pattern.charAt(pointer);
				pointer++;
			}
			
			pointer++;
		}
	}
	
	/*
	 * Returns the board.
	 * Parameters: None
	 */
	@Override
	public char[][] getBoard() {
		return board;
	}
	
	/*
	 * Uses the TwoDimArrayUtil class to rotate the board one column to the
	 * left if animationType equals 1. Does nothing if the animation type
	 * equals something other than 1.
	 * Parameters: None
	 */
	@Override
	public char[][] nextAnimationStep() {
		if (animationType == 1) {
			TwoDimArrayUtil.rotateLeftOneColumn(board);
		}
		return board;
	}

	/*
	 * Returns the number or rows of board.
	 * Parameters: None
	 */
	@Override
	public int getNumberRows() {
		return board.length;
	}

	/*
	 * Returns the number of columns of the board.
	 * Parameters: None
	 */
	@Override
	public int getNumberCols() {
		return board[0].length;
	}
	
}
