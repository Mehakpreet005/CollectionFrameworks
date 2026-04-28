package CollectionFramework.Example3;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        ArrayList<Integer> marks = new ArrayList<>();
        
        // 1. add() : Used to insert elements

        marks.add(82);
        marks.add(90);
        marks.add(100);
        marks.add(95);

        // 2. set() : Used to update element, it takes index and value.
        marks.set(0, 91);
        System.out.println(marks);

        // 3.get() : used to access element at given index
        System.out.println(marks.get(0));

        // 4.remove() : used to delete element from given index
        marks.remove(3);
        System.out.println(marks);

        // 5.size() : used to access size of the ArrayList, IMPORTANT NOTE:it will count from 1 till last element
        System.out.println(marks.size());

        // 6.contains() : checks whether the element exists or not
        System.out.println(marks.contains(95));

        // 7.isEmpty() : checks if the list is empty or not 
        System.out.println(marks.isEmpty());

        // 8.clear() : removes all elements from the list 
        marks.clear();
        System.out.println(marks);
    }
}
