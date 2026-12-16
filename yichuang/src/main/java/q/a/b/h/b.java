package q.a.b.h;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: IdentityScopeLong.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class b<T> implements a<Long, T> {

    /* renamed from: a, reason: collision with root package name */
    public final q.a.b.i.c<Reference<T>> f85609a = new q.a.b.i.c<>();

    /* renamed from: b, reason: collision with root package name */
    public final ReentrantLock f85610b = new ReentrantLock();

    @Override // q.a.b.h.a
    public void c(int i2) {
        this.f85609a.e(i2);
    }

    @Override // q.a.b.h.a
    public void clear() {
        this.f85610b.lock();
        try {
            this.f85609a.a();
        } finally {
            this.f85610b.unlock();
        }
    }

    @Override // q.a.b.h.a
    public void d(Iterable<Long> iterable) {
        this.f85610b.lock();
        try {
            Iterator<Long> iterator2 = iterable.iterator2();
            while (iterator2.getHasNext()) {
                this.f85609a.d(iterator2.next().longValue());
            }
        } finally {
            this.f85610b.unlock();
        }
    }

    @Override // q.a.b.h.a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public T get(Long l2) {
        return f(l2.longValue());
    }

    public T f(long j2) {
        this.f85610b.lock();
        try {
            Reference<T> b2 = this.f85609a.b(j2);
            if (b2 != null) {
                return b2.get();
            }
            return null;
        } finally {
            this.f85610b.unlock();
        }
    }

    public T g(long j2) {
        Reference<T> b2 = this.f85609a.b(j2);
        if (b2 != null) {
            return b2.get();
        }
        return null;
    }

    @Override // q.a.b.h.a
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public T b(Long l2) {
        return g(l2.longValue());
    }

    @Override // q.a.b.h.a
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void put(Long l2, T t2) {
        j(l2.longValue(), t2);
    }

    public void j(long j2, T t2) {
        this.f85610b.lock();
        try {
            this.f85609a.c(j2, new WeakReference(t2));
        } finally {
            this.f85610b.unlock();
        }
    }

    public void k(long j2, T t2) {
        this.f85609a.c(j2, new WeakReference(t2));
    }

    @Override // q.a.b.h.a
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public void a(Long l2, T t2) {
        k(l2.longValue(), t2);
    }

    @Override // q.a.b.h.a
    public void lock() {
        this.f85610b.lock();
    }

    @Override // q.a.b.h.a
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void remove(Long l2) {
        this.f85610b.lock();
        try {
            this.f85609a.d(l2.longValue());
        } finally {
            this.f85610b.unlock();
        }
    }

    @Override // q.a.b.h.a
    public void unlock() {
        this.f85610b.unlock();
    }
}
