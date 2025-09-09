package org.karasev.tech;


import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        int[] array = {1, 2, 5, 6, 7, 8};
        int targetAmount = 11;

        Set<Integer> checkedNumbers = new HashSet<>();

        for (int num : array) {
            int difference = targetAmount - num;
            if (checkedNumbers.contains(difference)) {
                System.out.printf("Результат: %d + %d = %d%n", difference, num, targetAmount);
                return;
            }
            checkedNumbers.add(num);
        }
        System.out.println("Не было найдено двух чисел, которые суммируют " + targetAmount);
    }
}
