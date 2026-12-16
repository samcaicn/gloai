package com.bytedance.compression.zstd;

import java.nio.ByteBuffer;

/* compiled from: NoPool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements b {
    public static final b a = new c();

    @Override // com.bytedance.compression.zstd.b
    public void a(ByteBuffer byteBuffer) {
    }

    private c() {
    }

    @Override // com.bytedance.compression.zstd.b
    public ByteBuffer a(int i) {
        return ByteBuffer.allocate(i);
    }
}
