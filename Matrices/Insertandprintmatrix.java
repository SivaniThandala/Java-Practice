package Matrices;
import java.util.Scanner;
public class Insertandprintmatrix{
    public static void main(String[] args){
        int rows;
        int columns;
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the no of rows: ");
        rows = sc.nextInt();
        System.out.print("Enter the no of columns: ");
        columns = sc.nextInt();
        int a[][] = new int[rows][columns];
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                a[i][j] = sc.nextInt();
            }
        }
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
    }
}
