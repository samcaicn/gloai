package com.motion.core.video.mediainfo;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ByteArrayChannelWrapper implements SeekableByteChannel {
    private ByteArrayInputStream mInputStream;
    private long mSize;

    public ByteArrayChannelWrapper(ByteArrayInputStream inputStream) throws IOException {
        if (inputStream == null) {
            throw new IOException("Input stream is null.");
        }
        this.mInputStream = inputStream;
        inputStream.mark(0);
        this.mSize = inputStream.available();
    }

    @Override // com.motion.core.video.mediainfo.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer dst) throws IOException {
        if (this.mInputStream == null) {
            throw new IOException("Input stream has closed.");
        }
        byte[] buffer = new byte[dst.remaining()];
        int bytesRead = this.mInputStream.read(buffer);
        if (bytesRead > 0) {
            dst.put(buffer, 0, bytesRead);
        }
        return bytesRead;
    }

    @Override // com.motion.core.video.mediainfo.SeekableByteChannel, java.nio.channels.WritableByteChannel
    public int write(ByteBuffer src) throws IOException {
        return 0;
    }

    @Override // com.motion.core.video.mediainfo.SeekableByteChannel
    public long position() throws IOException {
        return 0L;
    }

    @Override // com.motion.core.video.mediainfo.SeekableByteChannel
    public SeekableByteChannel position(long newPosition) throws IOException {
        if (this.mInputStream == null) {
            throw new IOException("Input stream has closed.");
        }
        this.mInputStream.reset();
        long bytesSkip = this.mInputStream.skip(newPosition);
        if (bytesSkip != newPosition) {
            throw new IOException("Byte array set position failed.");
        }
        return this;
    }

    @Override // com.motion.core.video.mediainfo.SeekableByteChannel
    public long size() throws IOException {
        return this.mSize;
    }

    @Override // com.motion.core.video.mediainfo.SeekableByteChannel
    public SeekableByteChannel truncate(long size) throws IOException {
        return null;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.mInputStream != null;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.mInputStream.close();
        this.mInputStream = null;
        this.mSize = 0L;
    }
}
