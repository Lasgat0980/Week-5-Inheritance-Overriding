/************************************************************
 * Name: Lastazia Dickens
 * Date: 05/07/2026
 * Assignment: SDC230 Week 5 PA - Inheritance & Overriding
 * Description: Superclass representing an Animal.
 ************************************************************/
public class Animal {
    //Private fields that can only be accessed through getters
    //and setters
    private String Name;
    private int Legs;

    //This is the Constructor. It will run when a new animal
    //is created and initializes the object with a name and number of
    //legs
    public Animal(String name, int legs) {
        this.Name = name;
        this.Legs = legs;
    }
    
    //Allows other classes to "read" the private data
    public String getName() { return Name; }
    public void setName(String name) { this.Name = name; }
    public int getLegs() { return Legs; }
    public void setLegs(int legs) { this.Legs = legs; }

    public void printAnimal() {
        System.out.printf("The Animal's name is %s and it has %d legs.%n", Name, Legs);
    }
}