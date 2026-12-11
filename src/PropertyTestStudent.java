/*
 * Class: CMSC203 CRN 20798
 * Instructor: Ahmed Tarek
 * Description: Student JUnit tests for the Property class.
 * Due: 10/28/2026
 * Platform/compiler: Eclipse IDE, Java JDK, JUnit 5
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Sagnik Banerjee
 */


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Student JUnit tests for the Property class.
 *
 * @author Sagnik Banerjee
 */
class PropertyTestStudent {
	private Property propertyOne, propertyTwo, defaultProperty, copyProperty;

	@BeforeEach
	void setUp() throws Exception {
		propertyOne = new Property("Sunset Villas", "Germantown", 1850.50, "Mary Lee");
		propertyTwo = new Property("Lakeside", "Gaithersburg", 3200.00, "Tom Ray", 1, 2, 3, 4);
		defaultProperty = new Property();
		copyProperty = new Property(propertyTwo);
	}

	@AfterEach
	void tearDown() throws Exception {
		propertyOne = propertyTwo = defaultProperty = copyProperty = null;
	}

	@Test
	void testGetPropertyName() {
		assertEquals("Sunset Villas", propertyOne.getPropertyName());
		assertEquals("Lakeside", copyProperty.getPropertyName());
		assertEquals("", defaultProperty.getPropertyName());
	}

	@Test
	void testGetCity() {
		assertEquals("Germantown", propertyOne.getCity());
		assertEquals("Gaithersburg", propertyTwo.getCity());
	}

	@Test
	void testGetRentAmount() {
		assertEquals(1850.50, propertyOne.getRentAmount());
		assertEquals(0.0, defaultProperty.getRentAmount());
	}

	@Test
	void testGetOwner() {
		assertEquals("Mary Lee", propertyOne.getOwner());
		assertEquals("Tom Ray", copyProperty.getOwner());
	}

	@Test
	void testGetPlot() {
		assertEquals("0,0,1,1", propertyOne.getPlot().toString());
		assertEquals("1,2,3,4", propertyTwo.getPlot().toString());
		assertEquals("1,2,3,4", copyProperty.getPlot().toString());
		assertNotSame(propertyTwo.getPlot(), copyProperty.getPlot()); // deep copy
	}

	@Test
	void testToString() {
		assertEquals("Sunset Villas,Germantown,Mary Lee,1850.5", propertyOne.toString());
		assertEquals("Lakeside,Gaithersburg,Tom Ray,3200.0", copyProperty.toString());
	}
}
