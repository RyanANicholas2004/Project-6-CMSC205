/*
 * Class: CMSC203 
 * Instructor: Khandan Monshi
 * Description:Bird class implements the Animal interface
 * Due: 12/15/2025
 * Platform/compiler:Eclipse
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ryan Nicholas
*/
import java.util.Objects;

public class Bird implements Animal {
	//instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    //constructor
    public Bird(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }
    //move method, prints a message
    @Override
	public void move()
    {
    	System.out.println("The Bird Flies.");
    }
    //make sound method, prints a message
    @Override
	public void makeSound()
	{
    	System.out.print("Chrip Chirp!");
	}
    
	//gets name param
    @Override
    public String getName()
    {
    	return name;
    }
    //gets age param
    @Override
    public int getAge()
    {
    	return age;
    }
	/**
	 * @param Object obj, gets a object to compare bird to
	 * 
	 * This checks wether two bird objects are equal to eachother
	 */
    @Override
	public boolean equals(Object obj)
	{
		// Check for reference equality
    	if(this == obj)
    	{
    		return true;
    	}
		// Check for null or different class
    	if(obj == null || getClass() != obj.getClass())
    	{
    		return false;
    	}
    	// Compare fields for logical equalit
    	Bird other = (Bird) obj;
    	
    	return age == other.age && Objects.equals(name, other.name) && Objects.equals(species,other.species) &&
    			Objects.equals(color, other.color);
	}

	//returns method as string
    @Override
	public String toString()   
	{
    	return "name = " + name +
    			", age = " + age +
    			", species = " + species +
    			", color = " + color;
	}
  
}
