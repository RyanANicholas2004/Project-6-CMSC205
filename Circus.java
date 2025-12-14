/*
 * Class: CMSC203 
 * Instructor: Khandan Monshi
 * Description:Circus class used for Circus Driver
 * Due: 12/15/2025
 * Platform/compiler:Eclipse
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ryan Nicholas
*/
import java.util.ArrayList;
import java.util.List;

public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;
    private List<Ticket> tickets;

    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();
        tickets = new ArrayList<>();
    }

    // Add building
    public void addBuilding(Building building)
    {
    	buildings.add(building);
    }
    // Display building
    public void displayAllBuildings()
    {
    	for(Building building : buildings) //goes through building and prints every building
    	{
    		System.out.println(building);
    	}
    }

    // Add person
    public void addPerson(Person person)
    {
    	persons.add(person);
    }

    // Display person
    public void displayAllPersons()
    {
    	for(Person person : persons) //goes through every person and prints all people
    	{
    		System.out.println(person);
    	}
    }

    // Add animal
    public void addAnimal(Animal animal) //adds animals
    {
    	animals.add(animal);
    }

    // Display animal using toString() method
    public void displayAllAnimals() 
    {
    	for(Animal animal : animals) //goes through all animals and prints them all
    	{
    		System.out.println(animal);
    	}
    }
    
    public List<Animal> getAnimals() //gets animals from arraylist
    {
    	return animals;
    }
    

    // Selection sort to sort animals by age
    public void sortAnimalsByAge()
    {
    	for(int i = 0; i < animals.size() - 1; i++)
    	{
    		int minIndex = i;
    		for(int j = i + 1; j < animals.size(); j++)
    		{
    			if(animals.get(j).getAge() < animals.get(minIndex).getAge())
    			{
    				minIndex = j;
    			}
    		}
    		//swaps
    		Animal temp = animals.get(i);
    		animals.set(i, animals.get(minIndex));
    		animals.set(minIndex, temp);
    	}
    	
    }
    
    // Selection sort to sort animals by name
    public void sortAnimalsByName()
    {
    	for(int i = 0; i < animals.size() - 1; i++)
    	{
    		int minIndex = i;
    		for(int j = i + 1; j < animals.size(); j++)
    		{
    			if(animals.get(j).getName().compareToIgnoreCase(animals.get(minIndex).getName()) < 0)
    			{
    				minIndex = j;
    			}
    		}
    		//swaps
    		Animal temp = animals.get(i);
    		animals.set(i, animals.get(minIndex));
    		animals.set(minIndex, temp);
    	}
    	
    }
    
    // Search for an animal by name
    public void searchAnimalByName(String name)
    {
    	for (Animal animal : animals)
    	{
    		if(animal.getName().equalsIgnoreCase(name))
    		{
    			System.out.println(animal);
    			return;
    		}
    	}
    	System.out.println("Animal not found with that name!");
    }
    
    // Add ticket
    public void addTicket(Ticket ticket)
    {
    	tickets.add(ticket);
    }

    // Generate ticket
    public Ticket generateTicket(String dayOfWeek, double basePrice, int age) {
        Ticket ticket = new Ticket(dayOfWeek, basePrice, age);  // Pass dayOfWeek, basePrice, age to Ticket constructor
        addTicket(ticket);
        return ticket;
    }
}
