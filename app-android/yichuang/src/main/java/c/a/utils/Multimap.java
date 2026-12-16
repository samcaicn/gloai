package c.a.utils;

import c.a.collections.SharedMutableList;
import c.a.collections.SharedMutableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* compiled from: Multimap.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0004J\u001b\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0011\u0018\u00010\u0010J\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u00132\u0006\u0010\n\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010\u0014J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010J\u001b\u0010\u0016\u001a\u00020\u00172\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001¢\u0006\u0002\u0010\u0018J\u001b\u0010\u0019\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001¢\u0006\u0002\u0010\fJ\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0013R \u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lbytekn/foundation/utils/Multimap;", "K", "V", "", "()V", "mInternalHashMap", "Lbytekn/foundation/collections/SharedMutableMap;", "Lbytekn/foundation/collections/SharedMutableList;", "containsEntry", "", "key", "value", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "containsKey", "(Ljava/lang/Object;)Z", "entrySet", "", "Lbytekn/foundation/utils/Multimap$Entry;", "get", "", "(Ljava/lang/Object;)Ljava/util/Collection;", "keySet", "put", "", "(Ljava/lang/Object;Ljava/lang/Object;)V", "remove", "values", "Entry", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.g.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class Multimap<K, V> {

    /* renamed from: a, reason: collision with root package name */
    private final SharedMutableMap<K, SharedMutableList<V>> f284a = new SharedMutableMap<>(false, 1, null);

    public final void a(K k, V v) {
        SharedMutableList sharedMutableList = (SharedMutableList) ZeusTransformUtils.preCheckCast(this.f284a.get(k), SharedMutableList.class, "com.byted.broadcast.lite");
        if (sharedMutableList == null) {
            SharedMutableList sharedMutableList2 = new SharedMutableList(false, 1, null);
            sharedMutableList2.add(v);
            ((Map) ZeusTransformUtils.preCheckCast(this.f284a, Map.class, "com.byted.broadcast.lite")).put(k, sharedMutableList2);
            return;
        }
        sharedMutableList.add(v);
    }

    public final Set<K> a() {
        return this.f284a.keySet();
    }

    public final Collection<V> a(K k) {
        Object obj = (SharedMutableList) ZeusTransformUtils.preCheckCast(this.f284a.get(k), SharedMutableList.class, "com.byted.broadcast.lite");
        if (obj == null) {
            obj = new ArrayList();
        }
        return (Collection) ZeusTransformUtils.preCheckCast(obj, Collection.class, "com.byted.broadcast.lite");
    }

    public final Collection<V> b() {
        Collection<SharedMutableList<V>> values = this.f284a.values();
        ArrayList arrayList = new ArrayList();
        Iterator<SharedMutableList<V>> it = values.iterator();
        while (it.hasNext()) {
            arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast(it.next(), Collection.class, "com.byted.broadcast.lite"));
        }
        return (Collection) ZeusTransformUtils.preCheckCast(arrayList, Collection.class, "com.byted.broadcast.lite");
    }
}
