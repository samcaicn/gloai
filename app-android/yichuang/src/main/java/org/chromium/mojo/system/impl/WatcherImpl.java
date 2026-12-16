package org.chromium.mojo.system.impl;

import J.N;
import WV.AbstractC0122Es;
import WV.C1366kh;
import WV.InterfaceC0096Ds;
import WV.XY;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class WatcherImpl {
    public long a;
    public XY b;

    public final void a(InterfaceC0096Ds interfaceC0096Ds, C1366kh c1366kh, XY xy) {
        long j = this.a;
        if (j != 0 && (interfaceC0096Ds instanceof AbstractC0122Es)) {
            if (N.IIJJO(0, c1366kh.a, j, ((AbstractC0122Es) interfaceC0096Ds).a, this) == 0) {
                this.b = xy;
            }
        }
    }

    public final void onHandleReady(int i) {
        this.b.a(i);
    }
}
