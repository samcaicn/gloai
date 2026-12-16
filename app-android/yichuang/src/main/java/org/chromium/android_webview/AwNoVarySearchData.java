package org.chromium.android_webview;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwNoVarySearchData {
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    public AwNoVarySearchData(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr == null ? new String[0] : strArr;
        this.d = strArr2 == null ? new String[0] : strArr2;
    }

    public final String[] getConsideredQueryParameters() {
        return this.d;
    }

    public final boolean getIgnoreDifferencesInParameters() {
        return this.b;
    }

    public final String[] getIgnoredQueryParameters() {
        return this.c;
    }

    public final boolean getVaryOnKeyOrder() {
        return this.a;
    }
}
