// Java program that counts how many times a specific character appears in a char[] array

public class CharFrequencyCounter {

    public static void main(String[] args) {
        char[] arr = {'a', 'b', 'a', 'c', 'd', 'a', 'e'};
        char target = 'a';

        int count = 0;
        for (char ch : arr) {
            if (ch == target) {
                count++;
            }
        }
        System.out.println("Character '" + target + "' appears " + count + " times in the array.");
    }
}