package com.bytedance.forest.utils;

import android.os.FileObserver;
import android.util.LruCache;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: MemoryUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0004J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\u0004J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0017\u001a\u00020\u0004J\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\fJ\u0016\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u0007J\u000e\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/forest/utils/MemoryUtils;", "", "()V", "TAG", "", "byteMemory", "Landroid/util/LruCache;", "", "observerMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Landroid/os/FileObserver;", "resMap", "Lcom/bytedance/forest/model/Response;", "clearAllCache", "", "clearAllCache$forest_noasanRelease", "clearCacheWithKey", "cacheKey", "getCacheIdentifier", "request", "Lcom/bytedance/forest/model/Request;", "getCachedBytes", "response", "identifier", "getCachedResponse", "init", "maxMem", "", "removeCachedResponse", "updateByteArrayCache", "origin", "updateResponse", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.d.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class MemoryUtils {
    private static LruCache<String, byte[]> b;
    public static final MemoryUtils a = new MemoryUtils();
    private static final ConcurrentHashMap<String, Response> c = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, FileObserver> d = new ConcurrentHashMap<>();

    private MemoryUtils() {
    }

    public static final /* synthetic */ ConcurrentHashMap a(MemoryUtils memoryUtils) {
        return d;
    }

    public final LruCache<String, byte[]> a(int i) {
        LruCache<String, byte[]> lruCache = b;
        if (lruCache != null) {
            if (lruCache == null) {
                l.a();
            }
            return lruCache;
        }
        synchronized (this) {
            LruCache<String, byte[]> lruCache2 = b;
            if (lruCache2 != null) {
                if (lruCache2 == null) {
                    l.a();
                }
                return lruCache2;
            }
            b = (LruCache) ZeusTransformUtils.preCheckCast(new a(i, i), LruCache.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ab abVar = ab.a;
            LruCache<String, byte[]> lruCache3 = b;
            if (lruCache3 == null) {
                l.a();
            }
            return lruCache3;
        }
    }

    /* compiled from: MemoryUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0014J\u001c\u0010\u000b\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0014¨\u0006\u000e¸\u0006\u0000"}, d2 = {"com/bytedance/forest/utils/MemoryUtils$init$1$1", "Landroid/util/LruCache;", "", "", "entryRemoved", "", "evicted", "", Api.KEY_ENCRYPT_RESP_KEY, "oldValue", "newValue", "sizeOf", "", "value", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.forest.d.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends LruCache<String, byte[]> {
        final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i, int i2) {
            super(i);
            this.a = i2;
        }

        @Override // android.util.LruCache
        public /* synthetic */ void entryRemoved(boolean z, String str, byte[] bArr, byte[] bArr2) {
            a(z, (String) ZeusTransformUtils.preCheckCast(str, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), bArr, bArr2);
        }

        @Override // android.util.LruCache
        public /* synthetic */ int sizeOf(String str, byte[] bArr) {
            return a((String) ZeusTransformUtils.preCheckCast(str, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), bArr);
        }

        public int a(String str, byte[] bArr) {
            if (bArr != null) {
                return bArr.length;
            }
            return 0;
        }

        public void a(boolean z, String str, byte[] bArr, byte[] bArr2) {
            super.entryRemoved(z, str, bArr, bArr2);
            if (bArr2 == null) {
                synchronized (this) {
                    FileObserver fileObserver = (FileObserver) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(MemoryUtils.a(MemoryUtils.a), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(str), FileObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (fileObserver != null) {
                        fileObserver.stopWatching();
                    }
                    Map map = (Map) ZeusTransformUtils.preCheckCast(MemoryUtils.a(MemoryUtils.a), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (map == null) {
                        throw new u("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
                    }
                }
            }
        }
    }

    public final void a(Response response, byte[] bArr) {
        LruCache<String, byte[]> lruCache;
        l.d(response, "response");
        l.d(bArr, "origin");
        if (response.getFrom() == ResourceFrom.MEMORY || response.getFrom() == ResourceFrom.BUILTIN) {
            return;
        }
        String a2 = a(response.getRequest());
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!(charSequence == null || charSequence.length() == 0)) {
            if (!(bArr.length == 0) && b(a2) != null) {
                try {
                    if (!(!(bArr.length == 0)) || (lruCache = b) == null) {
                        return;
                    }
                    lruCache.put(a2, bArr);
                    return;
                } catch (Exception e) {
                    LogUtils.a.a("MemoryUtils", "error occurs when put bytes to lru cache", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    return;
                }
            }
        }
        LogUtils.a.a("MemoryUtils", "updateByteArrayCache: cache key is empty or data is empty");
    }

    public final void a(Response response) {
        l.d(response, "response");
        if (response.getFrom() == ResourceFrom.MEMORY || response.getFrom() == ResourceFrom.BUILTIN) {
            return;
        }
        String a2 = a(response.getRequest());
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (charSequence == null || charSequence.length() == 0) {
            LogUtils.a.a("MemoryUtils", "updateByteArrayCache: cache key is empty or data is empty");
            return;
        }
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(response.getFilePath(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (charSequence2 == null || charSequence2.length() == 0) {
            LogUtils.a.a("MemoryUtils", "updateByteArrayCache: filePath is empty");
            return;
        }
        try {
            b bVar = new b(a2, response, 1536, response.getFilePath(), 1536);
            a(a2);
            ((Map) ZeusTransformUtils.preCheckCast(c, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(a2, response);
            synchronized (this) {
                ((Map) ZeusTransformUtils.preCheckCast(d, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(a2, bVar);
                ab abVar = ab.a;
            }
        } catch (Throwable th) {
            LogUtils.a.a("MemoryUtils", "error in MemoryUtils", th);
        }
    }

    /* compiled from: MemoryUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/forest/utils/MemoryUtils$updateResponse$observer$1", "Landroid/os/FileObserver;", "onEvent", "", Api.KEY_V1, "", "path", "", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.forest.d.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends FileObserver {
        final /* synthetic */ String a;
        final /* synthetic */ Response b;
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Response response, int i, String str2, int i2) {
            super(str2, i2);
            this.a = str;
            this.b = response;
            this.c = i;
        }

        @Override // android.os.FileObserver
        public void onEvent(int event, String path) {
            LogUtils.a.a("MemoryUtils", "onEvent: event=" + event + ",path=" + path);
            if (event == 512 || event == 1024) {
                LogUtils.a.a("MemoryUtils", "onEvent: delete");
                MemoryUtils.a.a(this.a);
            }
        }
    }

    public final void b(Response response) {
        l.d(response, "response");
        String a2 = a(response.getRequest());
        if (a2 != null) {
            a.a(a2);
        }
    }

    public final void a(String str) {
        l.d(str, "cacheKey");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0) {
            return;
        }
        c.remove(str);
        LruCache<String, byte[]> lruCache = b;
        if (lruCache != null) {
            lruCache.remove(str);
        }
        synchronized (this) {
            ConcurrentHashMap<String, FileObserver> concurrentHashMap = d;
            FileObserver fileObserver = (FileObserver) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(str), FileObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (fileObserver != null) {
                fileObserver.stopWatching();
            }
        }
    }

    public final String a(Request request) {
        l.d(request, "request");
        if (request.getB().a()) {
            String url = request.getUrl();
            if (!n.a((CharSequence) ZeusTransformUtils.preCheckCast(url, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return url;
            }
            return null;
        }
        return request.getB().b();
    }

    public final Response b(String str) {
        l.d(str, "identifier");
        return (Response) ZeusTransformUtils.preCheckCast(c.get(str), Response.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final byte[] c(String str) {
        l.d(str, "identifier");
        LruCache<String, byte[]> lruCache = b;
        if (lruCache != null) {
            return lruCache.get(str);
        }
        return null;
    }

    public final byte[] c(Response response) {
        l.d(response, "response");
        String a2 = a(response.getRequest());
        if (a2 != null) {
            return a.c(a2);
        }
        return null;
    }
}
