package com.bytedance.android.livesdkapi.roomplayer;

import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface PlayerCall<T> {
    void cancel() throws IOException;

    T execute() throws IOException;
}
