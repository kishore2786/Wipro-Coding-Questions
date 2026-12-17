import java.util.*;
public class Question03_LeftRotation {
    static int[] rotLeft(int[] a,int d) {
        int n=a.length; int[] result=new int[n]; d%=n;
        for(int i=0;i<n;i++) result[i]=a[(i+d)%n];
        return result;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(), d=sc.nextInt(); int[] a=new int[n];
        for(int i=0;i<n;i++) a[i]=sc.nextInt();
        int[] r=rotLeft(a,d);
        for(int i=0;i<r.length;i++) System.out.print((i==0?"":" ")+r[i]);
        System.out.println(); sc.close();
    }
}
