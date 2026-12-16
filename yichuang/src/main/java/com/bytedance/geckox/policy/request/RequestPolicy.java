package com.bytedance.geckox.policy.request;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface RequestPolicy {
    boolean isInterceptRequest();

    void prepareRequest() throws Exception;

    void requestFail();

    void requestSuccess();
}
