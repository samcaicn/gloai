package com.meicam.sdk;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsParticleSystemContext {
    private long m_contextInterface;

    private native void nativeAppendPositionToEmitterPositionCurve(long j2, String str, float f2, float f3, float f4);

    private native void nativeCleanup(long j2);

    private native void nativeSetEmitterEnabled(long j2, String str, boolean z);

    private native void nativeSetEmitterParticleSizeGain(long j2, String str, float f2);

    private native void nativeSetEmitterPosition(long j2, String str, float f2, float f3);

    private native void nativeSetEmitterRateGain(long j2, String str, float f2);

    public void appendPositionToEmitterPositionCurve(String str, float f2, float f3, float f4) {
        NvsUtils.checkFunctionInMainThread();
        nativeAppendPositionToEmitterPositionCurve(this.m_contextInterface, str, f2, f3, f4);
    }

    public void finalize() {
        long j2 = this.m_contextInterface;
        if (j2 != 0) {
            nativeCleanup(j2);
            this.m_contextInterface = 0L;
        }
        super.finalize();
    }

    public void setContextInterface(long j2) {
        this.m_contextInterface = j2;
    }

    public void setEmitterEnabled(String str, boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetEmitterEnabled(this.m_contextInterface, str, z);
    }

    public void setEmitterParticleSizeGain(String str, float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetEmitterParticleSizeGain(this.m_contextInterface, str, f2);
    }

    public void setEmitterPosition(String str, float f2, float f3) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetEmitterPosition(this.m_contextInterface, str, f2, f3);
    }

    public void setEmitterRateGain(String str, float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetEmitterRateGain(this.m_contextInterface, str, f2);
    }
}
