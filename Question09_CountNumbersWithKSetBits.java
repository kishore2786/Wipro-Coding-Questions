import java.util.*;
public class Question09_CountNumbersWithKSetBits {
    static int countNumbers(int n,int k) {
        int count=0;
        for(int x=0;x<n;x++) if(Integer.bitCount(x)==k) count++;
        return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); int n=sc.nextInt(),k=sc.nextInt();
        System.out.println(countNumbers(n,k)); sc.close();
    }
}
