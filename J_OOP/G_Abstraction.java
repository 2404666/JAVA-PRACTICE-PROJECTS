/* Abstraction means hiding unnecessary implementation details and showing only what is important 
In java, abstraction is achieved through abstract classes and interfaces 
------ABSTRACT CLASSES AND INTERFACES------*/    
abstract class Animal {
    // attributes in abstract class
    String name;
    int age;
    abstract void sound();
    void sleep(){
        System.out.println("Animal sleeps");// Abstract class can have normal methods also
    }
}
 class Dog extends Animal {
    Dog(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void sound() {
        System.out.println("Dog barks");
    }
}
 class Cat extends Animal {
    Cat(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void sound() {
        System.out.println("Cat meows");
    }
}
public class G_Abstraction {
    public static void main(String[] args) {
        Dog d = new Dog("Tommy", 5);
        d.sound();
        Cat c = new Cat("Whiskers", 3);
        c.sound(); 
        d.sleep(); 
        /* Animal a;
       a = new Dog();
        a.sound();
        a = new Cat();
        a.sound();*/
    }
}