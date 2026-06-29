package Recursion;

public class Basic {
    static void main(String[] args) {
        Print(1);
    }
    static void Print(int n){
        if(n>5){
            return;
        }
        System.out.println(n);
        Print(n+1);
    }

}