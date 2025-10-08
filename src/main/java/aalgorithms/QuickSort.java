package aalgorithms;

import java.util.Random;

public class QuickSort {

    private static final Random RNG = new Random();

    public static void sort(int[] a) {
        Metrics.reset();
        quicksort(a, 0, a.length - 1);
    }

    private static void quicksort(int[] a, int l, int r) {
        while (l < r) {
            Metrics.enter();

            int pivotIndex = l + RNG.nextInt(r - l + 1);
            swap(a, pivotIndex, r);
            int pivot = a[r];

            int i = l - 1;
            for (int j = l; j < r; j++) {
                Metrics.comparison();
                if (a[j] <= pivot) {
                    i++;
                    swap(a, i, j);
                }
            }
            swap(a, i + 1, r);
            int p = i + 1;

            int leftSize = p - l;
            int rightSize = r - p;
            if (leftSize < rightSize) {
                quicksort(a, l, p - 1);
                l = p + 1;
            } else {
                quicksort(a, p + 1, r);
                r = p - 1;
            }

            Metrics.exit();
        }
    }

    private static void swap(int[] a, int i, int j) {
        if (i != j) {
            int tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
        }
    }
}
