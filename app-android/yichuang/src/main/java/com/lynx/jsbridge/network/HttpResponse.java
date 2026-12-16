package com.lynx.jsbridge.network;

import com.lynx.react.bridge.JavaOnlyMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class HttpResponse {
    public int a;
    public String b;
    public String c;
    public JavaOnlyMap d;
    public byte[] e;
    public String f = null;

    public int getStatusCode() {
        return this.a;
    }

    public String getMIMEType() {
        return this.c;
    }

    public JavaOnlyMap getHttpHeaderFields() {
        return this.d;
    }

    public byte[] getBody() {
        return this.e;
    }

    public String getErrorMessage() {
        return this.f;
    }

    public String getUrl() {
        return this.b;
    }
}
