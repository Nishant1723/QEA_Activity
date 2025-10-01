package my_practise;

public class Activity10 {
    public static void main(String[] args) {
        int[] marks = {45, 67, 29, 90, 33};
        int total = 0;
        int count = 0;
        int max = marks[0];
        int min = marks[0];

        for (int i = 0; i < marks.length; i++) {
            total += marks[i];

            if (marks[i] > 35) {
                count++;
            }

            if (marks[i] > max) {
                max = marks[i];
            }

            if (marks[i] < min) {
                min = marks[i];
            }
        }

        int avg = total / marks.length;

        System.out.println("Average: " + avg);
        System.out.println("Students above pass: " + count);
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
    }
}
