package com.bytedance.android.annie.param;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Utils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\bH\u0096\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u0005\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00070\u00068VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/annie/param/JsGsonMap;", "Lcom/bytedance/android/annie/param/GsonMap;", "delegate", "Lcom/google/gson/JsonObject;", "(Lcom/google/gson/JsonObject;)V", "entries", "", "", "", "", "getEntries", "()Ljava/util/Set;", "entries$delegate", "Lkotlin/Lazy;", "values", "", "getValues", "()Ljava/util/Collection;", "get", "key", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.g.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JsGsonMap extends GsonMap {

    /* renamed from: a, reason: collision with root package name */
    private final g f1481a;

    /* renamed from: b, reason: collision with root package name */
    private final JsonObject f1482b;

    @Override // com.bytedance.android.annie.param.GsonMap
    public Set<Map.Entry<String, Object>> c() {
        return (Set) ZeusTransformUtils.preCheckCast(this.f1481a.a(), Set.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsGsonMap(JsonObject jsonObject) {
        super(jsonObject);
        l.d(jsonObject, "delegate");
        this.f1482b = jsonObject;
        this.f1481a = h.a((Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: Utils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a.\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00020\u0001j\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002`\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Ljava/util/LinkedHashSet;", "", "", "", "Lkotlin/collections/LinkedHashSet;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.g.o$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function0<LinkedHashSet<Map.Entry<? extends String, ? extends Object>>> {
        a() {
            super(0);
        }

        /* compiled from: Utils.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001R\u0014\u0010\u0004\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/bytedance/android/annie/param/JsGsonMap$entries$2$1$1", "", "", "", "key", "getKey", "()Ljava/lang/String;", "value", "getValue", "()Ljava/lang/Object;", "annie_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.g.o$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class C0060a implements Map.Entry<String, Object>, kotlin.jvm.internal.a.a {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Map.Entry f1484a;

            @Override // java.util.Map.Entry
            public Object setValue(Object obj) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            C0060a(Map.Entry entry) {
                this.f1484a = (Map.Entry) ZeusTransformUtils.wrapperContextForParams(entry, Map.Entry.class, "com.byted.broadcast.lite");
            }

            @Override // java.util.Map.Entry
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String getKey() {
                Object key = this.f1484a.getKey();
                l.b(key, "it.key");
                return (String) ZeusTransformUtils.preCheckCast(key, String.class, "com.byted.broadcast.lite");
            }

            @Override // java.util.Map.Entry
            public Object getValue() {
                Object e;
                Object value = this.f1484a.getValue();
                l.b(value, "it.value");
                e = r.e((JsonElement) ZeusTransformUtils.preCheckCast(value, JsonElement.class, "com.byted.broadcast.lite"));
                return e;
            }
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LinkedHashSet<Map.Entry<String, Object>> invoke() {
            Set entrySet = JsGsonMap.this.f1482b.entrySet();
            l.b(entrySet, "delegate.entrySet()");
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(entrySet, Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new LinkedHashSet(), Collection.class, "com.byted.broadcast.lite");
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                collection.add(new C0060a((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")));
            }
            return (LinkedHashSet) ZeusTransformUtils.preCheckCast(collection, LinkedHashSet.class, "com.byted.broadcast.lite");
        }
    }

    @Override // com.bytedance.android.annie.param.GsonMap
    public Collection<Object> d() {
        Object e;
        Set entrySet = this.f1482b.entrySet();
        l.b(entrySet, "delegate.entrySet()");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(entrySet, Iterable.class, "com.byted.broadcast.lite");
        Collection<Object> collection = (Collection) ZeusTransformUtils.preCheckCast(new LinkedHashSet(), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue();
            l.b(value, "it.value");
            e = r.e((JsonElement) ZeusTransformUtils.preCheckCast(value, JsonElement.class, "com.byted.broadcast.lite"));
            collection.add(e);
        }
        return collection;
    }

    @Override // com.bytedance.android.annie.param.GsonMap
    public Object b(String str) {
        Object e;
        l.d(str, "key");
        JsonElement jsonElement = this.f1482b.get(str);
        if (jsonElement == null) {
            return null;
        }
        e = r.e(jsonElement);
        return e;
    }
}
