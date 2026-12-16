package com.motion.core.olive.decoder.source;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ByteArraySourceImpl implements DecodeSource {
    private final byte[] mByteArray;

    public ByteArraySourceImpl(byte[] byteArray) {
        this.mByteArray = byteArray;
    }

    @Override // com.motion.core.olive.decoder.source.DecodeSource
    public InputStream getInputStream() {
        return new ByteArrayInputStream(this.mByteArray);
    }

    @Override // com.motion.core.olive.decoder.source.DecodeSource
    public OutputStream getOutputStream() {
        return null;
    }

    @Override // com.motion.core.olive.decoder.source.DecodeSource
    public long getSourceSize() {
        return this.mByteArray.length;
    }
}
