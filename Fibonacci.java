package Recursion;

public class Fibonacci {
    static void main(String[] args) {
        int ans=Fibo(7);
        System.out.println(ans);
    }
    static int Fib(int n){
        int first=0;
        int second=1;
        for (int i = 2; i <= n; i++) {
            int next=first+second;
            first=second;
            second=next;
        }
        return second;
    }
    static int Fibo(int n){
        // base condition
        if(n<2){
            return n;
        }
        return Fibo(n-1)+Fibo(n-2);
    }
}
