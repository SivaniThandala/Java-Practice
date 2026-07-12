package Matrices;

public class Matrixaddition{
    public static void main(String[] args){
        int[][] a = {{1,2,3,4},{1,4,5,6},{7,6,8,9}};
        int[][] b = {{1,5,2,3},{4,8,5,6},{7,8,1,9}};

        int[][] c = new int[a.length][a[0].length];
        for(int i=0;i<c.length;i++){
            for(int j=0;j<c[i].length;j++){
                c[i][j] = a[i][j]+b[i][j];
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }
    }
}
