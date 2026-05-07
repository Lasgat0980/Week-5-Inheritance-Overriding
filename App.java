/************************************************************
 * Name: Lastazia Dickens
 * Date: 05/07/2026
 * Assignment: SDC230 Week 5 PA - Inheritance & Overriding
 * Description: Main application class 
 ************************************************************/
public class App {
    public static void main(String[] args) {
        System.out.println("Lastazia Dickens - Week 5 PA - Inheritance & Overriding");
        System.out.println();

        // 1. Create instances 
        Animal myAnimal = new Animal("Waffles", 2);
        Cat myCat = new Cat("Fluffy", 4, "meow");

        // 2. Initial Print
        myAnimal.printAnimal();
        myCat.printAnimal();

        // 3. Update properties
        myAnimal.setName("Waldo");
        myAnimal.setLegs(0);

        myCat.setName("Garfield");
        myCat.setSound("MeMeMeeeeooowww");

        // 4. Final Print
        myAnimal.printAnimal();
        myCat.printAnimal();
    }
}