package com.android.okhttp.internal.framed;

import com.android.okhttp.Protocol;
import com.android.okhttp.okio.BufferedSink;
import com.android.okhttp.okio.BufferedSource;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_48_039.dex */
public interface Variant {
    Protocol getProtocol();

    FrameReader newReader(BufferedSource bufferedSource, boolean z);

    FrameWriter newWriter(BufferedSink bufferedSink, boolean z);
}
