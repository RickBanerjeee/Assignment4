/*
 * Class: CMSC203 CRN 20798
 * Instructor: Ahmed Tarek
 * Description: Data manager class that represents a management company holding an
 * array of up to 5 properties that must fit inside the company's plot and
 * must not overlap each other.
 * Due: 10/28/2026
 * Platform/compiler: Eclipse IDE, Java JDK
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Sagnik Banerjee
 */


/**
 * Represents a property management company that manages up to MAX_PROPERTY
 * properties located inside its plot.
 *
 * @author Sagnik Banerjee
 */
public class ManagementCompany {
	/** Maximum number of properties a management company can have. */
	public static final int MAX_PROPERTY = 5;
	/** Width of the management company's plot. */
	public static final int MGMT_WIDTH = 10;
	/** Depth of the management company's plot. */
	public static final int MGMT_DEPTH = 10;

	private String name;
	private String taxID;
	private double mgmFee;
	private Property[] properties;
	private Plot plot;
	private int numberOfProperties;

	/**
	 * Creates a ManagementCompany with empty name and tax ID, a fee of 0 and a
	 * default plot (0,0,MGMT_WIDTH,MGMT_DEPTH).
	 */
	public ManagementCompany() {
		this("", "", 0);
	}

	/**
	 * Creates a ManagementCompany with the given values and a default plot
	 * (0,0,MGMT_WIDTH,MGMT_DEPTH).
	 *
	 * @param name   name of the management company
	 * @param taxID  tax ID of the management company
	 * @param mgmFee management fee percentage
	 */
	public ManagementCompany(String name, String taxID, double mgmFee) {
		this(name, taxID, mgmFee, 0, 0, MGMT_WIDTH, MGMT_DEPTH);
	}

	/**
	 * Creates a ManagementCompany with the given values and a plot from the
	 * given coordinates.
	 *
	 * @param name   name of the management company
	 * @param taxID  tax ID of the management company
	 * @param mgmFee management fee percentage
	 * @param x      x coordinate of the company's plot
	 * @param y      y coordinate of the company's plot
	 * @param width  width of the company's plot
	 * @param depth  depth of the company's plot
	 */
	public ManagementCompany(String name, String taxID, double mgmFee,
			int x, int y, int width, int depth) {
		this.name = name;
		this.taxID = taxID;
		this.mgmFee = mgmFee;
		this.plot = new Plot(x, y, width, depth);
		this.properties = new Property[MAX_PROPERTY];
		this.numberOfProperties = 0;
	}

	/**
	 * Copy constructor: creates a new ManagementCompany that is a copy of
	 * another, including copies of its plot and properties.
	 *
	 * @param otherCompany the ManagementCompany to copy
	 */
	public ManagementCompany(ManagementCompany otherCompany) {
		this.name = otherCompany.name;
		this.taxID = otherCompany.taxID;
		this.mgmFee = otherCompany.mgmFee;
		this.plot = new Plot(otherCompany.plot);
		this.properties = new Property[MAX_PROPERTY];
		this.numberOfProperties = otherCompany.numberOfProperties;
		for (int i = 0; i < numberOfProperties; i++) {
			properties[i] = new Property(otherCompany.properties[i]);
		}
	}

	/**
	 * Creates a property object with a default plot and adds it to the
	 * properties array.
	 *
	 * @param name       property name
	 * @param city       city of the property
	 * @param rent       rent amount
	 * @param ownerName  owner of the property
	 * @return the index where the property was added, or -1, -2, -3, -4 on error
	 */
	public int addProperty(String name, String city, double rent, String ownerName) {
		return addProperty(new Property(name, city, rent, ownerName));
	}

	/**
	 * Creates a property object with the given plot and adds it to the
	 * properties array.
	 *
	 * @param name       property name
	 * @param city       city of the property
	 * @param rent       rent amount
	 * @param ownerName  owner of the property
	 * @param x          x coordinate of the property's plot
	 * @param y          y coordinate of the property's plot
	 * @param width      width of the property's plot
	 * @param depth      depth of the property's plot
	 * @return the index where the property was added, or -1, -2, -3, -4 on error
	 */
	public int addProperty(String name, String city, double rent, String ownerName,
			int x, int y, int width, int depth) {
		return addProperty(new Property(name, city, rent, ownerName, x, y, width, depth));
	}

	/**
	 * Adds a copy of the given property to the properties array.
	 *
	 * @param property the property to add
	 * @return -1 if the array is full, -2 if the property is null, -3 if the
	 *         company plot does not encompass the property plot, -4 if the
	 *         property plot overlaps another property's plot; otherwise the
	 *         index where the property was added
	 */
	public int addProperty(Property property) {
		if (isPropertiesFull()) {
			return -1;
		}
		if (property == null) {
			return -2;
		}
		if (!plot.encompasses(property.getPlot())) {
			return -3;
		}
		for (int i = 0; i < numberOfProperties; i++) {
			if (properties[i].getPlot().overlaps(property.getPlot())) {
				return -4;
			}
		}
		properties[numberOfProperties] = new Property(property);
		numberOfProperties++;
		return numberOfProperties - 1;
	}

	/**
	 * Sums the rent amounts of all properties in the array.
	 *
	 * @return the total rent
	 */
	public double getTotalRent() {
		double total = 0;
		for (int i = 0; i < numberOfProperties; i++) {
			total += properties[i].getRentAmount();
		}
		return total;
	}

	/**
	 * Finds the property with the highest rent amount.
	 *
	 * @return the property with the highest rent, or null if there are none
	 */
	public Property getHighestRentProperty() {
		if (numberOfProperties == 0) {
			return null;
		}
		Property highest = properties[0];
		for (int i = 1; i < numberOfProperties; i++) {
			if (properties[i].getRentAmount() > highest.getRentAmount()) {
				highest = properties[i];
			}
		}
		return highest;
	}

	/**
	 * Removes (nullifies) the last property in the properties array.
	 */
	public void removeLastProperty() {
		if (numberOfProperties > 0) {
			numberOfProperties--;
			properties[numberOfProperties] = null;
		}
	}

	/**
	 * Checks if the properties array has reached its maximum capacity.
	 *
	 * @return true if the array is full, false otherwise
	 */
	public boolean isPropertiesFull() {
		return numberOfProperties >= MAX_PROPERTY;
	}

	/**
	 * Returns the number of existing properties in the array.
	 *
	 * @return the number of properties
	 */
	public int getPropertiesCount() {
		return numberOfProperties;
	}

	/**
	 * Checks if the management fee is valid (between 0 and 100 inclusive).
	 *
	 * @return true if the fee is valid, false otherwise
	 */
	public boolean isMangementFeeValid() {
		return mgmFee >= 0 && mgmFee <= 100;
	}

	/** @return the name of the management company */
	public String getName() {
		return name;
	}

	/** @return the tax ID of the management company */
	public String getTaxID() {
		return taxID;
	}

	/** @return the management fee percentage */
	public double getMgmFeePer() {
		return mgmFee;
	}

	/** @return the plot of the management company */
	public Plot getPlot() {
		return plot;
	}

	/** @return the array of properties */
	public Property[] getProperties() {
		return properties;
	}

	/**
	 * Returns information on all properties managed by the company followed
	 * by the total management fee.
	 *
	 * @return the string representation of the management company
	 */
	@Override
	public String toString() {
		String line = "______________________________________________________\n";
		String result = "List of the properties for " + name + ", taxID: " + taxID + "\n" + line;
		for (int i = 0; i < numberOfProperties; i++) {
			result += properties[i].toString() + "\n";
		}
		result += line + "\n";
		result += " total management Fee: " + String.format("%.2f", getTotalRent() * mgmFee / 100);
		return result;
	}
}
