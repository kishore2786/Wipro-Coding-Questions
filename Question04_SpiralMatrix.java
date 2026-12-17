import java.util.*;
public class Question04_SpiralMatrix {
    static void printSpiral(int[][] a) {
        int top=0,bottom=a.length-1,left=0,right=a[0].length-1;
        while(top<=bottom && left<=right) {
            for(int j=left;j<=right;j++) System.out.print(a[top][j]+" "); top++;
            for(int i=top;i<=bottom;i++) System.out.print(a[i][right]+" "); right--;
            if(top<=bottom) { for(int j=right;j>=left;j--) System.out.print(a[bottom][j]+" "); bottom--; }
            if(left<=right) { for(int i=bottom;i>=top;i--) System.out.print(a[i][left]+" "); left++; }
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int rows=sc.nextInt(),cols=sc.nextInt(); int[][] a=new int[rows][cols];
        for(int i=0;i<rows;i++) for(int j=0;j<cols;j++) a[i][j]=sc.nextInt();
        printSpiral(a); sc.close();
    }
}
