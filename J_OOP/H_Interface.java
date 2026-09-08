// Interface in Java  means that any class that implements the parent class must have the methods in the parent class
// USE interface for the parent class and implements for child class(inheritance)
interface Animal{
    void makesound();
}
class Dog implements Animal{
    @Override
    public void makesound(){
        System.out.println("Dog barks");
    }
}
class Cat implements Animal{
    @Override
    public void makesound(){
        System.out.println("Cat meows");
    }
}
// Interface and polymorphism
public class H_Interface{
    public static void main(String[] args){
        Animal animal;
        animal =new Dog();
        animal.makesound();
        animal =new Cat();
        animal.makesound();

    }
}