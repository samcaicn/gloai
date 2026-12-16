package com.google.common.util.concurrent;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class c {
    static final c c;
    static final c d;
    final boolean a;
    final Throwable b;

    static {
        if (m.a) {
            d = null;
            c = null;
        } else {
            d = new c(false, null);
            c = new c(true, null);
        }
    }

    public c(boolean z, Throwable th) {
        this.a = z;
        this.b = th;
    }
}
