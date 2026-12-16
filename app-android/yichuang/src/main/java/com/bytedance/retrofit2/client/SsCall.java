package com.bytedance.retrofit2.client;

import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface SsCall {
    void cancel();

    Response execute() throws IOException;

    Request getRequest();

    boolean setThrottleNetSpeed(long j);
}
