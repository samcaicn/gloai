package WV;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.SystemClock;
import android.util.Log;
import org.chromium.base.TraceEvent;
import org.chromium.base.library_loader.ProcessInitException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ky, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0284Ky {
    public static final C0284Ky i = new C0284Ky();
    public volatile boolean a;
    public volatile int b;
    public int c;
    public final C0258Jy d = new C0258Jy(this);
    public final Object e = new Object();
    public C1579o00 f;
    public boolean g;
    public boolean h;

    public final void a() {
        boolean z;
        if (this.h) {
            return;
        }
        if (C0109Ef.d != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            C0109Ef.d(null);
        }
        C0109Ef c0109Ef = C0109Ef.d;
        J.N.VO(3, c0109Ef.b);
        c0109Ef.b = null;
        c0109Ef.a = null;
        this.h = true;
    }

    public final void b() {
        if (e()) {
            return;
        }
        c();
        this.b = 2;
    }

    public final void c() {
        synchronized (this.e) {
            f(AbstractC0721ah.a.getApplicationInfo());
            d();
        }
    }

    public final void d() {
        if (this.a) {
            return;
        }
        if (this.c == 1) {
            C1670pR c = C1670pR.c();
            try {
                boolean z = AbstractC0655Zg.a.getBoolean("background_thread_pool_enabled", false);
                c.close();
                if (z) {
                    C0109Ef.d.a("enable-background-thread-pool", null);
                }
            } catch (Throwable th) {
                try {
                    c.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        }
        a();
        if (J.N.ZI(0, this.c)) {
            Log.i("cr_LibraryLoader", "Successfully loaded native library");
            if (FW.b) {
                FW.a.j(new C1465mE());
            }
            J.N.V(14);
            this.a = true;
            return;
        }
        Log.e("cr_LibraryLoader", "error calling LibraryLoaderJni.get().libraryLoaded");
        throw new ProcessInitException(1);
    }

    public final boolean e() {
        if (this.a && this.b == 2) {
            return true;
        }
        return false;
    }

    public final void f(ApplicationInfo applicationInfo) {
        if (this.b < 1) {
            try {
                TraceEvent i2 = TraceEvent.i("LibraryLoader.loadMainDexAlreadyLocked", null);
                try {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
                    h(applicationInfo.packageName);
                    System.loadLibrary(AbstractC1337kE.a[0]);
                    long uptimeMillis2 = SystemClock.uptimeMillis() - uptimeMillis;
                    this.b = 1;
                    AbstractC1663pK.k(uptimeMillis2, "ChromiumAndroidLinker.BrowserLoadTime2");
                    AbstractC1663pK.k(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis, "ChromiumAndroidLinker.BrowserThreadLoadTime");
                    if (i2 != null) {
                        i2.close();
                    }
                } catch (Throwable th) {
                    if (i2 != null) {
                        try {
                            i2.close();
                        } catch (Throwable unused) {
                        }
                    }
                    throw th;
                }
            } catch (UnsatisfiedLinkError e) {
                throw new RuntimeException("errorCode=2", e);
            }
        }
    }

    public final void g(Context context) {
        synchronized (this.e) {
            try {
                if (this.b != 0 && context != AbstractC0721ah.a) {
                    throw new IllegalStateException("Attempt to load again from alternate context.");
                }
                f(context.getApplicationInfo());
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b = 2;
    }

    public final void h(String str) {
        TraceEvent i2 = TraceEvent.i("LibraryLoader.preloadAlreadyLocked", null);
        try {
            C1579o00 c1579o00 = this.f;
            if (c1579o00 != null && !this.g) {
                c1579o00.a(str);
                this.g = true;
            }
            if (i2 != null) {
                i2.close();
            }
        } catch (Throwable th) {
            if (i2 != null) {
                try {
                    i2.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    public final void i(int i2) {
        int i3 = this.c;
        if (i2 == i3) {
            return;
        }
        if (i3 == 0) {
            this.c = i2;
            return;
        }
        throw new IllegalStateException(String.format("Trying to change the LibraryProcessType from %d to %d", Integer.valueOf(this.c), Integer.valueOf(i2)));
    }
}
