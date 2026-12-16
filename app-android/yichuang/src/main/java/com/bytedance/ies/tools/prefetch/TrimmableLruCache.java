package com.bytedance.ies.tools.prefetch;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;

/* compiled from: TrimmableLruCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\"\n\u0002\b\f\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003BA\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0002\u0010\u000bJ\u0017\u0010\u0015\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0016\u001a\u00028\u0000H\u0004¢\u0006\u0002\u0010\u0017J\u0006\u0010\f\u001a\u00020\u0005J/\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00028\u00012\b\u0010\u001b\u001a\u0004\u0018\u00018\u0001H\u0004¢\u0006\u0002\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\u0005J\u0018\u0010\u001e\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0016\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010\u0017J\u0006\u0010\u000e\u001a\u00020\u0005J\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000 J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0012\u001a\u00020\u0005J\u001d\u0010!\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\"\u001a\u00028\u0001¢\u0006\u0002\u0010#J\u0006\u0010\u0013\u001a\u00020\u0005J\u0015\u0010$\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0016\u001a\u00028\u0000¢\u0006\u0002\u0010\u0017J\u000e\u0010%\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005J\u001d\u0010&\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\"\u001a\u00028\u0001H\u0002¢\u0006\u0002\u0010'J\u001e\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00028\u00002\u0006\u0010\"\u001a\u00028\u0001H\u0086\u0002¢\u0006\u0002\u0010*J\u0006\u0010\u0014\u001a\u00020\u0005J\u001d\u0010+\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\"\u001a\u00028\u0001H\u0004¢\u0006\u0002\u0010'J\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010-J\b\u0010.\u001a\u00020/H\u0016J\u0006\u00100\u001a\u00020\nJ\u0010\u00101\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/TrimmableLruCache;", "K", "V", "", "maxSize", "", "expireRule", "Lkotlin/Function2;", "", "onValueTrimmed", "", "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "createCount", "evictionCount", "hitCount", "map", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "missCount", "putCount", "size", "create", Api.KEY_ENCRYPT_RESP_KEY, "(Ljava/lang/Object;)Ljava/lang/Object;", "entryRemoved", "evicted", "oldValue", "newValue", "(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "evictAll", "get", "keys", "", "put", "value", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove", "resize", "safeSizeOf", "(Ljava/lang/Object;Ljava/lang/Object;)I", "set", "id", "(Ljava/lang/Object;Ljava/lang/Object;)V", "sizeOf", "snapshot", "", "toString", "", "trim", "trimToSize", "prefetch_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ies.c.a.ah, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class TrimmableLruCache<K, V> {
    private final LinkedHashMap<K, V> a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private final Function2<K, V, Boolean> i;
    private final Function2<K, V, ab> j;

    public final void a(boolean z, K k, V v, V v2) {
    }

    public final int b(K k, V v) {
        return 1;
    }

    public final V c(K k) {
        return null;
    }

    public TrimmableLruCache(int i, Function2<? super K, ? super V, Boolean> function2, Function2<? super K, ? super V, ab> function22) {
        Function2<K, V, Boolean> function23 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function2<K, V, ab> function24 = (Function2) ZeusTransformUtils.wrapperContextForParams(function22, Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(function23, "expireRule");
        l.d(function24, "onValueTrimmed");
        this.h = i;
        this.i = function23;
        this.j = function24;
        if (i <= 0) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("maxSize <= 0"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        this.a = new LinkedHashMap<>(0, 0.75f, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final V a(K k) {
        w.d dVar = new w.d();
        synchronized (this) {
            dVar.a = this.a.get(k);
            if (dVar.a != null) {
                this.f++;
                return (V) dVar.a;
            }
            this.g++;
            V v = (V) c(k);
            if (v == null) {
                return null;
            }
            synchronized (this) {
                this.d++;
                dVar.a = this.a.put(k, v);
                if (dVar.a != null) {
                    LinkedHashMap<K, V> linkedHashMap = this.a;
                    Object obj = dVar.a;
                    if (obj == null) {
                        l.a();
                    }
                    linkedHashMap.put(k, obj);
                } else {
                    this.b += d(k, v);
                    ab abVar = ab.a;
                }
            }
            if (dVar.a != null) {
                a(false, k, v, dVar.a);
                return (V) dVar.a;
            }
            a(this.h);
            return v;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final V a(K k, V v) {
        w.d dVar = new w.d();
        synchronized (this) {
            this.c++;
            this.b += d(k, v);
            dVar.a = this.a.put(k, v);
            if (dVar.a != null) {
                int i = this.b;
                Object obj = dVar.a;
                if (obj == null) {
                    l.a();
                }
                this.b = i - d(k, obj);
            }
            ab abVar = ab.a;
        }
        if (dVar.a != null) {
            Object obj2 = dVar.a;
            if (obj2 == null) {
                l.a();
            }
            a(false, k, obj2, v);
        }
        a(this.h);
        return (V) dVar.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x009c, code lost:
    
        throw ((java.lang.Throwable) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(new java.lang.IllegalStateException(r0.getClass().getName() + ".sizeOf() is reporting inconsistent results!"), java.lang.Throwable.class, com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(int r6) {
        /*
            r5 = this;
        L0:
            java.lang.Class<com.bytedance.ies.c.a.ah> r0 = com.bytedance.ies.tools.prefetch.TrimmableLruCache.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            com.bytedance.ies.c.a.ah r0 = (com.bytedance.ies.tools.prefetch.TrimmableLruCache) r0
            monitor-enter(r0)
            int r1 = r0.b     // Catch: java.lang.Throwable -> L9d
            if (r1 < 0) goto L74
            java.util.LinkedHashMap<K, V> r1 = r0.a     // Catch: java.lang.Throwable -> L9d
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L9d
            if (r1 == 0) goto L1b
            int r1 = r0.b     // Catch: java.lang.Throwable -> L9d
            if (r1 != 0) goto L74
        L1b:
            int r1 = r0.b     // Catch: java.lang.Throwable -> L9d
            if (r1 > r6) goto L21
            monitor-exit(r0)
            return
        L21:
            java.util.LinkedHashMap<K, V> r1 = r0.a     // Catch: java.lang.Throwable -> L9d
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L9d
            java.lang.String r2 = "map.entries"
            kotlin.jvm.internal.l.b(r1, r2)     // Catch: java.lang.Throwable -> L9d
            java.lang.Class<java.lang.Iterable> r2 = java.lang.Iterable.class
            java.lang.String r3 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)     // Catch: java.lang.Throwable -> L9d
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L9d
            java.lang.Object r1 = kotlin.collections.s.d(r1)     // Catch: java.lang.Throwable -> L9d
            java.lang.Class<java.util.Map$Entry> r2 = java.util.Map.Entry.class
            java.lang.String r3 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)     // Catch: java.lang.Throwable -> L9d
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L9d
            if (r1 == 0) goto L72
            java.lang.Object r2 = r1.getKey()     // Catch: java.lang.Throwable -> L9d
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L9d
            java.util.LinkedHashMap<K, V> r3 = r0.a     // Catch: java.lang.Throwable -> L9d
            if (r2 != 0) goto L55
            kotlin.jvm.internal.l.a()     // Catch: java.lang.Throwable -> L9d
        L55:
            r3.remove(r2)     // Catch: java.lang.Throwable -> L9d
            int r3 = r0.b     // Catch: java.lang.Throwable -> L9d
            if (r1 != 0) goto L5f
            kotlin.jvm.internal.l.a()     // Catch: java.lang.Throwable -> L9d
        L5f:
            int r4 = r0.d(r2, r1)     // Catch: java.lang.Throwable -> L9d
            int r3 = r3 - r4
            r0.b = r3     // Catch: java.lang.Throwable -> L9d
            int r3 = r0.e     // Catch: java.lang.Throwable -> L9d
            r4 = 1
            int r3 = r3 + r4
            r0.e = r3     // Catch: java.lang.Throwable -> L9d
            monitor-exit(r0)
            r3 = 0
            r0.a(r4, r2, r1, r3)
            goto L0
        L72:
            monitor-exit(r0)
            return
        L74:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L9d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9d
            r1.<init>()     // Catch: java.lang.Throwable -> L9d
            java.lang.Class r2 = r0.getClass()     // Catch: java.lang.Throwable -> L9d
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Throwable -> L9d
            r1.append(r2)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r2 = ".sizeOf() is reporting inconsistent results!"
            r1.append(r2)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L9d
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L9d
            java.lang.Class<java.lang.Throwable> r1 = java.lang.Throwable.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r1, r2)     // Catch: java.lang.Throwable -> L9d
            java.lang.Throwable r6 = (java.lang.Throwable) r6     // Catch: java.lang.Throwable -> L9d
            throw r6     // Catch: java.lang.Throwable -> L9d
        L9d:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.tools.prefetch.TrimmableLruCache.a(int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final V b(K k) {
        w.d dVar = new w.d();
        synchronized (this) {
            dVar.a = this.a.remove(k);
            if (dVar.a != null) {
                int i = this.b;
                Object obj = dVar.a;
                if (obj == null) {
                    l.a();
                }
                this.b = i - d(k, obj);
            }
            ab abVar = ab.a;
        }
        if (dVar.a != null) {
            Object obj2 = dVar.a;
            if (obj2 == null) {
                l.a();
            }
            a(false, k, obj2, null);
        }
        return (V) dVar.a;
    }

    private final int d(K k, V v) {
        int b = b(k, v);
        if (b >= 0) {
            return b;
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Negative size: " + k + '=' + v), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void a() {
        LogUtil.a.a("Start trimming, entry count: " + this.a.size() + '.');
        Iterator<Map.Entry<K, V>> it = ((Map) ZeusTransformUtils.preCheckCast(this.a, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (((Boolean) ZeusTransformUtils.preCheckCast(this.i.invoke(entry.getKey(), entry.getValue()), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                it.remove();
                this.j.invoke(entry.getKey(), entry.getValue());
                this.b -= d(entry.getKey(), entry.getValue());
                LogUtil.a.a("Entry removed: " + entry.getKey() + '.');
            }
        }
    }

    public final void c(K k, V v) {
        a(k, v);
    }

    public synchronized String toString() {
        int i;
        int i2;
        i = this.f;
        i2 = this.g + i;
        return "LruCache[maxSize=" + this.h + ",hits=" + this.f + ",misses=" + this.g + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%%]";
    }
}
