/**
 * Lab 4, Day 2: 3-way quicksort with the shuffle turned off.
 *
 * You don't need to change this file. It uses YOUR QuickSort3Way code and only
 * skips the shuffle, so you can check it against your paper trace.
 */
public class QuickSort3WayNoShuffle extends QuickSort3Way {

    @Override
    public String getName() { return "Quick Sort (3-way, no shuffle)"; }

    @Override
    protected boolean useShuffle() { return false; }
}
