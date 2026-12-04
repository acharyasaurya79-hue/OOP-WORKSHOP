
class Rectangle {
    double width;
    double height;

    
    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    
    public String toString() {
        return "Rectangle Width: " + width +
               "\nRectangle Height: " + height;
    }
}

public class Main {
    public static void main(String[] args) {

        Rectangle r1 = new Rectangle(10.5, 5.5);

        System.out.println(r1);
    }
}
