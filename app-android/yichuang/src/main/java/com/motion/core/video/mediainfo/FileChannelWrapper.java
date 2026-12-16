package com.motion.core.video.mediainfo;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class FileChannelWrapper implements SeekableByteChannel {
    private final FileChannel mCh;

    public FileChannelWrapper(FileChannel ch) {
        this.mCh = ch;
    }

    @Override // com.motion.core.video.mediainfo.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer dst) throws IOException {
        return this.mCh.read(dst);
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.mCh.close();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.mCh.isOpen();
    }

    @Override // com.motion.core.video.mediainfo.SeekableByteChannel, java.nio.channels.WritableByteChannel
    public int write(ByteBuffer arg0) throws IOException {
        return this.mCh.write(arg0);
    }

    @Override // com.motion.core.video.mediainfo.SeekableByteChannel
    public long position() throws IOException {
        return this.mCh.position();
    }

    @Override // com.motion.core.video.mediainfo.SeekableByteChannel
    public SeekableByteChannel position(long newPosition) throws IOException {
        this.mCh.position(newPosition);
        return this;
    }

    @Override // com.motion.core.video.mediainfo.SeekableByteChannel
    public long size() throws IOException {
        return this.mCh.size();
    }

    @Override // com.motion.core.video.mediainfo.SeekableByteChannel
    public SeekableByteChannel truncate(long size) throws IOException {
        this.mCh.truncate(size);
        return this;
    }
}
