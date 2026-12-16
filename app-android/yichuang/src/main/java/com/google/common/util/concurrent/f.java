package com.google.common.util.concurrent;

import WV.InterfaceFutureC1704pz;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class f implements Runnable {
    final m a;
    final InterfaceFutureC1704pz b;

    public f(m mVar, InterfaceFutureC1704pz interfaceFutureC1704pz) {
        this.a = mVar;
        this.b = interfaceFutureC1704pz;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        obj = this.a.value;
        if (obj == this) {
            if (m.c.b(this.a, this, m.o(this.b))) {
                m.m(this.a, false);
            }
        }
    }
}
