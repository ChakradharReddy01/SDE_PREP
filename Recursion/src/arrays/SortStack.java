package arrays;

import java.util.Stack;

public class SortStack {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        int[] arr = new int[]{11,16,-1,10001,10,1,2,3,4,5};
        for (int i = 0; i < arr.length; i++) {
            stack.push(arr[i]);
        }
        sort(stack);
        System.out.println(stack.toString());
    }
    static void sort(Stack<Integer> stack) {
        if (stack.isEmpty()) {
            return;
        }
        int x=stack.pop();
        sort(stack);
        sortStack(stack,x);
    }

    static void sortStack(Stack<Integer> stack,int ele) {
        if(stack.isEmpty() || stack.peek()<ele){
            stack.push(ele);
            return;
        }
        int x = stack.pop();
        sortStack(stack,ele);
        stack.push(x);

    }
}



