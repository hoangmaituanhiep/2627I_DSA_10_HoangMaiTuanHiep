package practive;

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

class PH {
    List<Integer> ph;
    PH() {
        ph = new ArrayList<>();
    }
    int parent(int i) {
        return (int) (i-1)/2;
    }
    int leftchild(int i) {
        return i*2+1;
    }
    int rightchild(int i) {
        return i*2+2;
    }
    void shiftup(int i) {
        while (i>0 && ph.get(parent(i)) > ph.get(i)) {
            Collections.swap(ph, parent(i), i);
            i = parent(i);
        }
    }
    void shiftdown(int i, int size) {
        int maxIndex = i;
        int l = leftchild(i);
        if (l<size && ph.get(l)<ph.get(maxIndex)) maxIndex = l;
        int r = rightchild(i);
        if (r<size && ph.get(r)<ph.get(maxIndex)) maxIndex = r;

        if (i!=maxIndex) {
            Collections.swap(ph, maxIndex, i);
            shiftdown(maxIndex, size);
        }
    }
    void add(int e) {
        ph.add(e);
        shiftup(ph.size()-1);
    }
    int getMin() {
        return ph.isEmpty()? -1 : ph.get(0);
    }
    boolean isEmpty() {
        return ph.size() == 0;
    }
    int pop() {
        int n = ph.size();
        if (n==0) return -1;
        int res = ph.get(0);
        ph.set(0, ph.get(n-1));
        ph.remove(n-1);
        shiftdown(0, n-1);
        return res;
    }
    void print() {
        for (int i:ph) System.out.print(i+" ");
        System.out.println();
    }
}

class Result {

    /*
     * Complete the 'cookies' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts following parameters:
     *  1. INTEGER k
     *  2. INTEGER_ARRAY A
     */

    public static int cookies(int k, List<Integer> a) {
        int cnt = 0;
        PH pq = new PH();
        for (int i:a) pq.add(i);
        while (pq.getMin() < k) {
            int least = pq.pop();
            if (pq.isEmpty()) return -1;
            int second = pq.pop();
            int merge = least + second*2;
            pq.add(merge);
            cnt++;
        }
        return cnt;
    }

}

public class ph {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        int n = Integer.parseInt(firstMultipleInput[0]);

        int k = Integer.parseInt(firstMultipleInput[1]);

        List<Integer> A = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        int result = Result.cookies(k, A);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
