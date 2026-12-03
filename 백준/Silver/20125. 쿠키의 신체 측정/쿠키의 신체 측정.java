import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {

    static int N;
    static char[][] arr;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        arr = new char[N][];

        int heartRow = -1;
        int heartCol = -1;

        for (int i = 0; i < N; i++) {
            arr[i] = br.readLine().toCharArray();

            // 최초로 등장하는 '*'은 머리
            if (heartRow == -1) {
                for (int j = 0; j < N; j++) {
                    if (arr[i][j] == '*') {
                        heartRow = i + 1;
                        heartCol = j;
                        break;
                    }
                }
            }
        }

        int leftArm = count(heartRow, heartCol, 0, -1);
        int rightArm = count(heartRow, heartCol, 0, 1);
        int waist = count(heartRow, heartCol, 1, 0);

        int waistEnd = heartRow + waist;

        int leftLeg = count(waistEnd, heartCol - 1, 1, 0);
        int rightLeg = count(waistEnd, heartCol + 1, 1, 0);

        System.out.println((heartRow + 1) + " " + (heartCol + 1));
        System.out.println(leftArm + " " + rightArm + " " + waist
                + " " + leftLeg + " " + rightLeg);
    }

    static int count(int row, int col, int dr, int dc) {
        int length = 0;

        row += dr;
        col += dc;

        while (isInRange(row, col) && arr[row][col] == '*') {
            length++;
            row += dr;
            col += dc;
        }

        return length;
    }

    static boolean isInRange(int row, int col) {
        return row >= 0 && row < N && col >= 0 && col < N;
    }
}