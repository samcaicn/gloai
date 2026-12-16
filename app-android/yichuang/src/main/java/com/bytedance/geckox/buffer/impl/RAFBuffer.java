package com.bytedance.geckox.buffer.impl;

import com.bytedance.geckox.buffer.Buffer;
import com.bytedance.geckox.utils.CloseableUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class RAFBuffer implements Buffer {
    private long mCursor;
    private long mLength;
    private RandomAccessFile mRandomAccessFile;
    private AtomicBoolean mReleased = new AtomicBoolean(false);
    private File mSwap;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RAFBuffer(long j, File file) throws IOException {
        this.mLength = j;
        this.mSwap = file;
        boolean mkdirs = file.getParentFile().mkdirs();
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            this.mRandomAccessFile = randomAccessFile;
            randomAccessFile.setLength(j);
        } catch (Exception e) {
            boolean exists = file.getParentFile().exists();
            CloseableUtils.close(this.mRandomAccessFile);
            if (ZeusTransformUtils.instanceOf(e, FileNotFoundException.class)) {
                boolean mkdirs2 = file.getParentFile().mkdirs();
                boolean exists2 = file.getParentFile().exists();
                try {
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
                    this.mRandomAccessFile = randomAccessFile2;
                    randomAccessFile2.setLength(j);
                    return;
                } catch (Exception unused) {
                    CloseableUtils.close(this.mRandomAccessFile);
                    throw new IOException("create raf swap failed[2 dir mk:" + mkdirs2 + ",dir exist:+" + exists2 + ", dir mk:" + mkdirs + ",dir exist:+" + exists + "]! path: " + file.getAbsolutePath() + " caused by: " + e.getMessage(), e);
                }
            }
            throw new IOException("create raf swap failed[1 dir mk:" + mkdirs + ",dir exist:+" + exists + "]! path: " + file.getAbsolutePath() + " caused by: " + e.getMessage(), e);
        }
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public void persistence() throws IOException {
        if (this.mReleased.get()) {
            throw new IOException("released!");
        }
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
        int skipBytes;
        if (this.mReleased.get()) {
            throw new IOException("released!");
        }
        int i = (int) j;
        if (i != j) {
            throw new IOException("too large:" + j);
        }
        skipBytes = this.mRandomAccessFile.skipBytes(i);
        this.mCursor = this.mRandomAccessFile.getFilePointer();
        return skipBytes;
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
            this.mRandomAccessFile.write(bArr, i, i2);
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
            if (r0 != 0) goto L1f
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
            java.io.RandomAccessFile r0 = r3.mRandomAccessFile
            r0.seek(r4)
            return
        L1f:
            java.io.IOException r4 = new java.io.IOException
            java.lang.String r5 = "released!"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.geckox.buffer.impl.RAFBuffer.position(long):void");
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        if (read(bArr) == 0) {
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
            int read = this.mRandomAccessFile.read(bArr, i, i2);
            if (read == -1) {
                return -1;
            }
            this.mCursor += read;
            return read;
        }
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public void release() {
        if (this.mReleased.getAndSet(true)) {
            return;
        }
        CloseableUtils.close(this.mRandomAccessFile);
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public File swap() {
        return this.mSwap;
    }
}
