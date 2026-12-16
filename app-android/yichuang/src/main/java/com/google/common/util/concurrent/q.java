package com.google.common.util.concurrent;

import WV.AbstractC1915tH;
import WV.InterfaceFutureC1704pz;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class q extends i implements Runnable {
    public InterfaceFutureC1704pz e;

    @Override // com.google.common.util.concurrent.m
    public final void k() {
        this.e = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC1704pz interfaceFutureC1704pz = this.e;
        if (interfaceFutureC1704pz != null) {
            w(interfaceFutureC1704pz);
        }
    }

    @Override // com.google.common.util.concurrent.m
    public final String s() {
        InterfaceFutureC1704pz interfaceFutureC1704pz = this.e;
        if (interfaceFutureC1704pz != null) {
            return AbstractC1915tH.a("delegate=[", String.valueOf(interfaceFutureC1704pz), "]");
        }
        return null;
    }
}
