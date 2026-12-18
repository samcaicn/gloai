package com.bytedance.sdk.component.log.impl.d_;

/* compiled from: IPostExecutor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface h {
    void addHeader(String str, String str2);

    void enqueue(e eVar);

    g execute();

    void setJson(String str);

    void setRequestBody(String str, byte[] bArr);

    void setUrl(String str);
}
