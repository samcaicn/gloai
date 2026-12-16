package org.chromium.android_webview.gfx;

import J.N;
import WV.AbstractC0721ah;
import WV.AbstractC1047fk;
import WV.InterfaceC0982ek;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class RootBeginFrameSourceWebView implements InterfaceC0982ek {
    public final long a;

    public RootBeginFrameSourceWebView(long j) {
        this.a = j;
        AbstractC1047fk a = AbstractC1047fk.a(AbstractC0721ah.a);
        a.a.put(this, null);
        j(a.l);
    }

    @Override // WV.InterfaceC0982ek
    public final void j(float f) {
        N.VFJO(0, f, this.a, this);
    }
}
