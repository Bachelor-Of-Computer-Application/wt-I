class Rectangle{
    private double len, bre;
    public Rectangle(){
        len = 0;
        bre = 0;
    }
    public Rectangle(double len, double bre){
        this.len = len;
        this.bre = bre;
    }
    public double getArea(){
        return len * bre;
    }
}
public class ConstructorDemo{
    public static void main(String args[]){
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(4,5);
        System.out.println("Area of r 1: " + r1.getArea());
        System.out.println("Area of r 2: " + r2.getArea());
    }
}