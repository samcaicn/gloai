package com.bytedance.retrofit2.mime;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface TypedInput {
    InputStream in() throws IOException;

    long length() throws IOException;

    String mimeType();
}
