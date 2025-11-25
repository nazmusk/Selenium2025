package ActionItem;

import java.util.ArrayList;

public class ActionItem1_2 {
    public static void main(String[] args) {
        ArrayList<Integer> areaCodes = new ArrayList<>();
        //declare array list int
        areaCodes.add(212);
        areaCodes.add(718);
        areaCodes.add(347);

        ArrayList<String> regions = new ArrayList<>();
        //declare array list variable
        regions.add("Bronx");
        regions.add("Queens");
        regions.add("Manhattan");

        //print statement
        System.out.println("My regions are "+regions.get(0)+" and "+regions.get(2));
        System.out.println("My area codes are "+areaCodes.get(1)+" and "+areaCodes.get(2));
        System.out.println("My region count is "+regions.size());
    }
}
