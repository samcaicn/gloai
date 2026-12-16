package java.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface Enumeration<E> {
    boolean hasMoreElements();

    E nextElement();

    default Iterator<E> asIterator() {
        return new Iterator<E>() { // from class: java.util.Enumeration.1
            @Override // java.util.Iterator
            public boolean hasNext() {
                return Enumeration.this.hasMoreElements();
            }

            @Override // java.util.Iterator
            public E next() {
                return (E) Enumeration.this.nextElement();
            }
        };
    }
}
