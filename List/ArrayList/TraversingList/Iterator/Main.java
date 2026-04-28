package CollectionFramework.List.ArrayList.TraversingList.Iterator;

import java.util.ArrayList;
import java.util.Iterator;

public class Main {
    public static void main(String[] args){
        ArrayList<String> Students = new ArrayList<>();
        Students.add("Mehak"); 
        Students.add("Kristina");

        Iterator<String> it = Students.iterator();

        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}
