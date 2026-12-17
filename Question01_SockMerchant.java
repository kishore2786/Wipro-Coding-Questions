import java.util.*;
public class Question01_SockMerchant {
    static int sockMerchant(int n, int[] ar) {
        Map<Integer,Integer> counts = new HashMap<>();
        for (int color : ar) counts.put(color, counts.getOrDefault(color, 0) + 1);
        int pairs = 0;
        for (int count : counts.values()) pairs += count / 2;
        return pairs;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] ar = new int[n];
        for (int i=0;i<n;i++) ar[i]=sc.nextInt();
        System.out.println(sockMerchant(n, ar)); sc.close();
    }
}
