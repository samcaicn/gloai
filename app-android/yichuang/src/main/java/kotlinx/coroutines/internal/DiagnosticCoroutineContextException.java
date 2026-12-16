package kotlinx.coroutines.internal;

import WV.InterfaceC2005uh;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DiagnosticCoroutineContextException extends RuntimeException {
    public final transient InterfaceC2005uh a;

    public DiagnosticCoroutineContextException(InterfaceC2005uh interfaceC2005uh) {
        this.a = interfaceC2005uh;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.a.toString();
    }
}
