package Matrices;

public class Sumofeachrow{
    public static void main(String[] args){
        int[][] a = {{1,2,3,7},{4,5,1,6},{8,6,7,3}};
        for(int i=0;i<a.length;i++){
            int rowsum =0;
            for(int j=0;j<a[i].length;j++){
                rowsum = rowsum + a[i][j];
            }
            System.out.println("The sum of row "+  (i+1) +" is: "+ rowsum);
        }
        for(int j=0;j<a[0].length;j++){
            int columnsum=0;
            for(int i=0;i<a.length;i++){
                columnsum = columnsum+a[i][j];
            }
            System.out.println("The sum of column "+ (j+1) +" is: "+ columnsum);
        }
    }
}
