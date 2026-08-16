package arrays;


public class ReverseArray {
    public static void main(String[] args) {
        int[] arr={9,10,11,12,1,4};
        reverseArrayRecursion(arr,0);
//        System.out.println(Arrays.toString(arr));



    }

    static void reverseArrayRecursion(int[] arr,int i){
        if(i==arr.length){
            return;
        }
//        int x=arr[i];
        reverseArrayRecursion(arr,i+1);
        System.out.print(arr[i]+",");
//        arr[i]=x;




    }
}




