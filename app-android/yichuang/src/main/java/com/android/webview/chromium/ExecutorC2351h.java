package com.android.webview.chromium;

import java.util.concurrent.Executor;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: com.android.webview.chromium.h, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class ExecutorC2351h implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        boolean z = WebViewChromium.l;
        runnable.run();
    }
}
