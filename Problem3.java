//Problem 3
//Modified odd number series

public class Problem3{
    public static void main(String args[]){
        int a = 6;// input here
        //if the input is even then reduce it by 1
        if(a%2 == 0){
            a= a-1;
        }
        for(int i =0;i<a;i++){
            System.out.println((2*i+1)+ " ");
        }
    }
}