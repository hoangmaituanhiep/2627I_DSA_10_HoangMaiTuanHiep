package practive;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static java.lang.Math.max;
import static java.lang.Math.min;

public class MaxMinDQ {

    static List<Integer> find(int[] arr, int l, int r, int max, int min) {
        if (l==r) {
            return new ArrayList<>(Arrays.asList(arr[l], arr[l]));
        }
        if (r-1==l) {
            return new ArrayList<>(Arrays.asList(arr[l], arr[r]));
        }
        int mid = l + (r-l)/2;
        List<Integer> minA = find(arr, l, mid, max, min);
        List<Integer> maxA = find(arr, mid+1, r, max, min);
        int minRes = min(minA.get(0), maxA.get(0));
        int maxRes = max(minA.get(1), maxA.get(1));
        return new ArrayList<>(Arrays.asList(minRes, maxRes));
    }
    static void main(String[] args) {
        int[] arr = {1,6,2,5,7,3,8,9,3,2,6,8,3,57};
        List<Integer> res = find(arr, 0, arr.length-1, Integer.MIN_VALUE, Integer.MAX_VALUE);
        System.out.println(res.get(0) + " " + res.get(1));
    }
}
