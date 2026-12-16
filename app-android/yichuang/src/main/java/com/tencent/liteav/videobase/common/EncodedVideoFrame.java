package com.tencent.liteav.videobase.common;

import android.media.MediaCodec;
import android.media.MediaFormat;
import androidx.annotation.NonNull;
import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import java.nio.ByteBuffer;

@JNINamespace("liteav::video")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class EncodedVideoFrame {
    private static final String TAG = "EncodedVideoFrame";
    public ByteBuffer data;
    public long dts;
    public int height;
    public a nalType;
    public b profileType;
    public long pts;
    public int rotation;
    public MediaFormat videoFormat;
    public int width;
    public long nativePtr = 0;
    public CodecType codecType = CodecType.H264;
    public long gopIndex = 0;
    public long gopFrameIndex = 0;
    public long frameIndex = 0;
    public long refFrameIndex = 0;
    public Integer svcInfo = null;
    public boolean isEosFrame = false;
    public MediaCodec.BufferInfo info = null;

    @CalledByNative
    public static EncodedVideoFrame createEncodedVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j, long j2, long j3, long j4, long j5, long j6, int i4, long j7, int i5, int i6, boolean z, int i7) {
        EncodedVideoFrame encodedVideoFrame = new EncodedVideoFrame();
        encodedVideoFrame.data = byteBuffer;
        encodedVideoFrame.nativePtr = j7;
        encodedVideoFrame.nalType = a.a(i);
        encodedVideoFrame.profileType = b.a(i2);
        encodedVideoFrame.codecType = CodecType.a(i4);
        encodedVideoFrame.rotation = i3;
        encodedVideoFrame.dts = j;
        encodedVideoFrame.pts = j2;
        encodedVideoFrame.gopIndex = j3;
        encodedVideoFrame.gopFrameIndex = j4;
        encodedVideoFrame.frameIndex = j5;
        encodedVideoFrame.refFrameIndex = j6;
        encodedVideoFrame.info = null;
        encodedVideoFrame.width = i5;
        encodedVideoFrame.height = i6;
        if (z) {
            encodedVideoFrame.svcInfo = Integer.valueOf(i7);
        } else {
            encodedVideoFrame.svcInfo = null;
        }
        return encodedVideoFrame;
    }

    private a getNalTypeFromH264NALHeader(ByteBuffer byteBuffer, int i) {
        int i2 = byteBuffer.get(i) & 31;
        if (i2 == 5) {
            return a.IDR;
        }
        if (i2 == 6) {
            return a.SEI;
        }
        if (i2 == 7) {
            return a.SPS;
        }
        if (i2 != 8) {
            return a.UNKNOWN;
        }
        return a.PPS;
    }

    private a getNalTypeFromH265NALHeader(ByteBuffer byteBuffer, int i) {
        int i2 = (byteBuffer.get(i) & 126) >> 1;
        if (i2 != 39) {
            switch (i2) {
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                    return a.IDR;
                default:
                    switch (i2) {
                        case 32:
                            return a.VPS;
                        case 33:
                            return a.SPS;
                        case 34:
                            return a.PPS;
                        default:
                            return a.UNKNOWN;
                    }
            }
        }
        return a.SEI;
    }

    public static int getNextNALHeaderPos(int i, ByteBuffer byteBuffer) {
        while (true) {
            int i2 = i + 3;
            if (i2 >= byteBuffer.remaining()) {
                return -1;
            }
            if (byteBuffer.get(i) == 0 && byteBuffer.get(i + 1) == 0 && byteBuffer.get(i + 2) == 0 && byteBuffer.get(i2) == 1) {
                return i + 4;
            }
            if (byteBuffer.get(i) == 0 && byteBuffer.get(i + 1) == 0 && byteBuffer.get(i + 2) == 1) {
                return i2;
            }
            i++;
        }
    }

    private native void nativeRelease(long j);

    @CalledByNative
    public static long resetEncodedVideoFrame(EncodedVideoFrame encodedVideoFrame) {
        long j = encodedVideoFrame.nativePtr;
        if (j == 0 || encodedVideoFrame.data == null) {
            return 0L;
        }
        encodedVideoFrame.data = null;
        encodedVideoFrame.nativePtr = 0L;
        return j;
    }

    public void finalize() {
        super.finalize();
        if (this.nativePtr != 0) {
            LiteavLog.w(TAG, "nativePtr != 0, must call release before finalize ");
            release();
        }
    }

    public boolean isH265() {
        return this.codecType == CodecType.H265;
    }

    public boolean isIDRFrame() {
        a aVar = this.nalType;
        if (aVar != null) {
            if (aVar == a.IDR) {
                return true;
            }
        }
        return false;
    }

    public boolean isRPSEnable() {
        b bVar = this.profileType;
        return bVar == b.BASELINE_RPS || bVar == b.MAIN_RPS || bVar == b.HIGH_RPS;
    }

    public boolean isSVCEnable() {
        return this.svcInfo != null;
    }

    public void release() {
        long j = this.nativePtr;
        if (j != 0) {
            nativeRelease(j);
            this.nativePtr = 0L;
        }
    }

    @NonNull
    public String toString() {
        return "nalType = " + this.nalType + ", profiletype=" + this.profileType + ", rotation=" + this.rotation + ", codecType=" + this.codecType + ", dts=" + this.dts + ", pts=" + this.pts + ", gopIndex=" + this.gopIndex + ", gopFrameIndex=" + this.gopFrameIndex + ", frameIndex=" + this.frameIndex;
    }

    public void updateNALTypeAccordingNALHeader() {
        a nalTypeFromH264NALHeader;
        if (this.data == null) {
            return;
        }
        a aVar = this.nalType;
        if (aVar != null && aVar != a.UNKNOWN) {
            return;
        }
        int i = 0;
        while (true) {
            i = getNextNALHeaderPos(i, this.data);
            if (i == -1 || i >= this.data.remaining()) {
                return;
            }
            a aVar2 = a.UNKNOWN;
            if (isH265()) {
                nalTypeFromH264NALHeader = getNalTypeFromH265NALHeader(this.data, i);
            } else {
                nalTypeFromH264NALHeader = getNalTypeFromH264NALHeader(this.data, i);
            }
            a aVar3 = this.nalType;
            if (aVar3 == null || aVar3 == aVar2 || nalTypeFromH264NALHeader == a.IDR) {
                this.nalType = nalTypeFromH264NALHeader;
            }
            a aVar4 = this.nalType;
            if (aVar4 != a.SPS && aVar4 != a.PPS && aVar4 != a.VPS && aVar4 != a.SEI) {
                return;
            }
        }
    }
}
