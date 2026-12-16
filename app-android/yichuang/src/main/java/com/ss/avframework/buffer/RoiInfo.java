package com.ss.avframework.buffer;

import com.ss.avframework.engine.NativeObject;
import com.ss.avframework.utils.JNINamespace;
import java.nio.ByteBuffer;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class RoiInfo extends NativeObject {
    private long a;

    private native void nativeCreate();

    private native int nativeGetCenterPosX();

    private native int nativeGetCenterPosY();

    private native ByteBuffer nativeGetFacePointsData();

    private native int nativeGetRoiHeight();

    private native float nativeGetRoiPitch();

    private native float nativeGetRoiRoll();

    private native int nativeGetRoiWidth();

    private native float nativeGetRoiYaw();

    private native int[] nativeGetStretchedRoi();

    private native void nativeLockFacePointsData();

    private native void nativeSetEnable(boolean z);

    private native void nativeSetRoiInfo(int i, int i2, int i3, int i4, float f2, float f3, float f4);

    private native void nativeUnlockFacePointsData();

    public RoiInfo() {
        nativeCreate();
    }

    public RoiInfo(int i, int i2, int i3, int i4, float f2, float f3, float f4) {
        this();
        nativeSetRoiInfo(i, i2, i3, i4, f2, f3, f4);
    }

    @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public void a() {
        if (this.a != 0) {
            a_(0L);
            this.a = 0L;
        }
        super.a();
    }

    @Override // com.ss.avframework.engine.NativeObject
    public void finalize() throws Throwable {
        a();
    }
}
