package com.ttnet.org.chromium.base.metrics;

import com.ttnet.org.chromium.base.TimeUtils;
import com.ttnet.org.chromium.base.library_loader.LibraryLoader;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class CachedMetrics {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class ActionEvent extends CachedMetric {
        private int mCount;

        public ActionEvent(String str) {
            super(str);
        }

        private void recordWithNative() {
            RecordUserAction.record(this.mName);
        }

        @Override // com.ttnet.org.chromium.base.metrics.CachedMetrics.CachedMetric
        public void commitAndClear() {
            while (this.mCount > 0) {
                recordWithNative();
                this.mCount--;
            }
        }

        public void record() {
            synchronized (CachedMetric.sMetrics) {
                if (LibraryLoader.getInstance().isInitialized()) {
                    recordWithNative();
                } else {
                    this.mCount++;
                    addToCache();
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class BooleanHistogramSample extends CachedMetric {
        private final List<Boolean> mSamples;

        public BooleanHistogramSample(String str) {
            super(str);
            this.mSamples = new ArrayList();
        }

        private void recordWithNative(boolean z) {
            RecordHistogram.recordBooleanHistogram(this.mName, z);
        }

        @Override // com.ttnet.org.chromium.base.metrics.CachedMetrics.CachedMetric
        public void commitAndClear() {
            Iterator<Boolean> it = this.mSamples.iterator();
            while (it.hasNext()) {
                recordWithNative(((Boolean) ZeusTransformUtils.preCheckCast(it.next(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            }
            this.mSamples.clear();
        }

        public void record(boolean z) {
            synchronized (CachedMetric.sMetrics) {
                if (LibraryLoader.getInstance().isInitialized()) {
                    recordWithNative(z);
                } else {
                    this.mSamples.add(Boolean.valueOf(z));
                    addToCache();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static abstract class CachedMetric {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final List<CachedMetric> sMetrics = new ArrayList();
        protected boolean mCached;
        protected final String mName;

        public CachedMetric(String str) {
            this.mName = str;
        }

        public final void addToCache() {
            if (this.mCached) {
                return;
            }
            sMetrics.add(this);
            this.mCached = true;
        }

        public abstract void commitAndClear();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class Count1000HistogramSample extends CustomCountHistogramSample {
        public Count1000HistogramSample(String str) {
            super(str, 1, 1000, 50);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class Count100HistogramSample extends CustomCountHistogramSample {
        public Count100HistogramSample(String str) {
            super(str, 1, 100, 50);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class Count1MHistogramSample extends CustomCountHistogramSample {
        public Count1MHistogramSample(String str) {
            super(str, 1, TimeUtils.NANOSECONDS_PER_MILLISECOND, 50);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class CustomCountHistogramSample extends CachedMetric {
        private final int mMax;
        private final int mMin;
        private final int mNumBuckets;
        private final List<Integer> mSamples;

        public CustomCountHistogramSample(String str, int i, int i2, int i3) {
            super(str);
            this.mSamples = new ArrayList();
            this.mMin = i;
            this.mMax = i2;
            this.mNumBuckets = i3;
        }

        private void recordWithNative(int i) {
            RecordHistogram.recordCustomCountHistogram(this.mName, i, this.mMin, this.mMax, this.mNumBuckets);
        }

        @Override // com.ttnet.org.chromium.base.metrics.CachedMetrics.CachedMetric
        public void commitAndClear() {
            Iterator<Integer> it = this.mSamples.iterator();
            while (it.hasNext()) {
                recordWithNative(((Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite")).intValue());
            }
            this.mSamples.clear();
        }

        public void record(int i) {
            synchronized (CachedMetric.sMetrics) {
                if (LibraryLoader.getInstance().isInitialized()) {
                    recordWithNative(i);
                } else {
                    this.mSamples.add(Integer.valueOf(i));
                    addToCache();
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class EnumeratedHistogramSample extends CachedMetric {
        private final int mMaxValue;
        private final List<Integer> mSamples;

        public EnumeratedHistogramSample(String str, int i) {
            super(str);
            this.mSamples = new ArrayList();
            this.mMaxValue = i;
        }

        private void recordWithNative(int i) {
            RecordHistogram.recordEnumeratedHistogram(this.mName, i, this.mMaxValue);
        }

        @Override // com.ttnet.org.chromium.base.metrics.CachedMetrics.CachedMetric
        public void commitAndClear() {
            Iterator<Integer> it = this.mSamples.iterator();
            while (it.hasNext()) {
                recordWithNative(((Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite")).intValue());
            }
            this.mSamples.clear();
        }

        public void record(int i) {
            synchronized (CachedMetric.sMetrics) {
                if (LibraryLoader.getInstance().isInitialized()) {
                    recordWithNative(i);
                } else {
                    this.mSamples.add(Integer.valueOf(i));
                    addToCache();
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class MediumTimesHistogramSample extends TimesHistogramSample {
        public MediumTimesHistogramSample(String str) {
            super(str);
        }

        @Override // com.ttnet.org.chromium.base.metrics.CachedMetrics.TimesHistogramSample
        public void recordWithNative(long j) {
            RecordHistogram.recordMediumTimesHistogram(this.mName, j);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class SparseHistogramSample extends CachedMetric {
        private final List<Integer> mSamples;

        public SparseHistogramSample(String str) {
            super(str);
            this.mSamples = new ArrayList();
        }

        private void recordWithNative(int i) {
            RecordHistogram.recordSparseHistogram(this.mName, i);
        }

        @Override // com.ttnet.org.chromium.base.metrics.CachedMetrics.CachedMetric
        public void commitAndClear() {
            Iterator<Integer> it = this.mSamples.iterator();
            while (it.hasNext()) {
                recordWithNative(((Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite")).intValue());
            }
            this.mSamples.clear();
        }

        public void record(int i) {
            synchronized (CachedMetric.sMetrics) {
                if (LibraryLoader.getInstance().isInitialized()) {
                    recordWithNative(i);
                } else {
                    this.mSamples.add(Integer.valueOf(i));
                    addToCache();
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class TimesHistogramSample extends CachedMetric {
        private final List<Long> mSamples;

        public TimesHistogramSample(String str) {
            super(str);
            this.mSamples = new ArrayList();
        }

        @Override // com.ttnet.org.chromium.base.metrics.CachedMetrics.CachedMetric
        public void commitAndClear() {
            Iterator<Long> it = this.mSamples.iterator();
            while (it.hasNext()) {
                recordWithNative(((Long) ZeusTransformUtils.preCheckCast(it.next(), Long.class, "com.byted.broadcast.lite")).longValue());
            }
            this.mSamples.clear();
        }

        public void record(long j) {
            synchronized (CachedMetric.sMetrics) {
                if (LibraryLoader.getInstance().isInitialized()) {
                    recordWithNative(j);
                } else {
                    this.mSamples.add(Long.valueOf(j));
                    addToCache();
                }
            }
        }

        public void recordWithNative(long j) {
            RecordHistogram.recordTimesHistogram(this.mName, j);
        }
    }

    public static void commitCachedMetrics() {
        synchronized (CachedMetric.sMetrics) {
            Iterator it = CachedMetric.sMetrics.iterator();
            while (it.hasNext()) {
                ((CachedMetric) ZeusTransformUtils.preCheckCast(it.next(), CachedMetric.class, "com.byted.broadcast.lite")).commitAndClear();
            }
        }
    }
}
