package com.tencent.liteav.base.http;

import com.tencent.liteav.base.http.HttpClientAndroid;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class d implements Runnable {
    private final HttpClientAndroid a;
    private final HttpClientAndroid.e b;
    private final long c;

    private d(HttpClientAndroid httpClientAndroid, HttpClientAndroid.e eVar, long j) {
        this.a = httpClientAndroid;
        this.b = eVar;
        this.c = j;
    }

    public static Runnable a(HttpClientAndroid httpClientAndroid, HttpClientAndroid.e eVar, long j) {
        return new d(httpClientAndroid, eVar, j);
    }

    @Override // java.lang.Runnable
    public final void run() {
        HttpClientAndroid.lambda$doReadData$3(this.a, this.b, this.c);
    }
}
