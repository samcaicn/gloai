package org.chromium.android_webview;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AwContentsIoThreadClient {
    public abstract AwContentsBackgroundThreadClient getBackgroundThreadClient();

    public abstract int getCacheMode();

    public abstract boolean getSafeBrowsingEnabled();

    public abstract boolean shouldAcceptCookies();

    public abstract boolean shouldAcceptThirdPartyCookies();

    public abstract boolean shouldBlockContentUrls();

    public abstract boolean shouldBlockFileUrls();

    public abstract boolean shouldBlockNetworkLoads();

    public abstract boolean shouldBlockSpecialFileUrls();
}
