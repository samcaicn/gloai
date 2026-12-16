package com.tencent.liteav.videoconsumer.decoder;

import androidx.annotation.NonNull;
import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.common.EncodedVideoFrame;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.utils.Rotation;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import com.tencent.liteav.videobase.videobase.i;
import com.tencent.liteav.videoconsumer.consumer.ServerVideoConsumerConfig;
import com.tencent.liteav.videoconsumer.decoder.VideoDecoderDef;
import com.tencent.liteav.videoconsumer.decoder.aw;
import java.nio.ByteBuffer;

@JNINamespace("liteav::video")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class SoftwareVideoDecoder implements aw {
    private static final String TAG = "SoftwareVideoDecoder";
    private ax mListener;
    private long mNativeVideoDecoderWrapper = 0;
    private com.tencent.liteav.videobase.frame.i mPixelFramePool;

    @NonNull
    private final IVideoReporter mReporter;

    public SoftwareVideoDecoder(@NonNull IVideoReporter iVideoReporter) {
        this.mReporter = iVideoReporter;
    }

    @CalledByNative
    private ByteBuffer getByteBufferFromPixelFrame(PixelFrame pixelFrame) {
        return pixelFrame.getBuffer();
    }

    private void handleDecoderError(i.c cVar, String str, Object... objArr) {
        this.mReporter.notifyWarning(cVar, str, objArr);
        ax axVar = this.mListener;
        if (axVar != null) {
            axVar.a();
        }
    }

    private static native void nativeAbandonDecodingFrames(long j);

    private static native long nativeCreate(SoftwareVideoDecoder softwareVideoDecoder);

    private static native int nativeDecodeFrame(long j, EncodedVideoFrame encodedVideoFrame, ByteBuffer byteBuffer, int i, int i2, int i3, long j2, long j3);

    private static native void nativeDestroy(long j);

    private static native int nativeStart(long j);

    private static native int nativeStop(long j);

    @CalledByNative
    private PixelFrame obtainPixelFrame(int i, int i2, int i3, int i4, long j) {
        GLConstants.PixelFormatType a = GLConstants.PixelFormatType.a(i);
        if (a == null) {
            handleDecoderError(i.c.WARNING_VIDEO_DECODE_ERROR_NOT_SUPPORT_PIXEL_FORMAT_TYPE, "unknown format:".concat(String.valueOf(i)), new Object[0]);
            LiteavLog.e(TAG, "obtainPixelFrame formatType: ".concat(String.valueOf(i)));
            return null;
        }
        com.tencent.liteav.videobase.frame.i iVar = this.mPixelFramePool;
        if (iVar == null) {
            LiteavLog.i(TAG, "obtainPixelFrame mPixelFramePool is null.");
            return null;
        }
        PixelFrame a2 = iVar.a(i2, i3, GLConstants.PixelBufferType.BYTE_BUFFER, a);
        a2.setRotation(Rotation.a(i4));
        a2.setTimestamp(j);
        return a2;
    }

    @CalledByNative
    private void onDecodedFrame(PixelFrame pixelFrame, long j) {
        if (j != 0) {
            handleDecoderError(i.c.WARNING_VIDEO_DECODE_RESTART_WHEN_DECODE_ERROR, "VideoDecode: decode error, errCode:".concat(String.valueOf(j)), new Object[0]);
            LiteavLog.e(TAG, "decode failed.".concat(String.valueOf(j)));
            if (pixelFrame != null) {
                pixelFrame.release();
                return;
            }
            return;
        }
        if (pixelFrame != null) {
            ax axVar = this.mListener;
            if (axVar != null) {
                axVar.a(pixelFrame, pixelFrame.getTimestamp());
            }
            pixelFrame.release();
        }
    }

    public void abandonDecodingFrames() {
        long j = this.mNativeVideoDecoderWrapper;
        if (j == 0) {
            LiteavLog.w(TAG, "decoder has already stopped");
            return;
        }
        nativeAbandonDecodingFrames(j);
        ax axVar = this.mListener;
        if (axVar != null) {
            axVar.c();
        }
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.aw
    public boolean decode(EncodedVideoFrame encodedVideoFrame) {
        ByteBuffer byteBuffer;
        ax axVar;
        if (encodedVideoFrame == null || (byteBuffer = encodedVideoFrame.data) == null || byteBuffer.remaining() == 0) {
            return false;
        }
        if (encodedVideoFrame.isEosFrame && (axVar = this.mListener) != null) {
            axVar.e();
            return true;
        }
        nativeDecodeFrame(this.mNativeVideoDecoderWrapper, encodedVideoFrame, encodedVideoFrame.data, encodedVideoFrame.nalType.mValue, encodedVideoFrame.codecType.mValue, encodedVideoFrame.rotation, encodedVideoFrame.pts, encodedVideoFrame.dts);
        encodedVideoFrame.release();
        ax axVar2 = this.mListener;
        if (axVar2 != null) {
            axVar2.d();
        }
        return true;
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.aw
    public aw.a getDecoderType() {
        return aw.a.SOFTWARE;
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.aw
    public void initialize() {
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.aw
    public void setScene(VideoDecoderDef.ConsumerScene consumerScene) {
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.aw
    public void setServerConfig(ServerVideoConsumerConfig serverVideoConsumerConfig) {
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.aw
    public void start(Object obj, ax axVar) {
        if (this.mNativeVideoDecoderWrapper != 0) {
            LiteavLog.w(TAG, "decoder is already started!");
            return;
        }
        this.mPixelFramePool = new com.tencent.liteav.videobase.frame.i();
        this.mListener = axVar;
        long nativeCreate = nativeCreate(this);
        this.mNativeVideoDecoderWrapper = nativeCreate;
        if (nativeCreate == 0) {
            handleDecoderError(i.c.WARNING_VIDEO_DECODE_START_FAILED_OUT_OF_MEMORY, "VideoDecode: out of memory, Start decoder failed", new Object[0]);
            LiteavLog.e(TAG, "create native instance failed.");
        } else if (nativeStart(nativeCreate) != 0) {
            handleDecoderError(i.c.WARNING_VIDEO_DECODE_START_FAILED, "VideoDecode: Start decoder failed", new Object[0]);
            LiteavLog.e(TAG, "Start software decoder failed.");
        } else {
            this.mReporter.notifyEvent(i.b.EVT_VIDEO_DECODE_START_SUCCESS, "Start decoder success", new Object[0]);
            LiteavLog.i(TAG, "decoder Start success.");
        }
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.aw
    public void stop() {
        if (this.mNativeVideoDecoderWrapper == 0) {
            LiteavLog.w(TAG, "decoder has already stopped");
            return;
        }
        com.tencent.liteav.videobase.frame.i iVar = this.mPixelFramePool;
        if (iVar != null) {
            iVar.b();
        }
        nativeStop(this.mNativeVideoDecoderWrapper);
        nativeDestroy(this.mNativeVideoDecoderWrapper);
        this.mNativeVideoDecoderWrapper = 0L;
        LiteavLog.i(TAG, "decoder stop.");
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.aw
    public void uninitialize() {
    }
}
