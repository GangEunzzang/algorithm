import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = toInt(br.readLine());
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = toInt(br.readLine());
        }

        int[] array = Arrays.stream(arr).sorted()
                .toArray();

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < N; i++) {
            sb.append(array[i]).append("\n");
        }

        System.out.println(sb);
    }

    static int toInt(String s) {
        return Integer.parseInt(s);
    }
}