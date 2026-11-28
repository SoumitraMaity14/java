class A{
    public int add(int n1, int n2){
        return n1+n2;
    }
    
    public int add(int n1, int n2, int n3){
        return  n1+n2;
    }
    public double add(double n1, int n2){
        return n1+n2;
    }
    public void show(int n1, int n2){
        System.out.println(n1+n2);
    }
}


public class Demo{
    public static void main(String args[]){
        A obj=new A();
        System.out.println(obj.add(3,5));
        System.out.println(obj.add(6,7,9));
    }
}