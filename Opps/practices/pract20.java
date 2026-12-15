//Create a Shape parent class and override the area() method in Circle and Rectangle.
public class pract20 {
    public static void main(String[] args) {
        shape sh = new shape();
        Circle ci = new Circle(45);
        Rectangle Rec = new Rectangle(23, 12);

        System.out.println(sh.Area());
       System.out.println( ci.Area());
       System.out.println(Rec.Area());
        

    }

}

class shape {
    double radius;

    double Area() {
        return radius;
    }

}

class Circle extends shape{
    double radius;

 Circle(double radius){

        this.radius=radius;
 }

    @Override
    double Area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends shape {
    int height;
    int width;

    Rectangle(int height, int width) {

        this.height = height;
        this.width = width;
    }

    @Override
   double  Area() {
        return height * width;
    }
}
