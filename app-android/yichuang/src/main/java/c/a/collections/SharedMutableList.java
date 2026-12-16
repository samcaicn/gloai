package c.a.collections;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.a.e;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: SharedMutableList.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\n\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0016\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010\fJ\u001e\u0010\n\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0096\u0001J\u0017\u0010\u0010\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0096\u0001J\t\u0010\u0013\u001a\u00020\rH\u0096\u0001J\u0016\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0003¢\u0006\u0002\u0010\fJ\u0017\u0010\u0015\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0096\u0001J\u0016\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u0007H\u0096\u0003¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010\u0019J\t\u0010\u001a\u001a\u00020\u0004H\u0096\u0001J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0096\u0003J\u0016\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010\u0019J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0096\u0001J\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010\u000e\u001a\u00020\u0007H\u0096\u0001J\u0016\u0010 \u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010\fJ\u0017\u0010!\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0096\u0001J\u0016\u0010\"\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0002\u0010\u0017J\u0017\u0010#\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0096\u0001J\u001e\u0010$\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0003¢\u0006\u0002\u0010%J\u001f\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0007H\u0096\u0001R\u0012\u0010\u0006\u001a\u00020\u0007X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006)"}, d2 = {"Lbytekn/foundation/collections/SharedMutableList;", "V", "", "useConcurrency", "", "(Z)V", "size", "", "getSize", "()I", "add", "element", "(Ljava/lang/Object;)Z", "", "index", "(ILjava/lang/Object;)V", "addAll", "elements", "", "clear", "contains", "containsAll", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "remove", "removeAll", "removeAt", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "fromIndex", "toIndex", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SharedMutableList<V> implements List<V>, e {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ List f185a;

    public SharedMutableList() {
        this(false, 1, null);
    }

    public /* synthetic */ SharedMutableList(boolean z, int i, g gVar) {
        this((i & 1) != 0 ? false : z);
    }

    public int a() {
        return this.f185a.size();
    }

    public V a(int i) {
        return (V) this.f185a.remove(i);
    }

    @Override // java.util.List
    public void add(int index, V element) {
        this.f185a.add(index, element);
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(V element) {
        return this.f185a.add(element);
    }

    @Override // java.util.List
    public boolean addAll(int index, Collection<? extends V> elements) {
        Collection collection = (Collection) ZeusTransformUtils.wrapperContextForParams(elements, Collection.class, "com.byted.broadcast.lite");
        l.d(collection, "elements");
        return this.f185a.addAll(index, collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends V> elements) {
        Collection collection = (Collection) ZeusTransformUtils.wrapperContextForParams(elements, Collection.class, "com.byted.broadcast.lite");
        l.d(collection, "elements");
        return this.f185a.addAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.f185a.clear();
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object element) {
        return this.f185a.contains(element);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<? extends Object> elements) {
        Collection<?> collection = (Collection) ZeusTransformUtils.wrapperContextForParams(elements, Collection.class, "com.byted.broadcast.lite");
        l.d(collection, "elements");
        return this.f185a.containsAll(collection);
    }

    @Override // java.util.List
    public V get(int index) {
        return (V) this.f185a.get(index);
    }

    @Override // java.util.List
    public int indexOf(Object element) {
        return this.f185a.indexOf(element);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f185a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<V> iterator() {
        return this.f185a.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object element) {
        return this.f185a.lastIndexOf(element);
    }

    @Override // java.util.List
    public ListIterator<V> listIterator() {
        return this.f185a.listIterator();
    }

    @Override // java.util.List
    public ListIterator<V> listIterator(int index) {
        return this.f185a.listIterator(index);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object element) {
        return this.f185a.remove(element);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<? extends Object> elements) {
        Collection<?> collection = (Collection) ZeusTransformUtils.wrapperContextForParams(elements, Collection.class, "com.byted.broadcast.lite");
        l.d(collection, "elements");
        return this.f185a.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<? extends Object> elements) {
        Collection<?> collection = (Collection) ZeusTransformUtils.wrapperContextForParams(elements, Collection.class, "com.byted.broadcast.lite");
        l.d(collection, "elements");
        return this.f185a.retainAll(collection);
    }

    @Override // java.util.List
    public V set(int index, V element) {
        return (V) this.f185a.set(index, element);
    }

    @Override // java.util.List
    public List<V> subList(int fromIndex, int toIndex) {
        return this.f185a.subList(fromIndex, toIndex);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return f.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) f.a(this, tArr);
    }

    public SharedMutableList(boolean z) {
        List list;
        if (z) {
            list = Collections.synchronizedList((List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite"));
            l.b(list, "Collections.synchronizedList(mutableListOf())");
        } else {
            list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        }
        this.f185a = list;
    }

    @Override // java.util.List
    public final V remove(int i) {
        return a(i);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return a();
    }
}
