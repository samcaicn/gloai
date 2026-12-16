package org.chromium.components.embedder_support.util;

import java.io.InputStream;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class WebResourceResponseInfo {
    public final String a;
    public final String b;
    public final InputStream c;
    public final int d;
    public final String e;
    public final Map f;
    public String[] g;
    public String[] h;

    public WebResourceResponseInfo(String str, String str2, InputStream inputStream) {
        this.a = str;
        this.b = str2;
        this.c = inputStream;
    }

    public final void a() {
        Map map = this.f;
        if (map != null && this.g == null) {
            this.g = new String[map.size()];
            this.h = new String[map.size()];
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                this.g[i] = (String) entry.getKey();
                this.h[i] = (String) entry.getValue();
                i++;
            }
        }
    }

    public final String getCharset() {
        return this.b;
    }

    public final InputStream getData() {
        return this.c;
    }

    public final String getMimeType() {
        return this.a;
    }

    public final String getReasonPhrase() {
        return this.e;
    }

    public final String[] getResponseHeaderNames() {
        a();
        return this.g;
    }

    public final String[] getResponseHeaderValues() {
        a();
        return this.h;
    }

    public final int getStatusCode() {
        return this.d;
    }

    public WebResourceResponseInfo(String str, String str2, InputStream inputStream, int i, String str3, Map map) {
        this(str, str2, inputStream);
        this.d = i;
        this.e = str3;
        this.f = map;
    }
}
