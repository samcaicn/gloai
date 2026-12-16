package com.meicam.sdk;

import com.meicam.sdk.NvsCustomAudioFx;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsAudioClip extends NvsClip {
    private native NvsAudioFx nativeAppendFx(long j2, String str);

    private native long nativeGetFadeInDuration(long j2);

    private native long nativeGetFadeOutDuration(long j2);

    private native NvsAudioFx nativeGetFxByIndex(long j2, int i2);

    private native NvsAudioFx nativeInsertCustomFx(long j2, NvsCustomAudioFx.Renderer renderer, int i2);

    private native NvsAudioFx nativeInsertFx(long j2, String str, int i2);

    private native boolean nativeRemoveAllFx(long j2);

    private native boolean nativeRemoveFx(long j2, int i2);

    private native void nativeSetFadeInDuration(long j2, long j3);

    private native void nativeSetFadeOutDuration(long j2, long j3);

    public NvsAudioFx appendCustomFx(NvsCustomAudioFx.Renderer renderer) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertCustomFx(this.m_internalObject, renderer, getFxCount());
    }

    public NvsAudioFx appendFx(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAppendFx(this.m_internalObject, str);
    }

    public long getFadeInDuration() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFadeInDuration(this.m_internalObject);
    }

    public long getFadeOutDuration() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFadeOutDuration(this.m_internalObject);
    }

    public NvsAudioFx getFxByIndex(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFxByIndex(this.m_internalObject, i2);
    }

    public NvsAudioFx insertCustomFx(NvsCustomAudioFx.Renderer renderer, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertCustomFx(this.m_internalObject, renderer, i2);
    }

    public NvsAudioFx insertFx(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertFx(this.m_internalObject, str, i2);
    }

    public boolean removeAllFx() {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveAllFx(this.m_internalObject);
    }

    public boolean removeFx(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveFx(this.m_internalObject, i2);
    }

    public void setFadeInDuration(long j2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetFadeInDuration(this.m_internalObject, j2);
    }

    public void setFadeOutDuration(long j2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetFadeOutDuration(this.m_internalObject, j2);
    }
}
