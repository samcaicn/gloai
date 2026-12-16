package com.bytedance.android.livehostapi.foundation.depend;

import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface LiveCall<T> {
    void cancel() throws IOException;

    T execute() throws IOException;
}
