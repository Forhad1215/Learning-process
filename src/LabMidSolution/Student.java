package LabMidSolution;

public class Student {
    private static int nextRoll =1;
    private String name;
    private int roll;
    public Student(String name){
        this.name= name;
        this.roll= nextRoll++;
    }
    public void printDetails(){
        System.out.println("Name: "+name);
        System.out.println("Roll"+ roll);
    }
}
