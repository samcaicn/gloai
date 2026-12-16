package com.faceunity.fulivedemo.utils.encoder;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.util.Log;
import android.view.Surface;
import com.faceunity.fulivedemo.utils.encoder.MediaEncoder;
import com.faceunity.gles.ProgramTexture2d;
import com.faceunity.gles.core.GlUtil;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class MediaVideoEncoder extends MediaEncoder {
    private static final float BPP = 0.25f;
    private static final boolean DEBUG = false;
    private static final int FRAME_RATE = 25;
    private static final int IFRAME_INTERVAL = 10;
    private static final String MIME_TYPE = "video/avc";
    private static final String TAG = MediaVideoEncoder.class.getSimpleName();
    public static int[] recognizedFormats = {2130708361};
    private int cropX;
    private int cropY;
    private int[] mFBOId;
    private int mFrameCount;
    private final int mHeight;
    private RenderHandler mRenderHandler;
    private Surface mSurface;
    private int[] mTextureId;
    private int[] mViewPort;
    private final int mWidth;
    private ProgramTexture2d program;
    private int textureHeight;
    private int textureWidth;

    public MediaVideoEncoder(MediaMuxerWrapper mediaMuxerWrapper, MediaEncoder.MediaEncoderListener mediaEncoderListener, int i, int i2) {
        this(mediaMuxerWrapper, mediaEncoderListener, i, i2, 0, 0, i, i2);
    }

    private int calcBitRate() {
        return (int) (this.mWidth * 6.25f * this.mHeight);
    }

    private static final boolean isRecognizedViewoFormat(int i) {
        int[] iArr = recognizedFormats;
        int length = iArr != null ? iArr.length : 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (recognizedFormats[i2] == i) {
                return true;
            }
        }
        return false;
    }

    public static final int selectColorFormat(MediaCodecInfo mediaCodecInfo, String str) {
        try {
            Thread.currentThread().setPriority(10);
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
            Thread.currentThread().setPriority(5);
            int i = 0;
            int i2 = 0;
            while (true) {
                int[] iArr = capabilitiesForType.colorFormats;
                if (i2 >= iArr.length) {
                    break;
                }
                int i3 = iArr[i2];
                if (isRecognizedViewoFormat(i3)) {
                    i = i3;
                    break;
                }
                i2++;
            }
            if (i == 0) {
                Log.e(TAG, "couldn't find a good color format for " + mediaCodecInfo.getName() + " / " + str);
            }
            return i;
        } catch (Throwable th) {
            Thread.currentThread().setPriority(5);
            throw th;
        }
    }

    public static final MediaCodecInfo selectVideoCodec(String str) {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i = 0; i < codecCount; i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (codecInfoAt.isEncoder()) {
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (str2.equalsIgnoreCase(str) && selectColorFormat(codecInfoAt, str) > 0) {
                        return codecInfoAt;
                    }
                }
            }
        }
        return null;
    }

    public boolean frameAvailableSoon(int i, float[] fArr, float[] fArr2) {
        if (this.program == null) {
            return false;
        }
        GLES20.glGetIntegerv(2978, this.mViewPort, 0);
        GLES20.glBindFramebuffer(36160, this.mFBOId[0]);
        GLES20.glViewport(this.cropX, this.cropY, this.textureWidth, this.textureHeight);
        this.program.drawFrame(i, fArr, fArr2);
        GLES20.glBindFramebuffer(36160, 0);
        int[] iArr = this.mViewPort;
        GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
        int i2 = this.mFrameCount;
        this.mFrameCount = i2 + 1;
        if (i2 < 3) {
            return true;
        }
        boolean frameAvailableSoon = super.frameAvailableSoon();
        if (frameAvailableSoon) {
            RenderHandler renderHandler = this.mRenderHandler;
            int i3 = this.mTextureId[0];
            float[] fArr3 = GlUtil.IDENTITY_MATRIX;
            renderHandler.draw(i3, fArr3, fArr3);
        }
        return frameAvailableSoon;
    }

    @Override // com.faceunity.fulivedemo.utils.encoder.MediaEncoder
    public void prepare() {
        this.mTrackIndex = -1;
        this.mIsEOS = false;
        this.mMuxerStarted = false;
        if (selectVideoCodec(MIME_TYPE) == null) {
            Log.e(TAG, "Unable to find an appropriate codec for video/avc");
            return;
        }
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat(MIME_TYPE, this.mWidth, this.mHeight);
        createVideoFormat.setInteger("color-format", 2130708361);
        createVideoFormat.setInteger("bitrate", calcBitRate());
        createVideoFormat.setInteger("frame-rate", 25);
        createVideoFormat.setInteger("i-frame-interval", 10);
        MediaCodec createEncoderByType = MediaCodec.createEncoderByType(MIME_TYPE);
        this.mMediaCodec = createEncoderByType;
        createEncoderByType.configure(createVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        this.mSurface = this.mMediaCodec.createInputSurface();
        this.mMediaCodec.start();
        MediaEncoder.MediaEncoderListener mediaEncoderListener = this.mListener;
        if (mediaEncoderListener != null) {
            try {
                mediaEncoderListener.onPrepared(this);
            } catch (Exception e2) {
                Log.e(TAG, "prepare:", e2);
            }
        }
    }

    @Override // com.faceunity.fulivedemo.utils.encoder.MediaEncoder
    public void release() {
        Surface surface = this.mSurface;
        if (surface != null) {
            surface.release();
            this.mSurface = null;
        }
        RenderHandler renderHandler = this.mRenderHandler;
        if (renderHandler != null) {
            renderHandler.release();
            this.mRenderHandler = null;
        }
        GlUtil.deleteFBO(this.mFBOId);
        GlUtil.deleteTextureId(this.mTextureId);
        ProgramTexture2d programTexture2d = this.program;
        if (programTexture2d != null) {
            programTexture2d.release();
            this.program = null;
        }
        this.mFrameCount = 0;
        super.release();
    }

    public void setEglContext(EGLContext eGLContext) {
        int[] iArr = new int[1];
        this.mTextureId = iArr;
        int[] iArr2 = new int[1];
        this.mFBOId = iArr2;
        GlUtil.createFBO(iArr, iArr2, this.mWidth, this.mHeight);
        this.program = new ProgramTexture2d();
        this.mRenderHandler.setEglContext(eGLContext, this.mSurface, this.mTextureId[0]);
    }

    @Override // com.faceunity.fulivedemo.utils.encoder.MediaEncoder
    public void signalEndOfInputStream() {
        this.mMediaCodec.signalEndOfInputStream();
        this.mIsEOS = true;
    }

    public MediaVideoEncoder(MediaMuxerWrapper mediaMuxerWrapper, MediaEncoder.MediaEncoderListener mediaEncoderListener, int i, int i2, int i3, int i4, int i5, int i6) {
        super(mediaMuxerWrapper, mediaEncoderListener);
        this.mViewPort = new int[4];
        this.mWidth = i;
        this.mHeight = i2;
        this.mRenderHandler = RenderHandler.createHandler(TAG);
        this.cropX = i3;
        this.cropY = i4;
        this.textureWidth = i5;
        this.textureHeight = i6;
    }
}
