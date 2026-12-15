package system;

public class CombineLeftRight implements Diagram {
	private char[][] board;
	private int animationType;
	
	/*
	 * Constructor that takes two diagrams and an animation type. Calls TwoDimArrayUtil's
	 * appendLeftRight to initialize the board array. Also initializes the animation
	 * type.
	 * Parameters: Diagram top, Diagram bottom, int animationType
	 * Throws: IllegalArgumentException if Diagrams have different number of rows
	 */
	public CombineLeftRight(Diagram left, Diagram right, int animationType) {
		if (left.getNumberRows() != right.getNumberRows() || left == null || right == null) {
			throw new IllegalArgumentException("Invalid Parameters");
		}
		
		board = TwoDimArrayUtil.appendLeftRight(left.getBoard(), right.getBoard());
		this.animationType = animationType;
	}
	
	/*
	 * Returns the board.
	 * Parameters: None
	 */
	public char[][] getBoard() {
		return board;
	}
	
	/*
	 * Returns the number of columns of the board.
	 * Parameters: None
	 */
	public int getNumberCols() {
		return board[0].length;
	}
	
	/*
	 * Returns the number or rows of board.
	 * Parameters: None
	 */
	public int getNumberRows() {
		return board.length;
	}
	
	/*
	 * Uses the TwoDimArrayUtil class to rotate the board one column to the
	 * left if animationType equals 1, and rotates the board one row up if
	 * animationType equals 2. Does nothing if the animation type
	 * equals something other than 1 or 2.
	 */
	public char[][] nextAnimationStep() {
		if (animationType == 1) {
			TwoDimArrayUtil.rotateLeftOneColumn(board);
		} else if (animationType == 2) {
			TwoDimArrayUtil.rotateTopOneRow(board);
		}
		
		return board;
	}
	
}
