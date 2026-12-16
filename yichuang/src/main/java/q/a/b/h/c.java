package q.a.b.h;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: IdentityScopeObject.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class c<K, T> implements a<K, T> {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap<K, Reference<T>> f85611a = new HashMap<>();

    /* renamed from: b, reason: collision with root package name */
    public final ReentrantLock f85612b = new ReentrantLock();

    @Override // q.a.b.h.a
    public void a(K k2, T t2) {
        this.f85611a.put(k2, new WeakReference(t2));
    }

    @Override // q.a.b.h.a
    public T b(K k2) {
        Reference<T> reference = this.f85611a.get(k2);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // q.a.b.h.a
    public void c(int i2) {
    }

    @Override // q.a.b.h.a
    public void clear() {
        this.f85612b.lock();
        try {
            this.f85611a.clear();
        } finally {
            this.f85612b.unlock();
        }
    }

    @Override // q.a.b.h.a
    public void d(Iterable<K> iterable) {
        this.f85612b.lock();
        try {
            Iterator<K> iterator2 = iterable.iterator2();
            while (iterator2.getHasNext()) {
                this.f85611a.remove(iterator2.next());
            }
        } finally {
            this.f85612b.unlock();
        }
    }

    @Override // q.a.b.h.a
    public T get(K k2) {
        this.f85612b.lock();
        try {
            Reference<T> reference = this.f85611a.get(k2);
            if (reference != null) {
                return reference.get();
            }
            return null;
        } finally {
            this.f85612b.unlock();
        }
    }

    @Override // q.a.b.h.a
    public void lock() {
        this.f85612b.lock();
    }

    @Override // q.a.b.h.a
    public void put(K k2, T t2) {
        this.f85612b.lock();
        try {
            this.f85611a.put(k2, new WeakReference(t2));
        } finally {
            this.f85612b.unlock();
        }
    }

    @Override // q.a.b.h.a
    public void remove(K k2) {
        this.f85612b.lock();
        try {
            this.f85611a.remove(k2);
        } finally {
            this.f85612b.unlock();
        }
    }

    @Override // q.a.b.h.a
    public void unlock() {
        this.f85612b.unlock();
    }
}
