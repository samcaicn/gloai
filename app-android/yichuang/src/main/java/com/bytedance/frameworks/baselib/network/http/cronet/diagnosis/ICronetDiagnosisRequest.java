package com.bytedance.frameworks.baselib.network.http.cronet.diagnosis;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ICronetDiagnosisRequest {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface Callback {
        void onNetDiagnosisRequestComplete(String str);
    }

    void cancel();

    void doExtraCommand(String str, String str2);

    void start();
}
