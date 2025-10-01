package lesson11.oop2.Animal;

public class Dog extends Animal {
    String breed;

    public Dog(String name, String breed) {
//        super(name);
        this.name = name;
        this.breed = breed;
    }

//    @Override
//    public void info() {
//        System.out.println(name + "\n" + breed);
//    }

    @Override
    public void voice() {
        System.out.println(name + " гавкнул");
    }

}
