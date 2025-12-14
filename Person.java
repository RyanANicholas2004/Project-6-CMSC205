/*
 * Class: CMSC203 
 * Instructor: Khandan Monshi
 * Description: Provided person abstract class, hence there is no comments
 * Due: 12/15/2025
 * Platform/compiler:Eclipse
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ryan Nicholas
*/
public abstract class Person {
    private String name;
    private int age;
    private int yearsWorked;

    public Person(String name, int age, int yearsWorked) {
        this.name = name;
        this.age = age;
        this.yearsWorked = yearsWorked;
     }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getYearsWorked() {
        return yearsWorked;
    }

}