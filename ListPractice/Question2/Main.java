package CollectionFramework.ListPractice.Question2;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){

        int max = 0;

        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(5);
        marks.add(12);
        marks.add(3);
        marks.add(25);
        marks.add(8);

        for(int i = 0 ; i < marks.size() ; i++){
            for(int j = 1 ; j < marks.size() ; j++){
                if(marks.get(j) > marks.get(i)){
                    max = marks.get(j);
                }
                
            }
        }
        System.out.println(max);

    }
}
