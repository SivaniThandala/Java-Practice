package Arrays;

public class Countofnumbers{
    public static void main(String[] args){
        int[] q = {10,5,-36,0,-4,1,0,0,-3,-78,0,0,0,3,9};
        int positive=0;
        int negative=0;
        int zero=0;
        for(int i =0;i<q.length;i++){
            if(q[i]==0){
                zero++;
            }
            else if(q[i]<0){
                negative++;
            }
            else{
                positive++;
            }
        }
        System.out.println(positive);
        System.out.println(negative);
        System.out.println(zero);
    }
}
