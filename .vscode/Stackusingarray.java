import java.util.Arrays;

public class Stackusingarray {
    int[] arr = new int[4];
    int start = -1; 
    int size =0;
    public void push (int n){
        if(size == arr.length){
            System.out.print("array has been got full");
            return;
            
        }
        
        else if(start == -1){
            start++;
            arr[start]=n;
            size++;
}
else {
    start++;
    arr[start] = n;
    size++;
}
    }
    public int pop(){
        if(size  == 0){
            return Integer.MIN_VALUE;
        } else{
            int el = arr[start];
            start--;
            return el;
            
        }
    }
    public int  top(){
        if(size == 0){
            return Integer.MIN_VALUE;

        }else{
            int el = arr[start];
            return el; 
        }
      
    }

    public static void main(String[] args) {
        Stackusingarray a = new Stackusingarray();
        a.push(2);
        a.push(4);
        a.push(5);
        a.push(7);
        a.pop();
        a.top();
        System.out.print(a.top());
        a.pop();
        System.out.print(a.top());

    }


    

  
    
}
