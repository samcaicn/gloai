package WV;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jK, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1279jK {
    public boolean a;

    static {
        new AtomicInteger();
    }

    public final Object a(WG wg) {
        if (this.a) {
            if (wg.b.isEmpty()) {
                return wg.a.g(wg.d);
            }
            throw new IOException("Short circuit would skip transforms.");
        }
        Closeable a = AbstractC1407lK.a(wg);
        try {
            if (a instanceof InterfaceC0143Fn) {
                File a2 = ((InterfaceC0143Fn) a).a();
                if (a != null) {
                    a.close();
                }
                return a2;
            }
            throw new IOException("Not convertible and fallback to pipe is disabled.");
        } catch (Throwable th) {
            if (a != null) {
                try {
                    a.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }
}
