import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Complete the 'runningMedian' function below.
     *
     * The function is expected to return a DOUBLE_ARRAY.
     * The function accepts INTEGER_ARRAY a as parameter.
     */

    public static List<Double> runningMedian(List<Integer> a) {
        PriorityQueue<Integer> maxP = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> minP = new PriorityQueue<>();
        List<Double> res = new ArrayList<>();
        for (int i=0; i<a.size(); i++) {
            int num = a.get(i);
            if (!maxP.isEmpty() && num > maxP.peek()) {
                minP.add(num);
            }
            else {
                maxP.add(num);
            }
            if (maxP.size() > minP.size()+1) {
                minP.add(maxP.poll());
            }
            else if (minP.size() > maxP.size()+1) {
                maxP.add(minP.poll());
            }

            double median = 0.0;
            if (maxP.size()==minP.size()) {
                median = (double) (maxP.peek()+minP.peek())/2.0;
            }
            else {
                median = (maxP.size()>minP.size()) ? (double) maxP.peek() : (double) minP.peek();
            }
            res.add(median);
        }
        return res;
    }

}

public class running {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int aCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> a = IntStream.range(0, aCount).mapToObj(i -> {
                    try {
                        return bufferedReader.readLine().replaceAll("\\s+$", "");
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                })
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(toList());

        List<Double> result = Result.runningMedian(a);

        bufferedWriter.write(
                result.stream()
                        .map(Object::toString)
                        .collect(joining("\n"))
                        + "\n"
        );

        bufferedReader.close();
        bufferedWriter.close();
    }
}
