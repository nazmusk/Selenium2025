package Day2;

import java.util.ArrayList;

public class T3_ArrayList {
    public static void main(String[] args) {
        //create array list
        ArrayList<String>countries=new ArrayList<>();
        countries.add("USA");
        countries.add("Canada");
        countries.add("China");
        countries.add("Bangladesh");

        //print out first and third from list
        System.out.println("first value is "+ countries.get(0)+"and the third value is "+countries.get(2));
        countries.add("Mexico");
        System.out.println("My new value is "+countries.get(4));
    }
}
