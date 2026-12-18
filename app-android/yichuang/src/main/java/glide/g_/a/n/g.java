package glide.g_.a.n;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;

/* compiled from: ThumbnailRequestCoordinator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g implements RequestCoordinator, c {

    @Nullable
    public final RequestCoordinator a;
    public final Object b;

    /* renamed from: c, reason: collision with root package name */
    public volatile c f1276c;

    /* renamed from: d, reason: collision with root package name */
    public volatile c f1277d;

    /* renamed from: e, reason: collision with root package name */
    @GuardedBy("requestLock")
    public RequestCoordinator.RequestState f1278e;

    /* renamed from: f, reason: collision with root package name */
    @GuardedBy("requestLock")
    public RequestCoordinator.RequestState f1279f;

    @GuardedBy("requestLock")
    public boolean g;

    public g(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f1278e = requestState;
        this.f1279f = requestState;
        this.b = obj;
        this.a = requestCoordinator;
    }

    public void a(c cVar) {
        synchronized (this.b) {
            if (!cVar.equals(this.f1276c)) {
                this.f1279f = RequestCoordinator.RequestState.FAILED;
                return;
            }
            this.f1278e = RequestCoordinator.RequestState.FAILED;
            RequestCoordinator requestCoordinator = this.a;
            if (requestCoordinator != null) {
                requestCoordinator.a(this);
            }
        }
    }

    @Override // glide.g_.a.n.c
    public boolean b() {
        boolean z;
        synchronized (this.b) {
            z = this.f1277d.b() || this.f1276c.b();
        }
        return z;
    }

    @Override // glide.g_.a.n.c
    public void begin() {
        synchronized (this.b) {
            this.g = true;
            try {
                if (this.f1278e != RequestCoordinator.RequestState.SUCCESS) {
                    RequestCoordinator.RequestState requestState = this.f1279f;
                    RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                    if (requestState != requestState2) {
                        this.f1279f = requestState2;
                        this.f1277d.begin();
                    }
                }
                if (this.g) {
                    RequestCoordinator.RequestState requestState3 = this.f1278e;
                    RequestCoordinator.RequestState requestState4 = RequestCoordinator.RequestState.RUNNING;
                    if (requestState3 != requestState4) {
                        this.f1278e = requestState4;
                        this.f1276c.begin();
                    }
                }
            } finally {
                this.g = false;
            }
        }
    }

    public RequestCoordinator c() {
        RequestCoordinator c2;
        synchronized (this.b) {
            RequestCoordinator requestCoordinator = this.a;
            c2 = requestCoordinator != null ? requestCoordinator.c() : this;
        }
        return c2;
    }

    @Override // glide.g_.a.n.c
    public void clear() {
        synchronized (this.b) {
            this.g = false;
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f1278e = requestState;
            this.f1279f = requestState;
            this.f1277d.clear();
            this.f1276c.clear();
        }
    }

    @Override // glide.g_.a.n.c
    public boolean d(c cVar) {
        if (!(cVar instanceof g)) {
            return false;
        }
        g gVar = (g) cVar;
        if (this.f1276c == null) {
            if (gVar.f1276c != null) {
                return false;
            }
        } else if (!this.f1276c.d(gVar.f1276c)) {
            return false;
        }
        if (this.f1277d == null) {
            if (gVar.f1277d != null) {
                return false;
            }
        } else if (!this.f1277d.d(gVar.f1277d)) {
            return false;
        }
        return true;
    }

    public boolean e(c cVar) {
        boolean z;
        synchronized (this.b) {
            z = l() && cVar.equals(this.f1276c) && !b();
        }
        return z;
    }

    @Override // glide.g_.a.n.c
    public boolean f() {
        boolean z;
        synchronized (this.b) {
            z = this.f1278e == RequestCoordinator.RequestState.CLEARED;
        }
        return z;
    }

    public boolean g(c cVar) {
        boolean z;
        synchronized (this.b) {
            z = m() && (cVar.equals(this.f1276c) || this.f1278e != RequestCoordinator.RequestState.SUCCESS);
        }
        return z;
    }

    public void h(c cVar) {
        synchronized (this.b) {
            if (cVar.equals(this.f1277d)) {
                this.f1279f = RequestCoordinator.RequestState.SUCCESS;
                return;
            }
            this.f1278e = RequestCoordinator.RequestState.SUCCESS;
            RequestCoordinator requestCoordinator = this.a;
            if (requestCoordinator != null) {
                requestCoordinator.h(this);
            }
            if (!this.f1279f.isComplete()) {
                this.f1277d.clear();
            }
        }
    }

    @Override // glide.g_.a.n.c
    public boolean i() {
        boolean z;
        synchronized (this.b) {
            z = this.f1278e == RequestCoordinator.RequestState.SUCCESS;
        }
        return z;
    }

    @Override // glide.g_.a.n.c
    public boolean isRunning() {
        boolean z;
        synchronized (this.b) {
            z = this.f1278e == RequestCoordinator.RequestState.RUNNING;
        }
        return z;
    }

    public boolean j(c cVar) {
        boolean z;
        synchronized (this.b) {
            z = k() && cVar.equals(this.f1276c) && this.f1278e != RequestCoordinator.RequestState.PAUSED;
        }
        return z;
    }

    @GuardedBy("requestLock")
    public final boolean k() {
        RequestCoordinator requestCoordinator = this.a;
        return requestCoordinator == null || requestCoordinator.j(this);
    }

    @GuardedBy("requestLock")
    public final boolean l() {
        RequestCoordinator requestCoordinator = this.a;
        return requestCoordinator == null || requestCoordinator.e(this);
    }

    @GuardedBy("requestLock")
    public final boolean m() {
        RequestCoordinator requestCoordinator = this.a;
        return requestCoordinator == null || requestCoordinator.g(this);
    }

    public void n(c cVar, c cVar2) {
        this.f1276c = cVar;
        this.f1277d = cVar2;
    }

    @Override // glide.g_.a.n.c
    public void pause() {
        synchronized (this.b) {
            if (!this.f1279f.isComplete()) {
                this.f1279f = RequestCoordinator.RequestState.PAUSED;
                this.f1277d.pause();
            }
            if (!this.f1278e.isComplete()) {
                this.f1278e = RequestCoordinator.RequestState.PAUSED;
                this.f1276c.pause();
            }
        }
    }
}
