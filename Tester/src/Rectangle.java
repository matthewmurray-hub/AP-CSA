public class Rectangle {
    // attributes, or things every rectangle has
    // aka: instance variables
    private int length;
    private int width;

    //constructor
    //method that is called every time I make a rectangle object
    public Rectangle(){
        length = 0;
        width = 0;
    }

    public double calcArea(){
        return length*width;
    }
    public int getLength(){
        return length;    
    }

    public void setLength(int l){
        if(l > 0){
            length = l;
        }
    }
    public int getWidth(){
        return width;
    }
    public void setWidth(int w){
        if(w > 0){
            width = w;
        }
    }

}