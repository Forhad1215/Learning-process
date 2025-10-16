package BasicStructureOfOOP;

public class InstanceVsStaticMethodMain {
    public static void main(String[] args) {
        //for static no need to create an object.
        
        InstanceVsStaticMethod.mul(4,6);
        // for instance 
        InstanceVsStaticMethod obj = new InstanceVsStaticMethod();
        obj.sum(3, 7);
        
    }

}
