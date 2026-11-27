package sales;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class SalesDataUtilityTest {
	private double[][] data;
	@Test
	void testGetTotal() {
		data=new double[][] {{100.50, 200.75, 150.00},
			{80.00, 90.00},
			{220.10, 130.50, 300.00 ,50.25}};
			assertEquals(1322.10, SalesDataUtility.getTotal(data),.001);
			

	}

	@Test
	void testGetAverage() {
		data=new double[][] {{100.50, 200.75, 150.00},
			{80.00, 90.00},
			{220.10, 130.50, 300.00 ,50.25}};
		assertEquals(146.9,SalesDataUtility.getAverage(data), .001);

	}

	@Test
	void testGetRowTotal() {
		data=new double[][] {{100.50, 200.75, 150.00},
			{80.00, 90.00},
			{220.10, 130.50, 300.00 ,50.25}};
		assertEquals(451.25,SalesDataUtility.getRowTotal(data, 0), .001);

	}
	@Test
	void testGetColumnTotal() {
		data=new double[][] {{100.50, 200.75, 150.00},
			{80.00, 90.00},
			{220.10, 130.50, 300.00 ,50.25}};
		assertEquals(400.6,SalesDataUtility.getColumnTotal(data,0), .001);
	
	}

	@Test
	void testGetHighestInRow() {
		data=new double[][] {{100.50, 200.75, 150.00},
			{80.00, 90.00},
			{220.10, 130.50, 300.00 ,50.25}};
		assertEquals(200.75,SalesDataUtility.getHighestInRow(data, 0),.001);

	}

	@Test
	void testGetLowestInRow() {
		data=new double[][] {{100.50, 200.75, 150.00},
			{80.00, 90.00},
			{220.10, 130.50, 300.00 ,50.25}};
		assertEquals(100.50, SalesDataUtility.getLowestInRow(data, 0),.001);

	}
	@Test
	void testGetHighestInArray() {
		data=new double[][] {{100.50, 200.75, 150.00},
			{80.00, 90.00},
			{220.10, 130.50, 300.00 ,50.25}};
		assertEquals(300.00, SalesDataUtility.getHighestInArray(data),.001);

	}

	@Test
	void testGetLowestInArray() {
		data=new double[][] {{100.50, 200.75, 150.00},
			{80.00, 90.00},
			{220.10, 130.50, 300.00 ,50.25}};
		assertEquals(50.25, SalesDataUtility.getLowestInArray(data),.001);

	}
}
