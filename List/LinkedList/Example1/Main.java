package CollectionFramework.List.LinkedList.Example1;

import java.util.LinkedList;

public class Main {
    public static void main(String[] args){
        LinkedList<String> languages = new LinkedList<>();
        
        // methods 

        // 1. Adding new elements
        languages.add("Java");
        languages.add("Python");
        languages.add("C++");

        // 2. adding at first index
        languages.addFirst("First");
        
        // 3. adding at last index
        languages.addLast("Last");

        System.out.println(languages);
        
        // 4. accessing element at first index
        System.out.println(languages.getFirst());

        // 5. accessing element at last index
        System.out.println(languages.getLast());

        // 6. Removing elements from first index
        languages.removeFirst();

        // 7. Removing elements from last index
        languages.removeLast();

        System.out.println(languages);

    }
}
