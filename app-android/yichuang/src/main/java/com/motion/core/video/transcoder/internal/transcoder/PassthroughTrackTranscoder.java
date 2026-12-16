package com.motion.core.video.transcoder.internal.transcoder;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.util.Log;
import com.motion.core.video.transcoder.export.TrackConfig;
import com.motion.core.video.transcoder.internal.io.MediaSource;
import com.motion.core.video.transcoder.internal.io.Muxer;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class PassthroughTrackTranscoder extends TrackTranscoder {
    private static final String TAG = "PassthroughTrackTranscoder";
    protected MediaCodec.BufferInfo mTrackBufferInfo;
    protected ByteBuffer mTrackSampleBuffer;

    public PassthroughTrackTranscoder(MediaSource mediaSource, int sourceTrack, int targetTrack, Muxer muxer, TrackConfig config) {
        super(mediaSource, sourceTrack, targetTrack, muxer, config);
    }

    @Override // com.motion.core.video.transcoder.internal.transcoder.TrackTranscoder
    public void start() {
        this.mMediaSource.selectTrack(this.mSourceTrack);
    }

    @Override // com.motion.core.video.transcoder.internal.transcoder.TrackTranscoder
    public int processNextFrame() {
        int sampleFlags;
        int bufferSize;
        int result = 2;
        if (this.mIsSourceEOF) {
            return 4;
        }
        if (!this.mIsTrackAdd) {
            MediaFormat trackFormat = this.mMediaSource.getTrackFormat(this.mSourceTrack);
            this.mMuxer.addTrack(trackFormat, this.mTargetTrack);
            if (trackFormat.containsKey("max-input-size")) {
                bufferSize = trackFormat.getInteger("max-input-size");
            } else {
                bufferSize = 1048576;
            }
            this.mTrackSampleBuffer = ByteBuffer.allocate(bufferSize);
            this.mTrackBufferInfo = new MediaCodec.BufferInfo();
            this.mIsTrackAdd = true;
            return 1;
        }
        int sampleTrackIndex = this.mMediaSource.getSampleTrackIndex();
        if (this.mSourceTrack != sampleTrackIndex && sampleTrackIndex != -1) {
            return 2;
        }
        this.mTrackSampleBuffer.clear();
        int bytesRead = this.mMediaSource.readSampleData(this.mTrackSampleBuffer, 0);
        long sampleTime = this.mMediaSource.getSampleTime();
        int sampleFlags2 = this.mMediaSource.getSampleFlags();
        if (bytesRead <= 0) {
            this.mTrackSampleBuffer.clear();
            this.mIsSourceEOF = true;
            this.mIsDecoderEOF = true;
            this.mIsEncoderEOF = true;
            Log.d(TAG, "Reach EoS on input stream");
            return 4;
        }
        if ((sampleFlags2 & 4) == 0) {
            sampleFlags = sampleFlags2;
        } else {
            result = 4;
            Log.d(TAG, "EoS reached on the input stream");
            sampleFlags = 4;
        }
        int outputFlags = getOutputFlags(sampleFlags);
        this.mTrackBufferInfo.set(0, bytesRead, sampleTime, outputFlags);
        this.mMuxer.writeSampleData(this.mTargetTrack, this.mTrackSampleBuffer, this.mTrackBufferInfo);
        this.mMediaSource.advance();
        return result;
    }

    private int getOutputFlags(int inputFlags) {
        if ((inputFlags & 1) != 0) {
            return 1;
        }
        if ((inputFlags & 4) == 0) {
            return 0;
        }
        return 4;
    }

    @Override // com.motion.core.video.transcoder.internal.transcoder.TrackTranscoder
    public void stop() {
    }
}
