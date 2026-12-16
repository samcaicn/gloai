package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class e {
    static final e c = new e();
    final Runnable a;
    final Executor b;
    e next;

    public e(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }

    public e() {
        this.a = null;
        this.b = null;
    }
}
