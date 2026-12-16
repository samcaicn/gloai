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
class FileBuffer implements Buffer {
    private RandomAccessFile mRandomAccessFile;
    private AtomicBoolean mReleased = new AtomicBoolean(false);
    private File mSwap;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FileBuffer(File file) throws IOException {
        this.mSwap = file;
        boolean mkdirs = file.getParentFile().mkdirs();
        try {
            this.mRandomAccessFile = new RandomAccessFile(file, "rw");
        } catch (Exception e) {
            boolean exists = file.getParentFile().exists();
            CloseableUtils.close(this.mRandomAccessFile);
            if (ZeusTransformUtils.instanceOf(e, FileNotFoundException.class)) {
                boolean mkdirs2 = file.getParentFile().mkdirs();
                boolean exists2 = file.getParentFile().exists();
                try {
                    this.mRandomAccessFile = new RandomAccessFile(file, "rw");
                    return;
                } catch (Exception unused) {
                    CloseableUtils.close(this.mRandomAccessFile);
                    throw new IOException("create raf mSwap failed![2 dir mk:" + mkdirs2 + ",dir exist:+" + exists2 + ", dir mk:" + mkdirs + ",dir exist:+" + exists + "] path: " + file.getAbsolutePath() + " caused by: " + e.getMessage(), e);
                }
            }
            throw new IOException("create raf mSwap failed![1 dir mk:" + mkdirs + ",dir exist:+" + exists + "] path: " + file.getAbsolutePath() + " caused by: " + e.getMessage(), e);
        }
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public void persistence() throws IOException {
        if (this.mReleased.get()) {
            throw new IOException("released!");
        }
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public long length() throws IOException {
        return this.mRandomAccessFile.length();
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
        if (((int) j) != j) {
            throw new IOException("too large:" + j);
        }
        return this.mRandomAccessFile.skipBytes(r0);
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
            this.mRandomAccessFile.write(bArr, i, i2);
        }
        return i2;
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public long position() throws IOException {
        if (this.mReleased.get()) {
            throw new IOException("released!");
        }
        return this.mRandomAccessFile.getFilePointer();
    }

    @Override // com.bytedance.geckox.buffer.Buffer
    public void position(long j) throws IOException {
        if (this.mReleased.get()) {
            throw new IOException("released!");
        }
        if (j < 0) {
            j = 0;
        }
        this.mRandomAccessFile.seek(j);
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
        int read;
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
            read = this.mRandomAccessFile.read(bArr, i, i2);
        }
        return read;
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
