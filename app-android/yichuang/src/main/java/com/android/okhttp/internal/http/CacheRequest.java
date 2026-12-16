package com.android.okhttp.internal.http;

import com.android.okhttp.okio.Sink;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_48_039.dex */
public interface CacheRequest {
    void abort();

    Sink body() throws IOException;
}
