package com.bytedance.geckox.buffer.stream;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.buffer.Buffer;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.statistic.UploadStatistic;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BufferOutputStream extends OutputStream {
    private Buffer mBuffer;
    private long mCurrentSize;
    private long mTotalSize;
    private GeckoUpdateListener mUpdateListener;
    private UpdatePackage mUpdatePackage;

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
    }

    public BufferOutputStream(Buffer buffer) {
        this.mBuffer = (Buffer) ZeusTransformUtils.wrapperContextForParams(buffer, Buffer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public BufferOutputStream(Buffer buffer, GeckoUpdateListener geckoUpdateListener, UpdatePackage updatePackage, long j) {
        this((Buffer) ZeusTransformUtils.wrapperContextForParams(buffer, Buffer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.mUpdateListener = geckoUpdateListener;
        this.mUpdatePackage = updatePackage;
        this.mTotalSize = j;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        this.mBuffer.write(i);
        onProgress(4);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.mBuffer.write(bArr);
        onProgress(bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.mBuffer.write(bArr, i, i2);
        onProgress(i2);
    }

    public void write(long j, int i) throws IOException {
        synchronized (this) {
            this.mBuffer.position(j);
            this.mBuffer.write(i);
            onProgress(4);
        }
    }

    public void write(long j, byte[] bArr) throws IOException {
        synchronized (this) {
            this.mBuffer.position(j);
            this.mBuffer.write(bArr);
            onProgress(bArr.length);
        }
    }

    public void write(long j, byte[] bArr, int i, int i2) throws IOException {
        synchronized (this) {
            this.mBuffer.position(j);
            this.mBuffer.write(bArr, i, i2);
            onProgress(i2);
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        flush();
    }

    public void checkIfInterrupt() {
        long j = this.mCurrentSize;
        if (j <= 0 || j >= this.mTotalSize) {
            return;
        }
        UploadStatistic.uploadEvent(2, 21, String.format("download interrupt, ak:%s, channel:%s", this.mUpdatePackage.getAccessKey(), this.mUpdatePackage.getChannel()), String.format("pkg_id:%d, currentSize:%d, percent:%d", Long.valueOf(this.mUpdatePackage.getPackage().getId()), Long.valueOf(this.mCurrentSize), Integer.valueOf((int) ((this.mCurrentSize * 100) / this.mTotalSize))), 0L);
    }

    private void onProgress(int i) {
        long j = this.mCurrentSize + i;
        this.mCurrentSize = j;
        GeckoUpdateListener geckoUpdateListener = this.mUpdateListener;
        if (geckoUpdateListener == null) {
            return;
        }
        geckoUpdateListener.onDownloadProgress(this.mUpdatePackage, this.mTotalSize, j);
    }
}
