public class NumerosDivisibles {
    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0 && i % 3 == 0) {
                System.out.println(i + " - Es divisible entre 2 y 3");
            } else {
                System.out.println(i);
            }
        }
    }
}


