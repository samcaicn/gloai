package com.bytedance.android.sodecompress.multi;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LimitedInputStream extends InputStream {
    private long mCountLimit;
    private long mLimitLeft;
    private InputStream mOriginStream;

    public LimitedInputStream(long j, InputStream inputStream) {
        this.mCountLimit = j;
        this.mOriginStream = inputStream;
        this.mLimitLeft = j;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        InputStream inputStream = this.mOriginStream;
        if (inputStream != null) {
            return inputStream.read();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        InputStream inputStream = this.mOriginStream;
        if (inputStream != null) {
            return inputStream.read(bArr);
        }
        return super.read(bArr);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int min = (int) Math.min(this.mLimitLeft, i2);
        if (min == 0) {
            return -1;
        }
        InputStream inputStream = this.mOriginStream;
        if (inputStream != null) {
            int read = inputStream.read(bArr, i, min);
            if (read != -1) {
                this.mLimitLeft -= read;
            }
            return read;
        }
        return super.read(bArr, i, min);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.mOriginStream;
        if (inputStream != null) {
            inputStream.close();
        }
        super.close();
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        InputStream inputStream = this.mOriginStream;
        if (inputStream != null) {
            return inputStream.skip(j);
        }
        return 0L;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        InputStream inputStream = this.mOriginStream;
        if (inputStream != null) {
            return inputStream.available();
        }
        return super.available();
    }
}
