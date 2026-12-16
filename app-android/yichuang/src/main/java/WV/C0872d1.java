package WV;

import java.util.Set;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.d1, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0872d1 extends AbstractC0743b1 {
    @Override // WV.AbstractC0743b1
    public final void a(com.google.common.util.concurrent.o oVar, Set set) {
        Set set2;
        synchronized (oVar) {
            set2 = ((com.google.common.util.concurrent.n) oVar).seenExceptions;
            if (set2 == null) {
                ((com.google.common.util.concurrent.n) oVar).seenExceptions = set;
            }
        }
    }

    @Override // WV.AbstractC0743b1
    public final int b(com.google.common.util.concurrent.o oVar) {
        int i;
        int i2;
        synchronized (oVar) {
            i = ((com.google.common.util.concurrent.n) oVar).remaining;
            i2 = i - 1;
            ((com.google.common.util.concurrent.n) oVar).remaining = i2;
        }
        return i2;
    }
}
