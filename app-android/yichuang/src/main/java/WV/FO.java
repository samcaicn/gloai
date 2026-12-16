package WV;

import android.webkit.ServiceWorkerWebSettings;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class FO extends ServiceWorkerWebSettings {
    public final C0816c9 a;

    public FO(C0816c9 c0816c9) {
        this.a = c0816c9;
    }

    @Override // android.webkit.ServiceWorkerWebSettings
    public final boolean getAllowContentAccess() {
        boolean z;
        C0816c9 c0816c9 = this.a;
        synchronized (c0816c9.h) {
            z = c0816c9.c;
        }
        return z;
    }

    @Override // android.webkit.ServiceWorkerWebSettings
    public final boolean getAllowFileAccess() {
        boolean z;
        C0816c9 c0816c9 = this.a;
        synchronized (c0816c9.h) {
            z = c0816c9.d;
        }
        return z;
    }

    @Override // android.webkit.ServiceWorkerWebSettings
    public final synchronized boolean getBlockNetworkLoads() {
        boolean z;
        C0816c9 c0816c9 = this.a;
        synchronized (c0816c9.h) {
            z = c0816c9.e;
        }
        return z;
    }

    @Override // android.webkit.ServiceWorkerWebSettings
    public final int getCacheMode() {
        int i;
        C0816c9 c0816c9 = this.a;
        synchronized (c0816c9.h) {
            i = c0816c9.b;
        }
        return i;
    }

    @Override // android.webkit.ServiceWorkerWebSettings
    public final void setAllowContentAccess(boolean z) {
        C0816c9 c0816c9 = this.a;
        synchronized (c0816c9.h) {
            try {
                if (c0816c9.c != z) {
                    c0816c9.c = z;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.webkit.ServiceWorkerWebSettings
    public final void setAllowFileAccess(boolean z) {
        C0816c9 c0816c9 = this.a;
        synchronized (c0816c9.h) {
            try {
                if (c0816c9.d != z) {
                    c0816c9.d = z;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.webkit.ServiceWorkerWebSettings
    public final synchronized void setBlockNetworkLoads(boolean z) {
        this.a.a(z);
    }

    @Override // android.webkit.ServiceWorkerWebSettings
    public final void setCacheMode(int i) {
        C0816c9 c0816c9 = this.a;
        synchronized (c0816c9.h) {
            try {
                if (c0816c9.b != i) {
                    c0816c9.b = i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
