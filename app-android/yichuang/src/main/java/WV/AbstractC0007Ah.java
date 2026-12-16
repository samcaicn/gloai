package WV;

import java.util.Iterator;
import kotlinx.coroutines.internal.DiagnosticCoroutineContextException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ah, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0007Ah {
    public static final void a(InterfaceC2005uh interfaceC2005uh, Throwable th) {
        Throwable runtimeException;
        Iterator it = AbstractC2325zh.a.iterator();
        while (it.hasNext()) {
            try {
                ((C1516n1) it.next()).getClass();
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    AbstractC0374Ol.a(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            AbstractC0374Ol.a(th, new DiagnosticCoroutineContextException(interfaceC2005uh));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }
}
