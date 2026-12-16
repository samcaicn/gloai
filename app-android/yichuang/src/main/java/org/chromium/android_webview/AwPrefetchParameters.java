package org.chromium.android_webview;

import java.util.HashMap;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwPrefetchParameters {
    public final Map a;
    public final AwNoVarySearchData b;
    public final boolean c;

    public AwPrefetchParameters(Map map, AwNoVarySearchData awNoVarySearchData, boolean z) {
        this.a = map == null ? new HashMap() : map;
        this.b = awNoVarySearchData;
        this.c = z;
    }

    public final Map getAdditionalHeaders() {
        return this.a;
    }

    public final AwNoVarySearchData getExpectedNoVarySearch() {
        return this.b;
    }

    public final boolean getIsJavascriptEnabled() {
        return this.c;
    }
}
