package com.bytedance.android.live.browser;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Utils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0002H\u0016J\u0012\u0010\u001b\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u0016J\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001a\u001a\u00020\u0002H\u0096\u0002J\b\u0010\u001e\u001a\u00020\u0019H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t0\b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/browser/GsonMap;", "", "", "", "delegate", "Lcom/google/gson/JsonObject;", "(Lcom/google/gson/JsonObject;)V", "entries", "", "", "getEntries", "()Ljava/util/Set;", "entries$delegate", "Lkotlin/Lazy;", "keys", "getKeys", "size", "", "getSize", "()I", "values", "", "getValues", "()Ljava/util/Collection;", "containsKey", "", "key", "containsValue", "value", "get", "isEmpty", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class GsonMap implements Map<String, Object>, kotlin.jvm.internal.a.a {

    /* renamed from: a, reason: collision with root package name */
    private final kotlin.g f2498a;

    /* renamed from: b, reason: collision with root package name */
    private final JsonObject f2499b;

    public Set<Map.Entry<String, Object>> c() {
        return (Set) ZeusTransformUtils.preCheckCast(this.f2498a.a(), Set.class, "com.byted.broadcast.lite");
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* synthetic */ Object compute(String str, BiFunction<? super String, ? super Object, ? extends Object> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* synthetic */ Object computeIfAbsent(String str, Function<? super String, ? extends Object> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* synthetic */ Object computeIfPresent(String str, BiFunction<? super String, ? super Object, ? extends Object> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* synthetic */ Object merge(String str, Object obj, BiFunction<? super Object, ? super Object, ? extends Object> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* synthetic */ Object put(String str, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends Object> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* synthetic */ Object putIfAbsent(String str, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* synthetic */ Object replace(String str, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* synthetic */ boolean replace(String str, Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void replaceAll(BiFunction<? super String, ? super Object, ? extends Object> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public GsonMap(JsonObject jsonObject) {
        kotlin.jvm.internal.l.d(jsonObject, "delegate");
        this.f2499b = jsonObject;
        this.f2498a = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, "com.byted.broadcast.lite"));
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, Object>> entrySet() {
        return c();
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            return b((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }
        return null;
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return a();
    }

    @Override // java.util.Map
    public final int size() {
        return b();
    }

    @Override // java.util.Map
    public final Collection<Object> values() {
        return d();
    }

    public Set<String> a() {
        Set<String> keySet = this.f2499b.keySet();
        kotlin.jvm.internal.l.b(keySet, "delegate.keySet()");
        return keySet;
    }

    public int b() {
        return this.f2499b.size();
    }

    /* compiled from: Utils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a.\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00020\u0001j\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002`\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Ljava/util/LinkedHashSet;", "", "", "", "Lkotlin/collections/LinkedHashSet;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function0<LinkedHashSet<Map.Entry<? extends String, ? extends Object>>> {
        a() {
            super(0);
        }

        /* compiled from: Utils.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001R\u0014\u0010\u0004\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/bytedance/android/live/browser/GsonMap$entries$2$1$1", "", "", "", "key", "getKey", "()Ljava/lang/String;", "value", "getValue", "()Ljava/lang/Object;", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.h$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class C0081a implements Map.Entry<String, Object>, kotlin.jvm.internal.a.a {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Map.Entry f2501a;

            @Override // java.util.Map.Entry
            public Object setValue(Object obj) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            C0081a(Map.Entry entry) {
                this.f2501a = (Map.Entry) ZeusTransformUtils.wrapperContextForParams(entry, Map.Entry.class, "com.byted.broadcast.lite");
            }

            @Override // java.util.Map.Entry
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String getKey() {
                Object key = this.f2501a.getKey();
                kotlin.jvm.internal.l.b(key, "it.key");
                return (String) ZeusTransformUtils.preCheckCast(key, String.class, "com.byted.broadcast.lite");
            }

            @Override // java.util.Map.Entry
            public Object getValue() {
                Object c2;
                Object value = this.f2501a.getValue();
                kotlin.jvm.internal.l.b(value, "it.value");
                c2 = aa.c((JsonElement) ZeusTransformUtils.preCheckCast(value, JsonElement.class, "com.byted.broadcast.lite"));
                return c2;
            }
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LinkedHashSet<Map.Entry<String, Object>> invoke() {
            Set entrySet = GsonMap.this.f2499b.entrySet();
            kotlin.jvm.internal.l.b(entrySet, "delegate.entrySet()");
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(entrySet, Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new LinkedHashSet(), Collection.class, "com.byted.broadcast.lite");
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                collection.add(new C0081a((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")));
            }
            return (LinkedHashSet) ZeusTransformUtils.preCheckCast(collection, LinkedHashSet.class, "com.byted.broadcast.lite");
        }
    }

    public Collection<Object> d() {
        Object c2;
        Set entrySet = this.f2499b.entrySet();
        kotlin.jvm.internal.l.b(entrySet, "delegate.entrySet()");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(entrySet, Iterable.class, "com.byted.broadcast.lite");
        Collection<Object> collection = (Collection) ZeusTransformUtils.preCheckCast(new LinkedHashSet(), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue();
            kotlin.jvm.internal.l.b(value, "it.value");
            c2 = aa.c((JsonElement) ZeusTransformUtils.preCheckCast(value, JsonElement.class, "com.byted.broadcast.lite"));
            collection.add(c2);
        }
        return collection;
    }

    public boolean a(String str) {
        kotlin.jvm.internal.l.d(str, "key");
        return this.f2499b.keySet().contains(str);
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        Set entrySet = this.f2499b.entrySet();
        kotlin.jvm.internal.l.b(entrySet, "delegate.entrySet()");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(entrySet, Iterable.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(iterable, Collection.class) && ((Collection) ZeusTransformUtils.preCheckCast(iterable, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.l.a((JsonElement) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), JsonElement.class, "com.byted.broadcast.lite"), value)) {
                return true;
            }
        }
        return false;
    }

    public Object b(String str) {
        Object c2;
        kotlin.jvm.internal.l.d(str, "key");
        JsonElement jsonElement = this.f2499b.get(str);
        if (jsonElement == null) {
            return null;
        }
        c2 = aa.c(jsonElement);
        return c2;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f2499b.size() == 0;
    }
}
