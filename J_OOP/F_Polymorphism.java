// polymorphism allows the same method name to behave differently depending on the object
class Animal{
    void makesound(){
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal{
    @override
    void makesound(){
      System.out.println("Dog barks");
    }
}

class Cat extends Animal{
    @override
    void makesound(){
      System.out.println("Cat meows");
    }
}
public class F_Polymorphism{
    public static void main(String[] args){
        Animal animal;
        animal =new Dog();
        animal.makesound();
        animal =new Cat();
        animal.makesound();
    }
}
