public class Operators{
    public static void main(String[] args){

        //Additonal Operators
        int a = 10;
        int b = 20;

        int add = a + b; //addition
        System.out.println(add);

        int sub = a - b; //subtracion
        System.out.println(sub);

        int mul = a * b; //multiplication
        System.out.println(mul);

        int division = a / b; //division
        System.out.println(division);

        int modulus = a % b; //addition
        System.out.println(modulus);

        //Additonal Operators
        int value1 = 10;
        int value2 = 20;

        if(value1 == value2)
            System.out.print("Both are equal");

        if(value1 > value2)
            System.out.print("Value one big");
        
        if(value1 < value2)
            System.out.print("Value2 is big");

        if(value1 <= value2)
            System.out.print("Value1 is lesser/equal to value2");
        
        if(value1 >= value2)
            System.out.print("Value2 is lesser/equal to value1");

        if(value1 != value2)
            System.out.print("Value1 is Not equal to value2");

        //logical operators
        if(value1 == value2 && a==b)
            System.out.println("all are equal");
        if(value1 == value2 || a==b)
            System.out.println("May be all are equal");
        if(value1 == value2)
            System.out.println("all are equal");

        
    }
}