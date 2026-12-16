package org.chromium.content.browser.accessibility.captioning;

import WV.C0106Ec;
import WV.C0158Gc;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CaptioningController {
    public C0106Ec a;
    public long b;

    public final void onDestroy() {
        this.b = 0L;
    }

    public final void onRenderProcessChange() {
        C0106Ec c0106Ec = this.a;
        C0158Gc c0158Gc = c0106Ec.a;
        if (c0158Gc.i.isEmpty()) {
            c0106Ec.b();
        }
        c0158Gc.b(this);
    }
}
