package javaprogramming;

public class countofoddnumber {
    public static void main(String[] args) {
        int count = 0;
        // Increment by 2 (1, 3, 5...) to skip even numbers entirely
        for (int i = 1; i <= 100; i += 2) {
            count++;
        }
        System.out.println(count);
    }
}
