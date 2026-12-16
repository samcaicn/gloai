package com.bytedance.compression.zstd;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ZstdCompress {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static native long compressBound(long j);

    public static native int defaultCompressionLevel();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int loadDictCompress(long j, byte[] bArr, int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int loadFastDictCompress(long j, ZstdDictCompress zstdDictCompress);

    public static native int maxCompressionLevel();

    public static native int minCompressionLevel();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int setCompressionChecksums(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int setCompressionLevel(long j, int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int setCompressionLong(long j, int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int setCompressionWorkers(long j, int i);

    static {
        com.bytedance.compression.zstd.a.a.a();
    }

    public static byte[] compress(byte[] bArr) throws e {
        return compress(bArr, defaultCompressionLevel());
    }

    public static byte[] compress(byte[] bArr, int i) throws e {
        ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
        try {
            zstdCompressCtx.setLevel(i);
            return zstdCompressCtx.compress(bArr);
        } finally {
            zstdCompressCtx.close();
        }
    }

    public static byte[] compress(byte[] bArr, ZstdDictCompress zstdDictCompress) throws e {
        ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
        try {
            zstdCompressCtx.loadDict(zstdDictCompress);
            zstdCompressCtx.setLevel(zstdDictCompress.level());
            return zstdCompressCtx.compress(bArr);
        } finally {
            zstdCompressCtx.close();
        }
    }

    public static byte[] compress(byte[] bArr, byte[] bArr2, int i) throws e {
        ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
        try {
            zstdCompressCtx.loadDict(bArr2);
            zstdCompressCtx.setLevel(i);
            return zstdCompressCtx.compress(bArr);
        } finally {
            zstdCompressCtx.close();
        }
    }
}
