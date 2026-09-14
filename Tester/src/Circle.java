public class Circle {
    private int radius;

    public Circle(){
        radius = 10;

    }
    // method over loading is when you have multiple methods with the same name but different parameters. The method that gets called depends on the parameters you pass in.
    public Circle (int x){
        radius = x;
    }
    public double calcArea(){
        return Math.PI * radius * radius;
}
}