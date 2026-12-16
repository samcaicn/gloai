package com.ss.avframework.opengl;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.utils.JniCommon;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;

/* compiled from: YuvConverterCPU.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f {
    private com.ss.avframework.buffer.a a;
    private GlRenderDrawer b;

    static int a(int i) {
        if (i < 0) {
            return 0;
        }
        if (i > 255) {
            return 255;
        }
        return i;
    }

    public VideoFrame.I420Buffer a(VideoFrame.b bVar) {
        VideoFrame.b bVar2 = (VideoFrame.b) ZeusTransformUtils.wrapperContextForParams(bVar, VideoFrame.b.class, "com.byted.broadcast.lite");
        if (this.a == null) {
            com.ss.avframework.buffer.a aVar = new com.ss.avframework.buffer.a(6408);
            this.a = aVar;
            aVar.a(bVar2.a(), bVar2.b());
        }
        if (this.b == null) {
            this.b = new GlRenderDrawer();
        }
        int a = bVar2.a();
        int b = bVar2.b();
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        android.graphics.Matrix matrix = null;
        boolean instanceOf = ZeusTransformUtils.instanceOf(bVar2, VideoFrame.b.class);
        boolean instanceOf2 = ZeusTransformUtils.instanceOf(bVar2, com.ss.avframework.buffer.b.class);
        if (instanceOf) {
            matrix = new android.graphics.Matrix(bVar2.d());
            matrix.preTranslate(0.5f, 0.5f);
            matrix.preScale(1.0f, -1.0f);
            matrix.preTranslate(-0.5f, -0.5f);
        } else if (instanceOf2) {
            matrix = new android.graphics.Matrix();
            matrix.preTranslate(0.5f, 0.5f);
            matrix.preScale(1.0f, -1.0f);
            matrix.preTranslate(-0.5f, -0.5f);
        }
        Matrix.rotateM(fArr2, 0, 0.0f, 0.0f, 0.0f, 1.0f);
        if (matrix != null) {
            Matrix.multiplyMM(fArr2, 0, fArr3, 0, e.a(matrix), 0);
        }
        GLES20.glBindFramebuffer(36160, this.a.c());
        if (bVar2.getType() == VideoFrame.b.a.OES) {
            this.b.b(bVar2.c(), fArr, fArr2, 0, 0, bVar2.a(), bVar2.b());
        } else {
            this.b.a(bVar2.c(), fArr, fArr2, 0, 0, bVar2.a(), bVar2.b());
        }
        GLES20.glFinish();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bVar2.a() * bVar2.b() * 4);
        GLES20.glReadPixels(0, 0, bVar2.a(), bVar2.b(), 6408, 5121, allocateDirect);
        allocateDirect.position(0);
        GLES20.glBindFramebuffer(36160, 0);
        byte[] bArr = new byte[allocateDirect.limit()];
        allocateDirect.get(bArr);
        int i = ((a + 7) / 8) * 8;
        int i2 = (b + 1) / 2;
        int i3 = (b + i2 + 1) * i;
        byte[] bArr2 = new byte[i3];
        a(bArr, bArr2, a, b);
        final ByteBuffer nativeAllocateByteBuffer = JniCommon.nativeAllocateByteBuffer(i3);
        nativeAllocateByteBuffer.clear();
        nativeAllocateByteBuffer.put(bArr2);
        int i4 = (i * b) + 0;
        int i5 = (i / 2) + i4;
        nativeAllocateByteBuffer.position(0);
        nativeAllocateByteBuffer.limit(i4);
        ByteBuffer slice = nativeAllocateByteBuffer.slice();
        nativeAllocateByteBuffer.position(i4);
        int i6 = i2 * i;
        nativeAllocateByteBuffer.limit(i4 + i6);
        ByteBuffer slice2 = nativeAllocateByteBuffer.slice();
        nativeAllocateByteBuffer.position(i5);
        nativeAllocateByteBuffer.limit(i5 + i6);
        return com.ss.avframework.buffer.b.a(a, b, slice, i, slice2, i, nativeAllocateByteBuffer.slice(), i, bVar2.g(), new Runnable() { // from class: com.ss.avframework.opengl.f.1
            @Override // java.lang.Runnable
            public void run() {
                JniCommon.nativeFreeByteBuffer(nativeAllocateByteBuffer);
            }
        });
    }

    static void a(byte[] bArr, byte[] bArr2, int i, int i2) {
        int i3 = i * i2;
        int i4 = i3 / 4;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < i2; i9++) {
            int i10 = 0;
            while (i10 < i) {
                int i11 = i5 + 1;
                int i12 = bArr[i5] & 255;
                int i13 = i11 + 1;
                int i14 = bArr[i11] & 255;
                int i15 = i13 + 1;
                int i16 = bArr[i13] & 255;
                int i17 = i15 + 1;
                int i18 = (((((i12 * 66) + (i14 * 129)) + (i16 * 25)) + MainDexIgnore.IGNORE_METHODS_STATIC) >> 8) + 16;
                int i19 = (((((i12 * (-38)) - (i14 * 74)) + (i16 * 112)) + MainDexIgnore.IGNORE_METHODS_STATIC) >> 8) + MainDexIgnore.IGNORE_METHODS_STATIC;
                int i20 = (((((i12 * 112) - (i14 * 94)) - (i16 * 18)) + MainDexIgnore.IGNORE_METHODS_STATIC) >> 8) + MainDexIgnore.IGNORE_METHODS_STATIC;
                int i21 = i6 + 1;
                bArr2[i6] = (byte) a(i18);
                if (i9 % 2 == 0 && i7 % 2 == 0) {
                    int i22 = i3 + i8;
                    bArr2[i22] = (byte) a(i19);
                    int i23 = i / 2;
                    bArr2[i22 + i23] = (byte) a(i20);
                    i8++;
                    if (i8 == i23) {
                        i3 += i;
                        i8 = 0;
                    }
                }
                i7++;
                i10++;
                i6 = i21;
                i5 = i17;
            }
        }
    }

    public void a() {
        com.ss.avframework.buffer.a aVar = this.a;
        if (aVar != null) {
            aVar.e();
            this.a = null;
        }
        GlRenderDrawer glRenderDrawer = this.b;
        if (glRenderDrawer != null) {
            glRenderDrawer.a();
            this.b = null;
        }
    }
}
