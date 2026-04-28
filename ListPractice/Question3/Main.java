package CollectionFramework.ListPractice.Question3;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(11);
        marks.add(22);
        marks.add(33);
        marks.add(44);
        marks.add(55);
        marks.add(66);

        int num = 0;
        for(int i = 0 ; i < marks.size() ; i++){
            int num1 = marks.get(i);
            if(num1%2==0){
                num ++;
            }
        }
        System.out.println(num);
    }
}
