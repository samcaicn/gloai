package com.meicam.sdk;

import com.meicam.sdk.NvsCustomVideoFx;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsCustomVideoFxHelper implements NvsCustomVideoFx.RenderHelper {
    private long m_internalObject;

    private native int nativeAllocateRGBATexture(long j, int i, int i2);

    private native void nativeReclaimTexture(long j, int i);

    private native boolean nativeUploadHostBufferToOpenGLTexture(long j, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, int i);

    @Override // com.meicam.sdk.NvsCustomVideoFx.RenderHelper
    public int allocateRGBATexture(int i, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAllocateRGBATexture(this.m_internalObject, i, i2);
    }

    @Override // com.meicam.sdk.NvsCustomVideoFx.RenderHelper
    public void reclaimTexture(int i) {
        NvsUtils.checkFunctionInMainThread();
        nativeReclaimTexture(this.m_internalObject, i);
    }

    @Override // com.meicam.sdk.NvsCustomVideoFx.RenderHelper
    public boolean uploadHostBufferToOpenGLTexture(ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeUploadHostBufferToOpenGLTexture(this.m_internalObject, byteBuffer, nvsVideoFrameInfo, i);
    }
}
