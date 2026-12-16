package com.meicam.effect.sdk;

import android.graphics.Bitmap;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsVideoFrameInfo;
import com.meicam.sdk.NvsVideoResolution;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsEffectRenderCore {
    public static final int NV_EFFECT_CORE_ERROR_UNKNOWN = -1;
    public static final int NV_EFFECT_CORE_FLAGS_CREATE_GLCONTEXT_IF_NEED = 2;
    public static final int NV_EFFECT_CORE_FLAGS_IN_SINGLE_GLTHREAD = 1;
    public static final int NV_EFFECT_CORE_FLAGS_SUPPORT_16K = 16;
    public static final int NV_EFFECT_CORE_FLAGS_SUPPORT_4K = 4;
    public static final int NV_EFFECT_CORE_FLAGS_SUPPORT_8K = 8;
    public static final int NV_EFFECT_CORE_INVALID_TEXTURE = -2;
    public static final int NV_EFFECT_CORE_NO_ERROR = 0;
    public static final int NV_EFFECT_CORE_RENDER_FLAGS_SHOW_ANIMATED_STICKER_POSTER = 8;
    public static final int NV_EFFECT_CORE_RENDER_FLAGS_SHOW_CAPTION_POSTER = 4;
    public static final int NV_EFFECT_CORE_RENDER_Flags_ISFLIPHORIZONTAL = 2;
    public static final int NV_EFFECT_CORE_RENDER_Flags_ISUPSIDEDOWN = 1;
    public static final int NV_GPU_TEXTURE_FORMAT_RGBA16F = 2;
    public static final int NV_GPU_TEXTURE_FORMAT_RGBA8 = 1;
    public long m_internalObject = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class GPUTexture {
        public GPUTextureInfo textureInfo;
        public int texId = 0;
        public boolean isUpSideDown = false;
        public boolean needHorizontalFlip = false;
        public int texFormat = 1;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class GPUTextureInfo {
        public NvsRational imagePAR;
        public NvsRational proxyScale;
        public int textureWidth = 0;
        public int textureHeight = 0;
        public int centerPointX = 0;
        public int centerPointY = 0;
        public int colorPrimaries = 1;
        public int colorTransfer = 1;
    }

    private native int nativeCalcVariantSizeEffectOutputSize(long j2, NvsEffect nvsEffect, GPUTexture[] gPUTextureArr, int i2, NvsVideoResolution nvsVideoResolution, GPUTextureInfo gPUTextureInfo, long j3, int i3);

    private native void nativeCleanUp(long j2);

    private native void nativeClearCacheResources(long j2);

    private native void nativeClearEffectResources(long j2, NvsEffect nvsEffect);

    private native void nativeDestory(long j2);

    private native ByteBuffer nativeDownloadFromTexture(long j2, int i2, NvsVideoResolution nvsVideoResolution, int i3, int i4, boolean z);

    private native boolean nativeInitialize(long j2, int i2);

    private native int nativeRenderEffect(long j2, NvsEffect nvsEffect, int[] iArr, int i2, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, int i3, NvsVideoResolution nvsVideoResolution, int i4, long j3, int i5);

    private native int nativeRenderEffectArray(long j2, NvsEffect[] nvsEffectArr, GPUTexture gPUTexture, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, int i2, GPUTexture gPUTexture2, long j3, int i3);

    private native ByteBuffer nativeRenderEffectWithBuffer(long j2, NvsEffect[] nvsEffectArr, byte[] bArr, NvsVideoFrameInfo nvsVideoFrameInfo, int i2, int i3, boolean z, long j3, int i4);

    private native int nativeRenderEffects(long j2, NvsEffect[] nvsEffectArr, int i2, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, int i3, NvsVideoResolution nvsVideoResolution, int i4, long j3, int i5);

    private native int nativeRenderVariantSizeEffect(long j2, NvsEffect nvsEffect, GPUTexture[] gPUTextureArr, int i2, GPUTexture gPUTexture, long j3, int i3);

    private native int nativeRotateTexture(long j2, int i2, int i3, NvsVideoResolution nvsVideoResolution, int i4, NvsVideoResolution nvsVideoResolution2, int i5);

    private native int nativeUploadBitmaptoTexture(long j2, Bitmap bitmap, int i2, GPUTexture gPUTexture);

    private native int nativeUploadBufferToTexture(long j2, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, GPUTexture gPUTexture);

    private native int nativeUploadtoTexture(long j2, byte[] bArr, NvsVideoFrameInfo nvsVideoFrameInfo, int i2);

    public int calcVariantSizeEffectOutputSize(NvsEffect nvsEffect, GPUTexture[] gPUTextureArr, int i2, NvsVideoResolution nvsVideoResolution, GPUTextureInfo gPUTextureInfo, long j2, int i3) {
        if (nvsEffect == null) {
            return -1;
        }
        if (gPUTextureInfo == null) {
            return -2;
        }
        return nativeCalcVariantSizeEffectOutputSize(this.m_internalObject, nvsEffect, gPUTextureArr, i2, nvsVideoResolution, gPUTextureInfo, j2, i3);
    }

    public void cleanUp() {
        nativeCleanUp(this.m_internalObject);
    }

    public void clearCacheResources() {
        nativeClearCacheResources(this.m_internalObject);
    }

    public void clearEffectResources(NvsEffect nvsEffect) {
        nativeClearEffectResources(this.m_internalObject, nvsEffect);
    }

    public ByteBuffer downloadFromTexture(int i2, NvsVideoResolution nvsVideoResolution, int i3, int i4) {
        if (i2 <= 0 || nvsVideoResolution == null) {
            return null;
        }
        return nativeDownloadFromTexture(this.m_internalObject, i2, nvsVideoResolution, i3, i4, false);
    }

    public ByteBuffer downloadFromTexture(int i2, NvsVideoResolution nvsVideoResolution, int i3, int i4, boolean z) {
        if (i2 <= 0 || nvsVideoResolution == null) {
            return null;
        }
        return nativeDownloadFromTexture(this.m_internalObject, i2, nvsVideoResolution, i3, i4, z);
    }

    public void finalize() {
        release();
        super.finalize();
    }

    public boolean initialize() {
        return nativeInitialize(this.m_internalObject, 0);
    }

    public boolean initialize(int i2) {
        return nativeInitialize(this.m_internalObject, i2);
    }

    public void release() {
        long j2 = this.m_internalObject;
        if (j2 != 0) {
            nativeDestory(j2);
            this.m_internalObject = 0L;
        }
    }

    public int renderEffect(NvsEffect nvsEffect, int i2, NvsVideoResolution nvsVideoResolution, int i3, long j2, int i4) {
        if (nvsEffect == null || nvsVideoResolution == null) {
            return -1;
        }
        if (i2 == 0 || i3 == 0) {
            return -2;
        }
        return nativeRenderEffect(this.m_internalObject, nvsEffect, new int[]{i2}, 1, null, null, 0, nvsVideoResolution, i3, j2, i4);
    }

    public int renderEffect(NvsEffect nvsEffect, int i2, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, int i3, NvsVideoResolution nvsVideoResolution, int i4, long j2, int i5) {
        if (nvsEffect == null || nvsVideoResolution == null) {
            return -1;
        }
        if (i2 == 0 || i4 == 0) {
            return -2;
        }
        return nativeRenderEffect(this.m_internalObject, nvsEffect, new int[]{i2}, 1, byteBuffer, nvsVideoFrameInfo, i3, nvsVideoResolution, i4, j2, i5);
    }

    public int renderEffect(NvsEffect nvsEffect, int i2, byte[] bArr, NvsVideoFrameInfo nvsVideoFrameInfo, int i3, NvsVideoResolution nvsVideoResolution, int i4, long j2, int i5) {
        return renderEffect(nvsEffect, i2, bArr != null ? ByteBuffer.wrap(bArr) : null, nvsVideoFrameInfo, i3, nvsVideoResolution, i4, j2, i5);
    }

    public int renderEffect(NvsEffect nvsEffect, int[] iArr, int i2, NvsVideoResolution nvsVideoResolution, int i3, long j2, int i4) {
        if (nvsEffect == null || nvsVideoResolution == null) {
            return -1;
        }
        if (iArr == null || i3 == 0) {
            return -2;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            if (iArr[i5] == 0) {
                return -2;
            }
        }
        return nativeRenderEffect(this.m_internalObject, nvsEffect, iArr, i2, null, null, 0, nvsVideoResolution, i3, j2, i4);
    }

    public ByteBuffer renderEffect(NvsEffect nvsEffect, byte[] bArr, NvsVideoFrameInfo nvsVideoFrameInfo, int i2, int i3, boolean z, long j2, int i4) {
        if (nvsEffect == null || nvsVideoFrameInfo == null) {
            return null;
        }
        return nativeRenderEffectWithBuffer(this.m_internalObject, new NvsEffect[]{nvsEffect}, bArr, nvsVideoFrameInfo, i2, i3, z, j2, i4);
    }

    public int renderEffects(NvsEffect[] nvsEffectArr, int i2, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, int i3, NvsVideoResolution nvsVideoResolution, int i4, long j2, int i5) {
        if (nvsEffectArr == null) {
            return -1;
        }
        return nativeRenderEffects(this.m_internalObject, nvsEffectArr, i2, byteBuffer, nvsVideoFrameInfo, i3, nvsVideoResolution, i4, j2, i5);
    }

    public int renderEffects(NvsEffect[] nvsEffectArr, GPUTexture gPUTexture, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, int i2, GPUTexture gPUTexture2, long j2, int i3) {
        if (nvsEffectArr == null) {
            return -1;
        }
        return nativeRenderEffectArray(this.m_internalObject, nvsEffectArr, gPUTexture, byteBuffer, nvsVideoFrameInfo, i2, gPUTexture2, j2, i3);
    }

    public ByteBuffer renderEffects(NvsEffect[] nvsEffectArr, byte[] bArr, NvsVideoFrameInfo nvsVideoFrameInfo, int i2, int i3, boolean z, long j2, int i4) {
        if (nvsEffectArr == null || nvsVideoFrameInfo == null) {
            return null;
        }
        return nativeRenderEffectWithBuffer(this.m_internalObject, nvsEffectArr, bArr, nvsVideoFrameInfo, i2, i3, z, j2, i4);
    }

    public int renderVariantSizeEffect(NvsEffect nvsEffect, GPUTexture[] gPUTextureArr, int i2, GPUTexture gPUTexture, long j2, int i3) {
        if (nvsEffect == null) {
            return -1;
        }
        if (gPUTexture == null) {
            return -2;
        }
        return nativeRenderVariantSizeEffect(this.m_internalObject, nvsEffect, gPUTextureArr, i2, gPUTexture, j2, i3);
    }

    public int rotateTexture(int i2, int i3, NvsVideoResolution nvsVideoResolution, int i4, NvsVideoResolution nvsVideoResolution2, int i5) {
        return nativeRotateTexture(this.m_internalObject, i2, i3, nvsVideoResolution, i4, nvsVideoResolution2, i5);
    }

    public void setInternalObject(long j2) {
        this.m_internalObject = j2;
    }

    public int uploadBitmapToTexture(Bitmap bitmap, int i2, int i3) {
        if (bitmap == null || i3 <= 0) {
            return -1;
        }
        GPUTexture gPUTexture = new GPUTexture();
        GPUTextureInfo gPUTextureInfo = new GPUTextureInfo();
        gPUTextureInfo.textureWidth = bitmap.getWidth();
        gPUTextureInfo.textureHeight = bitmap.getHeight();
        gPUTextureInfo.proxyScale = new NvsRational(1, 1);
        gPUTextureInfo.imagePAR = new NvsRational(1, 1);
        gPUTextureInfo.centerPointX = 0;
        gPUTextureInfo.centerPointY = 0;
        if (i2 == 1 || i2 == 3) {
            gPUTextureInfo.textureWidth = bitmap.getHeight();
            gPUTextureInfo.textureHeight = bitmap.getWidth();
        }
        gPUTexture.texId = i3;
        gPUTexture.textureInfo = gPUTextureInfo;
        gPUTexture.isUpSideDown = false;
        gPUTexture.needHorizontalFlip = false;
        gPUTexture.texFormat = 1;
        return nativeUploadBitmaptoTexture(this.m_internalObject, bitmap, i2, gPUTexture);
    }

    public int uploadBitmapToTexture(Bitmap bitmap, int i2, GPUTexture gPUTexture) {
        if (bitmap == null || gPUTexture == null) {
            return -1;
        }
        return nativeUploadBitmaptoTexture(this.m_internalObject, bitmap, i2, gPUTexture);
    }

    public int uploadBufferToTexture(ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, GPUTexture gPUTexture) {
        if (nvsVideoFrameInfo == null || byteBuffer == null || gPUTexture == null) {
            return -1;
        }
        return nativeUploadBufferToTexture(this.m_internalObject, byteBuffer, nvsVideoFrameInfo, gPUTexture);
    }

    public int uploadVideoFrameToTexture(byte[] bArr, NvsVideoFrameInfo nvsVideoFrameInfo, int i2) {
        if (nvsVideoFrameInfo == null || bArr == null || i2 <= 0) {
            return -1;
        }
        return nativeUploadtoTexture(this.m_internalObject, bArr, nvsVideoFrameInfo, i2);
    }
}
