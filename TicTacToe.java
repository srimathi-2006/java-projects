package sri;
import java.util.Scanner;
public class TicTacToe {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] b = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };
        char p = 'X';
        int moves = 0;

        while (true) {
            for (int i = 0; i < 3; i++) {
                System.out.println(b[i][0] + "|" + b[i][1] + "|" + b[i][2]);
                if (i < 2) System.out.println("-+-+-");
            }

            System.out.println("Player " + p + " (row col): ");
            int r = sc.nextInt();
            int c = sc.nextInt();

            if (b[r][c] == ' ') {
                b[r][c] = p;
                moves++;
                for (int i = 0; i < 3; i++)
                    if ((b[i][0] == p && b[i][1] == p && b[i][2] == p) ||
                        (b[0][i] == p && b[1][i] == p && b[2][i] == p)) {
                        System.out.println("Player " + p + " wins!");
                        sc.close();
                        return;
                    }

                if ((b[0][0] == p && b[1][1] == p && b[2][2] == p) ||
                    (b[0][2] == p && b[1][1] == p && b[2][0] == p)) {
                    System.out.println("Player " + p + " wins!");
                    sc.close();
                    return;
                }

                if (moves == 9) {
                    System.out.println("Draw!");
                    sc.close();
                    return;
                }

                p = (p == 'X') ? 'O' : 'X';
            } else {
                System.out.println("Cell already filled!");
            }
        }
    }
}
