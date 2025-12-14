/*
 * Class: CMSC203 
 * Instructor: Khandan Monshi
 * Description:Dog method that implements animal and is cloneable, repeat comments from other methods are not added.
 * Due: 12/15/2025
 * Platform/compiler:Eclipse
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ryan Nicholas
*/
import java.util.Objects;

public class Dog implements Animal, Cloneable {
    // Instance variables
    private String name;
    private int age;
    protected String species;
    protected String color;

    // Constructor
    public Dog(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
    public void move()
    {
    	System.out.println("The dog runs");
    }
	
    @Override
	public void makeSound()
	{
    	System.out.println("Bark!");
	}

    @Override
	public String getName()
	{
    	return name;
	}
	
    @Override
	public int getAge()
	{
    	return age;
	}
    //Allows dog to be cloned, if not make a new dog
    @Override
	public Dog clone()
	{
    	try
    	{
    		return (Dog) super.clone();
    	}
    	catch(CloneNotSupportedException e)
    	{
    		return new Dog(name, age, species, color);
    	}
	}

    @Override
	public boolean equals(Object obj)
	{
    	//checks if references are the same, returns true if so
    	if(this == obj)
    	{
    		return true;
    	}
    	//checks for null or different class, if they arent then return false
    	if(obj == null || getClass() != obj.getClass())
    	{
    		return false;
    	}
    	//checks if fields are equal
    	Dog other = (Dog) obj;
    	return age == other.age && Objects.equals(name, other.name) && Objects.equals(species, other.species) && 
    			Objects.equals(color, other.color);
	}

    @Override
	public String toString()
	{
    	return "name = " + name +
    			", age = " + age +
    			", species = " + species +
    			", color = " + color;
	}
}    
