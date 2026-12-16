package com.google.common.util.concurrent;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class l {
    static final l a = new Object();
    volatile l next;
    volatile Thread thread;

    public l() {
        m.c.g(this, Thread.currentThread());
    }
}
