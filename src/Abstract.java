public class Abstract {
    public void main(String[] args){
        Circle circle = new Circle(3);
        Triangle triangle = new Triangle(3,3);
        Rectangle rectangle = new Rectangle(3,3);
        System.out.println(circle.area());
        circle.display();
    }
    public abstract class Shape{
        abstract double area();
        void display(){
            System.out.println("this is a shape");
        }
    }
    public class Circle extends Shape{
        double radius;
        Circle(double radius){
            this.radius =radius;
        }
        @Override
        double area(){return Math.PI*radius*radius;}
    }
    public class Triangle extends Shape{
        double base;
        double height;
        Triangle(double base, double height){
            this.base=base;
            this.height=height;
        }
        @Override
        double area(){return base*height*0.5;}
    }
    public class Rectangle extends Shape{
        double length;
        double width;
        Rectangle(double length, double width){
            this.length=length;
            this.width=width;
        }
        @Override
        double area(){return length*width;}
    }
}
