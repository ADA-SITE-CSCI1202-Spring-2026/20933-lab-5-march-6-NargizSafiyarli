import java.awt.*;

class Main {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(5, 10);
        Rectangle r2 = new Rectangle(15, 10);
        Rectangle r3 = new Rectangle(5, 10);

        System.out.println(r1.equals(r2));
        System.out.println(r1.equals(r3));
        //-------------------------------------------------------
        Object o1 = new Rectangle(5, 10);
        Object o2 = new Rectangle(15, 15);
        Object o3 = new Square(15);

        System.out.println("Objects are identical: " + o1.equals(o2)); // false
        System.out.println("Objects are identical: " + o1.equals(o3)); // false
        System.out.println("Objects are identical: " + o2.equals(o3)); // true
        //-------------------------------------------------------
        Point p = new Point(0, 0);
        p.printPosition();
        p.moveUp();
        p.printPosition();
        p.moveRight();
        p.printPosition();
        p.moveDown();
        p.printPosition();
        p.moveLeft();
        p.printPosition();
        //-------------------------------------------------------
        Circle c = new Circle(new Point(0, 0), 5);
        c.printCircle();
        c.moveUp();
        c.printCircle();
        c.moveRight();
        c.printCircle();
    }
}