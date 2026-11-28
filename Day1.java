// Encapulation only way to access data
class Enc{
    private int age=20;
    private  String name="Debu";

    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }
}

class Constr{
    private int age;
    private String name;

    // default constructor
    public Constr(){
        age=27;
        name="Soumitra";
    }
    // parmetarized constructor
    public Constr(int age, String name){
        this.name=name;
        this.age=age;
    }
    public void show(){
        System.out.println(name+ " : " + age);
    }

}

public class Day1 {
    public static void main(String[] args) {
        Enc obj = new Enc();
        System.out.println(obj.getName()+ " : "+obj.getAge());
        Constr obj1=new Constr();
        Constr obj2=new Constr(30, "Sugam");
        obj1.show();
        obj2.show();


    }
}
