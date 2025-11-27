package h3;

public class H3_main {

    public static void main(String[] args) {
        int[] a = {1,2,3};
        int[] c = {1,3,2};

        System.out.println(compareArraysVal(a, c)); // true
    }

    public static boolean compareArraysVal(int[] a, int[] b) {
        if (a.length != b.length) return false;

        for (int x : a) {
            int countA = 0, countB = 0;

            for (int y : a) if (y == x) countA++;
            for (int y : b) if (y == x) countB++;

            if (countA != countB) return false;
        }

        return true;
    }
}
