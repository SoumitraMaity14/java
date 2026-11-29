
class Sou{
    static String name;
    String brand;
    int price;

    public void show(){
        System.out.println(name+ ":" +brand+ ":" +price);
    }
    public static void show1(String brand, int price){
        System.out.println(name+ ":" +brand+ ":" +price);
    }
}
public class Day2 {
    public static void main(String[] args) {
        Sou obj=new Sou();
        Sou.name="SmartPhone";
        obj.brand="Apple";
        obj.price=99999;
         Sou obj1=new Sou();
        obj1.brand="Samsung";

        obj1.price=79999;
        obj1.show();
        Sou.show1(obj.brand, obj.price);
    }
}
