package k.a.x;

import io.reactivex.internal.util.NotificationLite;
import k.a.l;
import k.a.t.h.a;

/* compiled from: SerializedSubject.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class b<T> extends c<T> implements a.InterfaceC0026a<Object> {
    public final c<T> a;
    public boolean b;
    public k.a.t.h.a<Object> c;
    public volatile boolean d;

    public b(c<T> cVar) {
        this.a = cVar;
    }

    @Override // k.a.g
    public void D(l<? super T> lVar) {
        this.a.a(lVar);
    }

    public void L() {
        k.a.t.h.a<Object> aVar;
        while (true) {
            synchronized (this) {
                aVar = this.c;
                if (aVar == null) {
                    this.b = false;
                    return;
                }
                this.c = null;
            }
            aVar.b(this);
        }
    }

    @Override // k.a.l
    public void onComplete() {
        if (this.d) {
            return;
        }
        synchronized (this) {
            if (this.d) {
                return;
            }
            this.d = true;
            if (this.b) {
                k.a.t.h.a<Object> aVar = this.c;
                if (aVar == null) {
                    aVar = new k.a.t.h.a<>(4);
                    this.c = aVar;
                }
                aVar.a(NotificationLite.complete());
                return;
            }
            this.b = true;
            this.a.onComplete();
        }
    }

    @Override // k.a.l
    public void onError(Throwable th) {
        if (this.d) {
            k.a.v.a.q(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.d) {
                this.d = true;
                if (this.b) {
                    k.a.t.h.a<Object> aVar = this.c;
                    if (aVar == null) {
                        aVar = new k.a.t.h.a<>(4);
                        this.c = aVar;
                    }
                    aVar.c(NotificationLite.error(th));
                    return;
                }
                this.b = true;
                z = false;
            }
            if (z) {
                k.a.v.a.q(th);
            } else {
                this.a.onError(th);
            }
        }
    }

    @Override // k.a.l
    public void onNext(T t2) {
        if (this.d) {
            return;
        }
        synchronized (this) {
            if (this.d) {
                return;
            }
            if (this.b) {
                k.a.t.h.a<Object> aVar = this.c;
                if (aVar == null) {
                    aVar = new k.a.t.h.a<>(4);
                    this.c = aVar;
                }
                aVar.a(NotificationLite.next(t2));
                return;
            }
            this.b = true;
            this.a.onNext(t2);
            L();
        }
    }

    @Override // k.a.l
    public void onSubscribe(k.a.q.b bVar) {
        boolean z = true;
        if (!this.d) {
            synchronized (this) {
                if (!this.d) {
                    if (this.b) {
                        k.a.t.h.a<Object> aVar = this.c;
                        if (aVar == null) {
                            aVar = new k.a.t.h.a<>(4);
                            this.c = aVar;
                        }
                        aVar.a(NotificationLite.disposable(bVar));
                        return;
                    }
                    this.b = true;
                    z = false;
                }
            }
        }
        if (z) {
            bVar.dispose();
        } else {
            this.a.onSubscribe(bVar);
            L();
        }
    }

    @Override // k.a.t.h.a.InterfaceC0026a, k.a.s.f
    public boolean test(Object obj) {
        return NotificationLite.acceptFull(obj, this.a);
    }
}
