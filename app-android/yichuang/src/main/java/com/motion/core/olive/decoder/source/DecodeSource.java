package com.motion.core.olive.decoder.source;

import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface DecodeSource {
    InputStream getInputStream();

    OutputStream getOutputStream();

    long getSourceSize();
}
