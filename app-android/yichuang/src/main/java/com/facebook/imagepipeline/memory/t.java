package com.facebook.imagepipeline.memory;

import java.nio.ByteBuffer;
import javax.annotation.Nullable;

/* compiled from: MemoryChunk.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface t {
    byte a(int i);

    int a(int i, byte[] bArr, int i2, int i3);

    void a(int i, t tVar, int i2, int i3);

    boolean a();

    int b();

    int b(int i, byte[] bArr, int i2, int i3);

    long c() throws UnsupportedOperationException;

    void close();

    @Nullable
    ByteBuffer d();

    long e();
}
