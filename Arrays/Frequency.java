package Arrays;

public class Frequency{
    public static void main(String[] args){
        int[] arr ={10,23,45,10,10,45,23,85,96,10};
        int k = 10;
        int count =0;
        for(int i =0;i<arr.length;i++){
            if(k==arr[i]){
                count++;
            }
        }
        System.out.println(count);
    }

}
