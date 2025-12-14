/*
 * Class: CMSC203 
 * Instructor: Khandan Monshi
 * Description:Ticket method.
 * Due: 12/15/2025
 * Platform/compiler:Eclipse
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ryan Nicholas
*/
public class Ticket {
    private double basePrice;
    private String dayOfWeek;
    private int age;
    //constructor
    public Ticket(String dayOfWeek, double basePrice, int age) {
        this.basePrice = basePrice;
        this.age = age;
        this.dayOfWeek = dayOfWeek.toLowerCase();
    }

    // Calculate ticket price based on day of week and age
        // Apply discounts for weekdays
        // Apply age-based discounts
    public double calculatePrice()
    {
    	double finalPrice = basePrice;
    	if(dayOfWeek.equals("monday") ||
    			dayOfWeek.equals("tuesday") ||
    			dayOfWeek.equals("wednesday") ||
    			dayOfWeek.equals("thursday") ||
    			dayOfWeek.equals("friday"))
    	{
    		finalPrice*=.90;
    	}
    	
    	if(age <= 12)
    	{
    		finalPrice *=90;
    	}
    	else if(age >= 65)
    	{
    		finalPrice*=95;
    	}
    	return finalPrice;
    }
    // Display the ticket details
    public void displayTicketDetails() {
        System.out.printf("Ticket Details: [Age: %d, Day: %s, Price: $%.2f]%n",
                          age, dayOfWeek.substring(0, 1).toUpperCase() + dayOfWeek.substring(1), calculatePrice());
    }

    @Override
    public String toString() {
        return String.format("Ticket [Day: %s, Age: %d, Price: $%.2f]",
                             dayOfWeek.substring(0, 1).toUpperCase() + dayOfWeek.substring(1), 
                             age, calculatePrice());
    }
}
