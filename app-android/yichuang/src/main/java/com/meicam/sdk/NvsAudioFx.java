package com.meicam.sdk;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsAudioFx extends NvsFx {
    private native String nativeGetBuiltinAudioFxName(long j2);

    private native int nativeGetIndex(long j2);

    private native boolean nativeIsCustomAudioFx(long j2);

    public String getBuiltinAudioFxName() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBuiltinAudioFxName(this.m_internalObject);
    }

    public int getIndex() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetIndex(this.m_internalObject);
    }

    public boolean isCustomAudioFx() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsCustomAudioFx(this.m_internalObject);
    }
}
