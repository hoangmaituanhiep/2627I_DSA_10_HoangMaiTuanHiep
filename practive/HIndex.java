package practive;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HIndex {
    static void main(String[] args) throws IOException {
        BufferedReader read = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer inp = new StreamTokenizer(read);
        inp.nextToken(); int n = (int) inp.nval;
        List<Integer> arr = new ArrayList<>();
        for (int i=0; i<n; i++) {
            inp.nextToken(); arr.add((int) inp.nval);
        }
        Collections.sort(arr);
        int max = 0;
        for (int i=n-1; i>=0; i--) {
            int cnt = n-i;
            if (arr.get(i) >= cnt) max = Math.max(max, cnt);
        }
        System.out.println(max);
    }
}
