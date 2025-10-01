package lesson11.oop2;

public class Box {
    private int size;
    private String colour;

    public Box(int size, String colour) {
        this.size = size;
        this.colour = colour;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Box)) {
            return false;
        }
        Box another = (Box)obj;
        if (size == another.size && colour == another.colour) {
            return true;
        }
        return false;
    }

//    public String toString() {
//        return "Box: " + size;
//    }

}
