package Recursion.Basics;

public class Numbers {
    static void main(String[] args) {
        Print(1);
    }
    static void Print(int n){
        System.out.println(n);
        Print1(2);
    }
    static void Print1(int n){
        System.out.println(n);
        Print2(3);
    }
    static void Print2(int n){
        System.out.println(n);
        Print3(4);
    }
    static void Print3(int n){
        System.out.println(n);
        Print4(5);
    }
    static void Print4(int n){
        System.out.println(n);
    }
}
