import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = toInt(br.readLine());
        int[] size = new int[6];

        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < 6; i++) {
            size[i] = toInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());

        int T = toInt(st.nextToken());
        int P = toInt(st.nextToken());

        int answerTshirt = 0;

        for (int i : size) {
            int count = ( i + T - 1) / T;
            answerTshirt += count;
        }

        System.out.println(answerTshirt);
        System.out.print(N/P + " ");
        System.out.println(N%P);
    };

    public static int toInt(String a) {
        return Integer.parseInt(a);
    }
}


