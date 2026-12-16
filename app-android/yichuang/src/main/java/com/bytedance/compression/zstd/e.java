package com.bytedance.compression.zstd;

/* compiled from: ZstdException.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e extends RuntimeException {
    private long a;

    public e(long j) {
        this(Zstd.getErrorCode(j), Zstd.getErrorName(j));
    }

    public e(long j, String str) {
        super(str);
        this.a = j;
    }
}
