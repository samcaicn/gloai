package com.ss.android.a.a.c_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.apache.http.params.HttpParams;

/* compiled from: HttpProtocolParams.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a {
    public static void a(HttpParams httpParams, String str) {
        HttpParams httpParams2 = (HttpParams) ZeusTransformUtils.wrapperContextForParams(httpParams, HttpParams.class, "com.byted.broadcast.lite");
        if (httpParams2 == null) {
            throw new IllegalArgumentException("HTTP parameters may not be null");
        }
        httpParams2.setParameter("http.useragent", str);
    }
}
