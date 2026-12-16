package java.util;

import java.util.concurrent.CountedCompleter;
import java.util.concurrent.RecursiveTask;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class DualPivotQuicksort {
    private static final int DELTA = 6;
    private static final int MAX_BYTE_INDEX = 384;
    private static final int MAX_INSERTION_SORT_SIZE = 44;
    private static final int MAX_MIXED_INSERTION_SORT_SIZE = 65;
    private static final int MAX_RECURSION_DEPTH = 384;
    private static final int MAX_RUN_CAPACITY = 5120;
    private static final int MAX_SHORT_INDEX = 98304;
    private static final int MIN_BYTE_COUNTING_SORT_SIZE = 64;
    private static final int MIN_FIRST_RUNS_FACTOR = 7;
    private static final int MIN_FIRST_RUN_SIZE = 16;
    private static final int MIN_PARALLEL_MERGE_PARTS_SIZE = 4096;
    private static final int MIN_PARALLEL_SORT_SIZE = 4096;
    private static final int MIN_RUN_COUNT = 4;
    private static final int MIN_SHORT_OR_CHAR_COUNTING_SORT_SIZE = 1750;
    private static final int MIN_TRY_MERGE_SIZE = 4096;
    private static final int NUM_BYTE_VALUES = 256;
    private static final int NUM_CHAR_VALUES = 65536;
    private static final int NUM_SHORT_VALUES = 65536;

    private DualPivotQuicksort() {
    }

    private static int getDepth(int parallelism, int size) {
        int depth = 0;
        while (true) {
            int i = parallelism >> 3;
            parallelism = i;
            if (i <= 0) {
                break;
            }
            int i2 = size >> 2;
            size = i2;
            if (i2 <= 0) {
                break;
            }
            depth -= 2;
        }
        return depth;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void sort(int[] a, int parallelism, int low, int high) {
        int size = high - low;
        if (parallelism > 1 && size > 4096) {
            int depth = getDepth(parallelism, size >> 12);
            int[] b = depth == 0 ? null : new int[size];
            new Sorter(null, a, b, low, size, low, depth).invoke();
            return;
        }
        sort((Sorter) null, a, 0, low, high);
    }

    static void sort(Sorter sorter, int[] a, int bits, int low, int high) {
        int e2;
        int bits2 = bits;
        int high2 = high;
        while (true) {
            int end = high2 - 1;
            int size = high2 - low;
            if (size < bits2 + MAX_MIXED_INSERTION_SORT_SIZE && (bits2 & 1) > 0) {
                mixedInsertionSort(a, low, high2 - (((size >> 5) << 3) * 3), high2);
                return;
            }
            if (size < MAX_INSERTION_SORT_SIZE) {
                insertionSort(a, low, high2);
                return;
            }
            if ((bits2 == 0 || (size > 4096 && (bits2 & 1) > 0)) && tryMergeRuns(sorter, a, low, size)) {
                return;
            }
            bits2 += 6;
            if (bits2 > 384) {
                heapSort(a, low, high2);
                return;
            }
            int step = ((size >> 3) * 3) + 3;
            int e1 = low + step;
            int ak = end - step;
            int e3 = (e1 + ak) >>> 1;
            int e22 = (e1 + e3) >>> 1;
            int e4 = (e3 + ak) >>> 1;
            int a3 = a[e3];
            if (a[ak] < a[e22]) {
                int t = a[ak];
                a[ak] = a[e22];
                a[e22] = t;
            }
            int t2 = a[e4];
            if (t2 < a[e1]) {
                int t3 = a[e4];
                a[e4] = a[e1];
                a[e1] = t3;
            }
            int t4 = a[ak];
            if (t4 < a[e4]) {
                int t5 = a[ak];
                a[ak] = a[e4];
                a[e4] = t5;
            }
            int t6 = a[e22];
            if (t6 < a[e1]) {
                int t7 = a[e22];
                a[e22] = a[e1];
                a[e1] = t7;
            }
            int t8 = a[e4];
            if (t8 < a[e22]) {
                int t9 = a[e4];
                a[e4] = a[e22];
                a[e22] = t9;
            }
            int t10 = a[e22];
            if (a3 < t10) {
                if (a3 < a[e1]) {
                    a[e3] = a[e22];
                    a[e22] = a[e1];
                    a[e1] = a3;
                } else {
                    a[e3] = a[e22];
                    a[e22] = a3;
                }
            } else if (a3 > a[e4]) {
                if (a3 > a[ak]) {
                    a[e3] = a[e4];
                    a[e4] = a[ak];
                    a[ak] = a3;
                } else {
                    a[e3] = a[e4];
                    a[e4] = a3;
                }
            }
            int lower = low;
            int upper = end;
            if (a[e1] < a[e22] && a[e22] < a[e3] && a[e3] < a[e4] && a[e4] < a[ak]) {
                int pivot1 = a[e1];
                int pivot2 = a[ak];
                a[e1] = a[lower];
                a[ak] = a[upper];
                while (true) {
                    lower++;
                    int e12 = e1;
                    if (a[lower] >= pivot1) {
                        break;
                    } else {
                        e1 = e12;
                    }
                }
                do {
                    upper--;
                } while (a[upper] > pivot2);
                lower--;
                int k = lower;
                int upper2 = upper + 1;
                int e5 = upper2;
                while (true) {
                    int unused = k;
                    int unused2 = e5 - 1;
                    if (unused2 <= lower) {
                        break;
                    }
                    int e52 = ak;
                    int e53 = a[unused2];
                    if (e53 < pivot1) {
                        while (true) {
                            if (lower >= unused2) {
                                e2 = e22;
                                break;
                            }
                            lower++;
                            e2 = e22;
                            if (a[lower] < pivot1) {
                                e22 = e2;
                            } else {
                                if (a[lower] > pivot2) {
                                    upper2--;
                                    a[unused2] = a[upper2];
                                    a[upper2] = a[lower];
                                } else {
                                    a[unused2] = a[lower];
                                }
                                a[lower] = e53;
                            }
                        }
                    } else {
                        e2 = e22;
                        if (e53 > pivot2) {
                            upper2--;
                            a[unused2] = a[upper2];
                            a[upper2] = e53;
                        }
                    }
                    ak = e52;
                    e22 = e2;
                    e5 = unused2;
                    k = unused;
                }
                int k2 = a[lower];
                a[low] = k2;
                a[lower] = pivot1;
                a[end] = a[upper2];
                a[upper2] = pivot2;
                if (size <= 4096 || sorter == null) {
                    sort(sorter, a, bits2 | 1, lower + 1, upper2);
                    sort(sorter, a, bits2 | 1, upper2 + 1, high2);
                } else {
                    sorter.forkSorter(bits2 | 1, lower + 1, upper2);
                    sorter.forkSorter(bits2 | 1, upper2 + 1, high2);
                }
            } else {
                int pivot = a[e3];
                a[e3] = a[lower];
                int upper3 = upper + 1;
                int k3 = upper3;
                while (true) {
                    k3--;
                    if (k3 <= lower) {
                        break;
                    }
                    int ak2 = a[k3];
                    if (ak2 != pivot) {
                        a[k3] = pivot;
                        if (ak2 < pivot) {
                            do {
                                lower++;
                            } while (a[lower] < pivot);
                            if (a[lower] > pivot) {
                                upper3--;
                                a[upper3] = a[lower];
                            }
                            a[lower] = ak2;
                        } else {
                            upper3--;
                            a[upper3] = ak2;
                        }
                    }
                }
                int k4 = a[lower];
                a[low] = k4;
                a[lower] = pivot;
                if (size <= 4096 || sorter == null) {
                    sort(sorter, a, bits2 | 1, upper3, high2);
                } else {
                    sorter.forkSorter(bits2 | 1, upper3, high2);
                }
            }
            high2 = lower;
        }
    }

    private static void mixedInsertionSort(int[] a, int low, int end, int high) {
        if (end != high) {
            int pin = a[end];
            int p = high;
            while (true) {
                low++;
                if (low >= end) {
                    break;
                }
                int i = low;
                int ai = a[low];
                if (ai < a[i - 1]) {
                    int i2 = i - 1;
                    a[i] = a[i2];
                    while (true) {
                        i2--;
                        if (ai >= a[i2]) {
                            break;
                        } else {
                            a[i2 + 1] = a[i2];
                        }
                    }
                    a[i2 + 1] = ai;
                } else if (p > i && ai > pin) {
                    do {
                        p--;
                    } while (a[p] > pin);
                    if (p > i) {
                        ai = a[p];
                        a[p] = a[i];
                    }
                    while (true) {
                        i--;
                        if (ai >= a[i]) {
                            break;
                        } else {
                            a[i + 1] = a[i];
                        }
                    }
                    a[i + 1] = ai;
                }
            }
            while (low < high) {
                int i3 = low;
                int a1 = a[low];
                int low2 = low + 1;
                int a2 = a[low2];
                if (a1 > a2) {
                    while (true) {
                        i3--;
                        if (a1 >= a[i3]) {
                            break;
                        } else {
                            a[i3 + 2] = a[i3];
                        }
                    }
                    int i4 = i3 + 1;
                    a[i4 + 1] = a1;
                    while (true) {
                        i4--;
                        if (a2 >= a[i4]) {
                            break;
                        } else {
                            a[i4 + 1] = a[i4];
                        }
                    }
                    a[i4 + 1] = a2;
                } else if (a1 < a[i3 - 1]) {
                    while (true) {
                        i3--;
                        if (a2 >= a[i3]) {
                            break;
                        } else {
                            a[i3 + 2] = a[i3];
                        }
                    }
                    int i5 = i3 + 1;
                    a[i5 + 1] = a2;
                    while (true) {
                        i5--;
                        if (a1 >= a[i5]) {
                            break;
                        } else {
                            a[i5 + 1] = a[i5];
                        }
                    }
                    a[i5 + 1] = a1;
                }
                low = low2 + 1;
            }
            return;
        }
        while (true) {
            low++;
            if (low < end) {
                int i6 = low;
                int ai2 = a[low];
                while (true) {
                    i6--;
                    if (ai2 < a[i6]) {
                        a[i6 + 1] = a[i6];
                    }
                }
                a[i6 + 1] = ai2;
            } else {
                return;
            }
        }
    }

    private static void insertionSort(int[] a, int low, int high) {
        int k = low;
        while (true) {
            k++;
            if (k < high) {
                int i = k;
                int ai = a[k];
                if (ai < a[i - 1]) {
                    while (true) {
                        i--;
                        if (i < low || ai >= a[i]) {
                            break;
                        } else {
                            a[i + 1] = a[i];
                        }
                    }
                    a[i + 1] = ai;
                }
            } else {
                return;
            }
        }
    }

    private static void heapSort(int[] a, int low, int high) {
        int k = (low + high) >>> 1;
        while (k > low) {
            k--;
            pushDown(a, k, a[k], low, high);
        }
        while (true) {
            high--;
            if (high > low) {
                int max = a[low];
                pushDown(a, low, a[high], low, high);
                a[high] = max;
            } else {
                return;
            }
        }
    }

    private static void pushDown(int[] a, int p, int value, int low, int high) {
        while (true) {
            int k = ((p << 1) - low) + 2;
            if (k > high) {
                break;
            }
            if (k == high || a[k] < a[k - 1]) {
                k--;
            }
            if (a[k] <= value) {
                break;
            }
            int p2 = k;
            a[p] = a[k];
            p = p2;
        }
        a[p] = value;
    }

    private static boolean tryMergeRuns(Sorter sorter, int[] a, int low, int size) {
        int offset;
        int[] b;
        int[] b2;
        int high = low + size;
        int k = low + 1;
        int[] run = null;
        int count = 1;
        int last = low;
        while (k < high) {
            if (a[k - 1] < a[k]) {
                do {
                    k++;
                    if (k >= high) {
                        break;
                    }
                } while (a[k - 1] <= a[k]);
            } else if (a[k - 1] > a[k]) {
                do {
                    k++;
                    if (k >= high) {
                        break;
                    }
                } while (a[k - 1] >= a[k]);
                int i = last - 1;
                int j = k;
                while (true) {
                    i++;
                    j--;
                    if (i >= j || a[i] <= a[j]) {
                        break;
                    }
                    int ai = a[i];
                    a[i] = a[j];
                    a[j] = ai;
                }
            } else {
                int ak = a[k];
                do {
                    k++;
                    if (k >= high) {
                        break;
                    }
                } while (ak == a[k]);
                if (k < high) {
                    continue;
                }
            }
            if (run == null) {
                if (k == high) {
                    return true;
                }
                if (k - low < 16) {
                    return false;
                }
                int[] run2 = new int[((size >> 10) | 127) & 1023];
                run2[0] = low;
                run = run2;
            } else if (a[last - 1] > a[last]) {
                if (count > ((k - low) >> 7) || (count = count + 1) == MAX_RUN_CAPACITY) {
                    return false;
                }
                if (count == run.length) {
                    run = Arrays.copyOf(run, count << 1);
                }
            }
            last = k;
            run[count] = k;
        }
        if (count > 1) {
            if (sorter == null || (b2 = (int[]) sorter.b) == null) {
                int[] b3 = new int[size];
                offset = low;
                b = b3;
            } else {
                int offset2 = sorter.offset;
                offset = offset2;
                b = b2;
            }
            mergeRuns(a, b, offset, 1, sorter != null, run, 0, count);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int[] mergeRuns(int[] a, int[] b, int offset, int aim, boolean parallel, int[] run, int lo, int hi) {
        int mi;
        int[] a2;
        int[] a1;
        if (hi - lo == 1) {
            if (aim >= 0) {
                return a;
            }
            int i = run[hi];
            int j = i - offset;
            int low = run[lo];
            while (i > low) {
                j--;
                i--;
                b[j] = a[i];
            }
            return b;
        }
        int mi2 = lo;
        int rmi = (run[lo] + run[hi]) >>> 1;
        while (true) {
            mi = mi2 + 1;
            if (run[mi + 1] > rmi) {
                break;
            }
            mi2 = mi;
        }
        if (parallel && hi - lo > 4) {
            RunMerger merger = new RunMerger(a, b, offset, 0, run, mi, hi).forkMe();
            a1 = mergeRuns(a, b, offset, -aim, true, run, lo, mi);
            a2 = (int[]) merger.getDestination();
        } else {
            int[] a12 = mergeRuns(a, b, offset, -aim, false, run, lo, mi);
            a2 = mergeRuns(a, b, offset, 0, false, run, mi, hi);
            a1 = a12;
        }
        int[] dst = a1 == a ? b : a;
        int k = a1 == a ? run[lo] - offset : run[lo];
        int lo1 = a1 == b ? run[lo] - offset : run[lo];
        int hi1 = a1 == b ? run[mi] - offset : run[mi];
        int lo2 = a2 == b ? run[mi] - offset : run[mi];
        int hi2 = a2 == b ? run[hi] - offset : run[hi];
        if (parallel) {
            new Merger(null, dst, k, a1, lo1, hi1, a2, lo2, hi2).invoke();
        } else {
            mergeParts((Merger) null, dst, k, a1, lo1, hi1, a2, lo2, hi2);
        }
        return dst;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void mergeParts(Merger merger, int[] dst, int k, int[] a1, int lo1, int hi1, int[] a2, int lo2, int hi2) {
        int k2;
        int lo12;
        int hi12;
        int lo22;
        int hi22;
        int i;
        if (merger != null && a1 == a2) {
            int lo13 = lo1;
            int hi13 = hi1;
            int lo23 = lo2;
            int hi23 = hi2;
            while (true) {
                if (hi13 - lo13 >= hi23 - lo23) {
                    lo12 = lo13;
                    hi12 = hi13;
                    lo22 = lo23;
                    hi22 = hi23;
                } else {
                    int lo = lo13;
                    int hi = hi13;
                    lo12 = lo23;
                    hi12 = hi23;
                    lo22 = lo;
                    hi22 = hi;
                }
                if (hi12 - lo12 < 4096) {
                    break;
                }
                int mi1 = (lo12 + hi12) >>> 1;
                int key = a1[mi1];
                int mi2 = hi22;
                int loo = lo22;
                int mi22 = mi2;
                while (loo < mi22) {
                    int t = (loo + mi22) >>> 1;
                    if (key > a2[t]) {
                        loo = t + 1;
                    } else {
                        mi22 = t;
                    }
                }
                int d = ((mi22 - lo22) + mi1) - lo12;
                int key2 = hi22;
                merger.forkMerger(dst, k + d, a1, mi1, hi12, a2, mi22, key2);
                hi13 = mi1;
                hi23 = mi22;
                lo13 = lo12;
                lo23 = lo22;
            }
            k2 = k;
        } else {
            k2 = k;
            lo12 = lo1;
            hi12 = hi1;
            lo22 = lo2;
            hi22 = hi2;
        }
        while (lo12 < hi12 && lo22 < hi22) {
            int k3 = k2 + 1;
            if (a1[lo12] < a2[lo22]) {
                i = a1[lo12];
                lo12++;
            } else {
                i = a2[lo22];
                lo22++;
            }
            dst[k2] = i;
            k2 = k3;
        }
        if (dst != a1 || k2 < lo12) {
            while (lo12 < hi12) {
                dst[k2] = a1[lo12];
                k2++;
                lo12++;
            }
        }
        if (dst != a2 || k2 < lo22) {
            while (lo22 < hi22) {
                dst[k2] = a2[lo22];
                k2++;
                lo22++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void sort(long[] a, int parallelism, int low, int high) {
        int size = high - low;
        if (parallelism > 1 && size > 4096) {
            int depth = getDepth(parallelism, size >> 12);
            long[] b = depth == 0 ? null : new long[size];
            new Sorter(null, a, b, low, size, low, depth).invoke();
            return;
        }
        sort((Sorter) null, a, 0, low, high);
    }

    static void sort(Sorter sorter, long[] a, int bits, int low, int high) {
        int lower;
        int bits2 = bits;
        int high2 = high;
        while (true) {
            int end = high2 - 1;
            int size = high2 - low;
            if (size < bits2 + MAX_MIXED_INSERTION_SORT_SIZE && (bits2 & 1) > 0) {
                mixedInsertionSort(a, low, high2 - (((size >> 5) << 3) * 3), high2);
                return;
            }
            if (size < MAX_INSERTION_SORT_SIZE) {
                insertionSort(a, low, high2);
                return;
            }
            if ((bits2 == 0 || (size > 4096 && (bits2 & 1) > 0)) && tryMergeRuns(sorter, a, low, size)) {
                return;
            }
            bits2 += 6;
            if (bits2 > 384) {
                heapSort(a, low, high2);
                return;
            }
            int step = ((size >> 3) * 3) + 3;
            int k = low + step;
            int e5 = end - step;
            int e3 = (k + e5) >>> 1;
            int e2 = (k + e3) >>> 1;
            int e4 = (e3 + e5) >>> 1;
            long a3 = a[e3];
            if (a[e5] < a[e2]) {
                long t = a[e5];
                a[e5] = a[e2];
                a[e2] = t;
            }
            long t2 = a[e4];
            if (t2 < a[k]) {
                long t3 = a[e4];
                a[e4] = a[k];
                a[k] = t3;
            }
            long t4 = a[e5];
            if (t4 < a[e4]) {
                long t5 = a[e5];
                a[e5] = a[e4];
                a[e4] = t5;
            }
            long t6 = a[e2];
            if (t6 < a[k]) {
                long t7 = a[e2];
                a[e2] = a[k];
                a[k] = t7;
            }
            long t8 = a[e4];
            if (t8 < a[e2]) {
                long t9 = a[e4];
                a[e4] = a[e2];
                a[e2] = t9;
            }
            long t10 = a[e2];
            if (a3 < t10) {
                if (a3 < a[k]) {
                    a[e3] = a[e2];
                    a[e2] = a[k];
                    a[k] = a3;
                } else {
                    a[e3] = a[e2];
                    a[e2] = a3;
                }
            } else if (a3 > a[e4]) {
                if (a3 > a[e5]) {
                    a[e3] = a[e4];
                    a[e4] = a[e5];
                    a[e5] = a3;
                } else {
                    a[e3] = a[e4];
                    a[e4] = a3;
                }
            }
            int lower2 = low;
            int upper = end;
            if (a[k] < a[e2] && a[e2] < a[e3] && a[e3] < a[e4] && a[e4] < a[e5]) {
                long pivot1 = a[k];
                long pivot2 = a[e5];
                a[k] = a[lower2];
                a[e5] = a[upper];
                do {
                    lower2++;
                } while (a[lower2] < pivot1);
                do {
                    upper--;
                } while (a[upper] > pivot2);
                int upper2 = upper + 1;
                int k2 = upper2;
                lower = lower2 - 1;
                int upper3 = upper2;
                while (true) {
                    int e1 = k;
                    int e12 = k2 - 1;
                    if (e12 <= lower) {
                        break;
                    }
                    long ak = a[e12];
                    if (ak >= pivot1) {
                        if (ak > pivot2) {
                            upper3--;
                            a[e12] = a[upper3];
                            a[upper3] = ak;
                        }
                        k2 = e12;
                        k = e1;
                    }
                    while (true) {
                        if (lower < e12) {
                            lower++;
                            if (a[lower] >= pivot1) {
                                if (a[lower] > pivot2) {
                                    upper3--;
                                    a[e12] = a[upper3];
                                    a[upper3] = a[lower];
                                } else {
                                    a[e12] = a[lower];
                                }
                                a[lower] = ak;
                            }
                        }
                    }
                    k2 = e12;
                    k = e1;
                }
                a[low] = a[lower];
                a[lower] = pivot1;
                a[end] = a[upper3];
                a[upper3] = pivot2;
                if (size <= 4096 || sorter == null) {
                    sort(sorter, a, bits2 | 1, lower + 1, upper3);
                    sort(sorter, a, bits2 | 1, upper3 + 1, high2);
                } else {
                    sorter.forkSorter(bits2 | 1, lower + 1, upper3);
                    sorter.forkSorter(bits2 | 1, upper3 + 1, high2);
                }
            } else {
                long pivot = a[e3];
                a[e3] = a[lower2];
                int upper4 = upper + 1;
                int k3 = upper4;
                int upper5 = upper4;
                int lower3 = lower2;
                while (true) {
                    k3--;
                    if (k3 <= lower3) {
                        break;
                    }
                    long ak2 = a[k3];
                    if (ak2 != pivot) {
                        a[k3] = pivot;
                        if (ak2 < pivot) {
                            do {
                                lower3++;
                            } while (a[lower3] < pivot);
                            if (a[lower3] > pivot) {
                                upper5--;
                                a[upper5] = a[lower3];
                            }
                            a[lower3] = ak2;
                        } else {
                            upper5--;
                            a[upper5] = ak2;
                        }
                    }
                }
                a[low] = a[lower3];
                a[lower3] = pivot;
                if (size <= 4096 || sorter == null) {
                    sort(sorter, a, bits2 | 1, upper5, high2);
                } else {
                    sorter.forkSorter(bits2 | 1, upper5, high2);
                }
                lower = lower3;
            }
            high2 = lower;
        }
    }

    private static void mixedInsertionSort(long[] a, int low, int end, int high) {
        if (end != high) {
            long pin = a[end];
            int p = high;
            while (true) {
                low++;
                if (low >= end) {
                    break;
                }
                int i = low;
                long ai = a[low];
                if (ai < a[i - 1]) {
                    int i2 = i - 1;
                    a[i] = a[i2];
                    while (true) {
                        i2--;
                        if (ai >= a[i2]) {
                            break;
                        } else {
                            a[i2 + 1] = a[i2];
                        }
                    }
                    a[i2 + 1] = ai;
                } else if (p > i && ai > pin) {
                    do {
                        p--;
                    } while (a[p] > pin);
                    if (p > i) {
                        ai = a[p];
                        a[p] = a[i];
                    }
                    while (true) {
                        i--;
                        if (ai >= a[i]) {
                            break;
                        } else {
                            a[i + 1] = a[i];
                        }
                    }
                    a[i + 1] = ai;
                }
            }
            while (low < high) {
                int i3 = low;
                long a1 = a[low];
                int low2 = low + 1;
                long a2 = a[low2];
                if (a1 > a2) {
                    while (true) {
                        i3--;
                        if (a1 >= a[i3]) {
                            break;
                        } else {
                            a[i3 + 2] = a[i3];
                        }
                    }
                    int i4 = i3 + 1;
                    a[i4 + 1] = a1;
                    while (true) {
                        i4--;
                        if (a2 >= a[i4]) {
                            break;
                        } else {
                            a[i4 + 1] = a[i4];
                        }
                    }
                    a[i4 + 1] = a2;
                } else if (a1 < a[i3 - 1]) {
                    while (true) {
                        i3--;
                        if (a2 >= a[i3]) {
                            break;
                        } else {
                            a[i3 + 2] = a[i3];
                        }
                    }
                    int i5 = i3 + 1;
                    a[i5 + 1] = a2;
                    while (true) {
                        i5--;
                        if (a1 >= a[i5]) {
                            break;
                        } else {
                            a[i5 + 1] = a[i5];
                        }
                    }
                    a[i5 + 1] = a1;
                }
                low = low2 + 1;
            }
            return;
        }
        while (true) {
            low++;
            if (low < end) {
                int i6 = low;
                long ai2 = a[low];
                while (true) {
                    i6--;
                    if (ai2 < a[i6]) {
                        a[i6 + 1] = a[i6];
                    }
                }
                a[i6 + 1] = ai2;
            } else {
                return;
            }
        }
    }

    private static void insertionSort(long[] a, int low, int high) {
        int k = low;
        while (true) {
            k++;
            if (k < high) {
                int i = k;
                long ai = a[k];
                if (ai < a[i - 1]) {
                    while (true) {
                        i--;
                        if (i < low || ai >= a[i]) {
                            break;
                        } else {
                            a[i + 1] = a[i];
                        }
                    }
                    a[i + 1] = ai;
                }
            } else {
                return;
            }
        }
    }

    private static void heapSort(long[] a, int low, int high) {
        int k = (low + high) >>> 1;
        while (k > low) {
            k--;
            pushDown(a, k, a[k], low, high);
        }
        while (true) {
            high--;
            if (high > low) {
                long max = a[low];
                pushDown(a, low, a[high], low, high);
                a[high] = max;
            } else {
                return;
            }
        }
    }

    private static void pushDown(long[] a, int p, long value, int low, int high) {
        while (true) {
            int k = ((p << 1) - low) + 2;
            if (k > high) {
                break;
            }
            if (k == high || a[k] < a[k - 1]) {
                k--;
            }
            if (a[k] <= value) {
                break;
            }
            int p2 = k;
            a[p] = a[k];
            p = p2;
        }
        a[p] = value;
    }

    private static boolean tryMergeRuns(Sorter sorter, long[] a, int low, int size) {
        int offset;
        long[] b;
        long[] b2;
        int high = low + size;
        int k = low + 1;
        int[] run = null;
        int count = 1;
        int last = low;
        while (k < high) {
            if (a[k - 1] < a[k]) {
                do {
                    k++;
                    if (k >= high) {
                        break;
                    }
                } while (a[k - 1] <= a[k]);
            } else if (a[k - 1] > a[k]) {
                do {
                    k++;
                    if (k >= high) {
                        break;
                    }
                } while (a[k - 1] >= a[k]);
                int i = last - 1;
                int j = k;
                while (true) {
                    i++;
                    j--;
                    if (i >= j || a[i] <= a[j]) {
                        break;
                    }
                    long ai = a[i];
                    a[i] = a[j];
                    a[j] = ai;
                }
            } else {
                long ak = a[k];
                do {
                    k++;
                    if (k >= high) {
                        break;
                    }
                } while (ak == a[k]);
                if (k < high) {
                    continue;
                }
            }
            if (run == null) {
                if (k == high) {
                    return true;
                }
                if (k - low < 16) {
                    return false;
                }
                int[] run2 = new int[((size >> 10) | 127) & 1023];
                run2[0] = low;
                run = run2;
            } else if (a[last - 1] > a[last]) {
                if (count > ((k - low) >> 7) || (count = count + 1) == MAX_RUN_CAPACITY) {
                    return false;
                }
                if (count == run.length) {
                    run = Arrays.copyOf(run, count << 1);
                }
            }
            last = k;
            run[count] = k;
        }
        if (count > 1) {
            if (sorter == null || (b2 = (long[]) sorter.b) == null) {
                long[] b3 = new long[size];
                offset = low;
                b = b3;
            } else {
                int offset2 = sorter.offset;
                offset = offset2;
                b = b2;
            }
            mergeRuns(a, b, offset, 1, sorter != null, run, 0, count);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long[] mergeRuns(long[] a, long[] b, int offset, int aim, boolean parallel, int[] run, int lo, int hi) {
        int mi;
        long[] a2;
        long[] a1;
        if (hi - lo == 1) {
            if (aim >= 0) {
                return a;
            }
            int i = run[hi];
            int j = i - offset;
            int low = run[lo];
            while (i > low) {
                j--;
                i--;
                b[j] = a[i];
            }
            return b;
        }
        int mi2 = lo;
        int rmi = (run[lo] + run[hi]) >>> 1;
        while (true) {
            mi = mi2 + 1;
            if (run[mi + 1] > rmi) {
                break;
            }
            mi2 = mi;
        }
        if (parallel && hi - lo > 4) {
            RunMerger merger = new RunMerger(a, b, offset, 0, run, mi, hi).forkMe();
            a1 = mergeRuns(a, b, offset, -aim, true, run, lo, mi);
            a2 = (long[]) merger.getDestination();
        } else {
            long[] a12 = mergeRuns(a, b, offset, -aim, false, run, lo, mi);
            a2 = mergeRuns(a, b, offset, 0, false, run, mi, hi);
            a1 = a12;
        }
        long[] dst = a1 == a ? b : a;
        int k = a1 == a ? run[lo] - offset : run[lo];
        int lo1 = a1 == b ? run[lo] - offset : run[lo];
        int hi1 = a1 == b ? run[mi] - offset : run[mi];
        int lo2 = a2 == b ? run[mi] - offset : run[mi];
        int hi2 = a2 == b ? run[hi] - offset : run[hi];
        if (parallel) {
            new Merger(null, dst, k, a1, lo1, hi1, a2, lo2, hi2).invoke();
        } else {
            mergeParts((Merger) null, dst, k, a1, lo1, hi1, a2, lo2, hi2);
        }
        return dst;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void mergeParts(Merger merger, long[] dst, int k, long[] a1, int lo1, int hi1, long[] a2, int lo2, int hi2) {
        int k2;
        int lo12;
        int hi12;
        int lo22;
        int hi22;
        long j;
        if (merger != null && a1 == a2) {
            int lo13 = lo1;
            int hi13 = hi1;
            int lo23 = lo2;
            int hi23 = hi2;
            while (true) {
                if (hi13 - lo13 >= hi23 - lo23) {
                    lo12 = lo13;
                    hi12 = hi13;
                    lo22 = lo23;
                    hi22 = hi23;
                } else {
                    int lo = lo13;
                    int hi = hi13;
                    lo12 = lo23;
                    hi12 = hi23;
                    lo22 = lo;
                    hi22 = hi;
                }
                if (hi12 - lo12 < 4096) {
                    break;
                }
                int mi1 = (lo12 + hi12) >>> 1;
                long key = a1[mi1];
                int mi2 = hi22;
                int loo = lo22;
                int mi22 = mi2;
                while (loo < mi22) {
                    int t = (loo + mi22) >>> 1;
                    if (key > a2[t]) {
                        loo = t + 1;
                    } else {
                        mi22 = t;
                    }
                }
                int d = ((mi22 - lo22) + mi1) - lo12;
                int i = mi22;
                int mi23 = mi22;
                int mi24 = hi22;
                merger.forkMerger(dst, k + d, a1, mi1, hi12, a2, i, mi24);
                hi13 = mi1;
                hi23 = mi23;
                lo13 = lo12;
                lo23 = lo22;
            }
            k2 = k;
        } else {
            k2 = k;
            lo12 = lo1;
            hi12 = hi1;
            lo22 = lo2;
            hi22 = hi2;
        }
        while (lo12 < hi12 && lo22 < hi22) {
            int k3 = k2 + 1;
            if (a1[lo12] < a2[lo22]) {
                j = a1[lo12];
                lo12++;
            } else {
                j = a2[lo22];
                lo22++;
            }
            dst[k2] = j;
            k2 = k3;
        }
        if (dst != a1 || k2 < lo12) {
            while (lo12 < hi12) {
                dst[k2] = a1[lo12];
                k2++;
                lo12++;
            }
        }
        if (dst != a2 || k2 < lo22) {
            while (lo22 < hi22) {
                dst[k2] = a2[lo22];
                k2++;
                lo22++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void sort(byte[] a, int low, int high) {
        if (high - low > 64) {
            countingSort(a, low, high);
        } else {
            insertionSort(a, low, high);
        }
    }

    private static void insertionSort(byte[] a, int low, int high) {
        int k = low;
        while (true) {
            k++;
            if (k < high) {
                int i = k;
                byte ai = a[k];
                if (ai < a[i - 1]) {
                    while (true) {
                        i--;
                        if (i < low || ai >= a[i]) {
                            break;
                        } else {
                            a[i + 1] = a[i];
                        }
                    }
                    a[i + 1] = ai;
                }
            } else {
                return;
            }
        }
    }

    private static void countingSort(byte[] a, int low, int high) {
        int i;
        int[] count = new int[256];
        int i2 = high;
        while (i2 > low) {
            i2--;
            int i3 = a[i2] & Character.DIRECTIONALITY_UNDEFINED;
            count[i3] = count[i3] + 1;
        }
        int i4 = high - low;
        if (i4 > 256) {
            int i5 = 384;
            while (true) {
                i5--;
                if (i5 > 127) {
                    int value = i5 & 255;
                    int low2 = high - count[value];
                    while (high > low2) {
                        high--;
                        a[high] = (byte) value;
                    }
                } else {
                    return;
                }
            }
        } else {
            int i6 = 384;
            while (high > low) {
                while (true) {
                    i = i6 - 1;
                    if (count[i & 255] != 0) {
                        break;
                    } else {
                        i6 = i;
                    }
                }
                int value2 = i & 255;
                int c = count[value2];
                do {
                    high--;
                    a[high] = (byte) value2;
                    c--;
                } while (c > 0);
                i6 = i;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void sort(char[] a, int low, int high) {
        if (high - low > MIN_SHORT_OR_CHAR_COUNTING_SORT_SIZE) {
            countingSort(a, low, high);
        } else {
            sort(a, 0, low, high);
        }
    }

    static void sort(char[] a, int bits, int low, int high) {
        int e5;
        int bits2 = bits;
        int high2 = high;
        while (true) {
            int end = high2 - 1;
            int size = high2 - low;
            if (size < MAX_INSERTION_SORT_SIZE) {
                insertionSort(a, low, high2);
                return;
            }
            bits2 += 6;
            if (bits2 > 384) {
                countingSort(a, low, high2);
                return;
            }
            int step = ((size >> 3) * 3) + 3;
            int e1 = low + step;
            int e52 = end - step;
            int e3 = (e1 + e52) >>> 1;
            int e2 = (e1 + e3) >>> 1;
            int e4 = (e3 + e52) >>> 1;
            char a3 = a[e3];
            if (a[e52] < a[e2]) {
                char t = a[e52];
                a[e52] = a[e2];
                a[e2] = t;
            }
            char t2 = a[e4];
            if (t2 < a[e1]) {
                char t3 = a[e4];
                a[e4] = a[e1];
                a[e1] = t3;
            }
            char t4 = a[e52];
            if (t4 < a[e4]) {
                char t5 = a[e52];
                a[e52] = a[e4];
                a[e4] = t5;
            }
            char t6 = a[e2];
            if (t6 < a[e1]) {
                char t7 = a[e2];
                a[e2] = a[e1];
                a[e1] = t7;
            }
            char t8 = a[e4];
            if (t8 < a[e2]) {
                char t9 = a[e4];
                a[e4] = a[e2];
                a[e2] = t9;
            }
            char t10 = a[e2];
            if (a3 < t10) {
                if (a3 < a[e1]) {
                    a[e3] = a[e2];
                    a[e2] = a[e1];
                    a[e1] = a3;
                } else {
                    a[e3] = a[e2];
                    a[e2] = a3;
                }
            } else if (a3 > a[e4]) {
                if (a3 > a[e52]) {
                    a[e3] = a[e4];
                    a[e4] = a[e52];
                    a[e52] = a3;
                } else {
                    a[e3] = a[e4];
                    a[e4] = a3;
                }
            }
            int lower = low;
            int upper = end;
            if (a[e1] < a[e2] && a[e2] < a[e3] && a[e3] < a[e4] && a[e4] < a[e52]) {
                char pivot1 = a[e1];
                char pivot2 = a[e52];
                a[e1] = a[lower];
                a[e52] = a[upper];
                while (true) {
                    lower++;
                    int step2 = step;
                    if (a[lower] >= pivot1) {
                        break;
                    } else {
                        step = step2;
                    }
                }
                do {
                    upper--;
                } while (a[upper] > pivot2);
                lower--;
                int k = lower;
                int upper2 = upper + 1;
                int e12 = upper2;
                while (true) {
                    int unused = k;
                    int unused2 = e12 - 1;
                    if (unused2 <= lower) {
                        break;
                    }
                    int e13 = e1;
                    char ak = a[unused2];
                    if (ak < pivot1) {
                        while (true) {
                            if (lower >= unused2) {
                                e5 = e52;
                                break;
                            }
                            lower++;
                            e5 = e52;
                            if (a[lower] < pivot1) {
                                e52 = e5;
                            } else {
                                if (a[lower] <= pivot2) {
                                    a[unused2] = a[lower];
                                } else {
                                    upper2--;
                                    a[unused2] = a[upper2];
                                    a[upper2] = a[lower];
                                }
                                a[lower] = ak;
                            }
                        }
                    } else {
                        e5 = e52;
                        if (ak > pivot2) {
                            upper2--;
                            a[unused2] = a[upper2];
                            a[upper2] = ak;
                        }
                    }
                    e1 = e13;
                    e52 = e5;
                    e12 = unused2;
                    k = unused;
                }
                a[low] = a[lower];
                a[lower] = pivot1;
                a[end] = a[upper2];
                a[upper2] = pivot2;
                sort(a, bits2 | 1, lower + 1, upper2);
                sort(a, bits2 | 1, upper2 + 1, high2);
            } else {
                char pivot = a[e3];
                a[e3] = a[lower];
                int upper3 = upper + 1;
                int k2 = upper3;
                while (true) {
                    k2--;
                    if (k2 <= lower) {
                        break;
                    }
                    char ak2 = a[k2];
                    if (ak2 != pivot) {
                        a[k2] = pivot;
                        if (ak2 < pivot) {
                            do {
                                lower++;
                            } while (a[lower] < pivot);
                            if (a[lower] > pivot) {
                                upper3--;
                                a[upper3] = a[lower];
                            }
                            a[lower] = ak2;
                        } else {
                            upper3--;
                            a[upper3] = ak2;
                        }
                    }
                }
                a[low] = a[lower];
                a[lower] = pivot;
                sort(a, bits2 | 1, upper3, high2);
            }
            high2 = lower;
        }
    }

    private static void insertionSort(char[] a, int low, int high) {
        int k = low;
        while (true) {
            k++;
            if (k < high) {
                int i = k;
                char ai = a[k];
                if (ai < a[i - 1]) {
                    while (true) {
                        i--;
                        if (i < low || ai >= a[i]) {
                            break;
                        } else {
                            a[i + 1] = a[i];
                        }
                    }
                    a[i + 1] = ai;
                }
            } else {
                return;
            }
        }
    }

    private static void countingSort(char[] a, int low, int high) {
        int i;
        int[] count = new int[65536];
        int i2 = high;
        while (i2 > low) {
            i2--;
            char c = a[i2];
            count[c] = count[c] + 1;
        }
        int i3 = high - low;
        if (i3 > 65536) {
            int i4 = 65536;
            while (i4 > 0) {
                i4--;
                int low2 = high - count[i4];
                while (high > low2) {
                    high--;
                    a[high] = (char) i4;
                }
            }
            return;
        }
        int i5 = 65536;
        while (high > low) {
            while (true) {
                i = i5 - 1;
                if (count[i] != 0) {
                    break;
                } else {
                    i5 = i;
                }
            }
            int c2 = count[i];
            do {
                high--;
                a[high] = (char) i;
                c2--;
            } while (c2 > 0);
            i5 = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void sort(short[] a, int low, int high) {
        if (high - low > MIN_SHORT_OR_CHAR_COUNTING_SORT_SIZE) {
            countingSort(a, low, high);
        } else {
            sort(a, 0, low, high);
        }
    }

    static void sort(short[] a, int bits, int low, int high) {
        int e5;
        int bits2 = bits;
        int high2 = high;
        while (true) {
            int end = high2 - 1;
            int size = high2 - low;
            if (size < MAX_INSERTION_SORT_SIZE) {
                insertionSort(a, low, high2);
                return;
            }
            bits2 += 6;
            if (bits2 > 384) {
                countingSort(a, low, high2);
                return;
            }
            int step = ((size >> 3) * 3) + 3;
            int e1 = low + step;
            int e52 = end - step;
            int e3 = (e1 + e52) >>> 1;
            int e2 = (e1 + e3) >>> 1;
            int e4 = (e3 + e52) >>> 1;
            short a3 = a[e3];
            if (a[e52] < a[e2]) {
                short t = a[e52];
                a[e52] = a[e2];
                a[e2] = t;
            }
            short t2 = a[e4];
            if (t2 < a[e1]) {
                short t3 = a[e4];
                a[e4] = a[e1];
                a[e1] = t3;
            }
            short t4 = a[e52];
            if (t4 < a[e4]) {
                short t5 = a[e52];
                a[e52] = a[e4];
                a[e4] = t5;
            }
            short t6 = a[e2];
            if (t6 < a[e1]) {
                short t7 = a[e2];
                a[e2] = a[e1];
                a[e1] = t7;
            }
            short t8 = a[e4];
            if (t8 < a[e2]) {
                short t9 = a[e4];
                a[e4] = a[e2];
                a[e2] = t9;
            }
            short t10 = a[e2];
            if (a3 < t10) {
                if (a3 < a[e1]) {
                    a[e3] = a[e2];
                    a[e2] = a[e1];
                    a[e1] = a3;
                } else {
                    a[e3] = a[e2];
                    a[e2] = a3;
                }
            } else if (a3 > a[e4]) {
                if (a3 > a[e52]) {
                    a[e3] = a[e4];
                    a[e4] = a[e52];
                    a[e52] = a3;
                } else {
                    a[e3] = a[e4];
                    a[e4] = a3;
                }
            }
            int lower = low;
            int upper = end;
            if (a[e1] < a[e2] && a[e2] < a[e3] && a[e3] < a[e4] && a[e4] < a[e52]) {
                short pivot1 = a[e1];
                short pivot2 = a[e52];
                a[e1] = a[lower];
                a[e52] = a[upper];
                while (true) {
                    lower++;
                    int step2 = step;
                    if (a[lower] >= pivot1) {
                        break;
                    } else {
                        step = step2;
                    }
                }
                do {
                    upper--;
                } while (a[upper] > pivot2);
                lower--;
                int k = lower;
                int upper2 = upper + 1;
                int e12 = upper2;
                while (true) {
                    int unused = k;
                    int unused2 = e12 - 1;
                    if (unused2 <= lower) {
                        break;
                    }
                    int e13 = e1;
                    short ak = a[unused2];
                    if (ak < pivot1) {
                        while (true) {
                            if (lower >= unused2) {
                                e5 = e52;
                                break;
                            }
                            lower++;
                            e5 = e52;
                            if (a[lower] < pivot1) {
                                e52 = e5;
                            } else {
                                if (a[lower] <= pivot2) {
                                    a[unused2] = a[lower];
                                } else {
                                    upper2--;
                                    a[unused2] = a[upper2];
                                    a[upper2] = a[lower];
                                }
                                a[lower] = ak;
                            }
                        }
                    } else {
                        e5 = e52;
                        if (ak > pivot2) {
                            upper2--;
                            a[unused2] = a[upper2];
                            a[upper2] = ak;
                        }
                    }
                    e1 = e13;
                    e52 = e5;
                    e12 = unused2;
                    k = unused;
                }
                a[low] = a[lower];
                a[lower] = pivot1;
                a[end] = a[upper2];
                a[upper2] = pivot2;
                sort(a, bits2 | 1, lower + 1, upper2);
                sort(a, bits2 | 1, upper2 + 1, high2);
            } else {
                short pivot = a[e3];
                a[e3] = a[lower];
                int upper3 = upper + 1;
                int k2 = upper3;
                while (true) {
                    k2--;
                    if (k2 <= lower) {
                        break;
                    }
                    short ak2 = a[k2];
                    if (ak2 != pivot) {
                        a[k2] = pivot;
                        if (ak2 < pivot) {
                            do {
                                lower++;
                            } while (a[lower] < pivot);
                            if (a[lower] > pivot) {
                                upper3--;
                                a[upper3] = a[lower];
                            }
                            a[lower] = ak2;
                        } else {
                            upper3--;
                            a[upper3] = ak2;
                        }
                    }
                }
                a[low] = a[lower];
                a[lower] = pivot;
                sort(a, bits2 | 1, upper3, high2);
            }
            high2 = lower;
        }
    }

    private static void insertionSort(short[] a, int low, int high) {
        int k = low;
        while (true) {
            k++;
            if (k < high) {
                int i = k;
                short ai = a[k];
                if (ai < a[i - 1]) {
                    while (true) {
                        i--;
                        if (i < low || ai >= a[i]) {
                            break;
                        } else {
                            a[i + 1] = a[i];
                        }
                    }
                    a[i + 1] = ai;
                }
            } else {
                return;
            }
        }
    }

    private static void countingSort(short[] a, int low, int high) {
        int i;
        int[] count = new int[65536];
        int i2 = high;
        while (i2 > low) {
            i2--;
            int i3 = 65535 & a[i2];
            count[i3] = count[i3] + 1;
        }
        int i4 = high - low;
        if (i4 > 65536) {
            int i5 = MAX_SHORT_INDEX;
            while (true) {
                i5--;
                if (i5 > 32767) {
                    int value = i5 & 65535;
                    int low2 = high - count[value];
                    while (high > low2) {
                        high--;
                        a[high] = (short) value;
                    }
                } else {
                    return;
                }
            }
        } else {
            int i6 = MAX_SHORT_INDEX;
            while (high > low) {
                while (true) {
                    i = i6 - 1;
                    if (count[i & 65535] != 0) {
                        break;
                    } else {
                        i6 = i;
                    }
                }
                int value2 = i & 65535;
                int c = count[value2];
                do {
                    high--;
                    a[high] = (short) value2;
                    c--;
                } while (c > 0);
                i6 = i;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void sort(float[] a, int parallelism, int low, int high) {
        int i;
        int low2 = low;
        int k = high;
        int high2 = high;
        int numNegativeZero = 0;
        while (k > low2) {
            k--;
            float ak = a[k];
            if (ak == 0.0f && Float.floatToRawIntBits(ak) < 0) {
                numNegativeZero++;
                a[k] = 0.0f;
            } else if (ak != ak) {
                high2--;
                a[k] = a[high2];
                a[high2] = ak;
            }
        }
        int size = high2 - low2;
        if (parallelism <= 1 || size <= 4096) {
            i = 1;
            sort((Sorter) null, a, 0, low2, high2);
        } else {
            int depth = getDepth(parallelism, size >> 12);
            float[] b = depth != 0 ? new float[size] : null;
            i = 1;
            new Sorter(null, a, b, low, size, low, depth).invoke();
        }
        int numNegativeZero2 = numNegativeZero + i;
        if (numNegativeZero2 == i) {
            return;
        }
        while (low2 <= high2) {
            int middle = (low2 + high2) >>> i;
            if (a[middle] < 0.0f) {
                low2 = middle + 1;
            } else {
                high2 = middle - 1;
            }
        }
        while (true) {
            numNegativeZero2--;
            if (numNegativeZero2 > 0) {
                high2++;
                a[high2] = -0.0f;
            } else {
                return;
            }
        }
    }

    static void sort(Sorter sorter, float[] a, int bits, int low, int high) {
        int bits2 = bits;
        int high2 = high;
        while (true) {
            int end = high2 - 1;
            int size = high2 - low;
            if (size < bits2 + MAX_MIXED_INSERTION_SORT_SIZE && (bits2 & 1) > 0) {
                mixedInsertionSort(a, low, high2 - (((size >> 5) << 3) * 3), high2);
                return;
            }
            if (size < MAX_INSERTION_SORT_SIZE) {
                insertionSort(a, low, high2);
                return;
            }
            if ((bits2 == 0 || (size > 4096 && (bits2 & 1) > 0)) && tryMergeRuns(sorter, a, low, size)) {
                return;
            }
            bits2 += 6;
            if (bits2 > 384) {
                heapSort(a, low, high2);
                return;
            }
            int k = ((size >> 3) * 3) + 3;
            int e1 = low + k;
            int e5 = end - k;
            int e3 = (e1 + e5) >>> 1;
            int e2 = (e1 + e3) >>> 1;
            int e4 = (e3 + e5) >>> 1;
            float a3 = a[e3];
            if (a[e5] < a[e2]) {
                float t = a[e5];
                a[e5] = a[e2];
                a[e2] = t;
            }
            float t2 = a[e4];
            if (t2 < a[e1]) {
                float t3 = a[e4];
                a[e4] = a[e1];
                a[e1] = t3;
            }
            float t4 = a[e5];
            if (t4 < a[e4]) {
                float t5 = a[e5];
                a[e5] = a[e4];
                a[e4] = t5;
            }
            float t6 = a[e2];
            if (t6 < a[e1]) {
                float t7 = a[e2];
                a[e2] = a[e1];
                a[e1] = t7;
            }
            float t8 = a[e4];
            if (t8 < a[e2]) {
                float t9 = a[e4];
                a[e4] = a[e2];
                a[e2] = t9;
            }
            float t10 = a[e2];
            if (a3 < t10) {
                if (a3 < a[e1]) {
                    a[e3] = a[e2];
                    a[e2] = a[e1];
                    a[e1] = a3;
                } else {
                    a[e3] = a[e2];
                    a[e2] = a3;
                }
            } else if (a3 > a[e4]) {
                if (a3 > a[e5]) {
                    a[e3] = a[e4];
                    a[e4] = a[e5];
                    a[e5] = a3;
                } else {
                    a[e3] = a[e4];
                    a[e4] = a3;
                }
            }
            int lower = low;
            int upper = end;
            if (a[e1] < a[e2] && a[e2] < a[e3] && a[e3] < a[e4] && a[e4] < a[e5]) {
                float pivot1 = a[e1];
                float pivot2 = a[e5];
                a[e1] = a[lower];
                a[e5] = a[upper];
                do {
                    lower++;
                } while (a[lower] < pivot1);
                do {
                    upper--;
                } while (a[upper] > pivot2);
                lower--;
                int upper2 = upper + 1;
                int k2 = upper2;
                int upper3 = upper2;
                while (true) {
                    int step = k;
                    int step2 = k2 - 1;
                    if (step2 <= lower) {
                        break;
                    }
                    float ak = a[step2];
                    if (ak >= pivot1) {
                        if (ak > pivot2) {
                            upper3--;
                            a[step2] = a[upper3];
                            a[upper3] = ak;
                        }
                        k2 = step2;
                        k = step;
                    }
                    while (true) {
                        if (lower < step2) {
                            lower++;
                            if (a[lower] >= pivot1) {
                                if (a[lower] > pivot2) {
                                    upper3--;
                                    a[step2] = a[upper3];
                                    a[upper3] = a[lower];
                                } else {
                                    a[step2] = a[lower];
                                }
                                a[lower] = ak;
                            }
                        }
                    }
                    k2 = step2;
                    k = step;
                }
                a[low] = a[lower];
                a[lower] = pivot1;
                a[end] = a[upper3];
                a[upper3] = pivot2;
                if (size <= 4096 || sorter == null) {
                    sort(sorter, a, bits2 | 1, lower + 1, upper3);
                    sort(sorter, a, bits2 | 1, upper3 + 1, high2);
                } else {
                    sorter.forkSorter(bits2 | 1, lower + 1, upper3);
                    sorter.forkSorter(bits2 | 1, upper3 + 1, high2);
                }
            } else {
                float pivot = a[e3];
                a[e3] = a[lower];
                int upper4 = upper + 1;
                int k3 = upper4;
                int upper5 = upper4;
                while (true) {
                    k3--;
                    if (k3 <= lower) {
                        break;
                    }
                    float ak2 = a[k3];
                    if (ak2 != pivot) {
                        a[k3] = pivot;
                        if (ak2 < pivot) {
                            do {
                                lower++;
                            } while (a[lower] < pivot);
                            if (a[lower] > pivot) {
                                upper5--;
                                a[upper5] = a[lower];
                            }
                            a[lower] = ak2;
                        } else {
                            upper5--;
                            a[upper5] = ak2;
                        }
                    }
                }
                a[low] = a[lower];
                a[lower] = pivot;
                if (size <= 4096 || sorter == null) {
                    sort(sorter, a, bits2 | 1, upper5, high2);
                } else {
                    sorter.forkSorter(bits2 | 1, upper5, high2);
                }
            }
            high2 = lower;
        }
    }

    private static void mixedInsertionSort(float[] a, int low, int end, int high) {
        if (end != high) {
            float pin = a[end];
            int p = high;
            while (true) {
                low++;
                if (low >= end) {
                    break;
                }
                int i = low;
                float ai = a[low];
                if (ai < a[i - 1]) {
                    int i2 = i - 1;
                    a[i] = a[i2];
                    while (true) {
                        i2--;
                        if (ai >= a[i2]) {
                            break;
                        } else {
                            a[i2 + 1] = a[i2];
                        }
                    }
                    a[i2 + 1] = ai;
                } else if (p > i && ai > pin) {
                    do {
                        p--;
                    } while (a[p] > pin);
                    if (p > i) {
                        ai = a[p];
                        a[p] = a[i];
                    }
                    while (true) {
                        i--;
                        if (ai >= a[i]) {
                            break;
                        } else {
                            a[i + 1] = a[i];
                        }
                    }
                    a[i + 1] = ai;
                }
            }
            while (low < high) {
                int i3 = low;
                float a1 = a[low];
                int low2 = low + 1;
                float a2 = a[low2];
                if (a1 > a2) {
                    while (true) {
                        i3--;
                        if (a1 >= a[i3]) {
                            break;
                        } else {
                            a[i3 + 2] = a[i3];
                        }
                    }
                    int i4 = i3 + 1;
                    a[i4 + 1] = a1;
                    while (true) {
                        i4--;
                        if (a2 >= a[i4]) {
                            break;
                        } else {
                            a[i4 + 1] = a[i4];
                        }
                    }
                    a[i4 + 1] = a2;
                } else if (a1 < a[i3 - 1]) {
                    while (true) {
                        i3--;
                        if (a2 >= a[i3]) {
                            break;
                        } else {
                            a[i3 + 2] = a[i3];
                        }
                    }
                    int i5 = i3 + 1;
                    a[i5 + 1] = a2;
                    while (true) {
                        i5--;
                        if (a1 >= a[i5]) {
                            break;
                        } else {
                            a[i5 + 1] = a[i5];
                        }
                    }
                    a[i5 + 1] = a1;
                }
                low = low2 + 1;
            }
            return;
        }
        while (true) {
            low++;
            if (low < end) {
                int i6 = low;
                float ai2 = a[low];
                while (true) {
                    i6--;
                    if (ai2 < a[i6]) {
                        a[i6 + 1] = a[i6];
                    }
                }
                a[i6 + 1] = ai2;
            } else {
                return;
            }
        }
    }

    private static void insertionSort(float[] a, int low, int high) {
        int k = low;
        while (true) {
            k++;
            if (k < high) {
                int i = k;
                float ai = a[k];
                if (ai < a[i - 1]) {
                    while (true) {
                        i--;
                        if (i < low || ai >= a[i]) {
                            break;
                        } else {
                            a[i + 1] = a[i];
                        }
                    }
                    a[i + 1] = ai;
                }
            } else {
                return;
            }
        }
    }

    private static void heapSort(float[] a, int low, int high) {
        int k = (low + high) >>> 1;
        while (k > low) {
            k--;
            pushDown(a, k, a[k], low, high);
        }
        while (true) {
            high--;
            if (high > low) {
                float max = a[low];
                pushDown(a, low, a[high], low, high);
                a[high] = max;
            } else {
                return;
            }
        }
    }

    private static void pushDown(float[] a, int p, float value, int low, int high) {
        while (true) {
            int k = ((p << 1) - low) + 2;
            if (k > high) {
                break;
            }
            if (k == high || a[k] < a[k - 1]) {
                k--;
            }
            if (a[k] <= value) {
                break;
            }
            int p2 = k;
            a[p] = a[k];
            p = p2;
        }
        a[p] = value;
    }

    private static boolean tryMergeRuns(Sorter sorter, float[] a, int low, int size) {
        int offset;
        float[] b;
        float[] b2;
        int high = low + size;
        int k = low + 1;
        int[] run = null;
        int count = 1;
        int last = low;
        while (k < high) {
            if (a[k - 1] < a[k]) {
                do {
                    k++;
                    if (k >= high) {
                        break;
                    }
                } while (a[k - 1] <= a[k]);
            } else if (a[k - 1] > a[k]) {
                do {
                    k++;
                    if (k >= high) {
                        break;
                    }
                } while (a[k - 1] >= a[k]);
                int i = last - 1;
                int j = k;
                while (true) {
                    i++;
                    j--;
                    if (i >= j || a[i] <= a[j]) {
                        break;
                    }
                    float ai = a[i];
                    a[i] = a[j];
                    a[j] = ai;
                }
            } else {
                float ak = a[k];
                do {
                    k++;
                    if (k >= high) {
                        break;
                    }
                } while (ak == a[k]);
                if (k < high) {
                    continue;
                }
            }
            if (run == null) {
                if (k == high) {
                    return true;
                }
                if (k - low < 16) {
                    return false;
                }
                int[] run2 = new int[((size >> 10) | 127) & 1023];
                run2[0] = low;
                run = run2;
            } else if (a[last - 1] > a[last]) {
                if (count > ((k - low) >> 7) || (count = count + 1) == MAX_RUN_CAPACITY) {
                    return false;
                }
                if (count == run.length) {
                    run = Arrays.copyOf(run, count << 1);
                }
            }
            last = k;
            run[count] = k;
        }
        if (count > 1) {
            if (sorter == null || (b2 = (float[]) sorter.b) == null) {
                float[] b3 = new float[size];
                offset = low;
                b = b3;
            } else {
                int offset2 = sorter.offset;
                offset = offset2;
                b = b2;
            }
            mergeRuns(a, b, offset, 1, sorter != null, run, 0, count);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float[] mergeRuns(float[] a, float[] b, int offset, int aim, boolean parallel, int[] run, int lo, int hi) {
        int mi;
        float[] a2;
        float[] a1;
        if (hi - lo == 1) {
            if (aim >= 0) {
                return a;
            }
            int i = run[hi];
            int j = i - offset;
            int low = run[lo];
            while (i > low) {
                j--;
                i--;
                b[j] = a[i];
            }
            return b;
        }
        int mi2 = lo;
        int rmi = (run[lo] + run[hi]) >>> 1;
        while (true) {
            mi = mi2 + 1;
            if (run[mi + 1] > rmi) {
                break;
            }
            mi2 = mi;
        }
        if (parallel && hi - lo > 4) {
            RunMerger merger = new RunMerger(a, b, offset, 0, run, mi, hi).forkMe();
            a1 = mergeRuns(a, b, offset, -aim, true, run, lo, mi);
            a2 = (float[]) merger.getDestination();
        } else {
            float[] a12 = mergeRuns(a, b, offset, -aim, false, run, lo, mi);
            a2 = mergeRuns(a, b, offset, 0, false, run, mi, hi);
            a1 = a12;
        }
        float[] dst = a1 == a ? b : a;
        int k = a1 == a ? run[lo] - offset : run[lo];
        int lo1 = a1 == b ? run[lo] - offset : run[lo];
        int hi1 = a1 == b ? run[mi] - offset : run[mi];
        int lo2 = a2 == b ? run[mi] - offset : run[mi];
        int hi2 = a2 == b ? run[hi] - offset : run[hi];
        if (parallel) {
            new Merger(null, dst, k, a1, lo1, hi1, a2, lo2, hi2).invoke();
        } else {
            mergeParts((Merger) null, dst, k, a1, lo1, hi1, a2, lo2, hi2);
        }
        return dst;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void mergeParts(Merger merger, float[] dst, int k, float[] a1, int lo1, int hi1, float[] a2, int lo2, int hi2) {
        int k2;
        int lo12;
        int hi12;
        int lo22;
        int hi22;
        float f;
        if (merger != null && a1 == a2) {
            int lo13 = lo1;
            int hi13 = hi1;
            int lo23 = lo2;
            int hi23 = hi2;
            while (true) {
                if (hi13 - lo13 >= hi23 - lo23) {
                    lo12 = lo13;
                    hi12 = hi13;
                    lo22 = lo23;
                    hi22 = hi23;
                } else {
                    int lo = lo13;
                    int hi = hi13;
                    lo12 = lo23;
                    hi12 = hi23;
                    lo22 = lo;
                    hi22 = hi;
                }
                if (hi12 - lo12 < 4096) {
                    break;
                }
                int mi1 = (lo12 + hi12) >>> 1;
                float key = a1[mi1];
                int mi2 = hi22;
                int loo = lo22;
                int mi22 = mi2;
                while (loo < mi22) {
                    int t = (loo + mi22) >>> 1;
                    if (key > a2[t]) {
                        loo = t + 1;
                    } else {
                        mi22 = t;
                    }
                }
                int d = ((mi22 - lo22) + mi1) - lo12;
                int i = mi22;
                int mi23 = mi22;
                int mi24 = hi22;
                merger.forkMerger(dst, k + d, a1, mi1, hi12, a2, i, mi24);
                hi13 = mi1;
                hi23 = mi23;
                lo13 = lo12;
                lo23 = lo22;
            }
            k2 = k;
        } else {
            k2 = k;
            lo12 = lo1;
            hi12 = hi1;
            lo22 = lo2;
            hi22 = hi2;
        }
        while (lo12 < hi12 && lo22 < hi22) {
            int k3 = k2 + 1;
            if (a1[lo12] < a2[lo22]) {
                f = a1[lo12];
                lo12++;
            } else {
                f = a2[lo22];
                lo22++;
            }
            dst[k2] = f;
            k2 = k3;
        }
        if (dst != a1 || k2 < lo12) {
            while (lo12 < hi12) {
                dst[k2] = a1[lo12];
                k2++;
                lo12++;
            }
        }
        if (dst != a2 || k2 < lo22) {
            while (lo22 < hi22) {
                dst[k2] = a2[lo22];
                k2++;
                lo22++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void sort(double[] a, int parallelism, int low, int high) {
        int i;
        int low2 = low;
        int k = high;
        int high2 = high;
        int numNegativeZero = 0;
        while (k > low2) {
            k--;
            double ak = a[k];
            if (ak == 0.0d && Double.doubleToRawLongBits(ak) < 0) {
                numNegativeZero++;
                a[k] = 0.0d;
            } else if (ak != ak) {
                high2--;
                a[k] = a[high2];
                a[high2] = ak;
            }
        }
        int size = high2 - low2;
        if (parallelism <= 1 || size <= 4096) {
            i = 1;
            sort((Sorter) null, a, 0, low2, high2);
        } else {
            int depth = getDepth(parallelism, size >> 12);
            double[] b = depth != 0 ? new double[size] : null;
            i = 1;
            new Sorter(null, a, b, low, size, low, depth).invoke();
        }
        int numNegativeZero2 = numNegativeZero + i;
        if (numNegativeZero2 == i) {
            return;
        }
        while (low2 <= high2) {
            int middle = (low2 + high2) >>> i;
            if (a[middle] < 0.0d) {
                low2 = middle + 1;
            } else {
                high2 = middle - 1;
            }
        }
        while (true) {
            numNegativeZero2--;
            if (numNegativeZero2 > 0) {
                high2++;
                a[high2] = -0.0d;
            } else {
                return;
            }
        }
    }

    static void sort(Sorter sorter, double[] a, int bits, int low, int high) {
        int lower;
        int bits2 = bits;
        int high2 = high;
        while (true) {
            int end = high2 - 1;
            int size = high2 - low;
            if (size < bits2 + MAX_MIXED_INSERTION_SORT_SIZE && (bits2 & 1) > 0) {
                mixedInsertionSort(a, low, high2 - (((size >> 5) << 3) * 3), high2);
                return;
            }
            if (size < MAX_INSERTION_SORT_SIZE) {
                insertionSort(a, low, high2);
                return;
            }
            if ((bits2 == 0 || (size > 4096 && (bits2 & 1) > 0)) && tryMergeRuns(sorter, a, low, size)) {
                return;
            }
            bits2 += 6;
            if (bits2 > 384) {
                heapSort(a, low, high2);
                return;
            }
            int step = ((size >> 3) * 3) + 3;
            int k = low + step;
            int e5 = end - step;
            int e3 = (k + e5) >>> 1;
            int e2 = (k + e3) >>> 1;
            int e4 = (e3 + e5) >>> 1;
            double a3 = a[e3];
            if (a[e5] < a[e2]) {
                double t = a[e5];
                a[e5] = a[e2];
                a[e2] = t;
            }
            double t2 = a[e4];
            if (t2 < a[k]) {
                double t3 = a[e4];
                a[e4] = a[k];
                a[k] = t3;
            }
            double t4 = a[e5];
            if (t4 < a[e4]) {
                double t5 = a[e5];
                a[e5] = a[e4];
                a[e4] = t5;
            }
            double t6 = a[e2];
            if (t6 < a[k]) {
                double t7 = a[e2];
                a[e2] = a[k];
                a[k] = t7;
            }
            double t8 = a[e4];
            if (t8 < a[e2]) {
                double t9 = a[e4];
                a[e4] = a[e2];
                a[e2] = t9;
            }
            double t10 = a[e2];
            if (a3 < t10) {
                if (a3 < a[k]) {
                    a[e3] = a[e2];
                    a[e2] = a[k];
                    a[k] = a3;
                } else {
                    a[e3] = a[e2];
                    a[e2] = a3;
                }
            } else if (a3 > a[e4]) {
                if (a3 > a[e5]) {
                    a[e3] = a[e4];
                    a[e4] = a[e5];
                    a[e5] = a3;
                } else {
                    a[e3] = a[e4];
                    a[e4] = a3;
                }
            }
            int lower2 = low;
            int upper = end;
            if (a[k] < a[e2] && a[e2] < a[e3] && a[e3] < a[e4] && a[e4] < a[e5]) {
                double pivot1 = a[k];
                double pivot2 = a[e5];
                a[k] = a[lower2];
                a[e5] = a[upper];
                do {
                    lower2++;
                } while (a[lower2] < pivot1);
                do {
                    upper--;
                } while (a[upper] > pivot2);
                int upper2 = upper + 1;
                int k2 = upper2;
                lower = lower2 - 1;
                int upper3 = upper2;
                while (true) {
                    int e1 = k;
                    int e12 = k2 - 1;
                    if (e12 <= lower) {
                        break;
                    }
                    double ak = a[e12];
                    if (ak >= pivot1) {
                        if (ak > pivot2) {
                            upper3--;
                            a[e12] = a[upper3];
                            a[upper3] = ak;
                        }
                        k2 = e12;
                        k = e1;
                    }
                    while (true) {
                        if (lower < e12) {
                            lower++;
                            if (a[lower] >= pivot1) {
                                if (a[lower] > pivot2) {
                                    upper3--;
                                    a[e12] = a[upper3];
                                    a[upper3] = a[lower];
                                } else {
                                    a[e12] = a[lower];
                                }
                                a[lower] = ak;
                            }
                        }
                    }
                    k2 = e12;
                    k = e1;
                }
                a[low] = a[lower];
                a[lower] = pivot1;
                a[end] = a[upper3];
                a[upper3] = pivot2;
                if (size <= 4096 || sorter == null) {
                    sort(sorter, a, bits2 | 1, lower + 1, upper3);
                    sort(sorter, a, bits2 | 1, upper3 + 1, high2);
                } else {
                    sorter.forkSorter(bits2 | 1, lower + 1, upper3);
                    sorter.forkSorter(bits2 | 1, upper3 + 1, high2);
                }
            } else {
                double pivot = a[e3];
                a[e3] = a[lower2];
                int upper4 = upper + 1;
                int k3 = upper4;
                int upper5 = upper4;
                int lower3 = lower2;
                while (true) {
                    k3--;
                    if (k3 <= lower3) {
                        break;
                    }
                    double ak2 = a[k3];
                    if (ak2 != pivot) {
                        a[k3] = pivot;
                        if (ak2 < pivot) {
                            do {
                                lower3++;
                            } while (a[lower3] < pivot);
                            if (a[lower3] > pivot) {
                                upper5--;
                                a[upper5] = a[lower3];
                            }
                            a[lower3] = ak2;
                        } else {
                            upper5--;
                            a[upper5] = ak2;
                        }
                    }
                }
                a[low] = a[lower3];
                a[lower3] = pivot;
                if (size <= 4096 || sorter == null) {
                    sort(sorter, a, bits2 | 1, upper5, high2);
                } else {
                    sorter.forkSorter(bits2 | 1, upper5, high2);
                }
                lower = lower3;
            }
            high2 = lower;
        }
    }

    private static void mixedInsertionSort(double[] a, int low, int end, int high) {
        if (end != high) {
            double pin = a[end];
            int p = high;
            while (true) {
                low++;
                if (low >= end) {
                    break;
                }
                int i = low;
                double ai = a[low];
                if (ai < a[i - 1]) {
                    int i2 = i - 1;
                    a[i] = a[i2];
                    while (true) {
                        i2--;
                        if (ai >= a[i2]) {
                            break;
                        } else {
                            a[i2 + 1] = a[i2];
                        }
                    }
                    a[i2 + 1] = ai;
                } else if (p > i && ai > pin) {
                    do {
                        p--;
                    } while (a[p] > pin);
                    if (p > i) {
                        ai = a[p];
                        a[p] = a[i];
                    }
                    while (true) {
                        i--;
                        if (ai >= a[i]) {
                            break;
                        } else {
                            a[i + 1] = a[i];
                        }
                    }
                    a[i + 1] = ai;
                }
            }
            while (low < high) {
                int i3 = low;
                double a1 = a[low];
                int low2 = low + 1;
                double a2 = a[low2];
                if (a1 > a2) {
                    while (true) {
                        i3--;
                        if (a1 >= a[i3]) {
                            break;
                        } else {
                            a[i3 + 2] = a[i3];
                        }
                    }
                    int i4 = i3 + 1;
                    a[i4 + 1] = a1;
                    while (true) {
                        i4--;
                        if (a2 >= a[i4]) {
                            break;
                        } else {
                            a[i4 + 1] = a[i4];
                        }
                    }
                    a[i4 + 1] = a2;
                } else if (a1 < a[i3 - 1]) {
                    while (true) {
                        i3--;
                        if (a2 >= a[i3]) {
                            break;
                        } else {
                            a[i3 + 2] = a[i3];
                        }
                    }
                    int i5 = i3 + 1;
                    a[i5 + 1] = a2;
                    while (true) {
                        i5--;
                        if (a1 >= a[i5]) {
                            break;
                        } else {
                            a[i5 + 1] = a[i5];
                        }
                    }
                    a[i5 + 1] = a1;
                }
                low = low2 + 1;
            }
            return;
        }
        while (true) {
            low++;
            if (low < end) {
                int i6 = low;
                double ai2 = a[low];
                while (true) {
                    i6--;
                    if (ai2 < a[i6]) {
                        a[i6 + 1] = a[i6];
                    }
                }
                a[i6 + 1] = ai2;
            } else {
                return;
            }
        }
    }

    private static void insertionSort(double[] a, int low, int high) {
        int k = low;
        while (true) {
            k++;
            if (k < high) {
                int i = k;
                double ai = a[k];
                if (ai < a[i - 1]) {
                    while (true) {
                        i--;
                        if (i < low || ai >= a[i]) {
                            break;
                        } else {
                            a[i + 1] = a[i];
                        }
                    }
                    a[i + 1] = ai;
                }
            } else {
                return;
            }
        }
    }

    private static void heapSort(double[] a, int low, int high) {
        int k = (low + high) >>> 1;
        while (k > low) {
            k--;
            pushDown(a, k, a[k], low, high);
        }
        while (true) {
            high--;
            if (high > low) {
                double max = a[low];
                pushDown(a, low, a[high], low, high);
                a[high] = max;
            } else {
                return;
            }
        }
    }

    private static void pushDown(double[] a, int p, double value, int low, int high) {
        while (true) {
            int k = ((p << 1) - low) + 2;
            if (k > high) {
                break;
            }
            if (k == high || a[k] < a[k - 1]) {
                k--;
            }
            if (a[k] <= value) {
                break;
            }
            int p2 = k;
            a[p] = a[k];
            p = p2;
        }
        a[p] = value;
    }

    private static boolean tryMergeRuns(Sorter sorter, double[] a, int low, int size) {
        int offset;
        double[] b;
        double[] b2;
        int high = low + size;
        int k = low + 1;
        int[] run = null;
        int count = 1;
        int last = low;
        while (k < high) {
            if (a[k - 1] < a[k]) {
                do {
                    k++;
                    if (k >= high) {
                        break;
                    }
                } while (a[k - 1] <= a[k]);
            } else if (a[k - 1] > a[k]) {
                do {
                    k++;
                    if (k >= high) {
                        break;
                    }
                } while (a[k - 1] >= a[k]);
                int i = last - 1;
                int j = k;
                while (true) {
                    i++;
                    j--;
                    if (i >= j || a[i] <= a[j]) {
                        break;
                    }
                    double ai = a[i];
                    a[i] = a[j];
                    a[j] = ai;
                }
            } else {
                double ak = a[k];
                do {
                    k++;
                    if (k >= high) {
                        break;
                    }
                } while (ak == a[k]);
                if (k < high) {
                    continue;
                }
            }
            if (run == null) {
                if (k == high) {
                    return true;
                }
                if (k - low < 16) {
                    return false;
                }
                int[] run2 = new int[((size >> 10) | 127) & 1023];
                run2[0] = low;
                run = run2;
            } else if (a[last - 1] > a[last]) {
                if (count > ((k - low) >> 7) || (count = count + 1) == MAX_RUN_CAPACITY) {
                    return false;
                }
                if (count == run.length) {
                    run = Arrays.copyOf(run, count << 1);
                }
            }
            last = k;
            run[count] = k;
        }
        if (count > 1) {
            if (sorter == null || (b2 = (double[]) sorter.b) == null) {
                double[] b3 = new double[size];
                offset = low;
                b = b3;
            } else {
                int offset2 = sorter.offset;
                offset = offset2;
                b = b2;
            }
            mergeRuns(a, b, offset, 1, sorter != null, run, 0, count);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double[] mergeRuns(double[] a, double[] b, int offset, int aim, boolean parallel, int[] run, int lo, int hi) {
        int mi;
        double[] a2;
        double[] a1;
        if (hi - lo == 1) {
            if (aim >= 0) {
                return a;
            }
            int i = run[hi];
            int j = i - offset;
            int low = run[lo];
            while (i > low) {
                j--;
                i--;
                b[j] = a[i];
            }
            return b;
        }
        int mi2 = lo;
        int rmi = (run[lo] + run[hi]) >>> 1;
        while (true) {
            mi = mi2 + 1;
            if (run[mi + 1] > rmi) {
                break;
            }
            mi2 = mi;
        }
        if (parallel && hi - lo > 4) {
            RunMerger merger = new RunMerger(a, b, offset, 0, run, mi, hi).forkMe();
            a1 = mergeRuns(a, b, offset, -aim, true, run, lo, mi);
            a2 = (double[]) merger.getDestination();
        } else {
            double[] a12 = mergeRuns(a, b, offset, -aim, false, run, lo, mi);
            a2 = mergeRuns(a, b, offset, 0, false, run, mi, hi);
            a1 = a12;
        }
        double[] dst = a1 == a ? b : a;
        int k = a1 == a ? run[lo] - offset : run[lo];
        int lo1 = a1 == b ? run[lo] - offset : run[lo];
        int hi1 = a1 == b ? run[mi] - offset : run[mi];
        int lo2 = a2 == b ? run[mi] - offset : run[mi];
        int hi2 = a2 == b ? run[hi] - offset : run[hi];
        if (parallel) {
            new Merger(null, dst, k, a1, lo1, hi1, a2, lo2, hi2).invoke();
        } else {
            mergeParts((Merger) null, dst, k, a1, lo1, hi1, a2, lo2, hi2);
        }
        return dst;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void mergeParts(Merger merger, double[] dst, int k, double[] a1, int lo1, int hi1, double[] a2, int lo2, int hi2) {
        int k2;
        int lo12;
        int hi12;
        int lo22;
        int hi22;
        double d;
        if (merger != null && a1 == a2) {
            int lo13 = lo1;
            int hi13 = hi1;
            int lo23 = lo2;
            int hi23 = hi2;
            while (true) {
                if (hi13 - lo13 >= hi23 - lo23) {
                    lo12 = lo13;
                    hi12 = hi13;
                    lo22 = lo23;
                    hi22 = hi23;
                } else {
                    int lo = lo13;
                    int hi = hi13;
                    lo12 = lo23;
                    hi12 = hi23;
                    lo22 = lo;
                    hi22 = hi;
                }
                if (hi12 - lo12 < 4096) {
                    break;
                }
                int mi1 = (lo12 + hi12) >>> 1;
                double key = a1[mi1];
                int mi2 = hi22;
                int loo = lo22;
                int mi22 = mi2;
                while (loo < mi22) {
                    int t = (loo + mi22) >>> 1;
                    if (key > a2[t]) {
                        loo = t + 1;
                    } else {
                        mi22 = t;
                    }
                }
                int d2 = ((mi22 - lo22) + mi1) - lo12;
                int i = mi22;
                int mi23 = mi22;
                int mi24 = hi22;
                merger.forkMerger(dst, k + d2, a1, mi1, hi12, a2, i, mi24);
                hi13 = mi1;
                hi23 = mi23;
                lo13 = lo12;
                lo23 = lo22;
            }
            k2 = k;
        } else {
            k2 = k;
            lo12 = lo1;
            hi12 = hi1;
            lo22 = lo2;
            hi22 = hi2;
        }
        while (lo12 < hi12 && lo22 < hi22) {
            int k3 = k2 + 1;
            if (a1[lo12] < a2[lo22]) {
                d = a1[lo12];
                lo12++;
            } else {
                d = a2[lo22];
                lo22++;
            }
            dst[k2] = d;
            k2 = k3;
        }
        if (dst != a1 || k2 < lo12) {
            while (lo12 < hi12) {
                dst[k2] = a1[lo12];
                k2++;
                lo12++;
            }
        }
        if (dst != a2 || k2 < lo22) {
            while (lo22 < hi22) {
                dst[k2] = a2[lo22];
                k2++;
                lo22++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class Sorter extends CountedCompleter<Void> {
        private static final long serialVersionUID = 20180818;
        private final Object a;
        private final Object b;
        private final int depth;
        private final int low;
        private final int offset;
        private final int size;

        private Sorter(CountedCompleter<?> parent, Object a, Object b, int low, int size, int offset, int depth) {
            super(parent);
            this.a = a;
            this.b = b;
            this.low = low;
            this.size = size;
            this.offset = offset;
            this.depth = depth;
        }

        @Override // java.util.concurrent.CountedCompleter
        public final void compute() {
            if (this.depth < 0) {
                setPendingCount(2);
                int half = this.size >> 1;
                new Sorter(this, this.b, this.a, this.low, half, this.offset, this.depth + 1).fork();
                new Sorter(this, this.b, this.a, this.low + half, this.size - half, this.offset, this.depth + 1).compute();
            } else if (this.a instanceof int[]) {
                DualPivotQuicksort.sort(this, (int[]) this.a, this.depth, this.low, this.low + this.size);
            } else if (this.a instanceof long[]) {
                DualPivotQuicksort.sort(this, (long[]) this.a, this.depth, this.low, this.low + this.size);
            } else if (this.a instanceof float[]) {
                DualPivotQuicksort.sort(this, (float[]) this.a, this.depth, this.low, this.low + this.size);
            } else if (this.a instanceof double[]) {
                DualPivotQuicksort.sort(this, (double[]) this.a, this.depth, this.low, this.low + this.size);
            } else {
                throw new IllegalArgumentException("Unknown type of array: " + this.a.getClass().getName());
            }
            tryComplete();
        }

        @Override // java.util.concurrent.CountedCompleter
        public final void onCompletion(CountedCompleter<?> caller) {
            if (this.depth < 0) {
                int mi = this.low + (this.size >> 1);
                boolean src = (this.depth & 1) == 0;
                Object obj = this.a;
                int i = this.low;
                if (!src) {
                    i -= this.offset;
                }
                int i2 = i;
                Object obj2 = this.b;
                int i3 = this.low;
                if (src) {
                    i3 -= this.offset;
                }
                int i4 = i3;
                int i5 = src ? mi - this.offset : mi;
                Object obj3 = this.b;
                int i6 = src ? mi - this.offset : mi;
                int i7 = this.low + this.size;
                if (src) {
                    i7 -= this.offset;
                }
                new Merger(null, obj, i2, obj2, i4, i5, obj3, i6, i7).invoke();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void forkSorter(int depth, int low, int high) {
            addToPendingCount(1);
            Object a = this.a;
            new Sorter(this, a, this.b, low, high - low, this.offset, depth).fork();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class Merger extends CountedCompleter<Void> {
        private static final long serialVersionUID = 20180818;
        private final Object a1;
        private final Object a2;
        private final Object dst;
        private final int hi1;
        private final int hi2;
        private final int k;
        private final int lo1;
        private final int lo2;

        private Merger(CountedCompleter<?> parent, Object dst, int k, Object a1, int lo1, int hi1, Object a2, int lo2, int hi2) {
            super(parent);
            this.dst = dst;
            this.k = k;
            this.a1 = a1;
            this.lo1 = lo1;
            this.hi1 = hi1;
            this.a2 = a2;
            this.lo2 = lo2;
            this.hi2 = hi2;
        }

        @Override // java.util.concurrent.CountedCompleter
        public final void compute() {
            if (this.dst instanceof int[]) {
                DualPivotQuicksort.mergeParts(this, (int[]) this.dst, this.k, (int[]) this.a1, this.lo1, this.hi1, (int[]) this.a2, this.lo2, this.hi2);
            } else if (this.dst instanceof long[]) {
                DualPivotQuicksort.mergeParts(this, (long[]) this.dst, this.k, (long[]) this.a1, this.lo1, this.hi1, (long[]) this.a2, this.lo2, this.hi2);
            } else if (this.dst instanceof float[]) {
                DualPivotQuicksort.mergeParts(this, (float[]) this.dst, this.k, (float[]) this.a1, this.lo1, this.hi1, (float[]) this.a2, this.lo2, this.hi2);
            } else if (this.dst instanceof double[]) {
                DualPivotQuicksort.mergeParts(this, (double[]) this.dst, this.k, (double[]) this.a1, this.lo1, this.hi1, (double[]) this.a2, this.lo2, this.hi2);
            } else {
                throw new IllegalArgumentException("Unknown type of array: " + this.dst.getClass().getName());
            }
            propagateCompletion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void forkMerger(Object dst, int k, Object a1, int lo1, int hi1, Object a2, int lo2, int hi2) {
            addToPendingCount(1);
            new Merger(this, dst, k, a1, lo1, hi1, a2, lo2, hi2).fork();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class RunMerger extends RecursiveTask<Object> {
        private static final long serialVersionUID = 20180818;
        private final Object a;
        private final int aim;
        private final Object b;
        private final int hi;
        private final int lo;
        private final int offset;
        private final int[] run;

        private RunMerger(Object a, Object b, int offset, int aim, int[] run, int lo, int hi) {
            this.a = a;
            this.b = b;
            this.offset = offset;
            this.aim = aim;
            this.run = run;
            this.lo = lo;
            this.hi = hi;
        }

        @Override // java.util.concurrent.RecursiveTask
        protected final Object compute() {
            if (this.a instanceof int[]) {
                return DualPivotQuicksort.mergeRuns((int[]) this.a, (int[]) this.b, this.offset, this.aim, true, this.run, this.lo, this.hi);
            }
            if (this.a instanceof long[]) {
                return DualPivotQuicksort.mergeRuns((long[]) this.a, (long[]) this.b, this.offset, this.aim, true, this.run, this.lo, this.hi);
            }
            if (this.a instanceof float[]) {
                return DualPivotQuicksort.mergeRuns((float[]) this.a, (float[]) this.b, this.offset, this.aim, true, this.run, this.lo, this.hi);
            }
            if (this.a instanceof double[]) {
                return DualPivotQuicksort.mergeRuns((double[]) this.a, (double[]) this.b, this.offset, this.aim, true, this.run, this.lo, this.hi);
            }
            throw new IllegalArgumentException("Unknown type of array: " + this.a.getClass().getName());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public RunMerger forkMe() {
            fork();
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object getDestination() {
            join();
            return getRawResult();
        }
    }
}
