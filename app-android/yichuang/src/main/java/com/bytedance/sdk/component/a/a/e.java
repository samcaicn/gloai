package com.bytedance.sdk.component.a.a;

import java.io.IOException;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* compiled from: BufferedSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface e extends s, ReadableByteChannel {
    long a(byte b) throws IOException;

    String a(Charset charset) throws IOException;

    void a(long j) throws IOException;

    void a(byte[] bArr) throws IOException;

    boolean a(long j, f fVar) throws IOException;

    @Deprecated
    c c();

    f c(long j) throws IOException;

    String e(long j) throws IOException;

    boolean e() throws IOException;

    byte g() throws IOException;

    byte[] g(long j) throws IOException;

    short h() throws IOException;

    void h(long j) throws IOException;

    int i() throws IOException;

    short j() throws IOException;

    int k() throws IOException;

    long l() throws IOException;

    String o() throws IOException;
}
