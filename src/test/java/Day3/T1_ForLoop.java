package Day3;

import java.util.ArrayList;

public class T1_ForLoop {
    public static void main(String[] args) {

        ArrayList<String> regions = new ArrayList<>();
        //declare array list variable
        regions.add("Bronx");
        regions.add("Queens");
        regions.add("Manhattan");
        regions.add("Brooklyn");

        for (int i=0;i< regions.size();i++){
            System.out.println("City is "+regions.get(i));
        }
    }
}