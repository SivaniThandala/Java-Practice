package Matrices;
import java.util.Scanner;
public class Sumofelements{
    public static void main(String[] args){
        int rows;
        int columns;
        int sum=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the rows: ");
        rows = sc.nextInt();
        System.out.println("enter the columns: ");
        columns = sc.nextInt();
        int[][] a = new int[rows][columns];
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                a[i][j]=sc.nextInt();
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[i].length;j++){
                sum = sum+a[i][j];
            }
        }
        System.out.println(sum);
    }
}
