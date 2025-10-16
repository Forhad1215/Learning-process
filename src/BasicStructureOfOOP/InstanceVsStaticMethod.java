package BasicStructureOfOOP;

public class InstanceVsStaticMethod {
    void sum(int a, int b){
        int s = a+b;
        System.out.println("Sum of two number is "+ s);
    }
    //static method 
    static void mul(int a, int b){
        int m = a*b;
        System.out.println("Multification of two number is "+m);
    }

}
