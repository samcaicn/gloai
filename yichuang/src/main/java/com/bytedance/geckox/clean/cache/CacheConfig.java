package com.bytedance.geckox.clean.cache;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CacheConfig {
    private final CachePolicy mCachePolicy;
    final CleanListener mCleanListener;
    final int mLimitCount;

    private CacheConfig(Builder builder) {
        this.mLimitCount = builder.mLimitCount;
        this.mCachePolicy = builder.mCachePolicy;
        this.mCleanListener = builder.mCleanListener;
    }

    public CachePolicy getCachePolicy() {
        return this.mCachePolicy;
    }

    public int getLimitCount() {
        return this.mLimitCount;
    }

    public CleanListener getCleanListener() {
        return this.mCleanListener;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Builder {
        private CachePolicy mCachePolicy = CachePolicy.NONE;
        private CleanListener mCleanListener;
        private int mLimitCount;

        public Builder limitCount(int i) {
            this.mLimitCount = i;
            return this;
        }

        public Builder cachePolicy(CachePolicy cachePolicy) {
            if (cachePolicy == null) {
                cachePolicy = CachePolicy.NONE;
            }
            this.mCachePolicy = cachePolicy;
            return this;
        }

        public Builder cleanListener(CleanListener cleanListener) {
            this.mCleanListener = (CleanListener) ZeusTransformUtils.wrapperContextForParams(cleanListener, CleanListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public CacheConfig build() {
            return new CacheConfig(this);
        }
    }
}
