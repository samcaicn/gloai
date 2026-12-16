package WV;

import com.google.apps.tiktok.tracing.ErrorTrace$MissingTraceException;
import com.google.apps.tiktok.tracing.ErrorTrace$TraceCauseCheckingDisabled;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class LD extends E implements InterfaceC0219Il {
    public static final ErrorTrace$TraceCauseCheckingDisabled f = new ErrorTrace$MissingTraceException() { // from class: com.google.apps.tiktok.tracing.ErrorTrace$TraceCauseCheckingDisabled
        @Override // java.lang.Throwable
        public final synchronized Throwable fillInStackTrace() {
            setStackTrace(new StackTraceElement[0]);
            return this;
        }
    };
    public final ErrorTrace$MissingTraceException e;

    public LD(UUID uuid, ErrorTrace$MissingTraceException errorTrace$MissingTraceException, GU gu) {
        super("<missing root>", uuid, gu);
        this.e = errorTrace$MissingTraceException;
    }

    @Override // WV.InterfaceC0219Il
    public final boolean j() {
        return false;
    }

    @Override // WV.LV
    public final AbstractC1477mQ o() {
        return C1413lQ.e;
    }

    @Override // WV.InterfaceC0219Il
    public final ND r(String str, AbstractC1477mQ abstractC1477mQ, boolean z, GU gu) {
        if (z) {
            AtomicReference atomicReference = AbstractC1375kq.a;
        }
        return new ND(str, this, abstractC1477mQ, z, gu);
    }

    @Override // WV.LV
    public final LV u(String str, AbstractC1477mQ abstractC1477mQ, GU gu) {
        AtomicReference atomicReference = AbstractC1375kq.a;
        return r(str, abstractC1477mQ, true, gu);
    }

    @Override // WV.InterfaceC0219Il
    public final Exception v() {
        return this.e;
    }
}
