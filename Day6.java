import java.util.*;

class InvalidAgeException extends RuntimeException{
    public InvalidAgeException(String message){
        super(message);
    }
}

public class Day6 {
    public static void main(String[] args) {
        List<String> nameList=new ArrayList<>();
        nameList.add("Soumitra");
        nameList.add("Rahul");
        nameList.add("Soumitra");
        System.out.println(nameList);
        Set<String> nameSet=new HashSet<>();
        nameSet.add("Soumitra");
        nameSet.add("Rahul");
        nameSet.add("Soumitra");
        System.out.println((nameSet));
        Data d=new Data("Soumitra", 27);
        System.out.println(d.age()+":"+d.name());
        int age=15;
        if(age<18){
            throw new InvalidAgeException("Age must be 18 or above");
        }
    }
}
