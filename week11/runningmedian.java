package week11;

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

class Node implements Comparable<Node>{
    int key;
    int val;
    Node(int key, int val) {
        this.key = key;
        this.val = val;
    }
    int getKey() {return key;}
    int getVal() {return val;}

    @Override
    public int compareTo(Node other) {
        if (this.key != other.key) {
            return Integer.compare(this.key, other.key);
        }
        return Integer.compare(this.val, other.val);
    }
}

class Re {

    /*
     * Complete the 'runningMedian' function below.
     *
     * The function is expected to return a DOUBLE_ARRAY.
     * The function accepts INTEGER_ARRAY a as parameter.
     */

    public static List<Double> runningMedian(List<Integer> a) {
        TreeSet<Node> temp = new TreeSet<>();
        List<Double> res = new ArrayList<>();
        Node mid = null;
        for (int i=0; i<a.size(); i++) {
            Node n = new Node(a.get(i), i);
            temp.add(n);
            int s = temp.size();
            if (s==1) {
                mid = n;
                res.add((double) mid.getKey());
            }
            else if (s%2==0) {
                if (n.compareTo(mid)>0) {
                    mid = temp.higher(mid);
                }
                Node next = temp.lower(mid);
                res.add((mid.getKey()+next.getKey())/2.0);
            }
            else {
                if (n.compareTo(mid) < 0) {
                    mid = temp.lower(mid);
                }
                res.add((double) mid.getKey());
            }
        }
        return res;
    }

}

public class runningmedian {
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

        List<Double> result = Re.runningMedian(a);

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

