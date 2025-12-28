//Problem 1 
//Calculator using class

class Calculator{
    public void calculate(double a, double b, String operation){
        if(operation.equalsIgnoreCase("add")){
            System.out.println("Result:" + (a+b));
        }
        else if(operation.equalsIgnoreCase("sub")){
            System.out.println("Result:"+(a-b));
        }
        else if(operation.equalsIgnoreCase("mul")){
            System.out.println("Result:"+(a*b));
        }
        else if(operation.equalsIgnoreCase("div")){
            if(b!=0){
            System.out.println("Result:"+(a/b));
        }
        else{
        System.out.println("Division by zero is not allowed");
    }
    }
    else{
        System.out.println("Invalid Operation");
    }
    
    }
}

public class Problem1{
    public static void main(String[] args){
        Calculator calc = new Calculator();
        double a =10;
        double b= 5;
        String operation = "add";// you can put here any operation i.e add, sub, mul, div
        calc.calculate(a,b,operation);
    }
}