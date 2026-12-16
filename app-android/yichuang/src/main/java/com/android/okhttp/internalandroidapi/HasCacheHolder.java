package com.android.okhttp.internalandroidapi;

import android.annotation.SystemApi;
import com.android.okhttp.Cache;
import java.io.File;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_48_039.dex */
public interface HasCacheHolder {
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    CacheHolder getCacheHolder();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_48_039.dex */
    public static final class CacheHolder {
        private final Cache okHttpCache;

        private CacheHolder(Cache okHttpCache) {
            this.okHttpCache = okHttpCache;
        }

        private CacheHolder() {
            throw new UnsupportedOperationException();
        }

        public Cache getCache() {
            return this.okHttpCache;
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public static CacheHolder create(File directory, long maxSizeBytes) {
            Cache cache = new Cache(directory, maxSizeBytes);
            return new CacheHolder(cache);
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public boolean isEquivalent(File directory, long maxSizeBytes) {
            return this.okHttpCache.getDirectory().equals(directory) && this.okHttpCache.getMaxSize() == maxSizeBytes && !this.okHttpCache.isClosed();
        }
    }
}
