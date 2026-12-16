package com.motion.core.video.transcoder.internal.transcoder;

import android.media.MediaFormat;
import android.util.Log;
import com.motion.core.video.transcoder.export.TrackConfig;
import com.motion.core.video.transcoder.internal.codec.Decoder;
import com.motion.core.video.transcoder.internal.codec.Encoder;
import com.motion.core.video.transcoder.internal.codec.Frame;
import com.motion.core.video.transcoder.internal.codec.MediaCodecDecoder;
import com.motion.core.video.transcoder.internal.codec.MediaCodecEncoder;
import com.motion.core.video.transcoder.internal.io.MediaSource;
import com.motion.core.video.transcoder.internal.io.Muxer;
import com.motion.core.video.transcoder.internal.processor.video.ExternalTextureVideoProcessor;
import com.motion.core.video.transcoder.internal.processor.video.gl.GLContext;
import com.motion.core.video.transcoder.internal.processor.video.gl.GlUtils;
import com.motion.core.video.transcoder.internal.processor.video.gl.VideoInputSurface;
import com.motion.core.video.transcoder.internal.processor.video.gl.VideoOutputSurface;
import com.motion.core.video.transcoder.internal.utils.MediaFormatUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class VideoTrackTranscoder extends TrackTranscoder {
    private static final int DEFAULT_VIDEO_BITRATE = 20000000;
    private static final int NANO_IN_US = 1000;
    private static final String TAG = "VideoTrackTranscoder";
    private Decoder mDecoder;
    private Encoder mEncoder;
    private ExternalTextureVideoProcessor mExternalTextureVideoProcessor;
    private GLContext mGLContext;
    private int mHeight;
    private int mInputTextureId;
    private float[] mInputTransformMatrix;
    private boolean mIsCodecAutoConvertToSDR;
    private VideoInputSurface mVideoInputSurface;
    private VideoOutputSurface mVideoOutputSurface;
    private int mWidth;

    public VideoTrackTranscoder(MediaSource mediaSource, int sourceTrack, int targetTrack, Muxer muxer, TrackConfig config) {
        super(mediaSource, sourceTrack, targetTrack, muxer, config);
        this.mDecoder = null;
        this.mEncoder = null;
        this.mVideoInputSurface = null;
        this.mGLContext = null;
        this.mInputTextureId = -1;
        this.mInputTransformMatrix = null;
        this.mIsCodecAutoConvertToSDR = false;
        this.mExternalTextureVideoProcessor = null;
    }

    @Override // com.motion.core.video.transcoder.internal.transcoder.TrackTranscoder
    public void start() {
        this.mMediaSource.selectTrack(this.mSourceTrack);
        MediaFormat trackFormat = this.mMediaSource.getTrackFormat(this.mSourceTrack);
        boolean z = false;
        int rotation = MediaFormatUtils.getInteger(trackFormat, "rotation-degrees", 0);
        if (rotation == 90 || rotation == 270) {
            this.mWidth = MediaFormatUtils.getHeight(trackFormat);
            this.mHeight = MediaFormatUtils.getWidth(trackFormat);
        } else {
            this.mWidth = MediaFormatUtils.getWidth(trackFormat);
            this.mHeight = MediaFormatUtils.getHeight(trackFormat);
        }
        this.mGLContext = new GLContext();
        GLContext gLContext = this.mGLContext;
        if (MediaFormatUtils.isHLG(trackFormat) && MediaFormatUtils.isSupportHEVC1010102Encoder()) {
            z = true;
        }
        gLContext.setup(z);
        this.mVideoInputSurface = new VideoInputSurface(MediaFormatUtils.getWidth(trackFormat), MediaFormatUtils.getHeight(trackFormat));
        this.mInputTextureId = this.mVideoInputSurface.getTextureId();
        this.mDecoder = new MediaCodecDecoder();
        trackFormat.setInteger(MediaFormatUtils.KEY_DISABLE_TONEMAP_FILTER, 1);
        this.mDecoder.init(trackFormat, this.mVideoInputSurface.getSurface());
        this.mDecoder.start();
    }

    private void initEncoder(MediaFormat trackFormat, MediaFormat outputFormat) {
        this.mEncoder = new MediaCodecEncoder();
        this.mEncoder.init(createEncoderFormat(trackFormat, outputFormat));
        this.mVideoOutputSurface = new VideoOutputSurface(this.mEncoder.createInputSurface(), this.mGLContext);
        this.mVideoOutputSurface.makeCurrent();
        this.mEncoder.start();
    }

    private MediaFormat createEncoderFormat(MediaFormat format, MediaFormat outputFormat) {
        MediaFormat targetMediaFormat = MediaFormat.createVideoFormat(format.getString("mime"), this.mWidth, this.mHeight);
        if (this.mIsCodecAutoConvertToSDR) {
            targetMediaFormat.setInteger("color-transfer", MediaFormatUtils.getColorTransfer(outputFormat));
            targetMediaFormat.setInteger("color-standard", MediaFormatUtils.getColorStandard(outputFormat));
            targetMediaFormat.setInteger("profile", 1);
        } else if (MediaFormatUtils.isHLG(format) && this.mTrackConfig.mLut != null && this.mTrackConfig.mIsConvertToSDR) {
            targetMediaFormat.setInteger("color-transfer", 2);
            targetMediaFormat.setInteger("color-standard", 10);
            targetMediaFormat.setInteger("profile", 1);
        } else {
            targetMediaFormat.setInteger("color-transfer", MediaFormatUtils.getColorTransfer(format));
            targetMediaFormat.setInteger("color-standard", MediaFormatUtils.getColorStandard(format));
            targetMediaFormat.setInteger("profile", MediaFormatUtils.getCodecProfile(format));
            targetMediaFormat.setInteger("level", MediaFormatUtils.getCodecLevel(format));
        }
        targetMediaFormat.setInteger("color-range", MediaFormatUtils.getColorRange(format));
        targetMediaFormat.setInteger("bitrate", MediaFormatUtils.getInteger(format, "bitrate", DEFAULT_VIDEO_BITRATE));
        targetMediaFormat.setInteger("i-frame-interval", MediaFormatUtils.getInteger(format, "i-frame-interval", 1));
        targetMediaFormat.setInteger("frame-rate", MediaFormatUtils.getInteger(format, "frame-rate", 30));
        return targetMediaFormat;
    }

    @Override // com.motion.core.video.transcoder.internal.transcoder.TrackTranscoder
    public int processNextFrame() {
        if (!this.mIsSourceEOF) {
            int tmpResult = extractAndFeedDecoder();
            if (tmpResult == 4) {
                this.mIsSourceEOF = true;
            }
        }
        if (!this.mIsDecoderEOF) {
            int tmpResult2 = drainDecoderAndProcess();
            if (tmpResult2 == 4) {
                this.mIsDecoderEOF = true;
            }
        }
        if (this.mEncoder != null && !this.mIsEncoderEOF) {
            int tmpResult3 = drainEncoder();
            if (tmpResult3 == 4) {
                this.mIsEncoderEOF = true;
            }
        }
        if (!this.mIsEncoderEOF) {
            return 2;
        }
        return 4;
    }

    private int extractAndFeedDecoder() {
        int sampleFlags;
        int result = 2;
        int selectedTrack = this.mMediaSource.getSampleTrackIndex();
        if (selectedTrack != this.mSourceTrack && selectedTrack != -1) {
            return 2;
        }
        int tag = this.mDecoder.dequeueInputFrame(10L);
        if (tag < 0) {
            switch (tag) {
                case -1:
                    return 2;
                default:
                    Log.e(TAG, "Unhandled value " + tag + " when decoding an input frame");
                    return 2;
            }
        }
        Frame frame = this.mDecoder.getInputFrame(tag);
        int bytesRead = this.mMediaSource.readSampleData(frame.buffer, 0);
        long sampleTime = this.mMediaSource.getSampleTime();
        int sampleFlags2 = this.mMediaSource.getSampleFlags();
        if (bytesRead <= 0) {
            frame.bufferInfo.set(0, 0, -1L, 4);
            this.mDecoder.queueInputFrame(frame);
            Log.d(TAG, "EoS reached on the input stream");
            return 4;
        }
        if ((sampleFlags2 & 4) == 0) {
            sampleFlags = sampleFlags2;
        } else {
            result = 4;
            Log.d(TAG, "EoS reached on the input stream");
            sampleFlags = 4;
        }
        frame.bufferInfo.set(0, bytesRead, sampleTime, sampleFlags);
        this.mDecoder.queueInputFrame(frame);
        this.mMediaSource.advance();
        return result;
    }

    private int drainDecoderAndProcess() {
        int tag = this.mDecoder.dequeueOutputFrame(0L);
        if (tag >= 0) {
            Frame frame = this.mDecoder.getOutputFrame(tag);
            if ((frame.bufferInfo.flags & 4) == 0) {
                this.mDecoder.releaseOutputFrame(tag, true);
                processFrame(frame.bufferInfo.presentationTimeUs);
                return 2;
            }
            Log.d(TAG, "EoS on decoder output stream");
            this.mDecoder.releaseOutputFrame(tag, false);
            this.mEncoder.signalEndOfInputStream();
            return 4;
        }
        switch (tag) {
            case -2:
                MediaFormat outputFormat = this.mDecoder.getOutputFormat();
                Log.d(TAG, "Decoder output format changed: " + outputFormat);
                MediaFormat trackFormat = this.mMediaSource.getTrackFormat(this.mSourceTrack);
                if (MediaFormatUtils.isHLG(trackFormat) && MediaFormatUtils.isSDR(outputFormat)) {
                    Log.e(TAG, "codec auto convert to sdr the effect maybe bad");
                    this.mIsCodecAutoConvertToSDR = true;
                }
                initEncoder(trackFormat, outputFormat);
                return 1;
            case -1:
                return 2;
            default:
                Log.e(TAG, "Unhandled value " + tag + " when receiving decoded input frame");
                return 2;
        }
    }

    private int drainEncoder() {
        int result = 2;
        int index = this.mEncoder.dequeueOutputFrame(0L);
        if (index >= 0) {
            Frame frame = this.mEncoder.getOutputFrame(index);
            if ((frame.bufferInfo.flags & 4) != 0) {
                Log.d(TAG, "Encoder produced EoS, we are done");
                result = 4;
            } else if (frame.bufferInfo.size > 0 && (frame.bufferInfo.flags & 2) == 0) {
                this.mMuxer.writeSampleData(this.mTargetTrack, frame.buffer, frame.bufferInfo);
            }
            this.mEncoder.releaseOutputFrame(index);
            return result;
        }
        switch (index) {
            case -2:
                MediaFormat outputMediaFormat = this.mEncoder.getOutputFormat();
                if (!this.mIsTrackAdd) {
                    this.mMuxer.addTrack(outputMediaFormat, this.mTargetTrack);
                    this.mIsTrackAdd = true;
                }
                Log.d(TAG, "Encoder output format received " + outputMediaFormat);
                return 1;
            case -1:
                return 2;
            default:
                Log.e(TAG, "Unhandled value " + index + " when receiving encoded output frame");
                return 2;
        }
    }

    private void processFrame(long pts) {
        this.mVideoInputSurface.awaitNewImage();
        this.mVideoOutputSurface.makeCurrent();
        drawFrame();
        this.mVideoOutputSurface.setPresentationTime(1000 * pts);
        GlUtils.checkEglError("setPresentationTime");
        this.mVideoOutputSurface.swapBuffers();
        GlUtils.checkEglError("swapBuffers");
    }

    private void drawFrame() {
        if (this.mExternalTextureVideoProcessor == null) {
            this.mExternalTextureVideoProcessor = new ExternalTextureVideoProcessor(this.mTrackConfig, this.mWidth, this.mHeight, this.mIsCodecAutoConvertToSDR);
        }
        this.mInputTransformMatrix = this.mVideoInputSurface.getTransformMatrix();
        this.mExternalTextureVideoProcessor.initInputFrameTexture(this.mInputTextureId, this.mInputTransformMatrix);
        this.mExternalTextureVideoProcessor.processFrame(this.mInputTextureId);
    }

    @Override // com.motion.core.video.transcoder.internal.transcoder.TrackTranscoder
    public void stop() {
        if (this.mExternalTextureVideoProcessor != null) {
            this.mExternalTextureVideoProcessor.release();
        }
        if (this.mDecoder != null) {
            this.mDecoder.stop();
            this.mDecoder.release();
            this.mDecoder = null;
        }
        if (this.mEncoder != null) {
            this.mEncoder.stop();
            this.mEncoder.release();
            this.mEncoder = null;
        }
        if (this.mVideoInputSurface != null) {
            this.mVideoInputSurface.release();
            this.mVideoInputSurface = null;
        }
        if (this.mVideoOutputSurface != null) {
            this.mVideoOutputSurface.release();
            this.mVideoOutputSurface = null;
        }
        if (this.mGLContext != null) {
            this.mGLContext.release();
            this.mGLContext = null;
        }
    }
}
