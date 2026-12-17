import java.util.*;
public class Question05_PythagoreanTriplets {
    static int gcd(int a,int b) { while(b!=0) { int t=b; b=a%b; a=t; } return a; }
    static void generate(int limit) {
        // Generate primitive triples with Euclid's formula, then their multiples.
        for(int m=2; 2*m*(m+1)<=limit; m++) {
            for(int n=1;n<m;n++) {
                if(((m-n)%2==0) || gcd(m,n)!=1) continue;
                int a=m*m-n*n, b=2*m*n, c=m*m+n*n;
                for(int x=1;x*c<=limit;x++)
                    System.out.println((a*x)+" "+(b*x)+" "+(c*x));
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); generate(sc.nextInt()); sc.close();
    }
}
