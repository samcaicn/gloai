package k.a.x;

import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import k.a.l;
import k.a.t.h.a;

/* compiled from: BehaviorSubject.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a<T> extends c<T> {

    /* renamed from: h, reason: collision with root package name */
    public static final Object[] f105h = new Object[0];

    /* renamed from: i, reason: collision with root package name */
    public static final C0028a[] f106i = new C0028a[0];

    /* renamed from: j, reason: collision with root package name */
    public static final C0028a[] f107j = new C0028a[0];
    public final AtomicReference<Object> a;
    public final AtomicReference<C0028a<T>[]> b;
    public final ReadWriteLock c;
    public final Lock d;
    public final Lock e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicReference<Throwable> f108f;

    /* renamed from: g, reason: collision with root package name */
    public long f109g;

    /* compiled from: BehaviorSubject.java */
    /* renamed from: k.a.x.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class C0028a<T> implements k.a.q.b, a.InterfaceC0026a<Object> {
        public final l<? super T> a;
        public final a<T> b;
        public boolean c;
        public boolean d;
        public k.a.t.h.a<Object> e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f110f;

        /* renamed from: g, reason: collision with root package name */
        public volatile boolean f111g;

        /* renamed from: h, reason: collision with root package name */
        public long f112h;

        public C0028a(l<? super T> lVar, a<T> aVar) {
            this.a = lVar;
            this.b = aVar;
        }

        public void a() {
            if (this.f111g) {
                return;
            }
            synchronized (this) {
                if (this.f111g) {
                    return;
                }
                if (this.c) {
                    return;
                }
                a<T> aVar = this.b;
                Lock lock = aVar.d;
                lock.lock();
                this.f112h = aVar.f109g;
                Object obj = aVar.a.get();
                lock.unlock();
                this.d = obj != null;
                this.c = true;
                if (obj == null || test(obj)) {
                    return;
                }
                b();
            }
        }

        public void b() {
            k.a.t.h.a<Object> aVar;
            while (!this.f111g) {
                synchronized (this) {
                    aVar = this.e;
                    if (aVar == null) {
                        this.d = false;
                        return;
                    }
                    this.e = null;
                }
                aVar.b(this);
            }
        }

        public void c(Object obj, long j2) {
            if (this.f111g) {
                return;
            }
            if (!this.f110f) {
                synchronized (this) {
                    if (this.f111g) {
                        return;
                    }
                    if (this.f112h == j2) {
                        return;
                    }
                    if (this.d) {
                        k.a.t.h.a<Object> aVar = this.e;
                        if (aVar == null) {
                            aVar = new k.a.t.h.a<>(4);
                            this.e = aVar;
                        }
                        aVar.a(obj);
                        return;
                    }
                    this.c = true;
                    this.f110f = true;
                }
            }
            test(obj);
        }

        @Override // k.a.q.b
        public void dispose() {
            if (this.f111g) {
                return;
            }
            this.f111g = true;
            this.b.N(this);
        }

        @Override // k.a.q.b
        public boolean isDisposed() {
            return this.f111g;
        }

        @Override // k.a.t.h.a.InterfaceC0026a, k.a.s.f
        public boolean test(Object obj) {
            return this.f111g || NotificationLite.accept(obj, this.a);
        }
    }

    public a() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock;
        this.d = reentrantReadWriteLock.readLock();
        this.e = reentrantReadWriteLock.writeLock();
        this.b = new AtomicReference<>(f106i);
        this.a = new AtomicReference<>();
        this.f108f = new AtomicReference<>();
    }

    public static <T> a<T> M() {
        return new a<>();
    }

    @Override // k.a.g
    public void D(l<? super T> lVar) {
        C0028a<T> c0028a = new C0028a<>(lVar, this);
        lVar.onSubscribe(c0028a);
        if (L(c0028a)) {
            if (c0028a.f111g) {
                N(c0028a);
                return;
            } else {
                c0028a.a();
                return;
            }
        }
        Throwable th = this.f108f.get();
        if (th == ExceptionHelper.a) {
            lVar.onComplete();
        } else {
            lVar.onError(th);
        }
    }

    public boolean L(C0028a<T> c0028a) {
        C0028a<T>[] c0028aArr;
        C0028a<T>[] c0028aArr2;
        do {
            c0028aArr = this.b.get();
            if (c0028aArr == f107j) {
                return false;
            }
            int length = c0028aArr.length;
            c0028aArr2 = new C0028a[length + 1];
            System.arraycopy(c0028aArr, 0, c0028aArr2, 0, length);
            c0028aArr2[length] = c0028a;
        } while (!this.b.compareAndSet(c0028aArr, c0028aArr2));
        return true;
    }

    public void N(C0028a<T> c0028a) {
        C0028a<T>[] c0028aArr;
        C0028a<T>[] c0028aArr2;
        do {
            c0028aArr = this.b.get();
            int length = c0028aArr.length;
            if (length == 0) {
                return;
            }
            int i2 = -1;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (c0028aArr[i3] == c0028a) {
                    i2 = i3;
                    break;
                }
                i3++;
            }
            if (i2 < 0) {
                return;
            }
            if (length == 1) {
                c0028aArr2 = f106i;
            } else {
                C0028a<T>[] c0028aArr3 = new C0028a[length - 1];
                System.arraycopy(c0028aArr, 0, c0028aArr3, 0, i2);
                System.arraycopy(c0028aArr, i2 + 1, c0028aArr3, i2, (length - i2) - 1);
                c0028aArr2 = c0028aArr3;
            }
        } while (!this.b.compareAndSet(c0028aArr, c0028aArr2));
    }

    public void O(Object obj) {
        this.e.lock();
        this.f109g++;
        this.a.lazySet(obj);
        this.e.unlock();
    }

    public C0028a<T>[] P(Object obj) {
        AtomicReference<C0028a<T>[]> atomicReference = this.b;
        C0028a<T>[] c0028aArr = f107j;
        C0028a<T>[] andSet = atomicReference.getAndSet(c0028aArr);
        if (andSet != c0028aArr) {
            O(obj);
        }
        return andSet;
    }

    @Override // k.a.l
    public void onComplete() {
        if (this.f108f.compareAndSet(null, ExceptionHelper.a)) {
            Object complete = NotificationLite.complete();
            for (C0028a<T> c0028a : P(complete)) {
                c0028a.c(complete, this.f109g);
            }
        }
    }

    @Override // k.a.l
    public void onError(Throwable th) {
        k.a.t.b.b.d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f108f.compareAndSet(null, th)) {
            k.a.v.a.q(th);
            return;
        }
        Object error = NotificationLite.error(th);
        for (C0028a<T> c0028a : P(error)) {
            c0028a.c(error, this.f109g);
        }
    }

    @Override // k.a.l
    public void onNext(T t2) {
        k.a.t.b.b.d(t2, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f108f.get() != null) {
            return;
        }
        Object next = NotificationLite.next(t2);
        O(next);
        for (C0028a<T> c0028a : this.b.get()) {
            c0028a.c(next, this.f109g);
        }
    }

    @Override // k.a.l
    public void onSubscribe(k.a.q.b bVar) {
        if (this.f108f.get() != null) {
            bVar.dispose();
        }
    }
}
