package WV;

import android.content.Context;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Vs, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0563Vs extends Thread {
    public final /* synthetic */ C0589Ws a;
    public final /* synthetic */ Context b;

    public C0563Vs(C0589Ws c0589Ws, Context context) {
        this.a = c0589Ws;
        this.b = context;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        C0589Ws c0589Ws = this.a;
        Context context = this.b;
        synchronized (c0589Ws.c) {
            try {
                if (c0589Ws.b) {
                    return;
                }
                c0589Ws.c(context);
                c0589Ws.b = true;
                c0589Ws.c.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
