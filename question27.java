class Circle{
    double radius;

    Circle(double r){
        radius = r;
    }
    public double area(){
        return Math.PI*radius*radius;
    }
    public static double circumfersence(double radius){
        return 2*Math.PI*radius;
    }
}
public class question27{
    public static void main(String[] args){
        Circle c1 = new Circle(5);
        Circle c2 = new Circle(10);
        
        System.out.println("Area of Circle 1: " + c1.area());
        System.out.println("Circumference of Circle 1: " + Circle.circumfersence(c1.radius));
        
        System.out.println("Area of Circle 2: " + c2.area());
        System.out.println("Circumference of Circle 2: " + Circle.circumfersence(c2.radius));
    }
}

/*public class question27{ // STATIC MEHTODS

public static double area(double radius){
    return Math.PI * radius * radius;}

public static double circumference(double radius){
    return 2 * Math.PI * radius;}

public static void main(String[] args){
    double radius = 5.0;
    System.out.println("Area of Circle: " + area(radius));
    System.out.println("Circumference of Circle: " + circumference(radius));
 * 
 */