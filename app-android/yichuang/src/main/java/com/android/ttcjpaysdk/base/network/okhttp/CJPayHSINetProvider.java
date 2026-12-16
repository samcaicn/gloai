package com.android.ttcjpaysdk.base.network.okhttp;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface CJPayHSINetProvider {
    void addGetRequest(CJPayHSINetRequest cJPayHSINetRequest);

    void addRequest(CJPayHSINetRequest cJPayHSINetRequest);

    void addRequest(CJPayHSINetRequest cJPayHSINetRequest, boolean z);

    void addRequest(CJPayHSINetRequest cJPayHSINetRequest, boolean z, boolean z2);

    void cancel(Object obj);

    void stopAll();
}
