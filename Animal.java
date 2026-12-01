/*
Animal
*/
public class Animal {
	private String color;
	private String name;
	private int numOfLegs;
	private String sound;
	private boolean landAnimal;
public Animal(){
	color =  "brown";
	name = "cat";
	numOfLegs = 4;
	sound = "Meow";
	landAnimal = true;
}
public Animal(String c, String n, int l, String s, boolean land){
	color = c;
	name = n;
	numOfLegs = l;
	sound =s;
	landAnimal = land;
}
//getter
/*getColor returns the color of the Animal
 postcondition: returns color (String) */
public String getColor(){
    return color;
}
/*getColor returns the name of the Animal
 postcondition: returns name (String) */
public String getName(){
    return name;
}
/*getColor returns the number of legs of the Animal
 postcondition: returns color (int) */
public int getLegs(){
    return numOfLegs;
}
/*getColor returns the sound of the Animal
 postcondition: returns sound (String) */
public String getSound(){
    return sound;
}
/*getColor returns ture if the Animal is a land animal, false otherwise
 postcondition: returns landAnimal (boolean) */
public boolean getLandAnimal(){
    return landAnimal;
}
//setter 
/*setColor changes the color of the instance to newColor(String)
Precondition: newColor (String) */
public void setColor(String newColor){
    color = newColor;
}
/*setLegs changes the number of legs of the instance to newLegs(int)
Precondition: newColor (int) */
public void setLegs(int newLegs){
    numOfLegs = newLegs;
}

public void print(){
	System.out.println("The animal we are researching is "  + name);
	System.out.println("The animal has "+ numOfLegs+ " legs and is colored "+color);
	System.out.println("Beware of its loud " + sound);
}
public String toString(){
    return "The most amazing animal is " + name + " which has "+ numOfLegs+ " legs";
}
}
