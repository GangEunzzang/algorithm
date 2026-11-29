import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = toInt(st.nextToken());
        int game = new Game(st.nextToken()).calc();

        Set<String> people = new HashSet<>();
        for (int i = 0; i < N; i++) {
            people.add(br.readLine());
        }

        System.out.println(people.size() / game);


    }

    static int toInt(String s) {
        return Integer.parseInt(s);
    }

    static class Game {
        String value;

        Game(String s ) {
            value = s;
        }

        int calc() {
            switch (value) {
                case "Y" :
                    return 1;
                case "F" :
                    return 2;
                case "O" :
                    return 3;
            }
            throw new IllegalArgumentException();
        }
    }

}

