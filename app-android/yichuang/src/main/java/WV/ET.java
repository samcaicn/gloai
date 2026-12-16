package WV;

import com.google.android.gms.tasks.DuplicateTaskCompletionException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ET {
    public final Object a = new Object();
    public final C2055vT b = new C2055vT();
    public boolean c;
    public volatile boolean d;
    public Object e;
    public Exception f;

    public final void a(Executor executor, AG ag) {
        this.b.a(new C2298zG(executor, ag));
        g();
    }

    public final void b(EG eg) {
        c(CT.a, eg);
    }

    public final void c(Executor executor, EG eg) {
        this.b.a(new DG(executor, eg));
        g();
    }

    public final void d(HG hg) {
        e(CT.a, hg);
    }

    public final void e(Executor executor, HG hg) {
        this.b.a(new GG(executor, hg));
        g();
    }

    public final void f() {
        boolean z;
        String str;
        if (this.c) {
            int i = DuplicateTaskCompletionException.a;
            synchronized (this.a) {
                z = this.c;
            }
            if (z) {
                Exception h = h();
                if (h == null) {
                    if (!j()) {
                        if (this.d) {
                            str = "cancellation";
                        } else {
                            str = "unknown issue";
                        }
                    } else {
                        str = "result ".concat(String.valueOf(i()));
                    }
                } else {
                    str = "failure";
                }
                throw new IllegalStateException(AbstractC0247Jn.a("Complete with: ", str), h);
            }
            throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
    }

    public final void g() {
        synchronized (this.a) {
            try {
                if (!this.c) {
                    return;
                }
                this.b.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Exception h() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    public final Object i() {
        Object obj;
        synchronized (this.a) {
            try {
                if (!this.d) {
                    if (this.f == null) {
                        obj = this.e;
                    } else {
                        throw new RuntimeException(this.f);
                    }
                } else {
                    throw new CancellationException("Task is already canceled.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public final boolean j() {
        boolean z;
        synchronized (this.a) {
            try {
                if (this.c && !this.d && this.f == null) {
                    z = true;
                } else {
                    z = false;
                }
            } finally {
            }
        }
        return z;
    }

    public final void k(Exception exc) {
        synchronized (this.a) {
            f();
            this.c = true;
            this.f = exc;
        }
        this.b.b(this);
    }

    public final void l(Object obj) {
        synchronized (this.a) {
            f();
            this.c = true;
            this.e = obj;
        }
        this.b.b(this);
    }

    public final void m() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                this.d = true;
                this.b.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean n(Object obj) {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.e = obj;
                this.b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
