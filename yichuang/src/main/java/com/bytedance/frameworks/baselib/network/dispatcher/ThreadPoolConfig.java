package com.bytedance.frameworks.baselib.network.dispatcher;

import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ThreadPoolConfig {
    private long mApiAliveTime;
    private int mCoreApiThreadSize;
    private int mCoreDownloadThreadSize;
    private long mDownloadAliveTime;
    private long mImmediateAliveTime;
    private ThreadPoolExecutor mImmediateThreadPool;
    private boolean mIsDynamicAdjust;
    private ThreadPoolExecutor mLocalThreadPool;
    private int mMaxApiThreadSize;
    private int mMaxDownloadThreadSize;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Builder {
        private long mApiAliveTime;
        private int mCoreApiThreadSize;
        private int mCoreDownloadThreadSize;
        private long mDownloadAliveTime;
        private long mImmediateAliveTime;
        private ThreadPoolExecutor mImmediateThreadPool;
        private boolean mIsDynamicAdjust = true;
        private ThreadPoolExecutor mLocalThreadPool;
        private int mMaxApiThreadSize;
        private int mMaxDownloadThreadSize;

        public ThreadPoolConfig build() {
            return new ThreadPoolConfig(this);
        }

        public Builder setApiAliveTime(long j) {
            if (j <= 0) {
                throw new IllegalArgumentException("Api keep alive time must set > 0 when allow core thread timeout.");
            }
            this.mApiAliveTime = j;
            return this;
        }

        public Builder setApiThreadSize(int i, int i2) {
            if (i2 <= 0 || i <= 0) {
                throw new IllegalArgumentException("Api thread size must set > 0.");
            }
            if (i > i2) {
                throw new IllegalArgumentException("Core thread size must set less equal than Max thread size.");
            }
            this.mMaxApiThreadSize = i2;
            this.mCoreApiThreadSize = i;
            return this;
        }

        public Builder setDownloadAliveTime(long j) {
            if (j <= 0) {
                throw new IllegalArgumentException("Download keep alive time must set > 0 when allow core thread timeout.");
            }
            this.mDownloadAliveTime = j;
            return this;
        }

        public Builder setDownloadThreadSize(int i, int i2) {
            if (i2 <= 0 || i <= 0) {
                throw new IllegalArgumentException("Download thread size must set > 0.");
            }
            if (i > i2) {
                throw new IllegalArgumentException("Core thread size must set less equal than Max thread size.");
            }
            this.mMaxDownloadThreadSize = i2;
            this.mCoreDownloadThreadSize = i;
            return this;
        }

        public Builder setDynamicAdjust(boolean z) {
            this.mIsDynamicAdjust = z;
            return this;
        }

        public Builder setImmediateAliveTime(long j) {
            if (j <= 0) {
                throw new IllegalArgumentException("Immediate keep alive time must set > 0 when allow core thread timeout.");
            }
            this.mImmediateAliveTime = j;
            return this;
        }

        public Builder setImmediateThreadPool(ThreadPoolExecutor threadPoolExecutor) {
            this.mImmediateThreadPool = threadPoolExecutor;
            return this;
        }

        public Builder setLocalThreadPool(ThreadPoolExecutor threadPoolExecutor) {
            this.mLocalThreadPool = threadPoolExecutor;
            return this;
        }
    }

    private ThreadPoolConfig(Builder builder) {
        this.mMaxApiThreadSize = 8;
        this.mMaxDownloadThreadSize = 8;
        this.mCoreApiThreadSize = 8;
        this.mCoreDownloadThreadSize = 8;
        this.mApiAliveTime = 30L;
        this.mDownloadAliveTime = 10L;
        this.mImmediateAliveTime = 10L;
        this.mIsDynamicAdjust = true;
        if (builder.mImmediateThreadPool != null) {
            this.mImmediateThreadPool = builder.mImmediateThreadPool;
        }
        if (builder.mLocalThreadPool != null) {
            this.mLocalThreadPool = builder.mLocalThreadPool;
        }
        if (builder.mMaxApiThreadSize > 0) {
            this.mMaxApiThreadSize = builder.mMaxApiThreadSize;
        }
        if (builder.mMaxDownloadThreadSize > 0) {
            this.mMaxDownloadThreadSize = builder.mMaxDownloadThreadSize;
        }
        if (builder.mCoreApiThreadSize > 0) {
            this.mCoreApiThreadSize = builder.mCoreApiThreadSize;
        }
        if (builder.mCoreDownloadThreadSize > 0) {
            this.mCoreDownloadThreadSize = builder.mCoreDownloadThreadSize;
        }
        if (builder.mApiAliveTime > 0) {
            this.mApiAliveTime = builder.mApiAliveTime;
        }
        if (builder.mDownloadAliveTime > 0) {
            this.mDownloadAliveTime = builder.mDownloadAliveTime;
        }
        if (builder.mImmediateAliveTime > 0) {
            this.mImmediateAliveTime = builder.mImmediateAliveTime;
        }
        this.mIsDynamicAdjust = builder.mIsDynamicAdjust;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public long getApiAliveTime() {
        return this.mApiAliveTime;
    }

    public int getCoreApiThreadSize() {
        return this.mCoreApiThreadSize;
    }

    public int getCoreDownloadThreadSize() {
        return this.mCoreDownloadThreadSize;
    }

    public long getDownloadAliveTime() {
        return this.mDownloadAliveTime;
    }

    public long getImmediateAliveTime() {
        return this.mImmediateAliveTime;
    }

    public ThreadPoolExecutor getImmediateThreadPool() {
        return this.mImmediateThreadPool;
    }

    public ThreadPoolExecutor getLocalThreadPool() {
        return this.mLocalThreadPool;
    }

    public int getMaxApiThreadSize() {
        return this.mMaxApiThreadSize;
    }

    public int getMaxDownloadThreadSize() {
        return this.mMaxDownloadThreadSize;
    }

    public boolean isDynamicAdjust() {
        return this.mIsDynamicAdjust;
    }

    public void setDynamicAdjust(boolean z) {
        this.mIsDynamicAdjust = z;
    }
}
