package Day3;

public class T2_WhileLoop {
    public static void main(String[] args) {
        String[]countries=new String[]{"USA","Canada","Mexico","bangladesh","China","India"};

        int i=0;
        while (i < countries.length) {
            System.out.println("Country is "+countries[i]);
            i++;
        }
    }
}
