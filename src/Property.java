/*
 * Class: CMSC203 CRN 20798
 * Instructor: Ahmed Tarek
 * Description: Data element class that represents a rental property with a name,
 * city, rental amount, owner and the plot of land it occupies.
 * Due: 10/28/2026
 * Platform/compiler: Eclipse IDE, Java JDK
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Sagnik Banerjee
 */


/**
 * Represents a rental property managed by a management company.
 *
 * @author Sagnik Banerjee
 */
public class Property {
	private String propertyName;
	private String city;
	private double rentAmount;
	private String owner;
	private Plot plot;

	/**
	 * Creates a Property with empty strings, a rent of 0 and a default Plot.
	 */
	public Property() {
		this("", "", 0.0, "");
	}

	/**
	 * Creates a Property with the given values and a default Plot (0,0,1,1).
	 *
	 * @param propertyName name of the property
	 * @param city         city where the property is located
	 * @param rentAmount   monthly rent amount
	 * @param owner        owner of the property
	 */
	public Property(String propertyName, String city, double rentAmount, String owner) {
		this.propertyName = propertyName;
		this.city = city;
		this.rentAmount = rentAmount;
		this.owner = owner;
		this.plot = new Plot();
	}

	/**
	 * Creates a Property with the given values and a Plot from the given
	 * coordinates.
	 *
	 * @param propertyName name of the property
	 * @param city         city where the property is located
	 * @param rentAmount   monthly rent amount
	 * @param owner        owner of the property
	 * @param x            x coordinate of the plot
	 * @param y            y coordinate of the plot
	 * @param width        width of the plot
	 * @param depth        depth of the plot
	 */
	public Property(String propertyName, String city, double rentAmount, String owner,
			int x, int y, int width, int depth) {
		this.propertyName = propertyName;
		this.city = city;
		this.rentAmount = rentAmount;
		this.owner = owner;
		this.plot = new Plot(x, y, width, depth);
	}

	/**
	 * Copy constructor: creates a new Property that is a copy of another,
	 * including a separate copy of its Plot.
	 *
	 * @param otherProperty the Property to copy
	 */
	public Property(Property otherProperty) {
		this.propertyName = otherProperty.propertyName;
		this.city = otherProperty.city;
		this.rentAmount = otherProperty.rentAmount;
		this.owner = otherProperty.owner;
		this.plot = new Plot(otherProperty.plot);
	}

	/** @return the plot of the property */
	public Plot getPlot() {
		return plot;
	}

	/** @return the name of the property */
	public String getPropertyName() {
		return propertyName;
	}

	/** @return the city where the property is located */
	public String getCity() {
		return city;
	}

	/** @return the monthly rent amount */
	public double getRentAmount() {
		return rentAmount;
	}

	/** @return the owner of the property */
	public String getOwner() {
		return owner;
	}

	/**
	 * Represents a Property in the format propertyName,city,owner,rentAmount
	 *
	 * @return the string representation of the property
	 */
	@Override
	public String toString() {
		return propertyName + "," + city + "," + owner + "," + rentAmount;
	}
}
