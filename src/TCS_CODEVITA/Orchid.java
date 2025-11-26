package TCS_CODEVITA;

import java.util.Scanner;

public class Orchid {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input rows for Ashok and Anand
        String ashokRow = sc.next();
        String anandRow = sc.next();

        // Calculate possibilities for Ashok and Anand
        int ashokPossibilities = countPossibilities(ashokRow);
        int anandPossibilities = countPossibilities(anandRow);

        // Determine the winner
        if (ashokPossibilities > anandPossibilities) {
            System.out.println("Ashok");
        } else if (anandPossibilities > ashokPossibilities) {
            System.out.println("Anand");
        } else {
            System.out.println("Draw");
        }
    }

    // Helper function to count possibilities
    private static int countPossibilities(String row) {
        int possibilities = 0;
        int len = row.length();

        for (int i = 0; i < len - 2; i++) {
            // Check if three selected trees form a valid set
            if (row.charAt(i) != row.charAt(i + 1) && row.charAt(i + 1) != row.charAt(i + 2) && row.charAt(i) != row.charAt(i + 2)) {
                possibilities++;
            }
        }

        return possibilities;
    }
}
