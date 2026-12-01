public class Proj5 {
    public static void main(String[] args) {
        outer: for (int i = 1; i <= 5; i++) {
            inner: for (int j = 1; j <= 5; j++) {
                if (i == 1) {
                    break outer;
                }
                System.out.println(j);
            }
            System.out.println();
        }
    }
}