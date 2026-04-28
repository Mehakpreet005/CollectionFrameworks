package CollectionFramework.ListPractice.Question5;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(2);
        numbers.add(3);
        numbers.add(5);

        for(int i = 0 ; i < numbers.size(); i++){
            for(int j = i + 1 ; j < numbers.size() ; j++){
                if(numbers.get(i)==numbers.get(j)){
                    numbers.remove(j);
                }
            }
        }
        System.out.println(numbers);
    }
}
