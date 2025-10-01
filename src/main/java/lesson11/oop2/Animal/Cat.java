package lesson11.oop2.Animal;

public class Cat extends Animal {

    public Cat(String name) {
//        super(name);
        this.name = name;
    }

    @Override
    public void voice() {
        System.out.println( name + " мяукнул");
    }
    public void jumpOnTree() {
        System.out.println( name + " прыгнул на дерево");
    }

}
