package griffith;

import java.util.Arrays;

public class ArrayTest {
	// Buse Nur Shen-3135928

	// Task One
//	public static void main(String[] args) {
//		
//		//I defined the first array
//		String[] array = { "this", "is", "the", "final" };
//
//		//I created new array to store reversed array there
//		String[] newArray = reverse(array);
//
//		//I print both arrays
//		System.out.println(Arrays.toString(array));
//		System.out.println(Arrays.toString(newArray));
//	}
//
//	public static String[] reverse(String[] array) {
//		//I defined a new array which is the same length as the first one
//		String[] newArray = new String[array.length];
//		
//		//I reversed the array using a loop
//		for (int i = 0; i < array.length; i++) {
//			newArray[array.length - 1 - i] = array[i];
//		}
//
//		return newArray;
//
//	}

	// Task Two
//	public static void main(String[] args) {
//
//		// I created the array and the divisor number
//		int[] array = { 5, 9, 6, 8, 12 };
//		int divisor = 3;
//
//		// I created new array to store new array there
//		int[] newArray = divisible(array, divisor);
//
//		// I print both arrays
//		System.out.println(Arrays.toString(array) + " ," + divisor);
//		System.out.println(Arrays.toString(newArray));
//
//	}
//
//	public static int[] divisible(int[] array, int divisor) {
//
//		// The number of elements in the array that are divisible by the divisor without
//		// remainder and are non-zero is checked in order to adjust the size of the new
//		// array.
//		int count = 0;
//
//		for (int i = 0; i < array.length; i++) {
//			if (array[i] % divisor == 0 && array[i] != 0) {
//				count++;
//
//			}
//		}
//
//		// The size of the new array has been adjusted, and the divisible numbers have
//		// been placed into it.
//		int index = 0;
//		int[] newArray = new int[count];
//
//		for (int i = 0; i < array.length; i++) {
//			if (array[i] % divisor == 0 && array[i] != 0) {
//				newArray[index++] = array[i];
//			}
//		}
//
//		return newArray;
//
//	}

	// Task Three
//	public static void main(String[] args) {
//
//		// I defined 3x3 2D Array
//
//		int[][] grid = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
//
//		System.out.println("-------\nOriginal\n-------");
//		printGrid(grid);
//
//		// It rotate the the previous grid and gives new array
//
//		int[][] rotatedGrid = rotateGrid(grid);
//
//		System.out.println("-------\nRotation 1\n-------");
//		printGrid(rotatedGrid);
//
//		int[][] doubleRotatedGrid = rotateGrid(rotatedGrid);
//
//		System.out.println("-------\nRotation 2\n-------");
//		printGrid(doubleRotatedGrid);
//
//		int[][] tripleRotatedGrid = rotateGrid(doubleRotatedGrid);
//
//		System.out.println("-------\nRotation 3\n-------");
//		printGrid(tripleRotatedGrid);
//	}
//
//	public static int[][] rotateGrid(int[][] grid) {
//
//		// I created new array with same length and rotated clockwise
//
//		int[][] rotatedGrid = new int[grid.length][grid.length];
//
//		for (int i = 0; i < grid.length; i++) { // Row
//			for (int j = 0; j < grid.length; j++) { // Column
//				rotatedGrid[j][grid.length - 1 - i] = grid[i][j];
//			}
//		}
//
//		return rotatedGrid;
//	}
//
//	public static void printGrid(int[][] grid) {
//
//		// This method prints the grid
//
//		for (int i = 0; i < grid.length; i++) {
//			for (int j = 0; j < grid[i].length; j++) {
//				System.out.print(grid[i][j] + " ");
//			}
//			System.out.println();
//		}
//
//	}

	// Task Three
	public static void main(String[] args) {

	    // Creating an array to store Item objects
		Item[] items = new Item[4];

		
		// Creating Item objects with name, base price, and VAT rate
		items[0] = new Item("Dishwasher", 100, 20);
		items[1] = new Item("Fridge", 210, 15);
		items[2] = new Item("Laptop", 200, 25);
		items[3] = new Item("TV", 150, 25);

	    // Displaying details of each item in the array
		for (int i = 0; i < items.length; i++) {
			System.out.println(items[i].getName() + ", base price: " + items[i].getBasePrice() + ", vat: "
					+ items[i].getVat() + "%");
		}
		
		System.out.println();

	    // Finding the item with the highest price including VAT
		double maxPriceIncludingVAT = items[0].salePrice();
		Item itemWithMaxPriceIncludingVAT = items[0];
		for (int i = 0; i < items.length; i++) {
			if (items[i].salePrice() > maxPriceIncludingVAT) {
				maxPriceIncludingVAT = items[i].salePrice();
				itemWithMaxPriceIncludingVAT = items[i];
			}
		}
		System.out.println("Highest price including VAT: " + itemWithMaxPriceIncludingVAT.getName());

		
	    // Finding the item with the highest base price (without VAT)
		double maxBasePrice = items[0].getBasePrice();
		Item itemWithMaxBasePrice = items[0];
		for (int i = 0; i < items.length; i++) {
			if (items[i].getBasePrice() > maxBasePrice) {
				maxBasePrice = items[i].getBasePrice();
				itemWithMaxBasePrice = items[i];
			}
		}
		System.out.println("Highest price without VAT: " + itemWithMaxBasePrice.getName());
	}
}
