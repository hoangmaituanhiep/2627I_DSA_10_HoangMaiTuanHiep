package week7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class PH {
    List<Integer> ph;
    PH() {
        ph = new ArrayList<>();
    }
    int left(int i) {return i*2+1;}
    int right(int i) {return i*2+2;}
    int parent(int i) {return (i-1)/2;}
    void shiftUp(int i) {
        while (i!=0 && ph.get(parent(i)) > ph.get(i)) {
            Collections.swap(ph, i, parent(i));
            i = parent(i);
        }
    }
    void shiftDown(int i, int n) {
        int max_int = i;

    }
}

public class b3 {
}
