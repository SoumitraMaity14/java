class Engine{
    public void start(){
        System.out.println("Engine started...");
    }
}
class Car extends Engine{
    Engine eng=new Engine();
    public void startCar(){
        eng.start();
    }
}

final class Employee{
    private final String name;
    Employee(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    } 
}



public class Day5 {
    public static void main(String[] args) {
        Car c=new Car();
        c.startCar();
        Employee emp=new Employee("Rahul");
        System.out.println(emp.getName());

        BioData newBio=new BioData("Soumitra", 27, "Kolkata");
        System.out.println("Name: "+newBio.name()+
         " Age: " +newBio.age()+ 
         " City: "+newBio.city());

      
    }
}
