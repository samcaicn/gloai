package WV;

import java.util.concurrent.RunnableFuture;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jW, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableFutureC1291jW extends com.google.common.util.concurrent.p implements RunnableFuture {
    public volatile C1228iW e;

    @Override // com.google.common.util.concurrent.m
    public final void k() {
        C1228iW c1228iW;
        if (x() && (c1228iW = this.e) != null) {
            c1228iW.c();
        }
        this.e = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        C1228iW c1228iW = this.e;
        if (c1228iW != null) {
            c1228iW.run();
        }
        this.e = null;
    }

    @Override // com.google.common.util.concurrent.m
    public final String s() {
        C1228iW c1228iW = this.e;
        if (c1228iW != null) {
            return AbstractC1915tH.a("task=[", String.valueOf(c1228iW), "]");
        }
        return super.s();
    }
}
