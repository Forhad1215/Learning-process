package LabClass4;

public class Adding {
    int x,y;
    Adding(){
        System.out.println("Defult constructor");
    }
    Adding(int a, int b){
        this.x= a;
        this.y = b;
        int c = x+ y;
        System.out.println(c);
    }

}
