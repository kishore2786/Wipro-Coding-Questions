import java.util.*;
public class Question08_BinaryVirus {
    static long[] removeRightmostBits(long[] values,int spikes) {
        long[] result=new long[values.length];
        for(int i=0;i<values.length;i++) result[i]=(spikes>=63?0:values[i]>>spikes);
        return result;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); int n=sc.nextInt(); long[] a=new long[n];
        for(int i=0;i<n;i++) a[i]=sc.nextLong();
        int spikes=sc.nextInt(); long[] r=removeRightmostBits(a,spikes);
        for(int i=0;i<r.length;i++) System.out.print((i==0?"":" ")+r[i]);
        System.out.println(); sc.close();
    }
}
