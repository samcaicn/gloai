package com.meicam.sdk;

import android.graphics.RectF;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsCaptionTextLayout {
    public long m_internalObject = 0;

    private native void nativeCleanup(long j2);

    private native RectF nativeGetBoundingRectAtLine(long j2, int i2);

    private native RectF nativeGetGlyphBoundingRect(long j2, int i2, int i3);

    private native int nativeGetGlyphCountInLine(long j2, int i2);

    private native int nativeGetLineCount(long j2);

    public void finalize() {
        release();
        super.finalize();
    }

    public RectF getBoundingRectAtLine(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBoundingRectAtLine(this.m_internalObject, i2);
    }

    public RectF getGlyphBoundingRect(int i2, int i3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetGlyphBoundingRect(this.m_internalObject, i2, i3);
    }

    public int getGlyphCountInLine(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetGlyphCountInLine(this.m_internalObject, i2);
    }

    public long getInternalObject() {
        return this.m_internalObject;
    }

    public int getLineCount() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLineCount(this.m_internalObject);
    }

    public void release() {
        long j2 = this.m_internalObject;
        if (j2 != 0) {
            nativeCleanup(j2);
            this.m_internalObject = 0L;
        }
    }

    public void setInternalObject(long j2) {
        this.m_internalObject = j2;
    }
}
