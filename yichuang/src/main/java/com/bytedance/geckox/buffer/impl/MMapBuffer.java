package com.bytedance.geckox.buffer.impl;

import com.bytedance.geckox.buffer.Buffer;
import com.bytedance.geckox.utils.ExceptionUtils;
import com.bytedance.geckox.utils.LibLoader;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class MMapBuffer implements Buffer {
    private long mCursor;
    private long mLength;
    private AtomicBoolean mReleased = new AtomicBoolean(false);
    private File mSwap;
    private long nPtr;

    private native long nCreate(String str, long j) throws IOException;

    private native int nFlush(long j, long j2) throws IOException;

    private native void nRead(long j, long j2, byte[] bArr, int i, int i2);

    private native int nRelease(long j, long j2);

    private native void nWrite(long j, long j2, byte[] bArr, int i, int i2);

    static {
        LibLoader.loadLib("buffer");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MMapBuffer(long j, File file) throws IOException {
        setLength(j);
        this.mSwap = file;
        file.getParentFile().mkdirs();
        setPtr(nCreate(file.getAbsolutePath(), j));
    }

    long getPtr() {
        return this.nPtr;
    }

    void setPtr(long j) {
        this.nPtr = j;
    }

    long getLength() {
        return this.mLength;
    }

    void setLength(long j) {
        this.mLength = j;
    }

    File getSwap() {
        return this.mSwap;
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public void persistence() throws IOException {
        if (this.mReleased.get()) {
            throw new IOException("released!");
        }
        nFlush(this.nPtr, this.mLength);
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public long length() {
        return this.mLength;
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i});
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public synchronized long skip(long j) throws IOException {
        if (this.mReleased.get()) {
            throw new IOException("released!");
        }
        if (j <= 0) {
            return 0L;
        }
        long j2 = this.mCursor;
        long j3 = j + j2;
        this.mCursor = j3;
        if (j3 < 0) {
            this.mCursor = 0L;
        } else {
            long j4 = this.mLength;
            if (j3 > j4) {
                this.mCursor = j4;
            }
        }
        return this.mCursor - j2;
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public int write(byte[] bArr, int i, int i2) throws IOException {
        if (this.mReleased.get()) {
            throw new IOException("released!");
        }
        if (bArr == null || bArr.length == 0 || i2 < 1 || i < 0 || i >= bArr.length) {
            return 0;
        }
        if (i + i2 > bArr.length) {
            i2 = bArr.length - i;
        }
        synchronized (this) {
            long j = this.mCursor;
            long j2 = this.mLength;
            if (j == j2) {
                return 0;
            }
            if (i2 + j > j2) {
                i2 = (int) (j2 - j);
            }
            nWrite(this.nPtr, j, bArr, i, i2);
            this.mCursor += i2;
            return i2;
        }
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public long position() throws IOException {
        if (this.mReleased.get()) {
            throw new IOException("released!");
        }
        return this.mCursor;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0014, code lost:
    
        if (r4 > r0) goto L6;
     */
    @Override // com.bytedance.geckox.buffer.Buffer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void position(long r4) throws java.io.IOException {
        /*
            r3 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.mReleased
            boolean r0 = r0.get()
            if (r0 != 0) goto L1a
            r0 = 0
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 >= 0) goto L10
        Le:
            r4 = r0
            goto L17
        L10:
            long r0 = r3.mLength
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 <= 0) goto L17
            goto Le
        L17:
            r3.mCursor = r4
            return
        L1a:
            java.io.IOException r4 = new java.io.IOException
            java.lang.String r5 = "released!"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.geckox.buffer.impl.MMapBuffer.position(long):void");
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        if (read(bArr) <= 0) {
            return -1;
        }
        return bArr[0];
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.mReleased.get()) {
            throw new IOException("released!");
        }
        if (bArr == null || i2 < 1 || i < 0 || i >= bArr.length) {
            return 0;
        }
        if (i + i2 > bArr.length) {
            i2 = bArr.length - i;
        }
        synchronized (this) {
            long j = this.mCursor;
            long j2 = this.mLength;
            if (j == j2) {
                return -1;
            }
            if (i2 + j > j2) {
                i2 = (int) (j2 - j);
            }
            nRead(this.nPtr, j, bArr, i, i2);
            this.mCursor += i2;
            return i2;
        }
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public void release() {
        if (this.mReleased.getAndSet(true)) {
            return;
        }
        nRelease(this.nPtr, this.mLength);
        this.nPtr = 0L;
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public File swap() {
        return this.mSwap;
    }

    public void finalize() throws Throwable {
        super.finalize();
        try {
            release();
        } catch (Exception e) {
            ExceptionUtils.throwIfDebug(e);
        }
    }
}
