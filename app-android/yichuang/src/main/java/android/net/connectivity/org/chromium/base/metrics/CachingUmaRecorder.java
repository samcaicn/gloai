package android.net.connectivity.org.chromium.base.metrics;

import android.net.connectivity.org.chromium.base.Callback;
import android.net.connectivity.org.chromium.base.Log;
import android.net.connectivity.org.chromium.build.BuildConfig;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class CachingUmaRecorder implements UmaRecorder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int MAX_HISTOGRAM_COUNT = 256;
    static final int MAX_USER_ACTION_COUNT = 256;
    private static final String TAG = "CachingUmaRecorder";
    private UmaRecorder mDelegate;
    private int mDroppedUserActionCount;
    private List<Callback<String>> mUserActionCallbacksForTesting;
    private final ReentrantReadWriteLock mRwLock = new ReentrantReadWriteLock(false);
    private Map<String, Histogram> mHistogramByName = new HashMap();
    private AtomicInteger mDroppedHistogramSampleCount = new AtomicInteger();
    private List<UserAction> mUserActions = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Histogram {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        static final int MAX_SAMPLE_COUNT = 256;
        private final int mMax;
        private final int mMin;
        private final String mName;
        private final int mNumBuckets;
        private final List<Integer> mSamples = new ArrayList(1);
        private final int mType;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        @interface Type {
            public static final int BOOLEAN = 1;
            public static final int EXPONENTIAL = 2;
            public static final int LINEAR = 3;
            public static final int SPARSE = 4;
        }

        Histogram(int type, String name, int min, int max, int numBuckets) {
            this.mType = type;
            this.mName = name;
            this.mMin = min;
            this.mMax = max;
            this.mNumBuckets = numBuckets;
        }

        synchronized boolean addSample(int type, String name, int sample, int min, int max, int numBuckets) {
            if (this.mSamples.size() >= 256) {
                return false;
            }
            this.mSamples.add(Integer.valueOf(sample));
            return true;
        }

        synchronized int flushTo(UmaRecorder recorder) {
            int count;
            switch (this.mType) {
                case 1:
                    for (int i = 0; i < this.mSamples.size(); i++) {
                        int sample = this.mSamples.get(i).intValue();
                        recorder.recordBooleanHistogram(this.mName, sample != 0);
                    }
                    break;
                case 2:
                    for (int i2 = 0; i2 < this.mSamples.size(); i2++) {
                        int sample2 = this.mSamples.get(i2).intValue();
                        recorder.recordExponentialHistogram(this.mName, sample2, this.mMin, this.mMax, this.mNumBuckets);
                    }
                    break;
                case 3:
                    for (int i3 = 0; i3 < this.mSamples.size(); i3++) {
                        int sample3 = this.mSamples.get(i3).intValue();
                        recorder.recordLinearHistogram(this.mName, sample3, this.mMin, this.mMax, this.mNumBuckets);
                    }
                    break;
                case 4:
                    for (int i4 = 0; i4 < this.mSamples.size(); i4++) {
                        int sample4 = this.mSamples.get(i4).intValue();
                        recorder.recordSparseHistogram(this.mName, sample4);
                    }
                    break;
            }
            count = this.mSamples.size();
            this.mSamples.clear();
            return count;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class UserAction {
        private final long mElapsedRealtimeMillis;
        private final String mName;

        UserAction(String name, long elapsedRealtimeMillis) {
            this.mName = name;
            this.mElapsedRealtimeMillis = elapsedRealtimeMillis;
        }

        void flushTo(UmaRecorder recorder) {
            recorder.recordUserAction(this.mName, this.mElapsedRealtimeMillis);
        }
    }

    public UmaRecorder setDelegate(UmaRecorder recorder) {
        Map<String, Histogram> histogramCache = null;
        int droppedHistogramSampleCount = 0;
        List<UserAction> userActionCache = null;
        int droppedUserActionCount = 0;
        this.mRwLock.writeLock().lock();
        try {
            UmaRecorder previous = this.mDelegate;
            this.mDelegate = recorder;
            if (BuildConfig.IS_FOR_TEST) {
                swapUserActionCallbacksForTesting(previous, recorder);
            }
            if (recorder == null) {
                return previous;
            }
            if (!this.mHistogramByName.isEmpty()) {
                histogramCache = this.mHistogramByName;
                this.mHistogramByName = new HashMap();
                droppedHistogramSampleCount = this.mDroppedHistogramSampleCount.getAndSet(0);
            }
            if (!this.mUserActions.isEmpty()) {
                userActionCache = this.mUserActions;
                this.mUserActions = new ArrayList();
                droppedUserActionCount = this.mDroppedUserActionCount;
                this.mDroppedUserActionCount = 0;
            }
            this.mRwLock.readLock().lock();
            if (histogramCache != null) {
                try {
                    flushHistogramsAlreadyLocked(histogramCache, droppedHistogramSampleCount);
                } catch (Throwable th) {
                    this.mRwLock.readLock().unlock();
                    throw th;
                }
            }
            if (userActionCache != null) {
                flushUserActionsAlreadyLocked(userActionCache, droppedUserActionCount);
            }
            this.mRwLock.readLock().unlock();
            return previous;
        } finally {
            this.mRwLock.writeLock().unlock();
        }
    }

    private void flushHistogramsAlreadyLocked(Map<String, Histogram> cache, int droppedHistogramSampleCount) {
        int flushedHistogramSampleCount = 0;
        int flushedHistogramCount = cache.size();
        for (Histogram histogram : cache.values()) {
            flushedHistogramSampleCount += histogram.flushTo(this.mDelegate);
        }
        Log.i(TAG, "Flushed %d samples from %d histograms, %d samples were dropped.", Integer.valueOf(flushedHistogramSampleCount), Integer.valueOf(flushedHistogramCount), Integer.valueOf(droppedHistogramSampleCount));
    }

    private void flushUserActionsAlreadyLocked(List<UserAction> cache, int droppedUserActionCount) {
        for (UserAction userAction : cache) {
            userAction.flushTo(this.mDelegate);
        }
        Log.i(TAG, "Flushed %d user action samples, %d samples were dropped.", Integer.valueOf(cache.size()), Integer.valueOf(droppedUserActionCount));
    }

    private void cacheOrRecordHistogramSample(int type, String name, int sample, int min, int max, int numBuckets) {
        if (tryAppendOrRecordSample(type, name, sample, min, max, numBuckets)) {
            return;
        }
        this.mRwLock.writeLock().lock();
        try {
            if (this.mDelegate == null) {
                cacheHistogramSampleAlreadyWriteLocked(type, name, sample, min, max, numBuckets);
                return;
            }
            this.mRwLock.readLock().lock();
            try {
                recordHistogramSampleAlreadyLocked(type, name, sample, min, max, numBuckets);
            } finally {
                this.mRwLock.readLock().unlock();
            }
        } finally {
            this.mRwLock.writeLock().unlock();
        }
    }

    private boolean tryAppendOrRecordSample(int type, String name, int sample, int min, int max, int numBuckets) {
        this.mRwLock.readLock().lock();
        try {
            if (this.mDelegate != null) {
                recordHistogramSampleAlreadyLocked(type, name, sample, min, max, numBuckets);
                return true;
            }
            Histogram histogram = this.mHistogramByName.get(name);
            if (histogram == null) {
                this.mRwLock.readLock().unlock();
                return false;
            }
            if (!histogram.addSample(type, name, sample, min, max, numBuckets)) {
                this.mDroppedHistogramSampleCount.incrementAndGet();
            }
            return true;
        } finally {
            this.mRwLock.readLock().unlock();
        }
    }

    private void cacheHistogramSampleAlreadyWriteLocked(int type, String name, int sample, int min, int max, int numBuckets) {
        Histogram histogram = this.mHistogramByName.get(name);
        if (histogram == null) {
            if (this.mHistogramByName.size() >= 256) {
                this.mDroppedHistogramSampleCount.incrementAndGet();
                return;
            } else {
                histogram = new Histogram(type, name, min, max, numBuckets);
                this.mHistogramByName.put(name, histogram);
            }
        }
        if (!histogram.addSample(type, name, sample, min, max, numBuckets)) {
            this.mDroppedHistogramSampleCount.incrementAndGet();
        }
    }

    private void recordHistogramSampleAlreadyLocked(int type, String name, int sample, int min, int max, int numBuckets) {
        switch (type) {
            case 1:
                this.mDelegate.recordBooleanHistogram(name, sample != 0);
                return;
            case 2:
                this.mDelegate.recordExponentialHistogram(name, sample, min, max, numBuckets);
                return;
            case 3:
                this.mDelegate.recordLinearHistogram(name, sample, min, max, numBuckets);
                return;
            case 4:
                this.mDelegate.recordSparseHistogram(name, sample);
                return;
            default:
                throw new UnsupportedOperationException("Unknown histogram type " + type);
        }
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public void recordBooleanHistogram(String str, boolean z) {
        cacheOrRecordHistogramSample(1, str, z ? 1 : 0, 0, 0, 0);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public void recordExponentialHistogram(String name, int sample, int min, int max, int numBuckets) {
        cacheOrRecordHistogramSample(2, name, sample, min, max, numBuckets);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public void recordLinearHistogram(String name, int sample, int min, int max, int numBuckets) {
        cacheOrRecordHistogramSample(3, name, sample, min, max, numBuckets);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public void recordSparseHistogram(String name, int sample) {
        cacheOrRecordHistogramSample(4, name, sample, 0, 0, 0);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public void recordUserAction(String name, long elapsedRealtimeMillis) {
        this.mRwLock.readLock().lock();
        try {
            if (this.mDelegate != null) {
                this.mDelegate.recordUserAction(name, elapsedRealtimeMillis);
                return;
            }
            this.mRwLock.readLock().unlock();
            this.mRwLock.writeLock().lock();
            try {
                if (this.mDelegate == null) {
                    if (this.mUserActions.size() < 256) {
                        this.mUserActions.add(new UserAction(name, elapsedRealtimeMillis));
                    } else {
                        this.mDroppedUserActionCount++;
                    }
                    if (this.mUserActionCallbacksForTesting != null) {
                        for (int i = 0; i < this.mUserActionCallbacksForTesting.size(); i++) {
                            this.mUserActionCallbacksForTesting.get(i).lambda$bind$0(name);
                        }
                    }
                    return;
                }
                this.mRwLock.readLock().lock();
                try {
                    this.mDelegate.recordUserAction(name, elapsedRealtimeMillis);
                } finally {
                }
            } finally {
                this.mRwLock.writeLock().unlock();
            }
        } finally {
        }
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public int getHistogramValueCountForTesting(String name, int sample) {
        this.mRwLock.readLock().lock();
        try {
            if (this.mDelegate != null) {
                return this.mDelegate.getHistogramValueCountForTesting(name, sample);
            }
            Histogram histogram = this.mHistogramByName.get(name);
            if (histogram == null) {
                this.mRwLock.readLock().unlock();
                return 0;
            }
            int sampleCount = 0;
            synchronized (histogram) {
                for (int i = 0; i < histogram.mSamples.size(); i++) {
                    if (((Integer) histogram.mSamples.get(i)).intValue() == sample) {
                        sampleCount++;
                    }
                }
            }
            return sampleCount;
        } finally {
            this.mRwLock.readLock().unlock();
        }
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public int getHistogramTotalCountForTesting(String name) {
        int size;
        this.mRwLock.readLock().lock();
        try {
            if (this.mDelegate != null) {
                return this.mDelegate.getHistogramTotalCountForTesting(name);
            }
            Histogram histogram = this.mHistogramByName.get(name);
            if (histogram == null) {
                this.mRwLock.readLock().unlock();
                return 0;
            }
            synchronized (histogram) {
                size = histogram.mSamples.size();
            }
            return size;
        } finally {
            this.mRwLock.readLock().unlock();
        }
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public List<HistogramBucket> getHistogramSamplesForTesting(String name) {
        Integer[] samplesCopy;
        this.mRwLock.readLock().lock();
        try {
            if (this.mDelegate != null) {
                return this.mDelegate.getHistogramSamplesForTesting(name);
            }
            Histogram histogram = this.mHistogramByName.get(name);
            if (histogram == null) {
                return Collections.emptyList();
            }
            synchronized (histogram) {
                samplesCopy = (Integer[]) histogram.mSamples.toArray(new Integer[0]);
            }
            Arrays.sort(samplesCopy);
            List<HistogramBucket> buckets = new ArrayList<>();
            int i = 0;
            while (i < samplesCopy.length) {
                int value = samplesCopy[i].intValue();
                int countInBucket = 0;
                do {
                    countInBucket++;
                    i++;
                    if (i < samplesCopy.length) {
                    }
                    buckets.add(new HistogramBucket(value, value + 1, countInBucket));
                } while (samplesCopy[i].intValue() == value);
                buckets.add(new HistogramBucket(value, value + 1, countInBucket));
            }
            return buckets;
        } finally {
            this.mRwLock.readLock().unlock();
        }
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public void addUserActionCallbackForTesting(Callback<String> callback) {
        this.mRwLock.writeLock().lock();
        try {
            if (this.mUserActionCallbacksForTesting == null) {
                this.mUserActionCallbacksForTesting = new ArrayList();
            }
            this.mUserActionCallbacksForTesting.add(callback);
            if (this.mDelegate != null) {
                this.mDelegate.addUserActionCallbackForTesting(callback);
            }
        } finally {
            this.mRwLock.writeLock().unlock();
        }
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public void removeUserActionCallbackForTesting(Callback<String> callback) {
        this.mRwLock.writeLock().lock();
        try {
            if (this.mUserActionCallbacksForTesting == null) {
                return;
            }
            this.mUserActionCallbacksForTesting.remove(callback);
            if (this.mDelegate != null) {
                this.mDelegate.removeUserActionCallbackForTesting(callback);
            }
        } finally {
            this.mRwLock.writeLock().unlock();
        }
    }

    private void swapUserActionCallbacksForTesting(UmaRecorder previousRecorder, UmaRecorder newRecorder) {
        if (this.mUserActionCallbacksForTesting == null) {
            return;
        }
        for (int i = 0; i < this.mUserActionCallbacksForTesting.size(); i++) {
            if (previousRecorder != null) {
                previousRecorder.removeUserActionCallbackForTesting(this.mUserActionCallbacksForTesting.get(i));
            }
            if (newRecorder != null) {
                newRecorder.addUserActionCallbackForTesting(this.mUserActionCallbacksForTesting.get(i));
            }
        }
    }
}
