package lesson11.oop2;

import lesson11.oop2.Animal.Animal;
import lesson11.oop2.Animal.Cat;
import lesson11.oop2.Animal.Dog;

import java.sql.SQLOutput;

public class MainApp {
    public static void main(String[] args) {
        Cat cat = new Cat("Barsik");
        cat.info();
//        cat.jump();
//        cat.voice();
//
        Dog dog = new Dog("Bobik", "Curgey");
        dog.info();
//        dog.jump();
//        dog.voice();

//        Animal[] animals = {
//                new Cat("Barsik"),
//                new Dog("Bobik", "Curge")
//        };
//
//        for (int i = 0; i < animals.length; i++) {
//            animals[i].voice();
//        }

//        Animal c = new Cat("Barsik");
//        if (c instanceof Cat) {
//            ((Cat)c).jumpOnTree();
//        }

//        Box box1 = new Box(3, "red");
//        Box box2 = new Box(3, "blue");
//
//        System.out.println(box1.equals(box2));

    }

}
