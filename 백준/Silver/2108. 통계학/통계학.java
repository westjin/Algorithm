
import java.io.*;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }

        average(arr);
        medium(arr);
        most(arr);
        range(arr);
        System.out.println(sb);

    }

    public static void average(int[] arr) {

        double result = 0;

        for (int num : arr) {
            result += num;
        }

        //첫째 줄에는 산술평균을 출력한다. 소수점 이하 첫째 자리에서 반올림한 값을 출력한다.
        //여기서는 실수 나눗셈과 Math.round()를 활용하면 돼.

        result /= arr.length;

        sb.append(Math.round(result)).append("\n");

    }

    public static void medium(int[] arr) {

        Arrays.sort(arr);
        sb.append(arr[(arr.length - 1) / 2]).append("\n");
    }

    public static void most(int[] arr) {
        HashMap<Integer, Integer> hashMap = new HashMap<>();

        ArrayList<Integer> result = new ArrayList<>();

        for (int num : arr) {
            hashMap.put(num, hashMap.getOrDefault(num, 0) + 1);
        }

        int max = Integer.MIN_VALUE;
        int answer = ' ';

        for (int key : hashMap.keySet()) {


            if (hashMap.get(key) > max) {
                max = hashMap.get(key);
                answer = key;
                result.clear();
                result.add(answer);

            } else if (hashMap.get(key) == max) {
                result.add(key);
            }

        }

        //최대 등장 횟수를 구한 다음, 그 횟수에 해당하는 Key들을 어떻게 관리하면 좋을까?
        if (result.size() >= 2) {
            Collections.sort(result);
            sb.append(result.get(1)).append("\n");
        } else {
            sb.append(result.get(result.size() - 1)).append("\n");
        }



    }

    public static void range(int[] arr) {

        int max = Arrays.stream(arr).max().getAsInt();
        int min = Arrays.stream(arr).min().getAsInt();

        sb.append(max - min).append("\n");
    }




}
