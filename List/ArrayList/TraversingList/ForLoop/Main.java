package CollectionFramework.List.ArrayList.TraversingList.ForLoop;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        ArrayList<String> Porsche = new ArrayList();
         Porsche.add("Panamera");
         Porsche.add("Carrera");
         Porsche.add("GT3rs");

         
         for(int i = 0; i<Porsche.size(); i++){
            System.out.println(Porsche.get(i));
         }
    }
}
