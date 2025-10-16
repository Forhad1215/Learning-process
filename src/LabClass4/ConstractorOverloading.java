package LabClass4;

public class ConstractorOverloading {
    public static void main(String[] args) {
        Adding add = new Adding();
        //this will call the defaulte constructor.
        Adding add1 = new Adding(5,6);
        //this will call the second constructor. but it wont call 1st function as constractor cuz its have parameters . 
    }

}
