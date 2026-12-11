/*
 * Class: CMSC203 CRN 20798
 * Instructor: Ahmed Tarek
 * Description: Data element class that represents a rectangular plot of land using the
 * x and y coordinates of its upper left corner, its width and its depth.
 * Due: 10/28/2026
 * Platform/compiler: Eclipse IDE, Java JDK
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Sagnik Banerjee
 */


/**
 * Represents a rectangular plot defined by the upper left corner (x, y),
 * a width (horizontal extent) and a depth (vertical extent).
 *
 * @author Sagnik Banerjee
 */
public class Plot {
	private int x;
	private int y;
	private int width;
	private int depth;

	/**
	 * Creates a default Plot at (0, 0) with a width and depth of 1.
	 */
	public Plot() {
		this(0, 0, 1, 1);
	}

	/**
	 * Creates a Plot using the given values.
	 *
	 * @param x     x coordinate of the upper left corner
	 * @param y     y coordinate of the upper left corner
	 * @param width horizontal extent of the plot
	 * @param depth vertical extent of the plot
	 */
	public Plot(int x, int y, int width, int depth) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.depth = depth;
	}

	/**
	 * Copy constructor: creates a new Plot with the same values as another Plot.
	 *
	 * @param otherPlot the Plot to copy
	 */
	public Plot(Plot otherPlot) {
		this(otherPlot.x, otherPlot.y, otherPlot.width, otherPlot.depth);
	}

	/**
	 * Determines if the given plot overlaps the current plot. Plots that only
	 * share an edge do not overlap.
	 *
	 * @param plot the plot to test against
	 * @return true if the two plots overlap, false otherwise
	 */
	public boolean overlaps(Plot plot) {
		return x < plot.x + plot.width && plot.x < x + width
				&& y < plot.y + plot.depth && plot.y < y + depth;
	}

	/**
	 * Determines if the current plot contains the given plot. The test is
	 * inclusive, so a plot whose edge lies on this plot's edge is encompassed.
	 *
	 * @param plot the plot to test
	 * @return true if this plot encompasses the given plot, false otherwise
	 */
	public boolean encompasses(Plot plot) {
		return plot.x >= x && plot.y >= y
				&& plot.x + plot.width <= x + width
				&& plot.y + plot.depth <= y + depth;
	}

	/** @return the x coordinate of the upper left corner */
	public int getX() {
		return x;
	}

	/** @param x the x coordinate of the upper left corner */
	public void setX(int x) {
		this.x = x;
	}

	/** @return the y coordinate of the upper left corner */
	public int getY() {
		return y;
	}

	/** @param y the y coordinate of the upper left corner */
	public void setY(int y) {
		this.y = y;
	}

	/** @return the width (horizontal extent) of the plot */
	public int getWidth() {
		return width;
	}

	/** @param width the width (horizontal extent) of the plot */
	public void setWidth(int width) {
		this.width = width;
	}

	/** @return the depth (vertical extent) of the plot */
	public int getDepth() {
		return depth;
	}

	/** @param depth the depth (vertical extent) of the plot */
	public void setDepth(int depth) {
		this.depth = depth;
	}

	/**
	 * Represents a Plot in the format x,y,width,depth
	 *
	 * @return the string representation of the plot
	 */
	@Override
	public String toString() {
		return x + "," + y + "," + width + "," + depth;
	}
}
