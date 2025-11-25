package Day5;

public class T3_MultipleConditions {
    public static void main(String[] args) {
        //declare 3 integer variables
        int a = 30;
        int b = 20;
        int c = 10;
        //using multiple conditions, verify when a+bis greater than c, less than c or equal to c
        if (a+b>c){
            System.out.println("a + b is greater than c");
        } else if (a + b < c) {
            System.out.println("a + b is less than c");
        }else {
            System.out.println("a + b is equal to c");
        }
    }
}
