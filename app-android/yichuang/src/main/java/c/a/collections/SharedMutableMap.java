package c.a.collections;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.a.g;
import kotlin.jvm.internal.l;

/* compiled from: SharedMutableMap.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003B\u000f\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0016\u001a\u00020\u0017H\u0096\u0001J\u0016\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00028\u0001H\u0096\u0001¢\u0006\u0002\u0010\u001aJ\u0018\u0010\u001d\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0019\u001a\u00028\u0000H\u0096\u0003¢\u0006\u0002\u0010\u001eJ\t\u0010\u001f\u001a\u00020\u0005H\u0096\u0001J \u0010 \u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00028\u0001H\u0096\u0001¢\u0006\u0002\u0010!J\u001f\u0010\"\u001a\u00020\u00172\u0014\u0010#\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010$H\u0096\u0001J\u0018\u0010%\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0019\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010\u001eR$\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t0\bX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0012\u0010\u000e\u001a\u00020\u000fX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006&"}, d2 = {"Lbytekn/foundation/collections/SharedMutableMap;", "K", "V", "", "useConcurrency", "", "(Z)V", "entries", "", "", "getEntries", "()Ljava/util/Set;", "keys", "getKeys", "size", "", "getSize", "()I", "values", "", "getValues", "()Ljava/util/Collection;", "clear", "", "containsKey", "key", "(Ljava/lang/Object;)Z", "containsValue", "value", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "isEmpty", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "putAll", "from", "", "remove", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SharedMutableMap<K, V> implements Map<K, V>, g {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Map f186a;

    public SharedMutableMap() {
        this(false, 1, null);
    }

    public /* synthetic */ SharedMutableMap(boolean z, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? false : z);
    }

    public Set<Map.Entry<K, V>> a() {
        return this.f186a.entrySet();
    }

    public Set<K> b() {
        return this.f186a.keySet();
    }

    public int c() {
        return this.f186a.size();
    }

    @Override // java.util.Map
    public void clear() {
        this.f186a.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        return this.f186a.containsKey(key);
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return this.f186a.containsValue(value);
    }

    public Collection<V> d() {
        return this.f186a.values();
    }

    @Override // java.util.Map
    public V get(Object key) {
        return (V) this.f186a.get(key);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f186a.isEmpty();
    }

    @Override // java.util.Map
    public V put(K key, V value) {
        return (V) this.f186a.put(key, value);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> from) {
        Map<? extends K, ? extends V> map = (Map) ZeusTransformUtils.wrapperContextForParams(from, Map.class, "com.byted.broadcast.lite");
        l.d(map, "from");
        this.f186a.putAll(map);
    }

    @Override // java.util.Map
    public V remove(Object key) {
        return (V) this.f186a.remove(key);
    }

    public SharedMutableMap(boolean z) {
        this.f186a = (Map) ZeusTransformUtils.preCheckCast(z ? new ConcurrentHashMap() : new LinkedHashMap(0, 0.75f, true), Map.class, "com.byted.broadcast.lite");
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return a();
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        return b();
    }

    @Override // java.util.Map
    public final int size() {
        return c();
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        return d();
    }
}
