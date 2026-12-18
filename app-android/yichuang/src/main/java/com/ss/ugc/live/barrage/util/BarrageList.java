package com.ss.ugc.live.barrage.util;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* compiled from: BarrageList.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0007\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000212B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0018\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u001e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0016J\u0016\u0010\u0010\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0011\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0096\u0003J\u0017\u0010\u0015\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0096\u0001J\u0011\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\bH\u0096\u0003J\u0011\u0010\u0017\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0002H\u0096\u0001J\t\u0010\u0018\u001a\u00020\fH\u0096\u0001J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0096\u0002J\u0011\u0010\u001b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0002H\u0096\u0001J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0016J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\bH\u0016J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0016\u0010!\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0016J\u0010\u0010\"\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\bH\u0016J\u0018\u0010#\u001a\u00020\f2\u000e\u0010$\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020%H\u0016J\u0016\u0010&\u001a\u00020\u000e2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020(H\u0016J\u0016\u0010)\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0016J\u0019\u0010*\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0002H\u0096\u0002J\u000e\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020,H\u0016J\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0016J\u001e\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\bH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\bX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u00063"}, d2 = {"Lcom/ss/ugc/live/barrage/util/BarrageList;", "", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "onChangeListener", "Lcom/ss/ugc/live/barrage/util/BarrageList$OnChangeListener;", "delegate", "(Lcom/ss/ugc/live/barrage/util/BarrageList$OnChangeListener;Ljava/util/List;)V", "size", "", "getSize", "()I", "add", "", "element", "", "index", "addAll", "elements", "", "clear", "contains", "containsAll", MonitorConstants.CONNECT_TYPE_GET, "indexOf", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "parallelStream", "Ljava/util/stream/Stream;", "remove", "removeAll", "removeAt", "removeIf", "filter", "Ljava/util/function/Predicate;", "replaceAll", "operator", "Ljava/util/function/UnaryOperator;", "retainAll", "set", "spliterator", "Ljava/util/Spliterator;", "stream", "subList", "fromIndex", "toIndex", "MutableListIteratorDelegate", "OnChangeListener", "barrage_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.ugc.live.barrage.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class BarrageList implements List<AbsBarrage>, KMutableList {
    private final b a;
    private final List<AbsBarrage> b;

    /* compiled from: BarrageList.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/ss/ugc/live/barrage/util/BarrageList$OnChangeListener;", "", "onAdded", "", "barrage", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "onRemoved", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.d.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface b {
        void a(AbsBarrage absBarrage);

        void b(AbsBarrage absBarrage);
    }

    public int a() {
        return this.b.size();
    }

    @Override // java.util.List
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbsBarrage get(int i) {
        AbsBarrage absBarrage = this.b.get(i);
        l.b(absBarrage, "get(...)");
        return (AbsBarrage) ZeusTransformUtils.preCheckCast(absBarrage, AbsBarrage.class, "com.byted.broadcast.lite");
    }

    public boolean c(AbsBarrage element) {
        l.d(element, "element");
        return this.b.contains(element);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<? extends Object> elements) {
        Collection<?> elements2 = (Collection) ZeusTransformUtils.wrapperContextForParams(elements, Collection.class, "com.byted.broadcast.lite");
        l.d(elements2, "elements");
        return this.b.containsAll(elements2);
    }

    public int d(AbsBarrage element) {
        l.d(element, "element");
        return this.b.indexOf(element);
    }

    public int e(AbsBarrage element) {
        l.d(element, "element");
        return this.b.lastIndexOf(element);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return glide.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) glide.a(this, tArr);
    }

    public BarrageList(b bVar, List<AbsBarrage> list) {
        b onChangeListener = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        List<AbsBarrage> delegate = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(onChangeListener, "onChangeListener");
        l.d(delegate, "delegate");
        this.a = onChangeListener;
        this.b = delegate;
    }

    @Override // java.util.List
    public /* synthetic */ void add(int i, AbsBarrage absBarrage) {
        a(i, (AbsBarrage) ZeusTransformUtils.preCheckCast(absBarrage, AbsBarrage.class, "com.byted.broadcast.lite"));
    }

    @Override // java.util.List, java.util.Collection
    public /* synthetic */ boolean add(Object obj) {
        return a((AbsBarrage) ZeusTransformUtils.preCheckCast(obj, AbsBarrage.class, "com.byted.broadcast.lite"));
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, AbsBarrage.class)) {
            return c((AbsBarrage) ZeusTransformUtils.preCheckCast(obj, AbsBarrage.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, AbsBarrage.class)) {
            return d((AbsBarrage) ZeusTransformUtils.preCheckCast(obj, AbsBarrage.class, "com.byted.broadcast.lite"));
        }
        return -1;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, AbsBarrage.class)) {
            return e((AbsBarrage) ZeusTransformUtils.preCheckCast(obj, AbsBarrage.class, "com.byted.broadcast.lite"));
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, AbsBarrage.class)) {
            return b((AbsBarrage) ZeusTransformUtils.preCheckCast(obj, AbsBarrage.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    @Override // java.util.List
    public /* synthetic */ AbsBarrage set(int i, AbsBarrage absBarrage) {
        return b(i, (AbsBarrage) ZeusTransformUtils.preCheckCast(absBarrage, AbsBarrage.class, "com.byted.broadcast.lite"));
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return a();
    }

    public void a(int i, AbsBarrage element) {
        l.d(element, "element");
        com.ss.ugc.live.barrage.util.b.a(null, 1, null);
        this.b.add(i, element);
        element.a(AbsBarrage.d.VISIBLE);
        this.a.a(element);
    }

    public boolean a(AbsBarrage element) {
        l.d(element, "element");
        com.ss.ugc.live.barrage.util.b.a(null, 1, null);
        boolean add = this.b.add(element);
        element.a(AbsBarrage.d.VISIBLE);
        this.a.a(element);
        return add;
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends AbsBarrage> elements) {
        Collection<? extends AbsBarrage> elements2 = (Collection) ZeusTransformUtils.wrapperContextForParams(elements, Collection.class, "com.byted.broadcast.lite");
        l.d(elements2, "elements");
        com.ss.ugc.live.barrage.util.b.a(null, 1, null);
        boolean addAll = this.b.addAll(elements2);
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(elements2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            AbsBarrage absBarrage = (AbsBarrage) ZeusTransformUtils.preCheckCast(it.next(), AbsBarrage.class, "com.byted.broadcast.lite");
            absBarrage.a(AbsBarrage.d.VISIBLE);
            this.a.a(absBarrage);
        }
        return addAll;
    }

    @Override // java.util.List
    public boolean addAll(int index, Collection<? extends AbsBarrage> elements) {
        Collection<? extends AbsBarrage> elements2 = (Collection) ZeusTransformUtils.wrapperContextForParams(elements, Collection.class, "com.byted.broadcast.lite");
        l.d(elements2, "elements");
        com.ss.ugc.live.barrage.util.b.a(null, 1, null);
        boolean addAll = this.b.addAll(index, elements2);
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(elements2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            AbsBarrage absBarrage = (AbsBarrage) ZeusTransformUtils.preCheckCast(it.next(), AbsBarrage.class, "com.byted.broadcast.lite");
            absBarrage.a(AbsBarrage.d.VISIBLE);
            this.a.a(absBarrage);
        }
        return addAll;
    }

    public AbsBarrage b(int i, AbsBarrage element) {
        l.d(element, "element");
        List<AbsBarrage> list = this.b;
        element.a(AbsBarrage.d.VISIBLE);
        this.a.b(element);
        AbsBarrage absBarrage = list.set(i, element);
        AbsBarrage absBarrage2 = (AbsBarrage) ZeusTransformUtils.preCheckCast(absBarrage, AbsBarrage.class, "com.byted.broadcast.lite");
        absBarrage2.a(AbsBarrage.d.HIDDEN);
        this.a.b(absBarrage2);
        return (AbsBarrage) ZeusTransformUtils.preCheckCast(absBarrage, AbsBarrage.class, "com.byted.broadcast.lite");
    }

    public boolean b(AbsBarrage element) {
        l.d(element, "element");
        com.ss.ugc.live.barrage.util.b.a(null, 1, null);
        boolean remove = this.b.remove(element);
        element.a(AbsBarrage.d.HIDDEN);
        this.a.b(element);
        return remove;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<? extends Object> elements) {
        Collection<?> elements2 = (Collection) ZeusTransformUtils.wrapperContextForParams(elements, Collection.class, "com.byted.broadcast.lite");
        l.d(elements2, "elements");
        com.ss.ugc.live.barrage.util.b.a(null, 1, null);
        boolean removeAll = this.b.removeAll(elements2);
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(elements2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            AbsBarrage absBarrage = (AbsBarrage) ZeusTransformUtils.preCheckCast(it.next(), AbsBarrage.class, "com.byted.broadcast.lite");
            absBarrage.a(AbsBarrage.d.HIDDEN);
            this.a.b(absBarrage);
        }
        return removeAll;
    }

    @Override // java.util.List
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbsBarrage remove(int i) {
        com.ss.ugc.live.barrage.util.b.a(null, 1, null);
        AbsBarrage remove = this.b.remove(i);
        AbsBarrage absBarrage = (AbsBarrage) ZeusTransformUtils.preCheckCast(remove, AbsBarrage.class, "com.byted.broadcast.lite");
        absBarrage.a(AbsBarrage.d.HIDDEN);
        this.a.b(absBarrage);
        return (AbsBarrage) ZeusTransformUtils.preCheckCast(remove, AbsBarrage.class, "com.byted.broadcast.lite");
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        List<AbsBarrage> list = this.b;
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            AbsBarrage absBarrage = (AbsBarrage) ZeusTransformUtils.preCheckCast(it.next(), AbsBarrage.class, "com.byted.broadcast.lite");
            absBarrage.a(AbsBarrage.d.HIDDEN);
            this.a.b(absBarrage);
        }
        list.clear();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<AbsBarrage> iterator() {
        return (Iterator) ZeusTransformUtils.preCheckCast(new a(this.b.listIterator(), this.a), Iterator.class, "com.byted.broadcast.lite");
    }

    @Override // java.util.List
    public ListIterator<AbsBarrage> listIterator() {
        return (ListIterator) ZeusTransformUtils.preCheckCast(new a(this.b.listIterator(), this.a), ListIterator.class, "com.byted.broadcast.lite");
    }

    @Override // java.util.List
    public ListIterator<AbsBarrage> listIterator(int index) {
        return (ListIterator) ZeusTransformUtils.preCheckCast(new a(this.b.listIterator(index), this.a), ListIterator.class, "com.byted.broadcast.lite");
    }

    @Override // java.util.Collection
    public Stream<AbsBarrage> stream() {
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnsupportedOperationException(), Throwable.class, "com.byted.broadcast.lite"));
    }

    @Override // java.util.List
    public List<AbsBarrage> subList(int fromIndex, int toIndex) {
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnsupportedOperationException(), Throwable.class, "com.byted.broadcast.lite"));
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Spliterator<AbsBarrage> spliterator() {
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnsupportedOperationException(), Throwable.class, "com.byted.broadcast.lite"));
    }

    @Override // java.util.Collection
    public Stream<AbsBarrage> parallelStream() {
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnsupportedOperationException(), Throwable.class, "com.byted.broadcast.lite"));
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate<? super AbsBarrage> filter) {
        l.d((Predicate) ZeusTransformUtils.wrapperContextForParams(filter, Predicate.class, "com.byted.broadcast.lite"), "filter");
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnsupportedOperationException(), Throwable.class, "com.byted.broadcast.lite"));
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator<AbsBarrage> operator) {
        l.d((UnaryOperator) ZeusTransformUtils.wrapperContextForParams(operator, UnaryOperator.class, "com.byted.broadcast.lite"), "operator");
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnsupportedOperationException(), Throwable.class, "com.byted.broadcast.lite"));
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<? extends Object> elements) {
        l.d((Collection) ZeusTransformUtils.wrapperContextForParams(elements, Collection.class, "com.byted.broadcast.lite"), "elements");
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnsupportedOperationException(), Throwable.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: BarrageList.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010+\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\t\u0010\u000b\u001a\u00020\fH\u0096\u0003J\t\u0010\r\u001a\u00020\fH\u0096\u0001J\t\u0010\u000e\u001a\u00020\u0002H\u0096\u0002J\t\u0010\u000f\u001a\u00020\u0010H\u0096\u0001J\b\u0010\u0011\u001a\u00020\u0002H\u0016J\t\u0010\u0012\u001a\u00020\u0010H\u0096\u0001J\b\u0010\u0013\u001a\u00020\tH\u0016J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/ss/ugc/live/barrage/util/BarrageList$MutableListIteratorDelegate;", "", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "origin", "onChangeListener", "Lcom/ss/ugc/live/barrage/util/BarrageList$OnChangeListener;", "(Ljava/util/ListIterator;Lcom/ss/ugc/live/barrage/util/BarrageList$OnChangeListener;)V", "current", "add", "", "element", "hasNext", "", "hasPrevious", "next", "nextIndex", "", "previous", "previousIndex", "remove", "set", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.d.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static final class a implements ListIterator<AbsBarrage>, KMutableListIterator {
        private AbsBarrage a;
        private final ListIterator<AbsBarrage> b;
        private final b c;

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.b.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.b.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.b.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.b.previousIndex();
        }

        public a(ListIterator<AbsBarrage> listIterator, b bVar) {
            ListIterator<AbsBarrage> origin = (ListIterator) ZeusTransformUtils.wrapperContextForParams(listIterator, ListIterator.class, "com.byted.broadcast.lite");
            b onChangeListener = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
            l.d(origin, "origin");
            l.d(onChangeListener, "onChangeListener");
            this.b = origin;
            this.c = onChangeListener;
        }

        @Override // java.util.ListIterator
        public /* synthetic */ void add(AbsBarrage absBarrage) {
            a((AbsBarrage) ZeusTransformUtils.preCheckCast(absBarrage, AbsBarrage.class, "com.byted.broadcast.lite"));
        }

        @Override // java.util.ListIterator
        public /* synthetic */ void set(AbsBarrage absBarrage) {
            b((AbsBarrage) ZeusTransformUtils.preCheckCast(absBarrage, AbsBarrage.class, "com.byted.broadcast.lite"));
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbsBarrage next() {
            AbsBarrage next = this.b.next();
            this.a = (AbsBarrage) ZeusTransformUtils.preCheckCast(next, AbsBarrage.class, "com.byted.broadcast.lite");
            return (AbsBarrage) ZeusTransformUtils.preCheckCast(next, AbsBarrage.class, "com.byted.broadcast.lite");
        }

        @Override // java.util.ListIterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbsBarrage previous() {
            AbsBarrage previous = this.b.previous();
            this.a = (AbsBarrage) ZeusTransformUtils.preCheckCast(previous, AbsBarrage.class, "com.byted.broadcast.lite");
            return (AbsBarrage) ZeusTransformUtils.preCheckCast(previous, AbsBarrage.class, "com.byted.broadcast.lite");
        }

        public void a(AbsBarrage element) {
            l.d(element, "element");
            ListIterator<AbsBarrage> listIterator = this.b;
            element.a(AbsBarrage.d.VISIBLE);
            this.c.a(element);
            listIterator.add(element);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            this.b.remove();
            AbsBarrage absBarrage = this.a;
            if (absBarrage != null) {
                absBarrage.a(AbsBarrage.d.HIDDEN);
                this.c.b(absBarrage);
            }
        }

        public void b(AbsBarrage element) {
            l.d(element, "element");
            ListIterator<AbsBarrage> listIterator = this.b;
            element.a(AbsBarrage.d.VISIBLE);
            this.c.a(element);
            listIterator.set(element);
            AbsBarrage absBarrage = this.a;
            if (absBarrage != null) {
                absBarrage.a(AbsBarrage.d.HIDDEN);
                this.c.b(absBarrage);
            }
        }
    }
}
