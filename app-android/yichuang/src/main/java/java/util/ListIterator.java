package java.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface ListIterator<E> extends Iterator<E> {
    void add(E e);

    @Override // java.util.Iterator
    boolean hasNext();

    boolean hasPrevious();

    @Override // java.util.Iterator
    E next();

    int nextIndex();

    E previous();

    int previousIndex();

    @Override // java.util.Iterator
    void remove();

    void set(E e);
}
