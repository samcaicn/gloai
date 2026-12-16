package com.bytedance.geckox.buffer.stream;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.bytedance.geckox.buffer.Buffer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BufferInputStream extends InputStream {
    private Buffer mBuffer;
    private long mark;

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    public BufferInputStream(Buffer buffer) {
        this.mBuffer = (Buffer) ZeusTransformUtils.wrapperContextForParams(buffer, Buffer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return this.mBuffer.read(bArr);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return this.mBuffer.read(bArr, i, i2);
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        return this.mBuffer.skip(j);
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        long length = this.mBuffer.length() - this.mBuffer.position();
        return length > 2147483647L ? CongestionController.MAX_REQUEST_FREQUENCY_REALTIME : (int) length;
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i) {
        this.mark = i;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.mBuffer.position(this.mark);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        return this.mBuffer.read();
    }
}
