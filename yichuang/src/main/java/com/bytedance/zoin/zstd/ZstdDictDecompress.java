package com.bytedance.zoin.zstd;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ZstdDictDecompress extends b {
    private long a;

    private native void free();

    private native void init(byte[] bArr, int i, int i2);

    @Override // com.bytedance.zoin.zstd.a, java.io.Closeable, java.lang.AutoCloseable
    public /* bridge */ /* synthetic */ void close() {
        super.close();
    }

    static {
        com.bytedance.zoin.zstd.a.a.a();
    }

    @Override // com.bytedance.zoin.zstd.a
    void c() {
        if (this.a != 0) {
            free();
            this.a = 0L;
        }
    }
}
