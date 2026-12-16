package com.tencent.liteav.videoproducer2;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.os.Bundle;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.n;
import com.tencent.liteav.videobase.b.c;
import com.tencent.liteav.videobase.b.e;
import com.tencent.liteav.videobase.b.g;
import com.tencent.liteav.videobase.common.EncodedVideoFrame;
import com.tencent.liteav.videobase.frame.j;
import com.tencent.liteav.videobase.videobase.i;
import com.tencent.liteav.videoproducer.encoder.VideoEncodeParams;
import com.tencent.liteav.videoproducer.encoder.bf;
import com.tencent.liteav.videoproducer.encoder.x;
import com.tencent.liteav.videoproducer.producer.ServerVideoProducerConfig;
import com.tencent.liteav.videoproducer.producer.VideoProducerDef;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

@JNINamespace("liteav::video")
@TargetApi(18)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class HardwareVideoEncoder2 implements bf.a {
    private c mEGLContextChecker;
    private e mEGLCore;
    private Surface mInputSurface;
    private long mNativeHandler;
    private final VideoEncodeParams mParams;
    private j mPixelFrameRenderer;
    private HWEncoderServerConfig mServerConfig;
    private Object mSharedContext;
    private x mSurfaceInputVideoEncoder;

    @NonNull
    private final n mSurfaceSize = new n(0, 0);
    private final AtomicBoolean mNeedRestart = new AtomicBoolean(false);
    private final Bundle mSessionStates = new Bundle();
    private long mPreFrameTimeStamp = 0;
    private final String mTAG = "HardwareVideoEncoder2_" + hashCode();

    @CalledByNative
    public HardwareVideoEncoder2(long j, VideoEncodeParams videoEncodeParams) {
        this.mNativeHandler = j;
        this.mParams = videoEncodeParams;
    }

    private ServerVideoProducerConfig getServerVideoProducerConfig(HWEncoderServerConfig hWEncoderServerConfig) {
        ServerVideoProducerConfig serverVideoProducerConfig = new ServerVideoProducerConfig();
        serverVideoProducerConfig.setHardwareEncodeType(hWEncoderServerConfig.getHardwareEncodeType());
        serverVideoProducerConfig.setHardwareEncoderHighProfileEnable(hWEncoderServerConfig.getHardwareEncoderHighProfileEnable());
        serverVideoProducerConfig.setHardwareEncoderHighProfileSupport(hWEncoderServerConfig.getHardwareEncoderHighProfileSupport());
        Boolean isHardwareEncoderBitrateModeCBRSupported = hWEncoderServerConfig.isHardwareEncoderBitrateModeCBRSupported();
        if (isHardwareEncoderBitrateModeCBRSupported != null) {
            serverVideoProducerConfig.setHardwareEncoderBitrateModeCBRSupported(isHardwareEncoderBitrateModeCBRSupported.booleanValue());
        }
        return serverVideoProducerConfig;
    }

    private boolean initOpenGLComponents(Object obj, Surface surface) {
        if (surface == null) {
            LiteavLog.w(this.mTAG, "init opengl: surface is null.");
            return false;
        }
        LiteavLog.d(this.mTAG, "initOpenGLComponents");
        e eVar = new e();
        this.mEGLCore = eVar;
        try {
            n nVar = this.mSurfaceSize;
            eVar.a(obj, surface, nVar.a, nVar.b);
            this.mSharedContext = obj;
            n nVar2 = this.mSurfaceSize;
            this.mPixelFrameRenderer = new j(nVar2.a, nVar2.b);
            return true;
        } catch (g e) {
            LiteavLog.e(this.mTAG, "create EGLCore failed. error = ".concat(String.valueOf("VideoEncode: create EGLCore failed, EGLCode:" + e.mErrorCode + " message:" + e.getMessage())), e);
            notifyStartEncodedFail();
            this.mEGLCore = null;
            return false;
        }
    }

    private native void nativeOnEncodedFail(long j);

    private native void nativeOnEncodedNAL(long j, EncodedVideoFrame encodedVideoFrame, ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j2, long j3, long j4, long j5, long j6, long j7, int i5, int i6, boolean z, int i7);

    private native void nativeOnStartEncodedFail(long j);

    private boolean restart() {
        LiteavLog.d(this.mTAG, "reStart");
        stop();
        return start();
    }

    private boolean start() {
        if (this.mSurfaceInputVideoEncoder != null) {
            return this.mInputSurface != null;
        }
        LiteavLog.i(this.mTAG, "Start hw video encoder. %s", this.mParams);
        x xVar = new x(this.mSessionStates, new com.tencent.liteav.videobase.videobase.g(), VideoProducerDef.StreamType.STREAM_TYPE_BIG_VIDEO);
        this.mSurfaceInputVideoEncoder = xVar;
        xVar.a();
        this.mSurfaceInputVideoEncoder.a(getServerVideoProducerConfig(this.mServerConfig));
        Pair<Surface, n> a = this.mSurfaceInputVideoEncoder.a(this.mParams, this);
        this.mInputSurface = (Surface) a.first;
        this.mSurfaceSize.a((n) a.second);
        if (this.mInputSurface != null) {
            return true;
        }
        notifyStartEncodedFail();
        return false;
    }

    private void stop() {
        c cVar = this.mEGLContextChecker;
        if (cVar != null) {
            cVar.a();
        }
        uninitOpenGLComponents();
        Surface surface = this.mInputSurface;
        if (surface != null) {
            surface.release();
            this.mInputSurface = null;
        }
        x xVar = this.mSurfaceInputVideoEncoder;
        if (xVar != null) {
            xVar.c();
            this.mSurfaceInputVideoEncoder.d();
            this.mSurfaceInputVideoEncoder = null;
        }
    }

    private void uninitOpenGLComponents() {
        if (this.mEGLCore == null) {
            return;
        }
        LiteavLog.d(this.mTAG, "uninitOpenGLComponents");
        try {
            this.mEGLCore.a();
            j jVar = this.mPixelFrameRenderer;
            if (jVar != null) {
                jVar.a();
                this.mPixelFrameRenderer = null;
            }
        } catch (g e) {
            LiteavLog.e(this.mTAG, "makeCurrent failed.", e);
        }
        e.a(this.mEGLCore);
        this.mEGLCore = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007c A[Catch: g -> 0x00d1, TryCatch #0 {g -> 0x00d1, blocks: (B:23:0x0041, B:25:0x004f, B:28:0x0058, B:31:0x0060, B:32:0x006f, B:34:0x007c, B:35:0x0082, B:37:0x0095, B:38:0x00b6, B:42:0x0064, B:45:0x006c), top: B:22:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0095 A[Catch: g -> 0x00d1, TryCatch #0 {g -> 0x00d1, blocks: (B:23:0x0041, B:25:0x004f, B:28:0x0058, B:31:0x0060, B:32:0x006f, B:34:0x007c, B:35:0x0082, B:37:0x0095, B:38:0x00b6, B:42:0x0064, B:45:0x006c), top: B:22:0x0041 }] */
    @com.tencent.liteav.base.annotations.CalledByNative
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void encodeFrame(com.tencent.liteav.videobase.frame.PixelFrame r6) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.videoproducer2.HardwareVideoEncoder2.encodeFrame(com.tencent.liteav.videobase.frame.PixelFrame):void");
    }

    public synchronized void notifyEncodedFail() {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnEncodedFail(j);
        }
    }

    public synchronized void notifyStartEncodedFail() {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnStartEncodedFail(j);
        }
    }

    @Override // com.tencent.liteav.videoproducer.encoder.bf.a
    public void onEncodeError(String str) {
        LiteavLog.e(this.mTAG, "onEncodeError: ".concat(String.valueOf(str)));
        notifyEncodedFail();
    }

    @Override // com.tencent.liteav.videoproducer.encoder.VideoEncoderDef.VideoEncoderDataListener
    public void onEncodedFail(i.a aVar) {
    }

    @Override // com.tencent.liteav.videoproducer.encoder.VideoEncoderDef.VideoEncoderDataListener
    public synchronized void onEncodedNAL(EncodedVideoFrame encodedVideoFrame, boolean z) {
        try {
            long j = this.mNativeHandler;
            if (j != 0 && !z) {
                ByteBuffer byteBuffer = encodedVideoFrame.data;
                int i = encodedVideoFrame.nalType.mValue;
                int i2 = encodedVideoFrame.profileType.mValue;
                int i3 = encodedVideoFrame.codecType.mValue;
                int i4 = encodedVideoFrame.rotation;
                long j2 = encodedVideoFrame.dts;
                try {
                    long j3 = encodedVideoFrame.pts;
                    long j4 = encodedVideoFrame.gopIndex;
                    long j5 = encodedVideoFrame.gopFrameIndex;
                    long j6 = encodedVideoFrame.frameIndex;
                    long j7 = encodedVideoFrame.refFrameIndex;
                    int i5 = encodedVideoFrame.width;
                    int i6 = encodedVideoFrame.height;
                    Integer num = encodedVideoFrame.svcInfo;
                    nativeOnEncodedNAL(j, encodedVideoFrame, byteBuffer, i, i2, i3, i4, j2, j3, j4, j5, j6, j7, i5, i6, num != null, num == null ? 0 : num.intValue());
                    return;
                } catch (Throwable th) {
                    th = th;
                }
            } else {
                try {
                    LiteavLog.d(this.mTAG, "onEncodedNAL mNativeHandler=%d,isEos=%b", Long.valueOf(j), Boolean.valueOf(z));
                    return;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        throw th;
    }

    @Override // com.tencent.liteav.videoproducer.encoder.VideoEncoderDef.VideoEncoderDataListener
    public void onOutputFormatChanged(MediaFormat mediaFormat) {
    }

    @Override // com.tencent.liteav.videoproducer.encoder.bf.a
    public void onRequestRestart() {
        this.mNeedRestart.set(true);
    }

    @Override // com.tencent.liteav.videoproducer.encoder.bf.a
    public void onRpsFrameRateChanged(boolean z, int i) {
    }

    @CalledByNative
    public synchronized void release() {
        LiteavLog.d(this.mTAG, "release");
        this.mNativeHandler = 0L;
        stop();
    }

    @CalledByNative
    public void setBitrate(int i) {
        LiteavLog.i(this.mTAG, "SetBitrate ".concat(String.valueOf(i)));
        x xVar = this.mSurfaceInputVideoEncoder;
        if (xVar == null) {
            this.mParams.bitrate = i;
        } else {
            xVar.a(i);
        }
    }

    @CalledByNative
    public void setHWEncoderServerConfig(@NonNull HWEncoderServerConfig hWEncoderServerConfig) {
        this.mServerConfig = hWEncoderServerConfig;
        x xVar = this.mSurfaceInputVideoEncoder;
        if (xVar != null) {
            xVar.a(getServerVideoProducerConfig(hWEncoderServerConfig));
        }
    }

    @CalledByNative
    public void signalEndOfStream() {
        x xVar = this.mSurfaceInputVideoEncoder;
        if (xVar != null) {
            xVar.b();
        }
    }
}
