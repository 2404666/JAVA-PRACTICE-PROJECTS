// Inheritance allows one class to acquire properties and methods from another class.
class Animal{
    String name;
    void eat(){
        System.out.println(name +" "+ "is eating");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("bark wooof");
    }
}
class Cat extends Animal{
     void meow(){
        System.out.println("sound meow");
     }
}
public class E_Inheritance{
    public static void main(String[] args){
        Cat cat = new Cat();
        Dog dog = new Dog();
        dog.name= "Dog";
        cat.name="Cat";
        dog.eat();
        dog.bark();
        cat.eat();
        cat.meow();
    }
/* Sometimes the child class needs to access something specifically from the parent class
   by the use SUPER
*/