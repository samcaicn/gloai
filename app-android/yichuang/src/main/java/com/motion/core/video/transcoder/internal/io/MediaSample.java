package com.motion.core.video.transcoder.internal.io;

import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class MediaSample {
    private ByteBuffer mBuffer;
    private MediaCodec.BufferInfo mInfo;
    private int mTargetTrack;

    public MediaSample(int targetTrack, ByteBuffer buffer, MediaCodec.BufferInfo info) {
        this.mTargetTrack = -1;
        this.mBuffer = null;
        this.mInfo = null;
        this.mTargetTrack = targetTrack;
        this.mBuffer = ByteBuffer.allocate(buffer.capacity());
        this.mBuffer.put(buffer);
        this.mBuffer.flip();
        this.mInfo = new MediaCodec.BufferInfo();
        this.mInfo.set(info.offset, info.size, info.presentationTimeUs, info.flags);
    }

    public int getTargetTrack() {
        return this.mTargetTrack;
    }

    public ByteBuffer getBuffer() {
        return this.mBuffer;
    }

    public MediaCodec.BufferInfo getInfo() {
        return this.mInfo;
    }
}
