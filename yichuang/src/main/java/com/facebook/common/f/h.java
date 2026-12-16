package com.facebook.common.f;

import java.io.Closeable;
import java.nio.ByteBuffer;
import javax.annotation.Nullable;

/* compiled from: PooledByteBuffer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface h extends Closeable {
    byte a(int i);

    int a();

    int a(int i, byte[] bArr, int i2, int i3);

    long b();

    @Nullable
    ByteBuffer c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    boolean d();

    /* compiled from: PooledByteBuffer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends RuntimeException {
        public a() {
            super("Invalid bytebuf. Already closed");
        }
    }
}
