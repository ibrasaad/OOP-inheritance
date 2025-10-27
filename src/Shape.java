public class Shape {
    private String color = "green";
    private boolean filled = true;

    public Shape (){

    }
    public Shape(String color , boolean filled ){
        this.color=color;
        this.filled=filled;

    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public boolean isFilled() {
        return filled ;
    }


    @Override
    public String toString() {
        String filled_xx ;
        if(filled){
            filled_xx= "Filled";
        }
        else {
            filled_xx= "NotFilled";
        }
        return " A shape with a color "+getColor()+ " and "+ filled_xx;
    }
}
