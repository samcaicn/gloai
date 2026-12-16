package com.motion.core.video.transcoder.internal.codec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.motion.core.video.transcoder.internal.utils.MediaFormatUtils;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class MediaCodecDecoder implements Decoder {
    private boolean mIsReleased;
    private boolean mIsRunning;
    private MediaCodec mMediaCodec;
    private MediaCodec.BufferInfo mOutputBufferInfo = new MediaCodec.BufferInfo();

    @Override // com.motion.core.video.transcoder.internal.codec.Decoder
    public void init(MediaFormat mediaFormat, Surface surface) {
        try {
            this.mMediaCodec = MediaCodec.createDecoderByType(MediaFormatUtils.getMineType(mediaFormat));
            this.mMediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, 0);
            this.mIsReleased = this.mMediaCodec == null;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Decoder
    public void start() {
        if (this.mMediaCodec == null) {
            throw new IllegalStateException("Codec is not initialized");
        }
        if (!this.mIsRunning) {
            try {
                startDecoder();
            } catch (Exception codecException) {
                throw new RuntimeException(codecException);
            }
        }
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Decoder
    public boolean isRunning() {
        return this.mIsRunning;
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Decoder
    public int dequeueInputFrame(long timeout) {
        return this.mMediaCodec.dequeueInputBuffer(timeout);
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Decoder
    public Frame getInputFrame(int tag) {
        if (tag < 0) {
            return null;
        }
        ByteBuffer inputBuffer = this.mMediaCodec.getInputBuffer(tag);
        return new Frame(tag, inputBuffer, null);
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Decoder
    public void queueInputFrame(Frame frame) {
        this.mMediaCodec.queueInputBuffer(frame.tag, frame.bufferInfo.offset, frame.bufferInfo.size, frame.bufferInfo.presentationTimeUs, frame.bufferInfo.flags);
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Decoder
    public int dequeueOutputFrame(long timeout) {
        return this.mMediaCodec.dequeueOutputBuffer(this.mOutputBufferInfo, timeout);
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Decoder
    public Frame getOutputFrame(int tag) {
        if (tag >= 0) {
            ByteBuffer buffer = this.mMediaCodec.getOutputBuffer(tag);
            return new Frame(tag, buffer, this.mOutputBufferInfo);
        }
        return null;
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Decoder
    public void releaseOutputFrame(int tag, boolean render) {
        this.mMediaCodec.releaseOutputBuffer(tag, render);
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Decoder
    public MediaFormat getOutputFormat() {
        return this.mMediaCodec.getOutputFormat();
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Decoder
    public void stop() {
        if (this.mIsRunning) {
            this.mMediaCodec.stop();
            this.mIsRunning = false;
        }
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Decoder
    public void release() {
        if (!this.mIsReleased) {
            this.mMediaCodec.release();
            this.mIsReleased = true;
        }
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Decoder
    public String getName() {
        try {
            return this.mMediaCodec.getName();
        } catch (IllegalStateException e) {
            throw new RuntimeException(e);
        }
    }

    private void startDecoder() {
        this.mMediaCodec.start();
        this.mIsRunning = true;
    }
}
