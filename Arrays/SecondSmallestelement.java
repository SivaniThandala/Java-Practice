package Arrays;

public class SecondSmallestelement{
    public static void main(String[] args){
        int[] a = {10,53,42,75,96,82,45,34};
        int small;
        int nextsmall;
        if(a[0]<a[1]){
            small = a[0];
            nextsmall=a[1];
        }
        else{
            small=a[1];
            nextsmall=a[0];
        }
        for(int i =2;i<a.length;i++){
            if(a[i]<small){
                nextsmall=small;
                small=a[i];
            }
            else if(a[i]<nextsmall && a[i]!=small){
                nextsmall=a[i];
            }
        }
        System.out.println(nextsmall);
    }
}
