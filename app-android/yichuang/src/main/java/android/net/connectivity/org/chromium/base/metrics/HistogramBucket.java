package android.net.connectivity.org.chromium.base.metrics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class HistogramBucket {
    public final int mCount;
    public final long mMax;
    public final int mMin;

    public HistogramBucket(int min, long max, int count) {
        this.mMin = min;
        this.mMax = max;
        this.mCount = count;
    }

    public boolean contains(int value) {
        return value >= this.mMin && ((long) value) < this.mMax;
    }
}
