package com.bytedance.android.live.core.setting.v2.cache;

import com.bytedance.android.live.core.setting.v2.cache.ICacheManger;
import com.bytedance.android.live.core.setting.v2.storage.LocalUpdateManger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CacheManger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016J\u0016\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0013H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016J1\u0010\u0015\u001a\u0004\u0018\u00010\b\"\u0004\b\u0000\u0010\u00162\u0006\u0010\u000e\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u0001H\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0002\u0010\u001aJ9\u0010\u001b\u001a\u0004\u0018\u00010\b\"\u0004\b\u0000\u0010\u00162\u0006\u0010\u000e\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u0001H\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¢\u0006\u0002\u0010\u001cJ,\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0013H\u0016J\u001e\u0010!\u001a\u00020\"2\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0013H\u0016J$\u0010$\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0013H\u0002J$\u0010%\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0013H\u0002J$\u0010&\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0013H\u0016J$\u0010'\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0013H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/bytedance/android/live/core/setting/v2/cache/CacheManger;", "Lcom/bytedance/android/live/core/setting/v2/cache/ICacheManger;", "()V", "mLocalUpdateManger", "Lcom/bytedance/android/live/core/setting/v2/storage/LocalUpdateManger;", "mObjectCache", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "mOnlyRemoteCache", "mStickyCache", "clearAll", "", "containsKey", "key", "valueCacheType", "Lcom/bytedance/android/live/core/setting/v2/cache/ICacheManger$CacheType;", "containsTestKey", "getCacheMap", "", "getTestOriginValue", "getTestValue", "T", "defaultValue", "type", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "getValue", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/reflect/Type;Lcom/bytedance/android/live/core/setting/v2/cache/ICacheManger$CacheType;)Ljava/lang/Object;", "update", "operation", "Lcom/bytedance/android/live/core/setting/v2/cache/ICacheManger$Operation;", "map", "updateCacheAllMap", "", "allCacheMap", "updateObject", "updateSticky", "updateTest", "updateTransient", "live-setting_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.setting.a.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CacheManger implements ICacheManger {

    /* renamed from: a, reason: collision with root package name */
    private LocalUpdateManger f3516a = new LocalUpdateManger();

    /* renamed from: b, reason: collision with root package name */
    private ConcurrentHashMap<String, Object> f3517b = new ConcurrentHashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<String, Object> f3518c = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Object> d = new ConcurrentHashMap<>();

    @Override // com.bytedance.android.live.core.setting.v2.cache.ICacheManger
    public boolean update(ICacheManger.a aVar, ICacheManger.b bVar, Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(aVar, "type");
        l.d(bVar, "operation");
        l.d(map2, "map");
        int i = b.f3519a[aVar.ordinal()];
        if (i == 1) {
            return this.f3516a.update(bVar, map2);
        }
        if (i == 2) {
            return b(bVar, map2);
        }
        if (i == 3) {
            return c(bVar, map2);
        }
        if (i == 4) {
            return d(bVar, map2);
        }
        throw new kotlin.l();
    }

    public boolean a(ICacheManger.b bVar, Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(bVar, "operation");
        l.d(map2, "map");
        return this.f3516a.a(bVar, map2);
    }

    public <T> Object a(String str, T t, Type type) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        l.d(str, "key");
        return this.f3516a.b(str, t, type2);
    }

    public boolean a(String str) {
        l.d(str, "key");
        return this.f3516a.a(str);
    }

    public Object b(String str) {
        l.d(str, "key");
        return this.f3516a.b(str);
    }

    public <T> Object a(String str, T t, Type type, ICacheManger.a aVar) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        l.d(str, "key");
        l.d(aVar, "valueCacheType");
        int i = b.f3520b[aVar.ordinal()];
        if (i == 1) {
            return this.f3516a.a(str, t, type2);
        }
        if (i == 2) {
            return this.f3518c.get(str);
        }
        if (i == 3) {
            return this.f3517b.get(str);
        }
        if (i == 4) {
            return this.d.get(str);
        }
        throw new kotlin.l();
    }

    public boolean a(String str, ICacheManger.a aVar) {
        l.d(str, "key");
        l.d(aVar, "valueCacheType");
        int i = b.f3521c[aVar.ordinal()];
        if (i == 1) {
            return this.f3517b.containsKey(str);
        }
        if (i == 2) {
            return this.f3518c.containsKey(str);
        }
        if (i != 3) {
            return false;
        }
        return this.d.containsKey(str);
    }

    public Map<String, Object> a() {
        return this.f3516a.b();
    }

    public void a(Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "allCacheMap");
        this.f3516a.a(map2);
    }

    public boolean b() {
        this.f3517b.clear();
        this.d.clear();
        return this.f3516a.a();
    }

    private final boolean b(ICacheManger.b bVar, Map<String, ? extends Object> map) {
        Map<? extends String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        int i = b.d[bVar.ordinal()];
        if (i == 1) {
            Iterator<Map.Entry<? extends String, ? extends Object>> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                this.f3518c.remove(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getKey());
            }
        } else if (i == 2) {
            this.f3518c.putAll(map2);
        } else {
            throw new kotlin.l();
        }
        return true;
    }

    private final boolean c(ICacheManger.b bVar, Map<String, ? extends Object> map) {
        Map<? extends String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        int i = b.e[bVar.ordinal()];
        if (i == 1) {
            Iterator<Map.Entry<? extends String, ? extends Object>> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                this.f3517b.remove(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getKey());
            }
        } else if (i == 2) {
            this.f3517b.putAll(map2);
        } else {
            throw new kotlin.l();
        }
        return true;
    }

    private final boolean d(ICacheManger.b bVar, Map<String, ? extends Object> map) {
        Map<? extends String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        int i = b.f[bVar.ordinal()];
        if (i == 1) {
            Iterator<Map.Entry<? extends String, ? extends Object>> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                this.d.remove(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getKey());
            }
        } else if (i == 2) {
            this.d.putAll(map2);
        } else {
            throw new kotlin.l();
        }
        return true;
    }
}
