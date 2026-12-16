package org.chromium.android_webview;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class WebMessageListenerInfo {
    public String a;
    public String[] b;
    public WebMessageListenerHolder c;

    /* JADX WARN: Type inference failed for: r0v0, types: [org.chromium.android_webview.WebMessageListenerInfo, java.lang.Object] */
    public static WebMessageListenerInfo create(String str, String[] strArr, WebMessageListenerHolder webMessageListenerHolder) {
        ?? obj = new Object();
        obj.a = str;
        obj.b = strArr;
        obj.c = webMessageListenerHolder;
        return obj;
    }
}
