package BasicStructureOfOOP;

public class MethodOverloading {
    void sum(int a, int b){
        System.out.println("Sum of two number is : "+ (a+b));
    }
    void sum(int a, int b, int c){
        System.out.println("Sum of three number is: "+(a+b+c));
    }
    void sum(String fstName, String lstName){
        System.out.println("Your full name is: "+ (fstName+ lstName));
    }

}
