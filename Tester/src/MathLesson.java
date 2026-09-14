import java.util.Scanner;
public class MathLesson {

        public static void main(String[] args) throws Exception {
        System.out.println(Math.max(5,10));
        double x = Math.random(); //math.random() gives you a random number 0-1 excluding 1, so you can multiply it by a number to get a random number between 0 and that number.
        System.out.print(x);
        int y = (int)((Math.random()*7)+3);
        System.out.println(y);

        int q = 6;
        Rectangle r1 = new Rectangle();
        System.out.println(r1.calcArea());
        //calcArea is not static BECAUSE I will call it on a particular object, in this case the rectangle object r. If it was static, I would call it on the class itself, like Rectangle.calcArea().
            
        Circle c = new Circle();
        System.out.println(c.calcArea());

        System.out.println(r1.getLength());
        r1.setLength(20);
        double w = r1.calcArea();
        System.out.println(w);

        System.out.println(r1.getWidth());
        r1.setWidth(10);
        double z = r1.calcArea();
        System.out.println(z);
        

    
    }

}