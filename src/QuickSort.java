import java.util.Random;

/**
 * Lab 4: Quicksort
 *
 * The shuffle and the base case are done for you.
 * You write TODOs 1-3 in quickSort, and the whole partition method (TODO 4).
 */
public class QuickSort implements SortAlgorithm {

    private final Random random = new Random();

    @Override
    public String getName() { return "Quick Sort"; }

    // Quick Sort (no shuffle) turns this off. Don't change it here.
    protected boolean useShuffle() { return true; }

    @Override
    public void sort(SortArray arr) {
        if (useShuffle()) {
            shuffle(arr);                          // protects against the worst case
        }
        quickSort(arr, 0, arr.size() - 1);         // sort the whole list
    }

    // DONE FOR YOU: put the list in a random order (Knuth shuffle).
    // Each item swaps with a random item at or after its own spot.
    private void shuffle(SortArray arr) {
        int n = arr.size();
        for (int i = 0; i < n - 1; i++) {
            int r = i + random.nextInt(n - i);     // random spot from i to n - 1
            if (r != i) {
                arr.swap(i, r);
            }
        }
    }

    // Sort the part of the list from lo to hi.
    private void quickSort(SortArray arr, int lo, int hi) {
        if (lo >= hi) return;                      // 0 or 1 item: already sorted (base case)

        // TODO 1: Partition lo..hi and save the pivot's final spot in p.
        //         Replace "lo" below with a call to partition.
        int p = partition(arr, lo, hi);

        arr.mark("lo=" + lo + " p=" + p + " hi=" + hi);   // one trace-table row per partition (keep this)

        // TODO 2: Quicksort the items left of the pivot (lo to p - 1).
        quickSort(arr, lo, p - 1);

        // TODO 3: Quicksort the items right of the pivot (p + 1 to hi).
        quickSort(arr, p + 1, hi);
    }

    // TODO 4: Write partition from scratch, using the two-finger rules from your packet.
    //
    // Partition lo..hi around the pivot, arr[lo]. Afterward, everything left of the
    // pivot is <= it, everything right of it is >= it, and the method returns the
    // pivot's final spot.
    //
    //   - i starts at lo and j starts at hi + 1. Each finger moves one spot, THEN looks.
    //   - i keeps moving right while the item at i is smaller than the pivot: arr.less(i, lo).
    //     It must not go past hi.
    //   - j keeps moving left while the pivot is smaller than the item at j: arr.less(lo, j).
    //     It must not go past lo.
    //   - Both stopped: if they crossed (i >= j), you're done. If not, swap them and keep going.
    //   - At the end, swap the pivot (at lo) with the item at j, and return j.
    //
    // Use only arr.less and arr.swap, so the visualizer counts your work.
    // Both fingers must STOP on an item equal to the pivot (that's what keeps quicksort fast).
    private int partition(SortArray arr, int lo, int hi) {
        int i = lo;
        int j = hi + 1;
        while (true) {
            while (arr.less(++i, lo)) {
                if (i == hi) break;
            }
            while (arr.less(lo, --j)) {
                if (j == lo) break;
            }
            if (i >= j) break;
            arr.swap(i, j);
        }
        arr.swap(lo, j);
        return j;
    }
}
