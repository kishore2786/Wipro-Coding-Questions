import java.util.*;
public class Question07_RecordBreakingRanks {
    static int countCutNames(int[] ranks) {
        int cuts=0,best=Integer.MAX_VALUE;
        for(int rank:ranks) if(rank<best) { cuts++; best=rank; }
        return cuts;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); int n=sc.nextInt(); int[] a=new int[n];
        for(int i=0;i<n;i++) a[i]=sc.nextInt();
        System.out.println(countCutNames(a)); sc.close();
    }
}
