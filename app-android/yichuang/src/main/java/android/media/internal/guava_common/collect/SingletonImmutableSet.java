package android.media.internal.guava_common.collect;

import android.media.internal.guava_common.base.Preconditions;
import javax.annotation.CheckForNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public final class SingletonImmutableSet<E> extends ImmutableSet<E> {
    final transient E element;

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SingletonImmutableSet(E e) {
        this.element = (E) Preconditions.checkNotNull(e);
    }

    @Override // android.media.internal.guava_common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
    public boolean contains(@CheckForNull Object obj) {
        return this.element.equals(obj);
    }

    @Override // android.media.internal.guava_common.collect.ImmutableSet, android.media.internal.guava_common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public UnmodifiableIterator<E> iterator() {
        return Iterators.singletonIterator(this.element);
    }

    @Override // android.media.internal.guava_common.collect.ImmutableSet
    public ImmutableList<E> asList() {
        return ImmutableList.of((Object) this.element);
    }

    @Override // android.media.internal.guava_common.collect.ImmutableCollection
    int copyIntoArray(Object[] objArr, int i) {
        objArr[i] = this.element;
        return i + 1;
    }

    @Override // android.media.internal.guava_common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.element.hashCode();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.element.toString() + ']';
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.media.internal.guava_common.collect.ImmutableSet, android.media.internal.guava_common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }
}
