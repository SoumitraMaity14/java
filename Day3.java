class Protected{
    private String name="Soumitra";
    private int age=27;

    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }
    public void setAge(){
        System.out.println(age+ ":"+name);
    }
}

public class Day3 {
    public static void main(String[] args) {
        Protected ptr=new Protected();

    ptr.setAge();
    }
    
}
