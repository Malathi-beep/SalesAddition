public class SalesAddition {
    public static void main(String[] args) {
        int[] branch1 = {1000, 2000, 3000};
        int[] branch2 = {1500, 2500, 3500};
        int total = 0;
        for (int i = 0; i < branch1.length; i++) {
            total = total + branch1[i] + branch2[i];
        }
        System.out.println("Total Monthly Sales: " + total);
    }
}
