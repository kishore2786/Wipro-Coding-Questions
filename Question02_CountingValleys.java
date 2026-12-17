import java.util.*;
public class Question02_CountingValleys {
    static int countingValleys(int n, String path) {
        int level=0, valleys=0;
        for (int i=0;i<n;i++) {
            if (path.charAt(i)=='U') { level++; if (level==0) valleys++; }
            else if (path.charAt(i)=='D') level--;
        }
        return valleys;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(); String path=sc.next();
        System.out.println(countingValleys(n,path)); sc.close();
    }
}
