package com.tencent.liteav.videoproducer.encoder;

import android.media.MediaFormat;
import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.common.EncodedVideoFrame;
import com.tencent.liteav.videobase.videobase.i;
import com.tencent.liteav.videoproducer.encoder.VideoEncoderDef;
import java.nio.ByteBuffer;

@JNINamespace("liteav::video")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class NativeEncoderDataListener implements VideoEncoderDef.VideoEncoderDataListener {
    public static final String TAG = "NativeEncoderDataListener";
    private long mNativeVideoEncodeDataListener;
    private int mStreamType;

    @CalledByNative
    public NativeEncoderDataListener(long j, int i) {
        this.mNativeVideoEncodeDataListener = 0L;
        this.mStreamType = 0;
        this.mNativeVideoEncodeDataListener = j;
        this.mStreamType = i;
    }

    private native void nativeOnEncodedFail(long j, int i, int i2);

    private native void nativeOnEncodedNAL(long j, int i, EncodedVideoFrame encodedVideoFrame, ByteBuffer byteBuffer, int i2, int i3, int i4, int i5, long j2, long j3, long j4, long j5, long j6, long j7, int i6, int i7, boolean z, int i8);

    @Override // com.tencent.liteav.videoproducer.encoder.VideoEncoderDef.VideoEncoderDataListener
    public synchronized void onEncodedFail(i.a aVar) {
        long j = this.mNativeVideoEncodeDataListener;
        if (j != 0) {
            nativeOnEncodedFail(j, this.mStreamType, com.tencent.liteav.videobase.videobase.i.a(aVar));
        } else {
            LiteavLog.i(TAG, "onEncodedFail nativeclient is zero.");
        }
    }

    @Override // com.tencent.liteav.videoproducer.encoder.VideoEncoderDef.VideoEncoderDataListener
    public synchronized void onEncodedNAL(EncodedVideoFrame encodedVideoFrame, boolean z) {
        long j = this.mNativeVideoEncodeDataListener;
        if (j != 0 && !z) {
            int i = this.mStreamType;
            ByteBuffer byteBuffer = encodedVideoFrame.data;
            int i2 = encodedVideoFrame.nalType.mValue;
            int i3 = encodedVideoFrame.profileType.mValue;
            int i4 = encodedVideoFrame.codecType.mValue;
            int i5 = encodedVideoFrame.rotation;
            long j2 = encodedVideoFrame.dts;
            long j3 = encodedVideoFrame.pts;
            long j4 = encodedVideoFrame.gopIndex;
            long j5 = encodedVideoFrame.gopFrameIndex;
            long j6 = encodedVideoFrame.frameIndex;
            long j7 = encodedVideoFrame.refFrameIndex;
            int i6 = encodedVideoFrame.width;
            int i7 = encodedVideoFrame.height;
            Integer num = encodedVideoFrame.svcInfo;
            nativeOnEncodedNAL(j, i, encodedVideoFrame, byteBuffer, i2, i3, i4, i5, j2, j3, j4, j5, j6, j7, i6, i7, num != null, num == null ? 0 : num.intValue());
            return;
        }
        LiteavLog.d(TAG, "onEncodedNAL mNativeVideoEncodeDataListener=%d,isEos=%b", Long.valueOf(j), Boolean.valueOf(z));
    }

    @Override // com.tencent.liteav.videoproducer.encoder.VideoEncoderDef.VideoEncoderDataListener
    public synchronized void onOutputFormatChanged(MediaFormat mediaFormat) {
    }

    @CalledByNative
    public synchronized void reset() {
        this.mNativeVideoEncodeDataListener = 0L;
    }
}
