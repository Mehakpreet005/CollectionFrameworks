package CollectionFramework.List.ArrayList.TraversingList.ForEachLoop;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        ArrayList<String> Students = new ArrayList<>();
        
        Students.add("Mehak");
        Students.add("Kristina");
        Students.add("Sefakor");
        Students.add("Sahil");
        Students.add("Alex");

        for(String names : Students){
            System.out.println(names);
        }
    }
}
