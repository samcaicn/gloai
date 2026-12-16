package com.bytedance.sdk.open.aweme.core.net;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IOpenHostNetCall {
    void cancel();

    OpenHostResponse execute();

    OpenHostRequest getRequest();
}
