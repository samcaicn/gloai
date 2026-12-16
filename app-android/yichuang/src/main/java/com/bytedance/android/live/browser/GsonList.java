package com.bytedance.android.live.browser;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Utils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010*\n\u0002\b\b\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u001fB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\u0018\u0010\r\u001a\u00020\u000b2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000fH\u0016J\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0007H\u0096\u0002J\u0012\u0010\u0012\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0013\u001a\u00020\u000bH\u0016J\u0011\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0015H\u0096\u0002J\u0012\u0010\u0016\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0018H\u0016J\u0018\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J \u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0016J\u0013\u0010\u001c\u001a\u0002H\u001d\"\u0004\b\u0000\u0010\u001dH\u0002¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006 "}, d2 = {"Lcom/bytedance/android/live/browser/GsonList;", "", "", "delegate", "Lcom/google/gson/JsonArray;", "(Lcom/google/gson/JsonArray;)V", "size", "", "getSize", "()I", "contains", "", "element", "containsAll", "elements", "", "get", "index", "indexOf", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "subList", "fromIndex", "toIndex", "unsupported", "T", "()Ljava/lang/Object;", "ListItrImpl", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class GsonList implements List<Object>, kotlin.jvm.internal.a.a {

    /* renamed from: a, reason: collision with root package name */
    private final JsonArray f2478a;

    @Override // java.util.List
    public void add(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public Object remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator<Object> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public Object set(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public void sort(Comparator<? super Object> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return kotlin.jvm.internal.f.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) kotlin.jvm.internal.f.a(this, tArr);
    }

    /* compiled from: Utils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "index", "", "<anonymous parameter 1>", "Lcom/google/gson/JsonElement;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c extends kotlin.jvm.internal.m implements Function2<Integer, JsonElement, Boolean> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f2488a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2489b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i, int i2) {
            super(2);
            this.f2488a = i;
            this.f2489b = i2;
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (JsonElement) ZeusTransformUtils.preCheckCast(obj2, JsonElement.class, "com.byted.broadcast.lite")));
        }

        public final boolean a(int i, JsonElement jsonElement) {
            return this.f2488a <= i && this.f2489b > i;
        }
    }

    /* compiled from: Utils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/google/gson/JsonElement;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.g$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d extends kotlin.jvm.internal.m implements Function1<JsonElement, Object> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f2490a = new d();

        d() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((JsonElement) ZeusTransformUtils.preCheckCast(obj, JsonElement.class, "com.byted.broadcast.lite"));
        }

        public final Object a(JsonElement jsonElement) {
            Object c2;
            if (jsonElement == null) {
                return null;
            }
            c2 = aa.c(jsonElement);
            return c2;
        }
    }

    public GsonList(JsonArray jsonArray) {
        kotlin.jvm.internal.l.d(jsonArray, "delegate");
        this.f2478a = jsonArray;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return a();
    }

    public int a() {
        return this.f2478a.size();
    }

    @Override // java.util.List
    public Object get(int index) {
        Object c2;
        JsonElement jsonElement = this.f2478a.get(index);
        if (jsonElement == null) {
            return null;
        }
        c2 = aa.c(jsonElement);
        return c2;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List
    public ListIterator<Object> listIterator() {
        return (ListIterator) ZeusTransformUtils.preCheckCast(new a(this, 0, 1, null), ListIterator.class, "com.byted.broadcast.lite");
    }

    @Override // java.util.List
    public ListIterator<Object> listIterator(int index) {
        return (ListIterator) ZeusTransformUtils.preCheckCast(new a(index), ListIterator.class, "com.byted.broadcast.lite");
    }

    /* compiled from: Utils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0010(\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\t\u0010\u0007\u001a\u00020\bH\u0096\u0002J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0096\u0002R\u001c\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"com/bytedance/android/live/browser/GsonList$iterator$1", "", "", "itr", "", "Lcom/google/gson/JsonElement;", "kotlin.jvm.PlatformType", "hasNext", "", "next", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements Iterator<Object>, kotlin.jvm.internal.a.a {

        /* renamed from: b, reason: collision with root package name */
        private final Iterator<JsonElement> f2486b;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        b() {
            Iterator<JsonElement> it = GsonList.this.f2478a.iterator();
            kotlin.jvm.internal.l.b(it, "delegate.iterator()");
            this.f2486b = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f2486b.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            Object c2;
            JsonElement jsonElement = (JsonElement) ZeusTransformUtils.preCheckCast(this.f2486b.next(), JsonElement.class, "com.byted.broadcast.lite");
            if (jsonElement == null) {
                return null;
            }
            c2 = aa.c(jsonElement);
            return c2;
        }
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<Object> iterator() {
        return (Iterator) ZeusTransformUtils.preCheckCast(new b(), Iterator.class, "com.byted.broadcast.lite");
    }

    @Override // java.util.List
    public List<Object> subList(int fromIndex, int toIndex) {
        Iterator it = this.f2478a.iterator();
        kotlin.jvm.internal.l.b(it, "delegate.iterator()");
        return kotlin.d.h.g(kotlin.d.h.c(kotlin.d.h.a(kotlin.d.h.a(it), (Function2) ZeusTransformUtils.preCheckCast(new c(fromIndex, toIndex), Function2.class, "com.byted.broadcast.lite")), (Function1) ZeusTransformUtils.preCheckCast(d.f2490a, Function1.class, "com.byted.broadcast.lite")));
    }

    /* compiled from: Utils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010*\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\u0007\u001a\u00020\bH\u0096\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/browser/GsonList$ListItrImpl;", "", "", "cursor", "", "(Lcom/bytedance/android/live/browser/GsonList;I)V", "lastRet", "hasNext", "", "hasPrevious", "next", "nextIndex", "previous", "previousIndex", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private final class a implements ListIterator<Object>, kotlin.jvm.internal.a.a {

        /* renamed from: b, reason: collision with root package name */
        private int f2480b;

        /* renamed from: c, reason: collision with root package name */
        private int f2481c;

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public a(int i) {
            this.f2481c = i;
            this.f2480b = -1;
        }

        public /* synthetic */ a(GsonList gsonList, int i, int i2, kotlin.jvm.internal.g gVar) {
            this((i2 & 1) != 0 ? 0 : i);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f2481c < GsonList.this.f2478a.size();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f2481c > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f2481c;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f2481c - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            Object c2;
            JsonArray jsonArray = GsonList.this.f2478a;
            int i = this.f2481c;
            this.f2481c = i + 1;
            this.f2480b = i;
            JsonElement jsonElement = jsonArray.get(i);
            if (jsonElement == null) {
                return null;
            }
            c2 = aa.c(jsonElement);
            return c2;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            Object c2;
            JsonArray jsonArray = GsonList.this.f2478a;
            int i = this.f2481c - 1;
            this.f2481c = i;
            this.f2480b = i;
            JsonElement jsonElement = jsonArray.get(i);
            if (jsonElement == null) {
                return null;
            }
            c2 = aa.c(jsonElement);
            return c2;
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object element) {
        return ((Boolean) ZeusTransformUtils.preCheckCast(b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<? extends Object> elements) {
        kotlin.jvm.internal.l.d((Collection) ZeusTransformUtils.wrapperContextForParams(elements, Collection.class, "com.byted.broadcast.lite"), "elements");
        return ((Boolean) ZeusTransformUtils.preCheckCast(b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    @Override // java.util.List
    public int indexOf(Object element) {
        return ((Number) ZeusTransformUtils.preCheckCast(b(), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    @Override // java.util.List
    public int lastIndexOf(Object element) {
        return ((Number) ZeusTransformUtils.preCheckCast(b(), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    private final <T> T b() {
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnsupportedOperationException("Operation not supported."), Throwable.class, "com.byted.broadcast.lite"));
    }
}
