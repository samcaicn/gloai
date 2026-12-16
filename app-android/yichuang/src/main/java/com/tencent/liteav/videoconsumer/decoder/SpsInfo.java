package com.tencent.liteav.videoconsumer.decoder;

import androidx.annotation.NonNull;
import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import java.nio.ByteBuffer;

@JNINamespace("liteav::video")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class SpsInfo {
    public int width = 0;
    public int height = 0;
    public Integer videoFormat = null;
    public Integer videoFullRangeFlag = null;
    public Integer colourPrimaries = null;
    public Integer transferCharacteristics = null;
    public Integer matrixCoefficients = null;

    @CalledByNative
    public SpsInfo() {
    }

    public static native SpsInfo nativeDecodeSps(boolean z, ByteBuffer byteBuffer);

    public static native byte[] nativeGetSpsPps(byte[] bArr, boolean z, boolean z2);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpsInfo)) {
            return false;
        }
        SpsInfo spsInfo = (SpsInfo) obj;
        return spsInfo.width == this.width && spsInfo.height == this.height && com.tencent.liteav.base.util.h.a(this.videoFormat, spsInfo.videoFormat) && com.tencent.liteav.base.util.h.a(this.videoFullRangeFlag, spsInfo.videoFullRangeFlag) && com.tencent.liteav.base.util.h.a(this.colourPrimaries, spsInfo.colourPrimaries) && com.tencent.liteav.base.util.h.a(this.transferCharacteristics, spsInfo.transferCharacteristics) && com.tencent.liteav.base.util.h.a(this.matrixCoefficients, spsInfo.matrixCoefficients);
    }

    public void set(SpsInfo spsInfo) {
        if (spsInfo == null) {
            spsInfo = new SpsInfo();
        }
        this.width = spsInfo.width;
        this.height = spsInfo.height;
        this.videoFormat = spsInfo.videoFormat;
        this.videoFullRangeFlag = spsInfo.videoFullRangeFlag;
        this.colourPrimaries = spsInfo.colourPrimaries;
        this.transferCharacteristics = spsInfo.transferCharacteristics;
        this.matrixCoefficients = spsInfo.matrixCoefficients;
    }

    @CalledByNative
    public void setColourPrimaries(int i) {
        this.colourPrimaries = Integer.valueOf(i);
    }

    @CalledByNative
    public void setHeight(int i) {
        this.height = i;
    }

    @CalledByNative
    public void setMatrixCoefficients(int i) {
        this.matrixCoefficients = Integer.valueOf(i);
    }

    @CalledByNative
    public void setTransferCharacteristics(int i) {
        this.transferCharacteristics = Integer.valueOf(i);
    }

    @CalledByNative
    public void setVideoFormat(int i) {
        this.videoFormat = Integer.valueOf(i);
    }

    @CalledByNative
    public void setVideoFullRangeFlag(int i) {
        this.videoFullRangeFlag = Integer.valueOf(i);
    }

    @CalledByNative
    public void setWidth(int i) {
        this.width = i;
    }

    @NonNull
    public String toString() {
        return "SpsInfo(" + ("width=" + this.width + ",height=" + this.height + ",videoFormat=" + this.videoFormat + ",videoFullRangeFlag=" + this.videoFullRangeFlag + ",colourPrimaries=" + this.colourPrimaries + ",transferCharacteristics=" + this.transferCharacteristics + ",matrixCoefficients=" + this.matrixCoefficients) + ")";
    }
}
