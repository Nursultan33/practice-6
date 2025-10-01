package lesson11.oop2.Animal;

public abstract class Animal {
    String name;

//    public Animal(String name) {
//        this.name = name;
//    }

    public void info() {
        System.out.println(name);
    }

    public void jump() {
        System.out.println(name + " подпрыгнул");
    }

    public abstract void voice();

}
