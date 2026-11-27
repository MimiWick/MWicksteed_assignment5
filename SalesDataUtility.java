package sales;
/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Sales Data Processor
 * Due: 11/18/26
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Mia Wicksteed
*/

public class SalesDataUtility {
	public static double getTotal(double[][] data) {
		double total=0.0;
		for (int row=0; row<data.length;row++) {
			for (int col=0; col<data[row].length;col++) {
				total+=data[row][col];
			}
		}
		return total;
	}
	public static double getAverage(double[][] data) {
		double total= getTotal(data);
		int count=0;
		for (int row=0; row<data.length;row++) {
			for (int col=0; col<data[row].length; col++) {
				count++;
			}
		}
		return total/count;
	}
	public static double getRowTotal(double[][] data, int row) {
		double rowTotal=0.0;
		for(int col=0;col<data[row].length;col++) {
			rowTotal+= data[row][col];
		}
		return rowTotal;
	}
	public static double getColumnTotal(double[][] data, int col) {
		double colTotal=0.0;
		for (int row=0;row<data.length;row++) {
			if(col<data[row].length) {
				colTotal+=data[row][col];
			}
		}
		return colTotal;
	}
	public static double getHighestInRow(double[][] data, int row) {
		double rowHighest=data[row][0];
		for(int col=1;col<data[row].length;col++) {
			if(rowHighest<data[row][col]) {
				rowHighest=data[row][col];
			}
		}
		return rowHighest;
	}
	public static double getLowestInRow(double[][] data, int row) {
		double rowLowest=data[row][0];
		for(int col=1;col<data[row].length;col++) {
			if(rowLowest>data[row][col]) {
				rowLowest=data[row][col];
			}
		}
		return rowLowest;
	}
	public static double getHighestInArray(double[][] data) {
		double arrayHighest=data[0][0];
		for (int row=0; row<data.length;row++) {
			for (int col=0; col<data[row].length;col++) {
				if(arrayHighest<data[row][col]) {
					arrayHighest=data[row][col];
				}
			}
		}
		return arrayHighest;
	}
	public static double getLowestInArray(double[][] data) {
		double arrayLowest=data[0][0];
		for (int row=0; row<data.length;row++) {
			for (int col=0; col<data[row].length;col++) {
				if(arrayLowest>data[row][col]) {
					arrayLowest=data[row][col];
				}
			}
		}
		return arrayLowest;
	}
	
	public String toString(double[][] data) {
		return "Total Sales: "+ getTotal(data)+"\nAverage sale: "+getAverage(data)
		+"\nHighest Sale: "+ getHighestInArray(data)+"\nLowest Sale: "+ getLowestInArray(data)+
		"\n\nRow 0 total: "+getRowTotal(data,0)+"\nRow 1 total: "+ getRowTotal(data,1)
		+"\nRow 2 total: "+getRowTotal(data, 2);
	}

}
