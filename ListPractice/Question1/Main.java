package CollectionFramework.ListPractice.Question1;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){

        int sum = 0;
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        for(int i = 0 ; i < numbers.size() ; i++){
            sum += numbers.get(i);
        }
        System.out.println(sum);
    }
}
