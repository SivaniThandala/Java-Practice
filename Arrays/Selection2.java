package Arrays;

public class Selection2 {
    public static void main(String[] args){
        int[] a = {25, 5, 18, 12, 2, 30};
        int temp;
        for(int i=0;i<a.length-1;i++){
            int miniindex=i;
            for(int j=i+1;j<a.length;j++){
                if(a[j]<a[miniindex]){
                    miniindex=j;
                }
            }
            temp=a[i];
            a[i]=a[miniindex];
            a[miniindex]=temp;
        }
        for(int k=0;k<a.length;k++){
            System.out.print(a[k]+" ");
        }
    }
}
