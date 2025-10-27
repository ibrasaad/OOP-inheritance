//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Circle c1 =new Circle("black",true,7);
        Circle c2 =new Circle("black",false,2.5);
        Circle c3 =new Circle("orange",true,10);


        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(5,10);
        Rectangle r3 = new Rectangle("yellow",false,3,7);

        Square s1 = new Square();
        Square s2 = new Square(4);
        Square s3 = new Square("white ",false,6);





        System.out.println(c1.toString());
        System.out.println(c2.toString());
        System.out.println(c3.toString());
        System.out.println("----------------------------------------");
        System.out.println(r1.toString());
        System.out.println(r2.toString());
        System.out.println(r3.toString());
        System.out.println("----------------------------------------");
        System.out.println(s1.toString());
        System.out.println(s2.toString());
        System.out.println(s3.toString());



    }
    }
