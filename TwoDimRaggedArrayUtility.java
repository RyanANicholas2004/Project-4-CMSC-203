/*
 * Class: CMSC203 
 * Instructor: Prof Khandan Monshi
 * Description: array utility
 * Due: 12/4/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
*  I have not copied the code from a student or any source. 
*  I have not given my code to any student.
*  Print your Name here: Ryan Nicholas
*/
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public final class TwoDimRaggedArrayUtility {
	
	public TwoDimRaggedArrayUtility() {}
	
	/**
	 * Reads a ragged array of doubles from a file
	 * 
	 * @param file the input file
	 * @return a ragged array of doubles
	 * @throws FileNotFoundException if file doesnt exist
	 */
	public static double[][] readFile(File file) throws FileNotFoundException
	{
		final int MAX_ROW = 10;
		final int MAX_COL = 10;
		
		//Temp storage for values
		String[][] temp = new String[MAX_ROW][MAX_COL];
		
		Scanner scanner = new Scanner(file);
		int row = 0;
		
		while(scanner.hasNextLine() && row < MAX_ROW)
		{
			String line = scanner.nextLine().trim();
			//skips empty line when going line by line
			if(!line.isEmpty())
			{
				//breaks lines by the space into values
				String[] parts = line.split("\\s+");
				//stores values
				for(int col = 0; col < parts.length && col < MAX_COL; col++)
				{
					temp[row][col] = parts[col];
				}
				//advances to next row
				row++;
				
				
			}
		}
		scanner.close();
		
		if(row == 0)
		{
			return null;
		}
		//makes a final ragged array, that has the number of rows set as the row
		double[][] data = new double[row][];
		for(int r = 0; r < row; r++)
		{
			int cols = 0;
			
			//count how many collums are real
			while(cols < MAX_COL && temp[r][cols] != null)
			{
				cols++;
			}
			data[r] = new double[cols]; 
			
			for(int c=0; c < cols; c++)
			{
				//passes the strings as doubles into the final array
				data[r][c] = Double.parseDouble(temp[r][c]);
			}
		}
		return data;
	}
	/**
	 * Writes a 2d ragged array to a file
	 * @param data, the ragged array
	 * @param outputFile, the file post being written
	 * @throws FileNotFoundException if file cannot be made
	 */
	public static void writeToFile(double[][] data, File outputFile) throws FileNotFoundException
	{
		PrintWriter pw = new PrintWriter(outputFile);
		
		//for each row in data
		for (double[] row : data)
		{
			for(int i = 0; i < row.length; i++)
			{
				//prints data in row
				pw.print(row[i]);
				
				//adds a space between doubles but not after the last one!
				if (i < row.length - 1)
				{
					pw.print(" ");
				}
			}
			pw.println();
		}
		pw.close();
	}
	/**
	 * Calculates the total of all elements in a 2d ragged array of doubles
	 * 
	 * @param data, 2d ragged array that contains double variables
	 * @return the sum of all elements in the ragged array
	 */
	public static double getTotal(double[][] data)
	{
		double total = 0;
		//go by each value and add them up!
		for (double[] row : data)
		{
			for(double val : row)
			{
				total+= val;
			}
		}
		return total;
	}
	/**
	 * Calculates the average of all elements in 2d ragged array
	 * 
	 * @param data, ragged array
	 * @return the average value
	 */
	public static double getAverage(double[][] data)
	{
		double total = getTotal(data);
		int count = 0;
		
		for(double[] row : data)
		{
			for(double val : row)
			{
				count++;
			}
		}
		
		return total/count;
	}
	/**
	 * Calculates the sum of all elements in a row
	 * 
	 * @param data, the 2d ragged array
	 * @param row, the row index
	 * @return, the sum of all elements in the index row
	 */
	public static double getRowTotal(double[][] data, int row)
	{
		double total = 0;
		
		for (double v : data[row])
		{
			total += v;
		}
		return total;
	}
	/**
	 * Calculates sum of all elements in a single collumn
	 * 
	 * @param data, the 2d ragged array
	 * @param col, the collumn index
	 * @return the sum of all elements in the index column
	 */
	public static double getColumnTotal(double[][] data, int col)
	{
		double total = 0;
		
		for(double[] row : data)
		{
			if (col < row.length)
			{
				total += row[col];
			}
		}
		return total;
	}
	/**
	 * Returns the highest value in a row
	 * 
	 * @param data, 2d ragged array
	 * @param row, specified row index
	 * @return highest value in a row
	 */
	public static double getHighestInRow(double [][] data, int row)
	{
		double highest = data[row][0];
		
		for (double v : data[row])
		{
			if ( v > highest)
			{
				highest = v;
			}
		}
		return highest;
	}
	/**
	 * Returns the highest value index in a row
	 * 
	 * @param data, 2d ragged array
	 * @param row, specified row index
	 * @return index of a rows highest value
	 */
	public static int getHighestInRowIndex(double [][] data, int row)
	{
		double highest = getHighestInRow(data, row);
		for(int col = 0; col < data[row].length; col++)
		{
			if (data[row][col] == highest)
			{
				return col;
			}
		}
		return -1;
	}
	/**
	 * Returns the lowest value in a row
	 * 
	 * @param data, 2d ragged array
	 * @param row, specified row index
	 * @return lowest value in a row
	 */
	public static double getLowestInRow(double [][] data, int row)
	{
		double lowest = data[row][0];
		
		for (double v : data[row])
		{
			if (v < lowest)
			{
				lowest = v;
			}
		}
		return lowest;
	}
	/**
	 * Returns the index of the lowest value in a row
	 * 
	 * @param data, 2d ragged array
	 * @param row, specified row index
	 * @return index of the lowest value in a row
	 */
	public static int getLowestInRowIndex(double [][] data, int row)
	{
		double lowest = getLowestInRow(data, row);
		for(int col = 0; col < data[row].length; col++)
		{
			if (data[row][col] == lowest)
			{
				return col;
			}
		}
		return -1;
	}
	/**
	 * Returns the highest value in a column
	 * 
	 * @param data, 2d ragged array
	 * @param row, specified column index
	 * @return highest value in a column
	 */
	public static double getHighestInCollumn(double[][] data, int col)
	{
		Double highest = null;
		
		for(double[] row : data)
		{
			if (col < row.length)
			{
				if (highest == null || row[col] > highest)
				{
					highest = row[col];
				}
			}
		}
		return highest;
		
	}
	/**
	 * Returns the index of the highest value in a column
	 * @param data, ragged array
	 * @param col, collumns index
	 * @return index of the highest value in a collumn
	 */
	public static int getHighestInCollumnIndex(double [][] data, int col)
	{
		double highest = getHighestInCollumn(data,col);
		
		for(int row = 0; row < data.length; row++)
		{
			if (col < data[row].length && data[row][col] == highest)
			{
				return row;
			}
		}
		return -1;
	}
	
	/**
	 * Returns the lowest value in a column
	 * @param data, ragged array
	 * @param col, collumns index
	 * @return lowest value in a collumn
	 */
	public static double getLowestInCollumn(double[][] data, int col)
	{
		Double lowest = null;
		
		for(double[] row : data)
		{
			if (col < row.length)
			{
				if (lowest == null || row[col] < lowest)
				{
					lowest = row[col];
				}
			}
		}
		return lowest;
	}
	/**
	 * Returns the index of the lowest value in a column
	 * @param data, ragged array
	 * @param col, collumns index
	 * @return the index of the lowest value in a collumn
	 */
	public static int getLowestInCollumnIndex(double [][] data, int col)
	{
		double lowest = getLowestInCollumn(data,col);
		
		for(int row = 0; row < data.length; row++)
		{
			if (col < data[row].length && data[row][col] == lowest)
			{
				return row;
			}
		}
		return -1;
	}
	/**
	 * Returns the highest value in the array
	 * @param data, ragged array
	 * @return highest value in the array
	 */
	public static double getHighestInArray(double [][] data)
	{
		double highest = data[0][0];
		
		for(double [] row : data)
		{
			for(double v : row)
			{
				if (v > highest)
				{
					highest = v;
				}
			}
		}
		return highest;
	}
	/**
	 * Returns the lowest value in the array
	 * @param data, 2d ragged array of doubles
	 * @return lowest value in the whole array
	 */
	public static double getLowestInArray(double [][] data)
	{
		double lowest = data[0][0];
		
		for(double [] row : data)
		{
			for(double v : row)
			{
				if (v < lowest)
				{
					lowest = v;
				}
			}
		}
		return lowest;
	}

	

}
