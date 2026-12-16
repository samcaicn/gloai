package com.bytedance.sdk.open.aweme.core;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface OpenHostTicketService extends IOpenService {
    void requestAccessCode(String str, String str2, OpenCallback<String> openCallback);

    void requestClientCode(String str, OpenCallback<String> openCallback);
}
