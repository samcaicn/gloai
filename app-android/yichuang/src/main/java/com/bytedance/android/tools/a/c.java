package com.bytedance.android.tools.a;

import com.bytedance.geckox.exception.BytePatchException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: FastBufferedSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private static final Charset a = Charset.forName("UTF-8");
    private ByteBuffer b;
    private int c;
    private byte[] d = new byte[BytePatchException.ErrorCode.modifySameFile];

    /* JADX INFO: Access modifiers changed from: package-private */
    public c a(ByteBuffer byteBuffer, int i, int i2) {
        this.b = byteBuffer;
        this.c = i2 + i;
        byteBuffer.position(i);
        return this;
    }

    public boolean a() {
        return this.c - this.b.position() <= 0;
    }

    public byte b() {
        return this.b.get();
    }

    public int c() {
        this.b.get(this.d, 0, 4);
        byte[] bArr = this.d;
        return (bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    public long d() {
        this.b.get(this.d, 0, 8);
        byte[] bArr = this.d;
        return ((bArr[0] & 255) << 56) | ((bArr[1] & 255) << 48) | ((bArr[2] & 255) << 40) | ((bArr[3] & 255) << 32) | ((bArr[4] & 255) << 24) | ((bArr[5] & 255) << 16) | ((bArr[6] & 255) << 8) | (bArr[7] & 255);
    }

    public void a(long j) {
        this.b.position((int) (r0.position() + j));
    }

    public byte[] b(long j) {
        byte[] bArr = new byte[(int) j];
        this.b.get(bArr);
        return bArr;
    }

    public String c(long j) {
        return new String(d(j), 0, (int) j, a);
    }

    private byte[] d(long j) {
        if (j <= 1024) {
            this.b.get(this.d, 0, (int) j);
            return this.d;
        }
        byte[] bArr = new byte[(int) j];
        this.b.get(bArr);
        return bArr;
    }
}
