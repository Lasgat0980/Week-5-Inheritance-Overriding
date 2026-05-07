/************************************************************
 * Name: Lastazia Dickens
 * Date: 05/07/2026
 * Assignment: SDC230 Week 5 PA - Inheritance & Overriding
 * Description: Subclass representing a Cat with an overridden print method.
 ************************************************************/
public class Cat extends Animal {
    //Specific to the Cat class
    private String Sound;
    //This is the Constructor for Cat
    public Cat(String name, int legs, String sound) {
    //super() calls the constructor of the Animal class.
    //It passes the name and legs up to the Animal blueprint
        super(name, legs);
        this.Sound = sound;
    }
    
    //Getter and Setter specifically for the cat's sound.
    public String getSound() { return Sound; }
    public void setSound(String sound) { this.Sound = sound; }


    //@Override tells the compiler we are replacing the
    //printAnimal logic from the parent class 
    @Override
    public void printAnimal() {
        System.out.printf("The Cat's name is %s, it has %d legs and is making a %s sound.%n", 
                          getName(), getLegs(), Sound);
    }
}
