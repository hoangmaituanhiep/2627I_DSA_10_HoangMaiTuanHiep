package week7;

import java.io.*;
import java.util.*;

public class b2 {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        String A=sc.next();
        int n = A.length();
        boolean ok = true;
        for (int i=0; i<n/2; i++) {
            if (A.charAt(i) != A.charAt(n-i-1)) ok = false;
        }
        if (ok) System.out.println("Yes");
        else System.out.print("No");
    }
}



