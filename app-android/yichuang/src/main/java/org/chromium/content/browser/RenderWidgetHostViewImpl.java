package org.chromium.content.browser;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RenderWidgetHostViewImpl {
    public long a;
    public RuntimeException b;

    /* JADX WARN: Type inference failed for: r0v0, types: [org.chromium.content.browser.RenderWidgetHostViewImpl, java.lang.Object] */
    public static RenderWidgetHostViewImpl create(long j) {
        ?? obj = new Object();
        obj.a = j;
        return obj;
    }

    public final void clearNativePtr() {
        this.a = 0L;
        this.b = new RuntimeException("clearNativePtr");
    }
}
