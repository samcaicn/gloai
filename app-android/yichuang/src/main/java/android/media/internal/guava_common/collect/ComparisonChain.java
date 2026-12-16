package android.media.internal.guava_common.collect;

import android.media.internal.guava_common.primitives.Ints;
import android.media.internal.guava_common.primitives.Longs;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public abstract class ComparisonChain {
    private static final ComparisonChain ACTIVE = new ComparisonChain() { // from class: android.media.internal.guava_common.collect.ComparisonChain.1
        @Override // android.media.internal.guava_common.collect.ComparisonChain
        public int result() {
            return 0;
        }

        @Override // android.media.internal.guava_common.collect.ComparisonChain
        public ComparisonChain compare(int i, int i2) {
            return classify(Ints.compare(i, i2));
        }

        @Override // android.media.internal.guava_common.collect.ComparisonChain
        public ComparisonChain compare(long j, long j2) {
            return classify(Longs.compare(j, j2));
        }

        ComparisonChain classify(int i) {
            if (i < 0) {
                return ComparisonChain.LESS;
            }
            return i > 0 ? ComparisonChain.GREATER : ComparisonChain.ACTIVE;
        }
    };
    private static final ComparisonChain LESS = new InactiveComparisonChain(-1);
    private static final ComparisonChain GREATER = new InactiveComparisonChain(1);

    public abstract ComparisonChain compare(int i, int i2);

    public abstract ComparisonChain compare(long j, long j2);

    public abstract int result();

    private ComparisonChain() {
    }

    public static ComparisonChain start() {
        return ACTIVE;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    private static final class InactiveComparisonChain extends ComparisonChain {
        final int result;

        @Override // android.media.internal.guava_common.collect.ComparisonChain
        public ComparisonChain compare(int i, int i2) {
            return this;
        }

        @Override // android.media.internal.guava_common.collect.ComparisonChain
        public ComparisonChain compare(long j, long j2) {
            return this;
        }

        InactiveComparisonChain(int i) {
            super();
            this.result = i;
        }

        @Override // android.media.internal.guava_common.collect.ComparisonChain
        public int result() {
            return this.result;
        }
    }
}
