package com.android.okhttp.internalandroidapi;

import android.annotation.SystemApi;
import com.android.okhttp.Cache;
import com.android.okhttp.Request;
import com.android.okhttp.Response;
import com.android.okhttp.internal.huc.JavaApiConverter;
import com.android.okhttp.internalandroidapi.HasCacheHolder;
import java.io.IOException;
import java.net.CacheRequest;
import java.net.CacheResponse;
import java.net.URI;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_48_039.dex */
public final class AndroidResponseCacheAdapter {
    private final HasCacheHolder.CacheHolder cacheHolder;
    private final Cache okHttpCache;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public AndroidResponseCacheAdapter(HasCacheHolder.CacheHolder cacheHolder) {
        this.cacheHolder = cacheHolder;
        this.okHttpCache = cacheHolder.getCache();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public HasCacheHolder.CacheHolder getCacheHolder() {
        return this.cacheHolder;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public CacheResponse get(URI uri, String requestMethod, Map<String, List<String>> requestHeaders) throws IOException {
        Request okRequest = JavaApiConverter.createOkRequest(uri, requestMethod, requestHeaders);
        Response okResponse = this.okHttpCache.internalCache.get(okRequest);
        if (okResponse == null) {
            return null;
        }
        return JavaApiConverter.createJavaCacheResponse(okResponse);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public CacheRequest put(URI uri, URLConnection urlConnection) throws IOException {
        com.android.okhttp.internal.http.CacheRequest okCacheRequest;
        Response okResponse = JavaApiConverter.createOkResponseForCachePut(uri, urlConnection);
        if (okResponse == null || (okCacheRequest = this.okHttpCache.internalCache.put(okResponse)) == null) {
            return null;
        }
        return JavaApiConverter.createJavaCacheRequest(okCacheRequest);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public long getSize() throws IOException {
        return this.okHttpCache.getSize();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public long getMaxSize() {
        return this.okHttpCache.getMaxSize();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void flush() throws IOException {
        this.okHttpCache.flush();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public int getNetworkCount() {
        return this.okHttpCache.getNetworkCount();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public int getHitCount() {
        return this.okHttpCache.getHitCount();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public int getRequestCount() {
        return this.okHttpCache.getRequestCount();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void close() throws IOException {
        this.okHttpCache.close();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void delete() throws IOException {
        this.okHttpCache.delete();
    }
}
