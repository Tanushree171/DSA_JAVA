package Methods05;

import java.util.Scanner;

public class PermutationandCombination {
    static int fact(int x) {
        int f=1;
        for (int i=1;i<=x;i++){
            f*=i; // Here Factorial of i
        }
        return f;
    }
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();
        int nFact =1;
        int ncr = fact(n)/(fact(r)*fact(n-r));
        int npr = fact(n)/fact(n-r);
        System.out.println(ncr);
    }
}
