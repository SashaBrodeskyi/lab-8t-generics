package ua.opnu;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // 1. Порожнє значення (наприклад, у користувача немає по-батькові)
        MyOptional<String> middleName = new MyOptional<>();
        System.out.println(middleName); // MyOptional[empty]
        System.out.println("isPresent: " + middleName.isPresent()); // false
        System.out.println("orElse: " + middleName.orElse("немає")); // "немає"

        // 2. Заповнене значення (наприклад, логін користувача)
        MyOptional<String> username = new MyOptional<>("admin");
        System.out.println(username); // MyOptional[value=admin]
        System.out.println("isPresent: " + username.isPresent()); // true
        System.out.println("get(): " + username.get()); // "admin"
        System.out.println("orElse: " + username.orElse("guest")); // "admin"

        // 3. Перевіримо, що get() на порожньому об'єкті кидає помилку
        try {
            String test = middleName.get(); // має кинути IllegalStateException
            System.out.println("unexpected: " + test);
        } catch (IllegalStateException ex) {
            System.out.println("Очікуваний виняток: " + ex.getMessage());
        }

        // 4. Перевіримо, що конструктор не приймає null
        try {
            MyOptional<String> broken = new MyOptional<>(null);
            System.out.println("unexpected: " + broken);
        } catch (IllegalArgumentException ex) {
            System.out.println("Правильно не дозволив null: " + ex.getMessage());
        }


        Printer myPrinter = new Printer();
        Integer[] intArray = {1, 2, 3};
        String[] stringArray = {"Hello", "World"};
        myPrinter.printArray(intArray);
        myPrinter.printArray(stringArray);

        BookData[] books = {
                new BookData("Clean Code", "Robert Martin", 2, 9.0),
                new BookData("Effective Java", "Joshua Bloch", 3, 14.4),
                new BookData("Algorithms", "Robert Sedgewick", 2, 9.0)
        };
        Arrays.sort(books);
        System.out.println(Arrays.toString(books));

        Integer[] evenNumbers = Filter.filter(intArray, number -> number % 2 == 0);
        System.out.println(Arrays.toString(evenNumbers));
        System.out.println("contains 2: " + Contains.contains(intArray, 2));

        GenericTwoTuple<String, Integer> pair = new GenericTwoTuple<>("student", 95);
        GenericThreeTuple<String, Integer, Boolean> triple =
                new GenericThreeTuple<>("student", 95, true);
        System.out.println(pair);
        System.out.println(triple);
    }
}
