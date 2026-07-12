package Arrays;

public class Countevenandoddelements{
    public static void main(String[] args){
        int[] a = {10,53,46,2,7,9,1,6,100};
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+ " ");
        }
        System.out.println();
        int evencount=0;
        int oddcount=0;
        for(int j=0;j<a.length;j++){
            if(a[j]%2==0){
                evencount++;
            }
            else{
                oddcount++;
            }
        }
        System.out.println("The odd count is: "+oddcount);
        System.out.print("The even count is: "+evencount);
    }
}
