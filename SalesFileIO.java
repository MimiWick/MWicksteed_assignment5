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

import java.util.*;
import java.io.*;

public class SalesFileIO {
	public double[][] readSalesData(String filename){
		List<double[]> rowList= new ArrayList<>();
		try(Scanner scan= new Scanner(new File(filename))){
			while (scan.hasNext()) {
				String line=scan.nextLine().trim();
				String[] tokens= line.split("\\s+");
				double[] row= new double[tokens.length];
				for (int i=0;i<tokens.length; i++) {
					row[i]=Double.parseDouble(tokens[i]);
				}
				rowList.add(row);
			}
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		return rowList.toArray(new double[0][]);
	}
	public void writeSummary(String filename, double[][] data) {
		try (PrintWriter pw=new PrintWriter(new FileWriter(filename))){
			pw.println("Total sales: "+SalesDataUtility.getTotal(data));
			pw.println("Average sale: "+SalesDataUtility.getAverage(data));
			pw.println("Highest sale: "+SalesDataUtility.getHighestInArray(data));
			pw.println("Lowest sale: "+SalesDataUtility.getLowestInArray(data));
			for (int i=0;i<data.length;i++) {
				pw.println("Row "+i+" total: "+SalesDataUtility.getRowTotal(data, i));
			}
			for (int j=0;j<data.length;j++) {
				pw.println("Column "+j+" total: "+SalesDataUtility.getColumnTotal(data, j));
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
	}
}
