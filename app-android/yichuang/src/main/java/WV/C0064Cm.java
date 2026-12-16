package WV;

import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Cm, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0064Cm extends AbstractC1560nj {
    public final C0116Em c;
    public final C1380kv b = new C1380kv();
    public final Object d = new Object();
    public boolean e = true;

    public C0064Cm(C0116Em c0116Em) {
        this.c = c0116Em;
    }

    public final void a() {
        synchronized (this.a) {
        }
        synchronized (this.d) {
            try {
                if (!this.e) {
                    return;
                }
                this.c.b();
                this.e = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void finalize() {
        try {
            synchronized (this.d) {
                try {
                    if (this.e) {
                        Log.w("FaceDetector", "FaceDetector was not released with FaceDetector.release()");
                        a();
                    }
                } finally {
                }
            }
        } finally {
            super.finalize();
        }
    }
}
