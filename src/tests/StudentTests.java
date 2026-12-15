package tests;

import static org.junit.Assert.*;

import java.util.Arrays;

import org.junit.Test;

import system.CombineLeftRight;
import system.CombineTopBottom;
import system.HorizontalBars;
import system.TwoDimArrayUtil;
import system.VerticalBars;

public class StudentTests {

	/*
	 * Tests the CombineLeftRight class with equal and unequal dimensions
	 */
	@Test
	public void testCombineLeftRight() {
		// TESTING EQUAL DIMENSION ARRAYS ------------------------------------------------------------
		HorizontalBars bar1 = new HorizontalBars(3, 3, 3, 'R', 'G', 'B', 1);
		HorizontalBars bar2 = new HorizontalBars(3, 3, 3, 'B', 'B', 'R', 1);
		CombineLeftRight combined1 = new CombineLeftRight(bar1, bar2, 1);
		CombineLeftRight combined2 = new CombineLeftRight(bar1, bar2, 2);
		
		// ORIGINAL BOARD -----------------------------------------
		char[][] board1 = combined1.getBoard();
		char[][] expectedBoard1 = {
				{'R', 'R', 'R', 'B', 'B', 'B'},
				{'G', 'G', 'G', 'B', 'B', 'B'},
				{'B', 'B', 'B', 'R', 'R', 'R'}};
		
		assertArrayEquals(board1, expectedBoard1);

		// BOARD AFTER ANIMATIONSTEP 1 ----------------------------
		char[][] board2 = combined1.nextAnimationStep();
		char[][] expectedBoard2 = {
				{'R', 'R', 'B', 'B', 'B', 'R'},
				{'G', 'G', 'B', 'B', 'B', 'G'},
				{'B', 'B', 'R', 'R', 'R', 'B'}};
		assertArrayEquals(board2, expectedBoard2);
		
		// BOARD AFTER ANIMATIONSTEP 2 ----------------------------
		char[][] board3 = combined2.nextAnimationStep();
		char[][] expectedBoard3 = {
				{'G', 'G', 'G', 'B', 'B', 'B'},
				{'B', 'B', 'B', 'R', 'R', 'R'},
				{'R', 'R', 'R', 'B', 'B', 'B'}};
		assertArrayEquals(board3, expectedBoard3);
		
		// TESTING UNEQUAL DIMENSION ARRAYS ----------------------------------------------------------
		HorizontalBars bar3 = new HorizontalBars(2, 2, 2, 'R', 'G', 'B', 1);
		HorizontalBars bar4 = new HorizontalBars(2, 4, 2, 'B', 'R', 'R', 1);
		CombineLeftRight combined3 = new CombineLeftRight(bar3, bar4, 1);
		CombineLeftRight combined4 = new CombineLeftRight(bar3, bar4, 2);
		
		// ORIGINAL BOARD -----------------------------------------
		char[][] board4 = combined3.getBoard();
		char[][] expectedBoard4 = {
				{'R', 'R', 'B', 'B', 'B', 'B'},
				{'G', 'G', 'R', 'R', 'R', 'R'}};
		assertArrayEquals(board4, expectedBoard4);
		
		// BOARD AFTER ANIMATIONSTEP 1 ----------------------------
		char[][] board5 = combined3.nextAnimationStep();
		char[][] expectedBoard5 = {
				{'R', 'B', 'B', 'B', 'B', 'R'},
				{'G', 'R', 'R', 'R', 'R', 'G'}};
		assertArrayEquals(board5, expectedBoard5);
		
		// BOARD AFTER ANIMATIONSTEP 2 ----------------------------
		char[][] board6 = combined4.nextAnimationStep();
		char[][] expectedBoard6 = {
				{'G', 'G', 'R', 'R', 'R', 'R'},
				{'R', 'R', 'B', 'B', 'B', 'B'}};
		assertArrayEquals(board6, expectedBoard6);
	}
	
	/*
	 * Test the CombineLeftRight exceptions
	 */
	@Test (expected = IllegalArgumentException.class)
	public void testCombineLeftRightException() {
		HorizontalBars bar1 = new HorizontalBars(3, 3, 3, 'R', 'G', 'B', 1);
		HorizontalBars bar2 = new HorizontalBars(4, 4, 2, 'R', 'G', 'B', 1);
		
		CombineLeftRight combined1 = new CombineLeftRight(bar1, bar2, 1);
		
		HorizontalBars bar3 = null;
		CombineLeftRight combined2 = new CombineLeftRight(bar1, bar3, 1);
	}
	
	/*
	 * Test the CombineTopBottom class with equal and unequal arrays
	 */
	@Test
	public void testCombineTopBottom() {
		// TESTING EQUAL DIMENSIONS ARRAYS ------------------------------------------------------------
		VerticalBars bar1 = new VerticalBars(3, 3, 3, 'R', 'G', 'B', 1);
		VerticalBars bar2 = new VerticalBars(3, 3, 3, 'B', 'B', 'R', 1);
		CombineTopBottom combined1 = new CombineTopBottom(bar1, bar2, 1);
		CombineTopBottom combined2 = new CombineTopBottom(bar1, bar2, 2);
		
		// ORIGINAL BOARD ----------------------------------------
		char[][] board1 = combined1.getBoard();
		char[][] expBoard1 = {
				{'R', 'G', 'B'},
				{'R', 'G', 'B'},
				{'R', 'G', 'B'},
				{'B', 'B', 'R'},
				{'B', 'B', 'R'},
				{'B', 'B', 'R'}};
		assertArrayEquals(board1, expBoard1);
		
		// BOARD AFTER ANIMATIONSTEP 1 ----------------------------
		char[][] board2 = combined1.nextAnimationStep();
		char[][] expBoard2 = {
				{'G', 'B', 'R'},
				{'G', 'B', 'R'},
				{'G', 'B', 'R'},
				{'B', 'R', 'B'},
				{'B', 'R', 'B'},
				{'B', 'R', 'B'}};
		assertArrayEquals(board2, expBoard2);
		
		// BOARD AFTER ANIMATIONSTEP 2 ----------------------------
		char[][] board3 = combined2.nextAnimationStep();
		char[][] expBoard3 = {
				{'R', 'G', 'B'},
				{'R', 'G', 'B'},
				{'B', 'B', 'R'},
				{'B', 'B', 'R'},
				{'B', 'B', 'R'},
				{'R', 'G', 'B'}};
		assertArrayEquals(board3, expBoard3);
		
		// TESTING UNEQUAL DIMENSION ARRAYS ----------------------------------------------------------
		VerticalBars bar3 = new VerticalBars(2, 2, 2, 'R', 'G', 'B', 1);
		VerticalBars bar4 = new VerticalBars(3, 2, 2, 'B', 'B', 'R', 1);
		CombineTopBottom combined3 = new CombineTopBottom(bar3, bar4, 1);
		CombineTopBottom combined4 = new CombineTopBottom(bar3, bar4, 2);
		
		// ORIGINAL BOARD -----------------------------------------
		char[][] board4 = combined3.getBoard();
		char[][] expBoard4 = {
				{'R', 'G'},
				{'R', 'G'},
				{'B', 'B'},
				{'B', 'B'},
				{'B', 'B'}};
		assertArrayEquals(board4, expBoard4);
		
		// BOARD AFTER ANIMATIONSTEP 1 ----------------------------
		char[][] board5 = combined3.nextAnimationStep();
		char[][] expBoard5 = {
				{'G', 'R'},
				{'G', 'R'},
				{'B', 'B'},
				{'B', 'B'},
				{'B', 'B'},
		};
		assertArrayEquals(board5, expBoard5);
		
		// BOARD AFTER ANIMATIONSTEP 2 ----------------------------
		char[][] board6 = combined4.nextAnimationStep();
		char[][] expBoard6 = {
				{'R', 'G'},
				{'B', 'B'},
				{'B', 'B'},
				{'B', 'B'},
				{'R', 'G'}};
		assertArrayEquals(board6, expBoard6);
	}
	
	/*
	 * Test the CombineTopBottom exceptions
	 */
	@Test (expected = IllegalArgumentException.class)
	public void testCombineTopBottomException() {
		VerticalBars bar1 = new VerticalBars(2, 2, 2, 'R', 'G', 'B', 1);
		VerticalBars bar2 = new VerticalBars(4, 4, 2, 'B', 'B', 'R', 1);
		
		CombineTopBottom combined1 = new CombineTopBottom(bar1, bar2, 1);
		
		VerticalBars bar3 = null;
		CombineTopBottom combined2 = new CombineTopBottom(bar1, bar3, 1);
	}
	
	/*
	 * Tests the HorizontalBars class
	 */
	@Test
	public void testHorizontalBars() {
		HorizontalBars bar = new HorizontalBars(3, 3, 3, 'R', 'G', 'B', 1);
		char[][] board1 = bar.getBoard();
		char[][] expBoard1 = {
				{'R', 'R', 'R'},
				{'G', 'G', 'G'},
				{'B', 'B', 'B'}};
		assertArrayEquals(board1, expBoard1);
		
		char[][] board2 = bar.nextAnimationStep();
		char[][] expBoard2 = {
				{'G', 'G', 'G'},
				{'B', 'B', 'B'},
				{'R', 'R', 'R'}};
		assertArrayEquals(board2, expBoard2);
		
		assertTrue(bar.getNumberCols() == 3);
		assertTrue(bar.getNumberRows() == 3);
	}
	
	/*
	 * Tests the VerticalBars class
	 */
	@Test
	public void testVerticalBars() {
		VerticalBars bar = new VerticalBars(3, 3, 3, 'R', 'G', 'B', 1);
		char[][] board1 = bar.getBoard();
		char[][] expBoard1 = {
				{'R', 'G', 'B'},
				{'R', 'G', 'B'},
				{'R', 'G', 'B'}};
		assertArrayEquals(board1, expBoard1);
		
		char[][] board2 = bar.nextAnimationStep();
		char[][] expBoard2 = {
				{'G', 'B', 'R'},
				{'G', 'B', 'R'},
				{'G', 'B', 'R'}};
		assertArrayEquals(board2, expBoard2);
		
		assertTrue(bar.getNumberCols() == 3);
		assertTrue(bar.getNumberRows() == 3);
	}
	
	/*
	 * Tests the TwoDimArrayUtil method appendLeftRight
	 */
	@Test
	public void testAppendLeftRight() {
		char[][] left = {
				{'A', 'B', 'C'},
				{'A', 'B', 'C'},
				{'A', 'B', 'C'}};
		char[][] right = {
				{'A', 'B'},
				{'A'},
				{'A', 'B', 'C'},
				{'A', 'B'}};
		
		char[][] combined = TwoDimArrayUtil.appendLeftRight(left, right);
		char[][] expected = {
				{'A', 'B', 'C', 'A', 'B'},
				{'A', 'B', 'C', 'A'},
				{'A', 'B', 'C', 'A', 'B', 'C'},
				{'A', 'B'}};
		assertArrayEquals(combined, expected);
	}
	
	/*
	 * Tests the TwoDimArrayUtil method appendTopBottom
	 */
	@Test
	public void testAppendTopBottom() {
		char[][] top = {
				{'A', 'B'},
				{'A', 'B', 'C', 'D'}};
		char[][] bottom = {
				{'A', 'B', 'C'},
				{'A'},
				{'A', 'B'}};
		char[][] combined = TwoDimArrayUtil.appendTopBottom(top, bottom);
		char[][] expected = {
				{'A', 'B'},
				{'A', 'B', 'C', 'D'},
				{'A', 'B', 'C'},
				{'A'},
				{'A', 'B'}};
		assertArrayEquals(combined, expected);
	}
	
	/*
	 * Tests the TwoDimArrayUtil method isRagged
	 */
	@Test
	public void testIsRagged() {
		char[][] ragged = {
				{'A', 'B', 'C'},
				{'A', 'B'},
				{'A', 'B', 'C'},
				{'A'}};
		char[][] notRagged = {
				{'A', 'B', 'C'},
				{'A', 'B', 'C'},
				{'A', 'B', 'C'}};
		assertTrue(TwoDimArrayUtil.isRagged(ragged) == true);
		assertTrue(TwoDimArrayUtil.isRagged(notRagged) == false);
	}
	
	/*
	 * Tests the isRagged exceptions
	 */
	@Test (expected = IllegalArgumentException.class)
	public void testIsRaggedException() {
		char[][] arr1 = null;
		char[][] arr2 = new char[0][0];
		TwoDimArrayUtil.isRagged(arr1);
		TwoDimArrayUtil.isRagged(arr2);
	}
	
	/*
	 * Tests the TwoDimArrayUtil method rotateLeftOneColumn
	 */
	@Test
	public void testRotateLeftOneColumn() {
		char[][] arr = {
				{'A', 'B', 'C'},
				{'D', 'E', 'F'},
				{'G', 'H', 'I'}};
		TwoDimArrayUtil.rotateLeftOneColumn(arr);
		char[][] expected = {
				{'B', 'C', 'A'},
				{'E', 'F', 'D'},
				{'H', 'I', 'G'}};
		assertArrayEquals(arr, expected);
	}
	
	/*
	 * Tests the rotateLeftOneColumn exceptions
	 */
	@Test (expected = IllegalArgumentException.class)
	public void testRotateLeftOneColumnException() {
		char[][] arr = null;
		TwoDimArrayUtil.rotateLeftOneColumn(arr);
		char[][] arr2 = {
				{'A', 'B'},
				{'A', 'B', 'C'},
				{'A'}};
		TwoDimArrayUtil.rotateLeftOneColumn(arr2);
	}
	
	/*
	 * Tests the TwoDimArrayUtil method rotateTopOneRow
	 */
	@Test
	public void testRotateTopOneRow() {
		char[][] arr = {
				{'A', 'B', 'C'},
				{'D', 'E', 'F'},
				{'G', 'H', 'I'}};
		TwoDimArrayUtil.rotateTopOneRow(arr);
		char[][] expected = {
				{'D', 'E', 'F'},
				{'G', 'H', 'I'},
				{'A', 'B', 'C'}};
		assertArrayEquals(arr, expected);
	}
	
	/*
	 * Tests the rotateTopOneRow exceptions
	 */
	@Test (expected = IllegalArgumentException.class)
	public void testRotateTopOneRowException() {
		char[][] arr = null;
		TwoDimArrayUtil.rotateTopOneRow(arr);
		char[][] arr2 = {
				{'A', 'B'},
				{'A', 'B', 'C'},
				{'A'}};
		TwoDimArrayUtil.rotateTopOneRow(arr2);
	}
	
}
