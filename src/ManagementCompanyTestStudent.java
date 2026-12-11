/*
 * Class: CMSC203 CRN 20798
 * Instructor: Ahmed Tarek
 * Description: Student JUnit tests for the ManagementCompany class.
 * Due: 10/28/2026
 * Platform/compiler: Eclipse IDE, Java JDK, JUnit 5
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Sagnik Banerjee
 */


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Student JUnit tests for the ManagementCompany class.
 *
 * @author Sagnik Banerjee
 */
class ManagementCompanyTestStudent {
	private ManagementCompany company;
	private Property p1, p2, p3;

	@BeforeEach
	void setUp() throws Exception {
		company = new ManagementCompany("Railey", "555555555", 6);
		p1 = new Property("Almost Aspen", "Glendale", 4844.0, "Sammy Smith", 0, 0, 2, 2);
		p2 = new Property("Ambiance", "Lakewood", 4114.0, "Tammy Taylor", 2, 0, 2, 2);
		p3 = new Property("Bear Creek Lodge", "Peninsula", 4905.0, "Bubba Burley", 4, 0, 2, 2);
	}

	@AfterEach
	void tearDown() throws Exception {
		company = null;
		p1 = p2 = p3 = null;
	}

	@AfterAll
	static void printName() {
		System.out.println("Programmer: Sagnik Banerjee");
	}

	@Test
	void testAddPropertyObject() {
		assertEquals(0, company.addProperty(p1));
		assertEquals(1, company.addProperty(p2));
		assertEquals(-2, company.addProperty((Property) null));
		assertEquals(-3, company.addProperty(new Property("Far", "City", 100, "Owner", 9, 9, 2, 2)));
		assertEquals(-4, company.addProperty(new Property("Overlap", "City", 100, "Owner", 1, 1, 2, 2)));
	}

	@Test
	void testAddPropertyDefaultPlot() {
		assertEquals(0, company.addProperty("Ambiance", "Lakewood", 4114.0, "Tammy Taylor"));
		// second default plot (0,0,1,1) overlaps the first
		assertEquals(-4, company.addProperty("Mystic Cove", "Lakepointe", 5327.0, "Joey BagODonuts"));
	}

	@Test
	void testAddPropertyWithPlot() {
		assertEquals(0, company.addProperty("Mystic Cove", "Lakepointe", 5327.0, "Joey BagODonuts", 8, 8, 2, 2));
		assertEquals(-3, company.addProperty("Too Big", "City", 100, "Owner", 0, 0, 11, 1));
	}

	@Test
	void testGetTotalRent() {
		assertEquals(0.0, company.getTotalRent());
		company.addProperty(p1);
		company.addProperty(p2);
		company.addProperty(p3);
		assertEquals(13863.0, company.getTotalRent(), 0.001);
	}

	@Test
	void testGetHighestRentProperty() {
		assertNull(company.getHighestRentProperty());
		company.addProperty(p1);
		company.addProperty(p2);
		company.addProperty(p3);
		assertEquals("Bear Creek Lodge", company.getHighestRentProperty().getPropertyName());
	}

	@Test
	void testRemoveLastProperty() {
		company.addProperty(p1);
		company.addProperty(p2);
		company.removeLastProperty();
		assertEquals(1, company.getPropertiesCount());
		assertNull(company.getProperties()[1]);
		assertEquals(1, company.addProperty(p2)); // space can be reused
	}

	@Test
	void testIsPropertiesFull() {
		assertFalse(company.isPropertiesFull());
		for (int i = 0; i < ManagementCompany.MAX_PROPERTY; i++) {
			company.addProperty("P" + i, "City", 1000, "Owner", i * 2, 0, 1, 1);
		}
		assertTrue(company.isPropertiesFull());
		assertEquals(-1, company.addProperty("Extra", "City", 500, "Owner", 0, 5, 1, 1));
	}

	@Test
	void testGetPropertiesCount() {
		assertEquals(0, company.getPropertiesCount());
		company.addProperty(p1);
		company.addProperty(p2);
		assertEquals(2, company.getPropertiesCount());
	}

	@Test
	void testIsMangementFeeValid() {
		assertTrue(company.isMangementFeeValid());
		assertTrue(new ManagementCompany("A", "1", 0).isMangementFeeValid());
		assertTrue(new ManagementCompany("A", "1", 100).isMangementFeeValid());
		assertFalse(new ManagementCompany("A", "1", -1).isMangementFeeValid());
		assertFalse(new ManagementCompany("A", "1", 100.5).isMangementFeeValid());
	}

	@Test
	void testGetName() {
		assertEquals("Railey", company.getName());
		assertEquals("", new ManagementCompany().getName());
	}

	@Test
	void testGetTaxID() {
		assertEquals("555555555", company.getTaxID());
		ManagementCompany copy = new ManagementCompany(company);
		assertEquals("555555555", copy.getTaxID());
	}

	@Test
	void testGetMgmFeePer() {
		assertEquals(6.0, company.getMgmFeePer());
	}

	@Test
	void testGetPlot() {
		assertEquals("0,0,10,10", company.getPlot().toString());
		ManagementCompany custom = new ManagementCompany("B", "2", 5, 1, 1, 20, 20);
		assertEquals("1,1,20,20", custom.getPlot().toString());
	}

	@Test
	void testGetProperties() {
		company.addProperty(p1);
		Property[] props = company.getProperties();
		assertEquals(ManagementCompany.MAX_PROPERTY, props.length);
		assertEquals("Almost Aspen", props[0].getPropertyName());
		assertNull(props[1]);
	}

	@Test
	void testToString() {
		company.addProperty(p1);
		company.addProperty(p2);
		String expected = "List of the properties for Railey, taxID: 555555555\n"
				+ "______________________________________________________\n"
				+ "Almost Aspen,Glendale,Sammy Smith,4844.0\n"
				+ "Ambiance,Lakewood,Tammy Taylor,4114.0\n"
				+ "______________________________________________________\n"
				+ "\n"
				+ " total management Fee: 537.48";
		assertEquals(expected, company.toString());
	}
}
