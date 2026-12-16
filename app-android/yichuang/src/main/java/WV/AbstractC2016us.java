package WV;

import android.net.Uri;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.us, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2016us {
    public static final C0070Cs a;

    static {
        C0070Cs c0070Cs;
        Uri uri = AbstractC2080vs.a;
        synchronized (AbstractC2144ws.class) {
            try {
                if (AbstractC2144ws.a == null) {
                    C0070Cs c0070Cs2 = new C0070Cs();
                    synchronized (AbstractC2144ws.class) {
                        if (AbstractC2144ws.a == null) {
                            AbstractC2144ws.a = c0070Cs2;
                        } else {
                            throw new IllegalStateException("init() already called");
                        }
                    }
                }
                c0070Cs = AbstractC2144ws.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        a = c0070Cs;
    }
}
