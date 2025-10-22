package org.example;

import java.util.Arrays;

public class BubbleSort {
    public void sort(Integer[] a) {
        int n = a.length;
        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                if (a[i] > a[j]) {
                    int swap = a[i];
                    a[i] = a[j];
                    a[j] = swap;
                }
            }
        }
        System.out.println(Arrays.toString(a));
    }
}
