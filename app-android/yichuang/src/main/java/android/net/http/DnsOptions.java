package android.net.http;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.time.Duration;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class DnsOptions {
    public static final int DNS_OPTION_DISABLED = 2;
    public static final int DNS_OPTION_ENABLED = 1;
    public static final int DNS_OPTION_UNSPECIFIED = 0;
    private final int mEnableStaleDns;
    private final int mPersistHostCache;
    private final Duration mPersistHostCachePeriod;
    private final int mPreestablishConnectionsToStaleDnsResults;
    private final StaleDnsOptions mStaleDnsOptions;
    private final int mUseHttpStackDnsResolver;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface DnsOptionState {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface Experimental {
    }

    DnsOptions(Builder builder) {
        this.mEnableStaleDns = builder.mEnableStaleDns;
        this.mStaleDnsOptions = builder.mStaleDnsOptions;
        this.mPersistHostCachePeriod = builder.mPersistHostCachePeriod;
        this.mPreestablishConnectionsToStaleDnsResults = builder.mPreestablishConnectionsToStaleDnsResults;
        this.mUseHttpStackDnsResolver = builder.mUseHttpStackDnsResolver;
        this.mPersistHostCache = builder.mPersistHostCache;
    }

    public int getUseHttpStackDnsResolver() {
        return this.mUseHttpStackDnsResolver;
    }

    public int getPersistHostCache() {
        return this.mPersistHostCache;
    }

    public int getStaleDns() {
        return this.mEnableStaleDns;
    }

    public Duration getPersistHostCachePeriod() {
        return this.mPersistHostCachePeriod;
    }

    public int getPreestablishConnectionsToStaleDnsResults() {
        return this.mPreestablishConnectionsToStaleDnsResults;
    }

    public StaleDnsOptions getStaleDnsOptions() {
        return this.mStaleDnsOptions;
    }

    public static Builder builder() {
        return new Builder();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class StaleDnsOptions {
        private final int mAllowCrossNetworkUsage;
        private final Duration mFreshLookupTimeout;
        private final Duration mMaxExpiredDelay;
        private final int mUseStaleOnNameNotResolved;

        public Duration getFreshLookupTimeout() {
            return this.mFreshLookupTimeout;
        }

        public Duration getMaxExpiredDelay() {
            return this.mMaxExpiredDelay;
        }

        public int getAllowCrossNetworkUsage() {
            return this.mAllowCrossNetworkUsage;
        }

        public int getUseStaleOnNameNotResolved() {
            return this.mUseStaleOnNameNotResolved;
        }

        public static Builder builder() {
            return new Builder();
        }

        StaleDnsOptions(Builder builder) {
            this.mFreshLookupTimeout = builder.mFreshLookupTimeout;
            this.mMaxExpiredDelay = builder.mMaxExpiredDelay;
            this.mAllowCrossNetworkUsage = builder.mAllowCrossNetworkUsage;
            this.mUseStaleOnNameNotResolved = builder.mUseStaleOnNameNotResolved;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        public static final class Builder {
            private int mAllowCrossNetworkUsage;
            private Duration mFreshLookupTimeout;
            private Duration mMaxExpiredDelay;
            private int mUseStaleOnNameNotResolved;

            public Builder setFreshLookupTimeout(Duration freshLookupTimeout) {
                this.mFreshLookupTimeout = freshLookupTimeout;
                return this;
            }

            public Builder setMaxExpiredDelay(Duration maxExpiredDelay) {
                this.mMaxExpiredDelay = maxExpiredDelay;
                return this;
            }

            public Builder setAllowCrossNetworkUsage(int state) {
                this.mAllowCrossNetworkUsage = state;
                return this;
            }

            public Builder setUseStaleOnNameNotResolved(int state) {
                this.mUseStaleOnNameNotResolved = state;
                return this;
            }

            public StaleDnsOptions build() {
                return new StaleDnsOptions(this);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class Builder {
        private int mEnableStaleDns;
        private int mPersistHostCache;
        private Duration mPersistHostCachePeriod;
        private int mPreestablishConnectionsToStaleDnsResults;
        private StaleDnsOptions mStaleDnsOptions;
        private int mUseHttpStackDnsResolver;

        public Builder setUseHttpStackDnsResolver(int state) {
            this.mUseHttpStackDnsResolver = state;
            return this;
        }

        public Builder setStaleDns(int state) {
            this.mEnableStaleDns = state;
            return this;
        }

        public Builder setStaleDnsOptions(StaleDnsOptions staleDnsOptions) {
            this.mStaleDnsOptions = staleDnsOptions;
            return this;
        }

        public Builder setPreestablishConnectionsToStaleDnsResults(int state) {
            this.mPreestablishConnectionsToStaleDnsResults = state;
            return this;
        }

        public Builder setPersistHostCache(int state) {
            this.mPersistHostCache = state;
            return this;
        }

        public Builder setPersistHostCachePeriod(Duration persistHostCachePeriod) {
            this.mPersistHostCachePeriod = persistHostCachePeriod;
            return this;
        }

        public DnsOptions build() {
            return new DnsOptions(this);
        }
    }
}
