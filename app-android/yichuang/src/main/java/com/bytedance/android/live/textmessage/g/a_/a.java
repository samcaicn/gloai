package com.bytedance.android.live.textmessage.g.a_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Comparator;
import java.util.TreeSet;

/* compiled from: FixedSizePriorityQueue.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a<E> extends TreeSet<E> {
    private int a;
    private int b;
    private final boolean c;

    public a(int i, Comparator<E> comparator, boolean z) {
        super((Comparator) ZeusTransformUtils.wrapperContextForParams(comparator, Comparator.class, "com.byted.broadcast.lite"));
        if (i <= 0) {
            throw new IllegalArgumentException("FixedSizePriorityQueue: maxSize <= 0");
        }
        this.a = i;
        this.b = i;
        this.c = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.TreeSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e) {
        int compare;
        if (this.a > 0) {
            boolean add = super.add(e);
            if (add) {
                this.a--;
            }
            return add;
        }
        if (this.c) {
            compare = super.comparator().compare(e, first());
        } else {
            compare = super.comparator().compare(last(), e);
        }
        if (compare <= 0) {
            return false;
        }
        if (this.c) {
            pollFirst();
        } else {
            pollLast();
        }
        if (super.add(e)) {
            this.a--;
        }
        return true;
    }

    @Override // java.util.TreeSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        super.clear();
        this.a = this.b;
    }

    @Override // java.util.TreeSet, java.util.NavigableSet
    public E pollFirst() {
        E e = (E) super.pollFirst();
        if (e != null) {
            this.a++;
        }
        return e;
    }

    @Override // java.util.TreeSet, java.util.NavigableSet
    public E pollLast() {
        E e = (E) super.pollLast();
        if (e != null) {
            this.a++;
        }
        return e;
    }

    @Override // java.util.TreeSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        boolean remove = super.remove(obj);
        if (remove) {
            this.a++;
        }
        return remove;
    }
}
