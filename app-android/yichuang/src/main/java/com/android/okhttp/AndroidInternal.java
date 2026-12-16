package com.android.okhttp;

import com.android.okhttp.internal.huc.CacheAdapter;
import com.android.okhttp.internalandroidapi.HasCacheHolder;
import java.net.ResponseCache;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_48_039.dex */
public class AndroidInternal {
    private AndroidInternal() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void setResponseCache(OkUrlFactory okUrlFactory, ResponseCache responseCache) {
        OkHttpClient client = okUrlFactory.client();
        if (responseCache instanceof OkCacheContainer) {
            OkCacheContainer okCacheContainer = (OkCacheContainer) responseCache;
            client.setCache(okCacheContainer.getCache());
        } else {
            if (responseCache instanceof HasCacheHolder) {
                HasCacheHolder hasCacheHolder = (HasCacheHolder) responseCache;
                HasCacheHolder.CacheHolder cacheHolder = hasCacheHolder.getCacheHolder();
                client.setCache(cacheHolder.getCache());
                return;
            }
            client.setInternalCache(responseCache != 0 ? new CacheAdapter(responseCache) : null);
        }
    }
}
