/**
 * Lab 4, Day 1: quicksort with the shuffle turned off.
 *
 * You don't need to change this file. It uses YOUR QuickSort3Way code and only
 * skips the shuffle, so you can check it against your paper trace.
 */
public class QuickSortNoShuffle extends QuickSort {

    @Override
    public String getName() { return "Quick Sort (no shuffle)"; }

    @Override
    protected boolean useShuffle() { return false; }
}
