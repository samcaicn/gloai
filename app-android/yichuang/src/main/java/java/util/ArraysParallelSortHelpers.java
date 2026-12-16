package java.util;

import java.util.concurrent.CountedCompleter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
class ArraysParallelSortHelpers {
    ArraysParallelSortHelpers() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class EmptyCompleter extends CountedCompleter<Void> {
        static final long serialVersionUID = 2446542900576103244L;

        EmptyCompleter(CountedCompleter<?> p) {
            super(p);
        }

        @Override // java.util.concurrent.CountedCompleter
        public final void compute() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class Relay extends CountedCompleter<Void> {
        static final long serialVersionUID = 2446542900576103244L;
        final CountedCompleter<?> task;

        Relay(CountedCompleter<?> task) {
            super(null, 1);
            this.task = task;
        }

        @Override // java.util.concurrent.CountedCompleter
        public final void compute() {
        }

        @Override // java.util.concurrent.CountedCompleter
        public final void onCompletion(CountedCompleter<?> t) {
            this.task.compute();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class FJObject {
        FJObject() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public static final class Sorter<T> extends CountedCompleter<Void> {
            static final long serialVersionUID = 2446542900576103244L;
            final T[] a;
            final int base;
            Comparator<? super T> comparator;
            final int gran;
            final int size;
            final T[] w;
            final int wbase;

            /* JADX INFO: Access modifiers changed from: package-private */
            public Sorter(CountedCompleter<?> par, T[] a, T[] w, int base, int size, int wbase, int gran, Comparator<? super T> comparator) {
                super(par);
                this.a = a;
                this.w = w;
                this.base = base;
                this.size = size;
                this.wbase = wbase;
                this.gran = gran;
                this.comparator = comparator;
            }

            @Override // java.util.concurrent.CountedCompleter
            public final void compute() {
                CountedCompleter<?> s = this;
                Comparator<? super T> c = this.comparator;
                T[] a = this.a;
                T[] w = this.w;
                int b = this.base;
                int n = this.size;
                int wb = this.wbase;
                int g = this.gran;
                int n2 = n;
                while (n2 > g) {
                    int h = n2 >>> 1;
                    int q = h >>> 1;
                    int u = h + q;
                    int g2 = n2 - h;
                    int n3 = n2;
                    int g3 = g;
                    int g4 = b;
                    int wb2 = wb;
                    int b2 = b;
                    Comparator<? super T> comparator = c;
                    Relay fc = new Relay(new Merger(s, w, a, wb, h, wb + h, g2, g4, g3, comparator));
                    Relay rc = new Relay(new Merger(fc, a, w, b2 + h, q, b2 + u, n3 - u, wb2 + h, g3, comparator));
                    new Sorter(rc, a, w, b2 + u, n3 - u, wb2 + u, g3, comparator).fork();
                    T[] w2 = w;
                    T[] a2 = a;
                    new Sorter(rc, a, w, b2 + h, q, wb2 + h, g3, c).fork();
                    Comparator<? super T> c2 = c;
                    Relay bc = new Relay(new Merger(fc, a2, w2, b2, q, b2 + q, h - q, wb2, g3, c2));
                    new Sorter(bc, a2, w2, b2 + q, h - q, wb2 + q, g3, c2).fork();
                    CountedCompleter<?> s2 = new EmptyCompleter(bc);
                    n2 = q;
                    w = w2;
                    s = s2;
                    g = g3;
                    wb = wb2;
                    b = b2;
                    a = a2;
                    c = c2;
                }
                CountedCompleter<?> s3 = s;
                int n4 = n2;
                int b3 = b;
                T[] a3 = a;
                Comparator<? super T> c3 = c;
                int i = b3 + n4;
                TimSort.sort(a3, b3, i, c3, w, wb, n4);
                s3.tryComplete();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        static final class Merger<T> extends CountedCompleter<Void> {
            static final long serialVersionUID = 2446542900576103244L;
            final T[] a;
            Comparator<? super T> comparator;
            final int gran;
            final int lbase;
            final int lsize;
            final int rbase;
            final int rsize;
            final T[] w;
            final int wbase;

            Merger(CountedCompleter<?> par, T[] a, T[] w, int lbase, int lsize, int rbase, int rsize, int wbase, int gran, Comparator<? super T> comparator) {
                super(par);
                this.a = a;
                this.w = w;
                this.lbase = lbase;
                this.lsize = lsize;
                this.rbase = rbase;
                this.rsize = rsize;
                this.wbase = wbase;
                this.gran = gran;
                this.comparator = comparator;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.CountedCompleter
            public final void compute() {
                int i;
                int i2;
                Object obj;
                Comparator<? super T> comparator = this.comparator;
                T[] tArr = this.a;
                T[] tArr2 = this.w;
                int i3 = this.lbase;
                int i4 = this.lsize;
                int i5 = this.rbase;
                int i6 = this.rsize;
                int i7 = this.wbase;
                int i8 = this.gran;
                if (tArr == null || tArr2 == null || i3 < 0 || i5 < 0 || i7 < 0 || comparator == null) {
                    throw new IllegalStateException();
                }
                int i9 = i4;
                int i10 = i6;
                while (true) {
                    int i11 = 1;
                    if (i9 >= i10) {
                        if (i9 <= i8) {
                            break;
                        }
                        int i12 = i10;
                        int i13 = i9 >>> 1;
                        Object obj2 = (Object) tArr[i13 + i3];
                        int i14 = 0;
                        while (i14 < i12) {
                            int i15 = (i14 + i12) >>> i11;
                            if (comparator.compare(obj2, (Object) tArr[i15 + i5]) <= 0) {
                                i12 = i15;
                            } else {
                                i14 = i15 + 1;
                            }
                            i11 = 1;
                        }
                        i2 = i12;
                        i = i13;
                        int i16 = i8;
                        Merger merger = new Merger(this, tArr, tArr2, i3 + i, i9 - i, i5 + i2, i10 - i2, i7 + i + i2, i16, comparator);
                        i10 = i2;
                        i9 = i;
                        addToPendingCount(1);
                        merger.fork();
                        i8 = i16;
                        i7 = i7;
                        tArr = (T[]) tArr;
                        i5 = i5;
                    } else {
                        if (i10 <= i8) {
                            break;
                        }
                        int i17 = i9;
                        int i18 = i10 >>> 1;
                        Object obj3 = (Object) tArr[i18 + i5];
                        int i19 = 0;
                        while (i19 < i17) {
                            int i20 = (i19 + i17) >>> 1;
                            if (comparator.compare(obj3, (Object) tArr[i20 + i3]) <= 0) {
                                i17 = i20;
                            } else {
                                i19 = i20 + 1;
                            }
                        }
                        i = i17;
                        i2 = i18;
                        int i162 = i8;
                        Merger merger2 = new Merger(this, tArr, tArr2, i3 + i, i9 - i, i5 + i2, i10 - i2, i7 + i + i2, i162, comparator);
                        i10 = i2;
                        i9 = i;
                        addToPendingCount(1);
                        merger2.fork();
                        i8 = i162;
                        i7 = i7;
                        tArr = (T[]) tArr;
                        i5 = i5;
                    }
                }
                int i21 = i3 + i9;
                int i22 = i5 + i10;
                while (i3 < i21 && i5 < i22) {
                    Object obj4 = (Object) tArr[i3];
                    Object obj5 = (Object) tArr[i5];
                    if (comparator.compare(obj4, obj5) <= 0) {
                        i3++;
                        obj = obj4;
                    } else {
                        i5++;
                        obj = obj5;
                    }
                    tArr2[i7] = obj;
                    i7++;
                }
                if (i5 < i22) {
                    System.arraycopy(tArr, i5, tArr2, i7, i22 - i5);
                } else if (i3 < i21) {
                    System.arraycopy(tArr, i3, tArr2, i7, i21 - i3);
                }
                tryComplete();
            }
        }
    }
}
