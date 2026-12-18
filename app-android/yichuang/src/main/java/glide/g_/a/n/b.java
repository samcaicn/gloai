package glide.g_.a.n;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;

/* compiled from: ErrorRequestCoordinator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class b implements RequestCoordinator, c {
    public final Object a;

    @Nullable
    public final RequestCoordinator b;

    /* renamed from: c, reason: collision with root package name */
    public volatile c f1272c;

    /* renamed from: d, reason: collision with root package name */
    public volatile c f1273d;

    /* renamed from: e, reason: collision with root package name */
    @GuardedBy("requestLock")
    public RequestCoordinator.RequestState f1274e;

    /* renamed from: f, reason: collision with root package name */
    @GuardedBy("requestLock")
    public RequestCoordinator.RequestState f1275f;

    public b(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f1274e = requestState;
        this.f1275f = requestState;
        this.a = obj;
        this.b = requestCoordinator;
    }

    public void a(c cVar) {
        synchronized (this.a) {
            if (!cVar.equals(this.f1273d)) {
                this.f1274e = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator.RequestState requestState = this.f1275f;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState != requestState2) {
                    this.f1275f = requestState2;
                    this.f1273d.begin();
                }
                return;
            }
            this.f1275f = RequestCoordinator.RequestState.FAILED;
            RequestCoordinator requestCoordinator = this.b;
            if (requestCoordinator != null) {
                requestCoordinator.a(this);
            }
        }
    }

    @Override // glide.g_.a.n.c
    public boolean b() {
        boolean z;
        synchronized (this.a) {
            z = this.f1272c.b() || this.f1273d.b();
        }
        return z;
    }

    @Override // glide.g_.a.n.c
    public void begin() {
        synchronized (this.a) {
            RequestCoordinator.RequestState requestState = this.f1274e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState != requestState2) {
                this.f1274e = requestState2;
                this.f1272c.begin();
            }
        }
    }

    public RequestCoordinator c() {
        RequestCoordinator c2;
        synchronized (this.a) {
            RequestCoordinator requestCoordinator = this.b;
            c2 = requestCoordinator != null ? requestCoordinator.c() : this;
        }
        return c2;
    }

    @Override // glide.g_.a.n.c
    public void clear() {
        synchronized (this.a) {
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f1274e = requestState;
            this.f1272c.clear();
            if (this.f1275f != requestState) {
                this.f1275f = requestState;
                this.f1273d.clear();
            }
        }
    }

    @Override // glide.g_.a.n.c
    public boolean d(c cVar) {
        if (!(cVar instanceof b)) {
            return false;
        }
        b bVar = (b) cVar;
        return this.f1272c.d(bVar.f1272c) && this.f1273d.d(bVar.f1273d);
    }

    public boolean e(c cVar) {
        boolean z;
        synchronized (this.a) {
            z = m() && k(cVar);
        }
        return z;
    }

    @Override // glide.g_.a.n.c
    public boolean f() {
        boolean z;
        synchronized (this.a) {
            RequestCoordinator.RequestState requestState = this.f1274e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.CLEARED;
            z = requestState == requestState2 && this.f1275f == requestState2;
        }
        return z;
    }

    public boolean g(c cVar) {
        boolean z;
        synchronized (this.a) {
            z = n() && k(cVar);
        }
        return z;
    }

    public void h(c cVar) {
        synchronized (this.a) {
            if (cVar.equals(this.f1272c)) {
                this.f1274e = RequestCoordinator.RequestState.SUCCESS;
            } else if (cVar.equals(this.f1273d)) {
                this.f1275f = RequestCoordinator.RequestState.SUCCESS;
            }
            RequestCoordinator requestCoordinator = this.b;
            if (requestCoordinator != null) {
                requestCoordinator.h(this);
            }
        }
    }

    @Override // glide.g_.a.n.c
    public boolean i() {
        boolean z;
        synchronized (this.a) {
            RequestCoordinator.RequestState requestState = this.f1274e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.SUCCESS;
            z = requestState == requestState2 || this.f1275f == requestState2;
        }
        return z;
    }

    @Override // glide.g_.a.n.c
    public boolean isRunning() {
        boolean z;
        synchronized (this.a) {
            RequestCoordinator.RequestState requestState = this.f1274e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            z = requestState == requestState2 || this.f1275f == requestState2;
        }
        return z;
    }

    public boolean j(c cVar) {
        boolean z;
        synchronized (this.a) {
            z = l() && k(cVar);
        }
        return z;
    }

    @GuardedBy("requestLock")
    public final boolean k(c cVar) {
        return cVar.equals(this.f1272c) || (this.f1274e == RequestCoordinator.RequestState.FAILED && cVar.equals(this.f1273d));
    }

    @GuardedBy("requestLock")
    public final boolean l() {
        RequestCoordinator requestCoordinator = this.b;
        return requestCoordinator == null || requestCoordinator.j(this);
    }

    @GuardedBy("requestLock")
    public final boolean m() {
        RequestCoordinator requestCoordinator = this.b;
        return requestCoordinator == null || requestCoordinator.e(this);
    }

    @GuardedBy("requestLock")
    public final boolean n() {
        RequestCoordinator requestCoordinator = this.b;
        return requestCoordinator == null || requestCoordinator.g(this);
    }

    public void o(c cVar, c cVar2) {
        this.f1272c = cVar;
        this.f1273d = cVar2;
    }

    @Override // glide.g_.a.n.c
    public void pause() {
        synchronized (this.a) {
            RequestCoordinator.RequestState requestState = this.f1274e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState == requestState2) {
                this.f1274e = RequestCoordinator.RequestState.PAUSED;
                this.f1272c.pause();
            }
            if (this.f1275f == requestState2) {
                this.f1275f = RequestCoordinator.RequestState.PAUSED;
                this.f1273d.pause();
            }
        }
    }
}
