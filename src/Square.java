

public class Square extends Rectangle {



    public Square(){

    }
    public Square(double side){
        super(side,side);

    }
    public Square(String color , boolean filled, double side){
      super(color,filled,side,side);



    }
    public double setSide(double side) {
        if(side == getLength()) {
            return side ;
        }
        return 0.0;
    }
    public double getSide(){
        return getWidth();
    }

    @Override
    public String toString() {
        return "A Square with side = "+getWidth() + " Which is subclass from "+ super.toString();
    }
}
