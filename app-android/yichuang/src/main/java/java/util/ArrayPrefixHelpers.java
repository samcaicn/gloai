package java.util;

import java.util.concurrent.CountedCompleter;
import java.util.concurrent.ForkJoinPool;
import java.util.function.BinaryOperator;
import java.util.function.DoubleBinaryOperator;
import java.util.function.IntBinaryOperator;
import java.util.function.LongBinaryOperator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
class ArrayPrefixHelpers {
    static final int CUMULATE = 1;
    static final int FINISHED = 4;
    static final int MIN_PARTITION = 16;
    static final int SUMMED = 2;

    private ArrayPrefixHelpers() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class CumulateTask<T> extends CountedCompleter<Void> {
        private static final long serialVersionUID = 5293554502939613543L;
        final T[] array;
        final int fence;
        final BinaryOperator<T> function;
        final int hi;
        T in;
        CumulateTask<T> left;
        final int lo;
        final int origin;
        T out;
        CumulateTask<T> right;
        final int threshold;

        public CumulateTask(CumulateTask<T> parent, BinaryOperator<T> function, T[] array, int lo, int hi) {
            super(parent);
            this.function = function;
            this.array = array;
            this.origin = lo;
            this.lo = lo;
            this.fence = hi;
            this.hi = hi;
            int p = (hi - lo) / (ForkJoinPool.getCommonPoolParallelism() << 3);
            this.threshold = p > 16 ? p : 16;
        }

        CumulateTask(CumulateTask<T> parent, BinaryOperator<T> function, T[] array, int origin, int fence, int threshold, int lo, int hi) {
            super(parent);
            this.function = function;
            this.array = array;
            this.origin = origin;
            this.fence = fence;
            this.threshold = threshold;
            this.lo = lo;
            this.hi = hi;
        }

        @Override // java.util.concurrent.CountedCompleter
        public final void compute() {
            T[] tArr;
            int i;
            int pendingCount;
            int i2;
            T t;
            int i3;
            T t2;
            int i4;
            CumulateTask<T> cumulateTask;
            BinaryOperator<T> binaryOperator = this.function;
            if (binaryOperator == null || (tArr = this.array) == null) {
                throw new NullPointerException();
            }
            int i5 = this.threshold;
            int i6 = this.origin;
            int i7 = this.fence;
            CumulateTask<T> cumulateTask2 = this;
            while (true) {
                int i8 = cumulateTask2.lo;
                if (i8 >= 0 && (i = cumulateTask2.hi) <= tArr.length) {
                    if (i - i8 <= i5) {
                        int i9 = i;
                        do {
                            pendingCount = cumulateTask2.getPendingCount();
                            if ((pendingCount & 4) == 0) {
                                if ((pendingCount & 1) != 0) {
                                    i2 = 4;
                                } else {
                                    i2 = i8 > i6 ? 2 : 6;
                                }
                            } else {
                                return;
                            }
                        } while (!cumulateTask2.compareAndSetPendingCount(pendingCount, pendingCount | i2));
                        if (i2 != 2) {
                            if (i8 == i6) {
                                t2 = tArr[i6];
                                i4 = i6 + 1;
                            } else {
                                t2 = cumulateTask2.in;
                                i4 = i8;
                            }
                            int i10 = i4;
                            while (true) {
                                int i11 = i9;
                                if (i10 >= i11) {
                                    break;
                                }
                                T apply = binaryOperator.apply(t2, tArr[i10]);
                                t2 = apply;
                                tArr[i10] = apply;
                                i10++;
                                i9 = i11;
                            }
                            t = t2;
                        } else if (i9 < i7) {
                            T t3 = tArr[i8];
                            for (int i12 = i8 + 1; i12 < i9; i12++) {
                                t3 = binaryOperator.apply(t3, tArr[i12]);
                            }
                            t = t3;
                        } else {
                            t = cumulateTask2.in;
                        }
                        cumulateTask2.out = t;
                        while (true) {
                            CumulateTask<T> cumulateTask3 = (CumulateTask) cumulateTask2.getCompleter();
                            if (cumulateTask3 == null) {
                                if ((i2 & 4) != 0) {
                                    cumulateTask2.quietlyComplete();
                                    return;
                                }
                                return;
                            }
                            int pendingCount2 = cumulateTask3.getPendingCount();
                            if ((pendingCount2 & i2 & 4) != 0) {
                                cumulateTask2 = cumulateTask3;
                                i3 = i5;
                            } else if ((pendingCount2 & i2 & 2) != 0) {
                                CumulateTask<T> cumulateTask4 = cumulateTask3.left;
                                if (cumulateTask4 != null) {
                                    CumulateTask<T> cumulateTask5 = cumulateTask3.right;
                                    if (cumulateTask5 != null) {
                                        T t4 = cumulateTask4.out;
                                        i3 = i5;
                                        cumulateTask3.out = cumulateTask5.hi == i7 ? t4 : (T) binaryOperator.apply(t4, cumulateTask5.out);
                                    } else {
                                        i3 = i5;
                                    }
                                } else {
                                    i3 = i5;
                                }
                                int i13 = ((pendingCount2 & 1) == 0 && cumulateTask3.lo == i6) ? 1 : 0;
                                int i14 = pendingCount2 | i2 | i13;
                                if (i14 == pendingCount2 || cumulateTask3.compareAndSetPendingCount(pendingCount2, i14)) {
                                    i2 = 2;
                                    cumulateTask2 = cumulateTask3;
                                    if (i13 != 0) {
                                        cumulateTask3.fork();
                                    }
                                }
                            } else {
                                i3 = i5;
                                if (cumulateTask3.compareAndSetPendingCount(pendingCount2, pendingCount2 | i2)) {
                                    return;
                                }
                            }
                            i5 = i3;
                        }
                    } else {
                        CumulateTask<T> cumulateTask6 = cumulateTask2.left;
                        CumulateTask<T> cumulateTask7 = cumulateTask2.right;
                        if (cumulateTask6 == null) {
                            int i15 = (i8 + i) >>> 1;
                            CumulateTask<T> cumulateTask8 = cumulateTask2;
                            CumulateTask<T> cumulateTask9 = new CumulateTask<>(cumulateTask8, binaryOperator, tArr, i6, i7, i5, i15, i);
                            cumulateTask2.right = cumulateTask9;
                            CumulateTask<T> cumulateTask10 = new CumulateTask<>(cumulateTask8, binaryOperator, tArr, i6, i7, i5, i8, i15);
                            cumulateTask2.left = cumulateTask10;
                            cumulateTask2 = cumulateTask10;
                            cumulateTask = cumulateTask9;
                        } else {
                            T t5 = cumulateTask2.in;
                            cumulateTask6.in = t5;
                            CumulateTask<T> cumulateTask11 = null;
                            CumulateTask<T> cumulateTask12 = null;
                            if (cumulateTask7 != null) {
                                T t6 = cumulateTask6.out;
                                cumulateTask7.in = i8 == i6 ? t6 : (T) binaryOperator.apply(t5, t6);
                                while (true) {
                                    int pendingCount3 = cumulateTask7.getPendingCount();
                                    if ((pendingCount3 & 1) == 0) {
                                        if (cumulateTask7.compareAndSetPendingCount(pendingCount3, pendingCount3 | 1)) {
                                            cumulateTask12 = cumulateTask7;
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            }
                            while (true) {
                                int pendingCount4 = cumulateTask6.getPendingCount();
                                if ((pendingCount4 & 1) == 0) {
                                    if (cumulateTask6.compareAndSetPendingCount(pendingCount4, pendingCount4 | 1)) {
                                        if (cumulateTask12 != null) {
                                            cumulateTask11 = cumulateTask12;
                                        }
                                        cumulateTask2 = cumulateTask6;
                                    }
                                } else {
                                    cumulateTask2 = cumulateTask12;
                                    break;
                                }
                            }
                            if (cumulateTask2 != null) {
                                cumulateTask = cumulateTask11;
                            } else {
                                return;
                            }
                        }
                        if (cumulateTask != null) {
                            cumulateTask.fork();
                        }
                    }
                }
                return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class LongCumulateTask extends CountedCompleter<Void> {
        private static final long serialVersionUID = -5074099945909284273L;
        final long[] array;
        final int fence;
        final LongBinaryOperator function;
        final int hi;
        long in;
        LongCumulateTask left;
        final int lo;
        final int origin;
        long out;
        LongCumulateTask right;
        final int threshold;

        public LongCumulateTask(LongCumulateTask parent, LongBinaryOperator function, long[] array, int lo, int hi) {
            super(parent);
            this.function = function;
            this.array = array;
            this.origin = lo;
            this.lo = lo;
            this.fence = hi;
            this.hi = hi;
            int p = (hi - lo) / (ForkJoinPool.getCommonPoolParallelism() << 3);
            this.threshold = p > 16 ? p : 16;
        }

        LongCumulateTask(LongCumulateTask parent, LongBinaryOperator function, long[] array, int origin, int fence, int threshold, int lo, int hi) {
            super(parent);
            this.function = function;
            this.array = array;
            this.origin = origin;
            this.fence = fence;
            this.threshold = threshold;
            this.lo = lo;
            this.hi = hi;
        }

        @Override // java.util.concurrent.CountedCompleter
        public final void compute() {
            long[] a;
            int h;
            int b;
            int i;
            int state;
            int h2;
            long sum;
            int th;
            long sum2;
            int h3;
            long applyAsLong;
            int first;
            LongCumulateTask t;
            LongBinaryOperator fn = this.function;
            if (fn == null || (a = this.array) == null) {
                throw new NullPointerException();
            }
            int th2 = this.threshold;
            int org = this.origin;
            int fnc = this.fence;
            LongCumulateTask t2 = this;
            while (true) {
                int l = t2.lo;
                if (l >= 0 && (h = t2.hi) <= a.length) {
                    if (h - l > th2) {
                        LongCumulateTask lt = t2.left;
                        LongCumulateTask rt = t2.right;
                        if (lt == null) {
                            int mid = (l + h) >>> 1;
                            LongCumulateTask longCumulateTask = t2;
                            LongCumulateTask f = new LongCumulateTask(longCumulateTask, fn, a, org, fnc, th2, mid, h);
                            t2.right = f;
                            LongCumulateTask t3 = new LongCumulateTask(longCumulateTask, fn, a, org, fnc, th2, l, mid);
                            t2.left = t3;
                            t2 = t3;
                            t = f;
                        } else {
                            long pin = t2.in;
                            lt.in = pin;
                            LongCumulateTask f2 = null;
                            LongCumulateTask t4 = null;
                            if (rt != null) {
                                long lout = lt.out;
                                rt.in = l == org ? lout : fn.applyAsLong(pin, lout);
                                while (true) {
                                    int c = rt.getPendingCount();
                                    if ((c & 1) == 0) {
                                        if (rt.compareAndSetPendingCount(c, c | 1)) {
                                            t4 = rt;
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            }
                            while (true) {
                                int c2 = lt.getPendingCount();
                                if ((c2 & 1) == 0) {
                                    if (lt.compareAndSetPendingCount(c2, c2 | 1)) {
                                        if (t4 != null) {
                                            f2 = t4;
                                        }
                                        t2 = lt;
                                    }
                                } else {
                                    t2 = t4;
                                    break;
                                }
                            }
                            if (t2 == null) {
                                return;
                            } else {
                                t = f2;
                            }
                        }
                        if (t != null) {
                            t.fork();
                        }
                    } else {
                        int h4 = h;
                        do {
                            b = t2.getPendingCount();
                            i = 4;
                            if ((b & 4) == 0) {
                                if ((b & 1) != 0) {
                                    state = 4;
                                } else {
                                    state = l > org ? 2 : 6;
                                }
                            } else {
                                return;
                            }
                        } while (!t2.compareAndSetPendingCount(b, b | state));
                        if (state != 2) {
                            if (l == org) {
                                sum = a[org];
                                first = org + 1;
                            } else {
                                sum = t2.in;
                                first = l;
                            }
                            int i2 = first;
                            while (true) {
                                h2 = h4;
                                if (i2 >= h2) {
                                    break;
                                }
                                long applyAsLong2 = fn.applyAsLong(sum, a[i2]);
                                sum = applyAsLong2;
                                a[i2] = applyAsLong2;
                                i2++;
                                h4 = h2;
                            }
                        } else {
                            h2 = h4;
                            if (h2 < fnc) {
                                long sum3 = a[l];
                                sum = sum3;
                                for (int i3 = l + 1; i3 < h2; i3++) {
                                    sum = fn.applyAsLong(sum, a[i3]);
                                }
                            } else {
                                sum = t2.in;
                            }
                        }
                        t2.out = sum;
                        while (true) {
                            LongCumulateTask par = (LongCumulateTask) t2.getCompleter();
                            if (par == null) {
                                if ((state & 4) != 0) {
                                    t2.quietlyComplete();
                                    return;
                                }
                                return;
                            }
                            int b2 = par.getPendingCount();
                            if ((b2 & state & i) != 0) {
                                th = th2;
                                t2 = par;
                                sum2 = sum;
                                h3 = h2;
                            } else if ((b2 & state & 2) != 0) {
                                LongCumulateTask lt2 = par.left;
                                if (lt2 != null) {
                                    LongCumulateTask rt2 = par.right;
                                    if (rt2 == null) {
                                        sum2 = sum;
                                        h3 = h2;
                                        th = th2;
                                    } else {
                                        h3 = h2;
                                        long lout2 = lt2.out;
                                        th = th2;
                                        if (rt2.hi == fnc) {
                                            sum2 = sum;
                                            applyAsLong = lout2;
                                        } else {
                                            sum2 = sum;
                                            applyAsLong = fn.applyAsLong(lout2, rt2.out);
                                        }
                                        par.out = applyAsLong;
                                    }
                                } else {
                                    th = th2;
                                    sum2 = sum;
                                    h3 = h2;
                                }
                                int refork = ((b2 & 1) == 0 && par.lo == org) ? 1 : 0;
                                int nextState = b2 | state | refork;
                                if (nextState == b2 || par.compareAndSetPendingCount(b2, nextState)) {
                                    state = 2;
                                    t2 = par;
                                    if (refork != 0) {
                                        par.fork();
                                    }
                                }
                            } else {
                                th = th2;
                                sum2 = sum;
                                h3 = h2;
                                if (par.compareAndSetPendingCount(b2, b2 | state)) {
                                    return;
                                }
                            }
                            th2 = th;
                            h2 = h3;
                            sum = sum2;
                            i = 4;
                        }
                    }
                }
                return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class DoubleCumulateTask extends CountedCompleter<Void> {
        private static final long serialVersionUID = -586947823794232033L;
        final double[] array;
        final int fence;
        final DoubleBinaryOperator function;
        final int hi;
        double in;
        DoubleCumulateTask left;
        final int lo;
        final int origin;
        double out;
        DoubleCumulateTask right;
        final int threshold;

        public DoubleCumulateTask(DoubleCumulateTask parent, DoubleBinaryOperator function, double[] array, int lo, int hi) {
            super(parent);
            this.function = function;
            this.array = array;
            this.origin = lo;
            this.lo = lo;
            this.fence = hi;
            this.hi = hi;
            int p = (hi - lo) / (ForkJoinPool.getCommonPoolParallelism() << 3);
            this.threshold = p > 16 ? p : 16;
        }

        DoubleCumulateTask(DoubleCumulateTask parent, DoubleBinaryOperator function, double[] array, int origin, int fence, int threshold, int lo, int hi) {
            super(parent);
            this.function = function;
            this.array = array;
            this.origin = origin;
            this.fence = fence;
            this.threshold = threshold;
            this.lo = lo;
            this.hi = hi;
        }

        @Override // java.util.concurrent.CountedCompleter
        public final void compute() {
            double[] a;
            int h;
            int b;
            int i;
            int state;
            int h2;
            double sum;
            int th;
            double sum2;
            int h3;
            double applyAsDouble;
            int first;
            DoubleCumulateTask t;
            DoubleBinaryOperator fn = this.function;
            if (fn == null || (a = this.array) == null) {
                throw new NullPointerException();
            }
            int th2 = this.threshold;
            int org = this.origin;
            int fnc = this.fence;
            DoubleCumulateTask t2 = this;
            while (true) {
                int l = t2.lo;
                if (l >= 0 && (h = t2.hi) <= a.length) {
                    if (h - l > th2) {
                        DoubleCumulateTask lt = t2.left;
                        DoubleCumulateTask rt = t2.right;
                        if (lt == null) {
                            int mid = (l + h) >>> 1;
                            DoubleCumulateTask doubleCumulateTask = t2;
                            DoubleCumulateTask f = new DoubleCumulateTask(doubleCumulateTask, fn, a, org, fnc, th2, mid, h);
                            t2.right = f;
                            DoubleCumulateTask t3 = new DoubleCumulateTask(doubleCumulateTask, fn, a, org, fnc, th2, l, mid);
                            t2.left = t3;
                            t2 = t3;
                            t = f;
                        } else {
                            double pin = t2.in;
                            lt.in = pin;
                            DoubleCumulateTask f2 = null;
                            DoubleCumulateTask t4 = null;
                            if (rt != null) {
                                double lout = lt.out;
                                rt.in = l == org ? lout : fn.applyAsDouble(pin, lout);
                                while (true) {
                                    int c = rt.getPendingCount();
                                    if ((c & 1) == 0) {
                                        if (rt.compareAndSetPendingCount(c, c | 1)) {
                                            t4 = rt;
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            }
                            while (true) {
                                int c2 = lt.getPendingCount();
                                if ((c2 & 1) == 0) {
                                    if (lt.compareAndSetPendingCount(c2, c2 | 1)) {
                                        if (t4 != null) {
                                            f2 = t4;
                                        }
                                        t2 = lt;
                                    }
                                } else {
                                    t2 = t4;
                                    break;
                                }
                            }
                            if (t2 == null) {
                                return;
                            } else {
                                t = f2;
                            }
                        }
                        if (t != null) {
                            t.fork();
                        }
                    } else {
                        int h4 = h;
                        do {
                            b = t2.getPendingCount();
                            i = 4;
                            if ((b & 4) == 0) {
                                if ((b & 1) != 0) {
                                    state = 4;
                                } else {
                                    state = l > org ? 2 : 6;
                                }
                            } else {
                                return;
                            }
                        } while (!t2.compareAndSetPendingCount(b, b | state));
                        if (state != 2) {
                            if (l == org) {
                                sum = a[org];
                                first = org + 1;
                            } else {
                                sum = t2.in;
                                first = l;
                            }
                            int i2 = first;
                            while (true) {
                                h2 = h4;
                                if (i2 >= h2) {
                                    break;
                                }
                                double applyAsDouble2 = fn.applyAsDouble(sum, a[i2]);
                                sum = applyAsDouble2;
                                a[i2] = applyAsDouble2;
                                i2++;
                                h4 = h2;
                            }
                        } else {
                            h2 = h4;
                            if (h2 < fnc) {
                                double sum3 = a[l];
                                sum = sum3;
                                for (int i3 = l + 1; i3 < h2; i3++) {
                                    sum = fn.applyAsDouble(sum, a[i3]);
                                }
                            } else {
                                sum = t2.in;
                            }
                        }
                        t2.out = sum;
                        while (true) {
                            DoubleCumulateTask par = (DoubleCumulateTask) t2.getCompleter();
                            if (par == null) {
                                if ((state & 4) != 0) {
                                    t2.quietlyComplete();
                                    return;
                                }
                                return;
                            }
                            int b2 = par.getPendingCount();
                            if ((b2 & state & i) != 0) {
                                th = th2;
                                t2 = par;
                                sum2 = sum;
                                h3 = h2;
                            } else if ((b2 & state & 2) != 0) {
                                DoubleCumulateTask lt2 = par.left;
                                if (lt2 != null) {
                                    DoubleCumulateTask rt2 = par.right;
                                    if (rt2 == null) {
                                        sum2 = sum;
                                        h3 = h2;
                                        th = th2;
                                    } else {
                                        h3 = h2;
                                        double lout2 = lt2.out;
                                        th = th2;
                                        if (rt2.hi == fnc) {
                                            sum2 = sum;
                                            applyAsDouble = lout2;
                                        } else {
                                            sum2 = sum;
                                            applyAsDouble = fn.applyAsDouble(lout2, rt2.out);
                                        }
                                        par.out = applyAsDouble;
                                    }
                                } else {
                                    th = th2;
                                    sum2 = sum;
                                    h3 = h2;
                                }
                                int refork = ((b2 & 1) == 0 && par.lo == org) ? 1 : 0;
                                int nextState = b2 | state | refork;
                                if (nextState == b2 || par.compareAndSetPendingCount(b2, nextState)) {
                                    state = 2;
                                    t2 = par;
                                    if (refork != 0) {
                                        par.fork();
                                    }
                                }
                            } else {
                                th = th2;
                                sum2 = sum;
                                h3 = h2;
                                if (par.compareAndSetPendingCount(b2, b2 | state)) {
                                    return;
                                }
                            }
                            th2 = th;
                            h2 = h3;
                            sum = sum2;
                            i = 4;
                        }
                    }
                }
                return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class IntCumulateTask extends CountedCompleter<Void> {
        private static final long serialVersionUID = 3731755594596840961L;
        final int[] array;
        final int fence;
        final IntBinaryOperator function;
        final int hi;
        int in;
        IntCumulateTask left;
        final int lo;
        final int origin;
        int out;
        IntCumulateTask right;
        final int threshold;

        public IntCumulateTask(IntCumulateTask parent, IntBinaryOperator function, int[] array, int lo, int hi) {
            super(parent);
            this.function = function;
            this.array = array;
            this.origin = lo;
            this.lo = lo;
            this.fence = hi;
            this.hi = hi;
            int p = (hi - lo) / (ForkJoinPool.getCommonPoolParallelism() << 3);
            this.threshold = p > 16 ? p : 16;
        }

        IntCumulateTask(IntCumulateTask parent, IntBinaryOperator function, int[] array, int origin, int fence, int threshold, int lo, int hi) {
            super(parent);
            this.function = function;
            this.array = array;
            this.origin = origin;
            this.fence = fence;
            this.threshold = threshold;
            this.lo = lo;
            this.hi = hi;
        }

        @Override // java.util.concurrent.CountedCompleter
        public final void compute() {
            int[] a;
            int h;
            int b;
            int i;
            int i2;
            int state;
            int first;
            IntCumulateTask rt;
            int sum;
            int first2;
            IntCumulateTask t;
            IntBinaryOperator fn = this.function;
            if (fn == null || (a = this.array) == null) {
                throw new NullPointerException();
            }
            int th = this.threshold;
            int org = this.origin;
            int fnc = this.fence;
            IntCumulateTask t2 = this;
            while (true) {
                int l = t2.lo;
                if (l >= 0 && (h = t2.hi) <= a.length) {
                    if (h - l <= th) {
                        int h2 = h;
                        do {
                            b = t2.getPendingCount();
                            i = 4;
                            if ((b & 4) == 0) {
                                i2 = 2;
                                if ((b & 1) != 0) {
                                    state = 4;
                                } else {
                                    state = l > org ? 2 : 6;
                                }
                            } else {
                                return;
                            }
                        } while (!t2.compareAndSetPendingCount(b, b | state));
                        if (state != 2) {
                            if (l == org) {
                                sum = a[org];
                                first2 = org + 1;
                            } else {
                                sum = t2.in;
                                first2 = l;
                            }
                            int i3 = first2;
                            while (true) {
                                int h3 = h2;
                                if (i3 >= h3) {
                                    break;
                                }
                                int applyAsInt = fn.applyAsInt(sum, a[i3]);
                                sum = applyAsInt;
                                a[i3] = applyAsInt;
                                i3++;
                                h2 = h3;
                            }
                            first = sum;
                        } else if (h2 < fnc) {
                            int sum2 = a[l];
                            for (int i4 = l + 1; i4 < h2; i4++) {
                                sum2 = fn.applyAsInt(sum2, a[i4]);
                            }
                            first = sum2;
                        } else {
                            int sum3 = t2.in;
                            first = sum3;
                        }
                        t2.out = first;
                        while (true) {
                            IntCumulateTask par = (IntCumulateTask) t2.getCompleter();
                            if (par == null) {
                                if ((state & 4) != 0) {
                                    t2.quietlyComplete();
                                    return;
                                }
                                return;
                            }
                            int b2 = par.getPendingCount();
                            if ((b2 & state & i) != 0) {
                                t2 = par;
                            } else if ((b2 & state & i2) != 0) {
                                IntCumulateTask lt = par.left;
                                if (lt != null && (rt = par.right) != null) {
                                    int lout = lt.out;
                                    par.out = rt.hi == fnc ? lout : fn.applyAsInt(lout, rt.out);
                                }
                                int refork = ((b2 & 1) == 0 && par.lo == org) ? 1 : 0;
                                int nextState = b2 | state | refork;
                                if (nextState == b2 || par.compareAndSetPendingCount(b2, nextState)) {
                                    state = 2;
                                    t2 = par;
                                    if (refork != 0) {
                                        par.fork();
                                    }
                                }
                            } else if (par.compareAndSetPendingCount(b2, b2 | state)) {
                                return;
                            }
                            i = 4;
                            i2 = 2;
                        }
                    } else {
                        IntCumulateTask lt2 = t2.left;
                        IntCumulateTask rt2 = t2.right;
                        if (lt2 == null) {
                            int mid = (l + h) >>> 1;
                            IntCumulateTask intCumulateTask = t2;
                            IntCumulateTask f = new IntCumulateTask(intCumulateTask, fn, a, org, fnc, th, mid, h);
                            t2.right = f;
                            IntCumulateTask t3 = new IntCumulateTask(intCumulateTask, fn, a, org, fnc, th, l, mid);
                            t2.left = t3;
                            t2 = t3;
                            t = f;
                        } else {
                            int pin = t2.in;
                            lt2.in = pin;
                            IntCumulateTask f2 = null;
                            IntCumulateTask t4 = null;
                            if (rt2 != null) {
                                int lout2 = lt2.out;
                                rt2.in = l == org ? lout2 : fn.applyAsInt(pin, lout2);
                                while (true) {
                                    int c = rt2.getPendingCount();
                                    if ((c & 1) == 0) {
                                        if (rt2.compareAndSetPendingCount(c, c | 1)) {
                                            t4 = rt2;
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            }
                            while (true) {
                                int c2 = lt2.getPendingCount();
                                if ((c2 & 1) == 0) {
                                    if (lt2.compareAndSetPendingCount(c2, c2 | 1)) {
                                        if (t4 != null) {
                                            f2 = t4;
                                        }
                                        t2 = lt2;
                                    }
                                } else {
                                    t2 = t4;
                                    break;
                                }
                            }
                            if (t2 != null) {
                                t = f2;
                            } else {
                                return;
                            }
                        }
                        if (t != null) {
                            t.fork();
                        }
                    }
                }
                return;
            }
        }
    }
}
