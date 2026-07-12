package Matrices;

public class Matrix2{
    public static void main(String[] args){
        int[][] a = { {1,4,6},{6,4,3},{0,7,8},{10,5,6}};
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[j].length;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
    }
}
