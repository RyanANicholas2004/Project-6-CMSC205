/*
 * Class: CMSC203 
 * Instructor: Khandan Monshi
 * Description: Acrobatic class, subclass of person
 * Due: 12/15/2025
 * Platform/compiler:Eclipse
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ryan Nicholas
*/

public class Acrobatic extends Person {
    private String job;
    
    /**
     * Constructor 
     * @param name, name of the person
     * @param age, age of the person
     * @param yearsWorked, years the person worked
     * @param job, job is imputed but since its new it takes it from this.job and not from the person class
     */
    public Acrobatic(String name, int age, int yearsWorked, String job) {
    	super(name, age, yearsWorked);
    	this.job = job;
    }
    /**
     * Gets the value in the job param
     * @return value in job param
     */
    public String getJob() {
        return job;
    }
    /**
     * Converts  class to string then returns it
     * @return String of class
     */
    @Override
    public String toString() {
        return String.format("Name: %s\nAge: %d\nYears Worked: %d\nJob: %s",
        		getName(), getAge(), getYearsWorked(), job);      
    }   
  
}
