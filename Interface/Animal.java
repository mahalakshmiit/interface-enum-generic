package Interface;

public interface Animal {
    void sound();

    void eat();
}
class Dog implements Animal{
    public void sound(){
        System.out.println("the animal sound");
    }
    public void eat(){
        System.out.println("the animal eat");
    }
}
class Cat implements Animal{
    public void sound(){
        System.out.println("the cat sound");
    }
    public void eat (){
        System.out.println("the cat eat");
    }
}
class AnimalMain{
    public static void main(String[] args) {
        Animal a = new Dog();
        Animal b = new Cat();
        a.eat();
        a.sound();
        b.sound();
        b.eat();
    }
}
