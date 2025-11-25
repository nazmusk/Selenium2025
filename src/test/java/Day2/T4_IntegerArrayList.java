package Day2;

import java.util.ArrayList;

public class T4_IntegerArrayList {
    public static void main(String[] args) {
        ArrayList<Integer>areaCode=new ArrayList<>();
        areaCode.add(212);
        areaCode.add(718);
        areaCode.add(917);
        areaCode.add(516);
        System.out.println("First value is "+areaCode.get(0)+" and the last area code is "+areaCode.get(3));
    }
}
