/*
 * Class: CMSC203 CRN 20798
 * Instructor: Ahmed Tarek
 * Description: Student JUnit tests for the Plot class.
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
 * Student JUnit tests for the Plot class.
 *
 * @author Sagnik Banerjee
 */
class PlotTestStudent {
	private Plot plot1, plot2, plot3, defaultPlot, copyPlot;

	@BeforeEach
	void setUp() throws Exception {
		plot1 = new Plot(2, 2, 6, 6);
		plot2 = new Plot(3, 4, 4, 3);
		plot3 = new Plot(8, 2, 2, 2); // shares the right edge of plot1
		defaultPlot = new Plot();
		copyPlot = new Plot(plot1);
	}

	@AfterEach
	void tearDown() throws Exception {
		plot1 = plot2 = plot3 = defaultPlot = copyPlot = null;
	}

	@Test
	void testOverlaps() {
		assertTrue(plot1.overlaps(plot2));
		assertTrue(plot2.overlaps(plot1));
		assertFalse(plot1.overlaps(plot3)); // only touching edges
		assertTrue(plot1.overlaps(new Plot(7, 7, 3, 3))); // corner overlap
		assertFalse(plot1.overlaps(new Plot(0, 0, 1, 1)));
	}

	@Test
	void testEncompasses() {
		assertTrue(plot1.encompasses(plot2));
		assertFalse(plot2.encompasses(plot1));
		assertTrue(plot1.encompasses(new Plot(2, 2, 6, 6))); // same edges, inclusive
		assertFalse(plot1.encompasses(plot3));
	}

	@Test
	void testToString() {
		assertEquals("3,4,4,3", plot2.toString());
		assertEquals("0,0,1,1", defaultPlot.toString());
		assertEquals("2,2,6,6", copyPlot.toString());
	}

	@Test
	void testGetSetX() {
		assertEquals(2, plot1.getX());
		plot1.setX(5);
		assertEquals(5, plot1.getX());
		assertEquals(2, copyPlot.getX()); // copy is independent
	}

	@Test
	void testGetSetY() {
		assertEquals(4, plot2.getY());
		plot2.setY(1);
		assertEquals(1, plot2.getY());
	}

	@Test
	void testGetSetWidth() {
		assertEquals(1, defaultPlot.getWidth());
		defaultPlot.setWidth(7);
		assertEquals(7, defaultPlot.getWidth());
	}

	@Test
	void testGetSetDepth() {
		assertEquals(3, plot2.getDepth());
		plot2.setDepth(9);
		assertEquals(9, plot2.getDepth());
	}
}
