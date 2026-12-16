package com.motion.core.video.transcoder.internal.codec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.motion.core.video.transcoder.internal.utils.MediaFormatUtils;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class MediaCodecEncoder implements Encoder {
    private boolean mIsRunning;
    private MediaCodec mMediaCodec;
    private boolean mIsReleased = true;
    private MediaCodec.BufferInfo mEncoderOutputBufferInfo = new MediaCodec.BufferInfo();

    @Override // com.motion.core.video.transcoder.internal.codec.Encoder
    public void init(MediaFormat targetFormat) {
        if (MediaFormatUtils.isVideo(targetFormat) && !targetFormat.containsKey("color-format")) {
            targetFormat.setInteger("color-format", 2130708361);
        }
        try {
            this.mMediaCodec = MediaCodec.createEncoderByType(MediaFormatUtils.getMineType(targetFormat));
            this.mMediaCodec.configure(targetFormat, (Surface) null, (MediaCrypto) null, 1);
            this.mIsReleased = this.mMediaCodec == null;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Encoder
    public Surface createInputSurface() {
        return this.mMediaCodec.createInputSurface();
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Encoder
    public void start() {
        try {
            startEncoder();
        } catch (Exception codecException) {
            throw new RuntimeException(codecException);
        }
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Encoder
    public boolean isRunning() {
        return this.mIsRunning;
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Encoder
    public int dequeueInputFrame(long timeout) {
        return this.mMediaCodec.dequeueInputBuffer(timeout);
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Encoder
    public Frame getInputFrame(int tag) {
        if (tag < 0) {
            return null;
        }
        ByteBuffer inputBuffer = this.mMediaCodec.getInputBuffer(tag);
        return new Frame(tag, inputBuffer, null);
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Encoder
    public void queueInputFrame(Frame frame) {
        this.mMediaCodec.queueInputBuffer(frame.tag, frame.bufferInfo.offset, frame.bufferInfo.size, frame.bufferInfo.presentationTimeUs, frame.bufferInfo.flags);
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Encoder
    public void signalEndOfInputStream() {
        this.mMediaCodec.signalEndOfInputStream();
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Encoder
    public int dequeueOutputFrame(long timeout) {
        return this.mMediaCodec.dequeueOutputBuffer(this.mEncoderOutputBufferInfo, timeout);
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Encoder
    public Frame getOutputFrame(int tag) {
        if (tag >= 0) {
            ByteBuffer buffer = this.mMediaCodec.getOutputBuffer(tag);
            return new Frame(tag, buffer, this.mEncoderOutputBufferInfo);
        }
        return null;
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Encoder
    public void releaseOutputFrame(int tag) {
        this.mMediaCodec.releaseOutputBuffer(tag, false);
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Encoder
    public MediaFormat getOutputFormat() {
        return this.mMediaCodec.getOutputFormat();
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Encoder
    public void stop() {
        if (this.mIsRunning) {
            this.mMediaCodec.stop();
            this.mIsRunning = false;
        }
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Encoder
    public void release() {
        if (!this.mIsReleased) {
            this.mMediaCodec.release();
            this.mIsReleased = true;
        }
    }

    @Override // com.motion.core.video.transcoder.internal.codec.Encoder
    public String getName() {
        try {
            return this.mMediaCodec.getName();
        } catch (IllegalStateException e) {
            throw new RuntimeException(e);
        }
    }

    private void startEncoder() {
        if (!this.mIsRunning) {
            this.mMediaCodec.start();
            this.mIsRunning = true;
        }
    }
}
