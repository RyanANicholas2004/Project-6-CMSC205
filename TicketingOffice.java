/*
 * Class: CMSC203 
 * Instructor: Khandan Monshi
 * Description:TicketingOffice class implements the building interface
 * Due: 12/15/2025
 * Platform/compiler:Eclipse
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ryan Nicholas
*/
public class TicketingOffice implements Building {
	//instance variables
    private String color;
    private double length;
    private double width;
    private String buildingType;

    //constructor
    public TicketingOffice(String color, double length, double width) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Ticketing Office";
    }
    /**
     * sets the size of the building by taking length and width and storing them
     */
    @Override
	public void setSize(double length, double width)
	{
    	this.length = length;
    	this.width = width;
	}
    /**
     * Returns length
     */
    @Override
	public double getLength()
	{
    	return length;
	}
    /**
     * Returns width
     */
    @Override
	public double getWidth()
	{
    	return width;
	}
	
    /**
     * Sets color of building
     */
    @Override
	public void setColor(String color)
	{
    	this.color = color;
	}
    /*
     * Returns color of building
     */
    @Override
	public String getColor()
	{
    	return color;
	}
    /*
     * Sets the building type
     */
    @Override
	public void setBuildingType(String type)
	{
    	this.buildingType = type;
	}

    /*
     * Returns the building type
     */
    @Override
	public String getBuildingType()
	{
    	return buildingType;
	}
    /*
     * Returns object as string
     */
    @Override
	public String toString()
	{
    	return String.format(
    			"\nBuilding Type: " + buildingType +
    			" \nColor: " + color +
    			" \nSize: " + length + " x " + width + "\n");
	}
 
}

