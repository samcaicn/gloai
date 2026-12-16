package com.tencent.liteav.videobase.videobase;

import android.opengl.GLES20;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.utils.OpenGlUtils;
import com.tencent.liteav.videobase.utils.Rotation;
import com.tencent.liteav.videobase.utils.YUVReadTools;
import com.tencent.liteav.videobase.videobase.e;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class h {
    public static final GLConstants.PixelFormatType[] a = {GLConstants.PixelFormatType.I420, GLConstants.PixelFormatType.NV21, GLConstants.PixelFormatType.NV12};
    public final com.tencent.liteav.videobase.videobase.a d;
    public com.tencent.liteav.videobase.frame.j g;
    public com.tencent.liteav.videobase.frame.i i;
    public com.tencent.liteav.videobase.frame.e j;
    private int k = -1;
    public boolean h = false;
    public final FloatBuffer b = OpenGlUtils.createNormalCubeVerticesBuffer();
    public final FloatBuffer c = OpenGlUtils.createTextureCoordsBuffer(Rotation.NORMAL, false, false);
    public final Map<GLConstants.PixelFormatType, List<a>> e = new HashMap();
    public final Map<GLConstants.PixelFormatType, com.tencent.liteav.videobase.a.b> f = new HashMap();

    /* renamed from: com.tencent.liteav.videobase.videobase.h$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GLConstants.PixelFormatType.values().length];
            a = iArr;
            try {
                iArr[GLConstants.PixelFormatType.I420.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[GLConstants.PixelFormatType.NV12.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[GLConstants.PixelFormatType.NV21.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class a {
        public final GLConstants.PixelBufferType a;
        public final int b;
        public final e.a c;

        public a(GLConstants.PixelBufferType pixelBufferType, int i, e.a aVar) {
            this.a = pixelBufferType;
            this.b = i;
            this.c = aVar;
        }
    }

    public h(com.tencent.liteav.videobase.videobase.a aVar) {
        this.d = aVar;
    }

    public final void a(com.tencent.liteav.videobase.frame.e eVar) {
        if (!this.h && eVar != null) {
            this.h = true;
            this.i = new com.tencent.liteav.videobase.frame.i();
            this.j = eVar;
        } else {
            LiteavLog.i("SameParamsConverter", "SameParamsConverter mIsInitialized " + this.h + " , texturePool " + eVar);
        }
    }

    public final void a() {
        Iterator<com.tencent.liteav.videobase.a.b> it = this.f.values().iterator();
        while (it.hasNext()) {
            it.next().uninitialize();
        }
        this.f.clear();
        com.tencent.liteav.videobase.frame.j jVar = this.g;
        if (jVar != null) {
            jVar.a();
            this.g = null;
        }
        com.tencent.liteav.videobase.frame.i iVar = this.i;
        if (iVar != null) {
            iVar.b();
            this.i = null;
        }
        OpenGlUtils.deleteFrameBuffer(this.k);
        this.k = -1;
        this.h = false;
    }

    public final PixelFrame a(long j, com.tencent.liteav.videobase.frame.d dVar, GLConstants.PixelFormatType pixelFormatType) {
        PixelFrame a2;
        GLConstants.PixelBufferType pixelBufferType = GLConstants.PixelBufferType.BYTE_BUFFER;
        int a3 = a(pixelFormatType, pixelBufferType);
        GLConstants.PixelBufferType pixelBufferType2 = GLConstants.PixelBufferType.BYTE_ARRAY;
        int a4 = a(pixelFormatType, pixelBufferType2);
        if (a3 == 0 && a4 == 0) {
            return null;
        }
        if (a3 != 0) {
            a2 = this.i.a(dVar.b(), dVar.c(), pixelBufferType, pixelFormatType);
            a(pixelFormatType, dVar, a2.getBuffer());
        } else {
            a2 = this.i.a(dVar.b(), dVar.c(), pixelBufferType2, pixelFormatType);
            a(pixelFormatType, dVar, a2.getData());
        }
        a2.setMetaData(dVar.d());
        a(a2, j);
        a(j, a2, a3, a4);
        return a2;
    }

    public final void a(long j, PixelFrame pixelFrame, int i, int i2) {
        GLConstants.PixelBufferType pixelBufferType = pixelFrame.getPixelBufferType();
        GLConstants.PixelBufferType pixelBufferType2 = GLConstants.PixelBufferType.BYTE_BUFFER;
        if (pixelBufferType == pixelBufferType2) {
            if (i2 != 0) {
                PixelFrame a2 = this.i.a(pixelFrame.getWidth(), pixelFrame.getHeight(), GLConstants.PixelBufferType.BYTE_ARRAY, pixelFrame.getPixelFormatType());
                OpenGlUtils.nativeCopyDataFromByteBufferToByteArray(pixelFrame.getBuffer(), a2.getData(), a2.getData().length);
                a(a2, j);
                a2.release();
                return;
            }
            return;
        }
        if (pixelFrame.getPixelBufferType() != GLConstants.PixelBufferType.BYTE_ARRAY || i == 0) {
            return;
        }
        PixelFrame a3 = this.i.a(pixelFrame.getWidth(), pixelFrame.getHeight(), pixelBufferType2, pixelFrame.getPixelFormatType());
        OpenGlUtils.nativeCopyDataFromByteArrayToByteBuffer(pixelFrame.getData(), a3.getBuffer(), pixelFrame.getData().length);
        a(a3, j);
        a3.release();
    }

    private void a(GLConstants.PixelFormatType pixelFormatType, com.tencent.liteav.videobase.frame.d dVar, Object obj) {
        com.tencent.liteav.videobase.videobase.a aVar = this.d;
        int i = aVar.a;
        int i2 = aVar.b;
        if (this.k == -1) {
            this.k = OpenGlUtils.generateFrameBufferId();
        }
        OpenGlUtils.attachTextureToFrameBuffer(dVar.a(), this.k);
        GLES20.glBindFramebuffer(36160, this.k);
        if (pixelFormatType == GLConstants.PixelFormatType.RGBA) {
            OpenGlUtils.readPixels(0, 0, i, i2, obj);
            OpenGlUtils.detachTextureFromFrameBuffer(this.k);
            return;
        }
        if (i2 % 16 == 0) {
            OpenGlUtils.readPixels(0, 0, i, (i2 * 3) / 8, obj);
        } else if (obj instanceof ByteBuffer) {
            YUVReadTools.nativeReadYUVPlanesForByteBuffer(i, i2, (ByteBuffer) obj);
        } else {
            YUVReadTools.nativeReadYUVPlanesForByteArray(i, i2, (byte[]) obj);
        }
        OpenGlUtils.detachTextureFromFrameBuffer(this.k);
    }

    public final void a(PixelFrame pixelFrame, long j) {
        List<a> list = this.e.get(pixelFrame.getPixelFormatType());
        if (list == null || list.isEmpty()) {
            return;
        }
        pixelFrame.setTimestamp(j);
        for (a aVar : list) {
            if (aVar.a == pixelFrame.getPixelBufferType()) {
                aVar.c.onFrameConverted(aVar.b, pixelFrame);
            }
        }
    }

    public final int a(GLConstants.PixelFormatType pixelFormatType, GLConstants.PixelBufferType pixelBufferType) {
        List<a> list = this.e.get(pixelFormatType);
        int i = 0;
        if (list != null) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().a == pixelBufferType) {
                    i++;
                }
            }
        }
        return i;
    }

    public final void a(int i, e.a aVar) {
        for (Map.Entry<GLConstants.PixelFormatType, List<a>> entry : this.e.entrySet()) {
            Iterator<a> it = entry.getValue().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                a next = it.next();
                if (next.b == i && next.c == aVar) {
                    entry.getValue().remove(next);
                    break;
                }
            }
            if (entry.getValue().isEmpty()) {
                this.e.remove(entry.getKey());
                return;
            }
        }
    }
}
