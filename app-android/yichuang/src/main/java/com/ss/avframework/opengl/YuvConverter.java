package com.ss.avframework.opengl;

import android.opengl.GLES20;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.utils.JNINamespace;
import com.ss.avframework.utils.JniCommon;
import com.ss.avframework.utils.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

@JNINamespace("jni")
@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class YuvConverter {
    static float[][] a;
    private static final FloatBuffer b = GlUtil.a(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
    private static final FloatBuffer c = GlUtil.a(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});

    /* renamed from: d, reason: collision with root package name */
    private static final float[][] f887d = {new float[]{0.299f, 0.587f, 0.114f, 0.0f}, new float[]{-0.169f, -0.331f, 0.499f, 0.5f}, new float[]{0.499f, -0.418f, -0.0813f, 0.5f}};

    /* renamed from: e, reason: collision with root package name */
    private static final float[][] f888e;

    /* renamed from: f, reason: collision with root package name */
    private final h.d f889f;

    /* renamed from: g, reason: collision with root package name */
    private final com.ss.avframework.buffer.a f890g;
    private a h;
    private VideoFrame.b.a i;
    private d j;
    private int k;
    private int l;
    private int m;
    private boolean n;
    private f o;

    private static native void nativeSetConvertColorRange(int i);

    static {
        float[][] fArr = {new float[]{0.257f, 0.504f, 0.098f, 0.0625f}, new float[]{-0.148f, -0.291f, 0.439f, 0.5f}, new float[]{0.439f, -0.368f, -0.071f, 0.5f}};
        f888e = fArr;
        a = fArr;
    }

    public static void a(int i) {
        if (i == 1) {
            a = f888e;
        } else if (i == 0) {
            a = f887d;
        }
        nativeSetConvertColorRange(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        private ByteBuffer[] a;
        private int c;

        /* renamed from: d, reason: collision with root package name */
        private final Object f891d = new Object();
        private boolean[] b = {false, false, false};

        /* renamed from: e, reason: collision with root package name */
        private final boolean f892e = com.ss.avframework.utils.c.a();

        a(int i) {
            this.c = i;
            this.a = new ByteBuffer[i];
        }

        public synchronized void a(ByteBuffer byteBuffer) {
            if (this.f892e) {
                JniCommon.nativeFreeByteBuffer(byteBuffer);
                return;
            }
            synchronized (this.f891d) {
                for (int i = 0; i < this.c; i++) {
                    if (this.a[i] == byteBuffer) {
                        boolean[] zArr = this.b;
                        if (zArr[i]) {
                            zArr[i] = false;
                        }
                    }
                }
            }
        }

        public synchronized ByteBuffer a(int i) {
            if (this.f892e) {
                return JniCommon.nativeAllocateByteBuffer(i);
            }
            synchronized (this.f891d) {
                for (int i2 = 0; i2 < this.c; i2++) {
                    if (!this.b[i2]) {
                        ByteBuffer[] byteBufferArr = this.a;
                        if (byteBufferArr[i2] == null) {
                            byteBufferArr[i2] = JniCommon.nativeAllocateByteBuffer(i);
                        } else if (byteBufferArr[i2].capacity() < i) {
                            JniCommon.nativeFreeByteBuffer(this.a[i2]);
                            this.a[i2] = JniCommon.nativeAllocateByteBuffer(i);
                        }
                        this.b[i2] = true;
                        this.a[i2].position(0);
                        return this.a[i2];
                    }
                }
                return null;
            }
        }

        public void a() {
            if (this.f892e) {
                return;
            }
            synchronized (this.f891d) {
                this.c = 0;
                for (ByteBuffer byteBuffer : this.a) {
                    if (byteBuffer != null) {
                        JniCommon.nativeFreeByteBuffer(byteBuffer);
                    }
                }
            }
        }
    }

    public YuvConverter() {
        h.d dVar = new h.d();
        this.f889f = dVar;
        this.n = false;
        dVar.a();
        this.f890g = new com.ss.avframework.buffer.a(6408);
    }

    @Deprecated
    public void a(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, float[] fArr) {
        a(byteBuffer, i, i2, i3, i4, fArr, VideoFrame.b.a.OES);
    }

    private void a(VideoFrame.b.a aVar) {
        String str;
        d dVar = this.j;
        if (dVar != null) {
            dVar.b();
        }
        int i = AnonymousClass2.a[aVar.ordinal()];
        if (i == 1) {
            str = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 interp_tc;\n\nuniform samplerExternalOES tex;\nuniform vec2 xUnit;\nuniform vec4 coeffs;\n\nvoid main() {\n  gl_FragColor.r = coeffs.a + dot(coeffs.rgb,\n      texture2D(tex, interp_tc - 1.5 * xUnit).rgb);\n  gl_FragColor.g = coeffs.a + dot(coeffs.rgb,\n      texture2D(tex, interp_tc - 0.5 * xUnit).rgb);\n  gl_FragColor.b = coeffs.a + dot(coeffs.rgb,\n      texture2D(tex, interp_tc + 0.5 * xUnit).rgb);\n  gl_FragColor.a = coeffs.a + dot(coeffs.rgb,\n      texture2D(tex, interp_tc + 1.5 * xUnit).rgb);\n}\n";
        } else {
            if (i != 2) {
                throw new IllegalArgumentException("Unsupported texture type.");
            }
            str = "precision mediump float;\nvarying vec2 interp_tc;\n\nuniform sampler2D tex;\nuniform vec2 xUnit;\nuniform vec4 coeffs;\n\nvoid main() {\n  gl_FragColor.r = coeffs.a + dot(coeffs.rgb,\n      texture2D(tex, interp_tc - 1.5 * xUnit).rgb);\n  gl_FragColor.g = coeffs.a + dot(coeffs.rgb,\n      texture2D(tex, interp_tc - 0.5 * xUnit).rgb);\n  gl_FragColor.b = coeffs.a + dot(coeffs.rgb,\n      texture2D(tex, interp_tc + 0.5 * xUnit).rgb);\n  gl_FragColor.a = coeffs.a + dot(coeffs.rgb,\n      texture2D(tex, interp_tc + 1.5 * xUnit).rgb);\n}\n";
        }
        this.i = aVar;
        d dVar2 = new d("varying vec2 interp_tc;\nattribute vec4 in_pos;\nattribute vec4 in_tc;\n\nuniform mat4 texMatrix;\n\nvoid main() {\n    gl_Position = in_pos;\n    interp_tc = (texMatrix * in_tc).xy;\n}\n", str);
        this.j = dVar2;
        dVar2.a();
        this.k = this.j.b("texMatrix");
        this.l = this.j.b("xUnit");
        this.m = this.j.b("coeffs");
        GLES20.glUniform1i(this.j.b("tex"), 0);
        GlUtil.a("Initialize fragment shader uniform values.");
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ss.avframework.opengl.YuvConverter$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[VideoFrame.b.a.values().length];
            a = iArr;
            try {
                iArr[VideoFrame.b.a.OES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[VideoFrame.b.a.RGB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void a(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, float[] fArr, VideoFrame.b.a aVar) {
        this.f889f.a();
        if (this.n) {
            throw new IllegalStateException("YuvConverter.convert called on released object");
        }
        if (aVar != this.i) {
            a(aVar);
        }
        this.j.a();
        b();
        if (i3 % 8 != 0) {
            throw new IllegalArgumentException("Invalid stride, must be a multiple of 8");
        }
        if (i3 < i) {
            throw new IllegalArgumentException("Invalid stride, must >= width");
        }
        int i5 = (i + 3) / 4;
        int i6 = (i + 7) / 8;
        int i7 = (i2 + 1) / 2;
        int i8 = i2 + i7;
        if (byteBuffer.capacity() < i3 * i8) {
            throw new IllegalArgumentException("YuvConverter.convert called with too small buffer");
        }
        float[] a2 = e.a(fArr, e.a());
        int i9 = i3 / 4;
        this.f890g.a(i9, i8);
        GLES20.glBindFramebuffer(36160, this.f890g.c());
        GlUtil.a("glBindFramebuffer");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(aVar.a(), i4);
        GLES20.glUniformMatrix4fv(this.k, 1, false, a2, 0);
        GLES20.glViewport(0, 0, i5, i2);
        float f2 = i;
        GLES20.glUniform2f(this.l, a2[0] / f2, a2[1] / f2);
        float[] fArr2 = a[0];
        GLES20.glUniform4f(this.m, fArr2[0], fArr2[1], fArr2[2], fArr2[3]);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glViewport(0, i2, i6, i7);
        GLES20.glUniform2f(this.l, (a2[0] * 2.0f) / f2, (a2[1] * 2.0f) / f2);
        float[] fArr3 = a[1];
        GLES20.glUniform4f(this.m, fArr3[0], fArr3[1], fArr3[2], fArr3[3]);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glViewport(i3 / 8, i2, i6, i7);
        float[] fArr4 = a[2];
        GLES20.glUniform4f(this.m, fArr4[0], fArr4[1], fArr4[2], fArr4[3]);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glReadPixels(0, 0, i9, i8, 6408, 5121, byteBuffer);
        GlUtil.a("YuvConverter.convert");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindTexture(aVar.a(), 0);
    }

    private void b() {
        this.j.a("in_pos", 2, b);
        this.j.a("in_tc", 2, c);
    }

    public void a() {
        this.f889f.a();
        this.n = true;
        d dVar = this.j;
        if (dVar != null) {
            dVar.b();
        }
        this.f890g.e();
        f fVar = this.o;
        if (fVar != null) {
            fVar.a();
            this.o = null;
        }
        a aVar = this.h;
        if (aVar != null) {
            aVar.a();
        }
    }

    public VideoFrame.I420Buffer a(VideoFrame.b bVar) {
        VideoFrame.b bVar2 = (VideoFrame.b) ZeusTransformUtils.wrapperContextForParams(bVar, VideoFrame.b.class, "com.byted.broadcast.lite");
        VideoFrame.I420Buffer[] i420BufferArr = new VideoFrame.I420Buffer[1];
        try {
            i420BufferArr[0] = b(bVar2);
        } catch (Exception unused) {
        }
        if (i420BufferArr[0] == null) {
            i420BufferArr[0] = c(bVar2);
        }
        return i420BufferArr[0];
    }

    public VideoFrame.I420Buffer b(VideoFrame.b bVar) {
        VideoFrame.b bVar2 = (VideoFrame.b) ZeusTransformUtils.wrapperContextForParams(bVar, VideoFrame.b.class, "com.byted.broadcast.lite");
        int a2 = bVar2.a();
        int b2 = bVar2.b();
        int i = ((a2 + 7) / 8) * 8;
        int i2 = (b2 + 1) / 2;
        int i3 = (b2 + i2 + 1) * i;
        if (this.h == null) {
            this.h = new a(3);
        }
        final ByteBuffer a3 = this.h.a(i3);
        if (a3 == null) {
            return null;
        }
        a(a3, a2, b2, i, bVar2.c(), e.a(bVar2.d()), bVar2.getType());
        int i4 = (i * b2) + 0;
        int i5 = (i / 2) + i4;
        a3.position(0);
        a3.limit(i4);
        ByteBuffer slice = a3.slice();
        a3.position(i4);
        int i6 = i2 * i;
        a3.limit(i4 + i6);
        ByteBuffer slice2 = a3.slice();
        a3.position(i5);
        a3.limit(i5 + i6);
        return com.ss.avframework.buffer.b.a(a2, b2, slice, i, slice2, i, a3.slice(), i, bVar2.g(), new Runnable() { // from class: com.ss.avframework.opengl.YuvConverter.1
            @Override // java.lang.Runnable
            public void run() {
                if (YuvConverter.this.h != null) {
                    YuvConverter.this.h.a(a3);
                }
            }
        });
    }

    public VideoFrame.I420Buffer c(VideoFrame.b bVar) {
        VideoFrame.b bVar2 = (VideoFrame.b) ZeusTransformUtils.wrapperContextForParams(bVar, VideoFrame.b.class, "com.byted.broadcast.lite");
        if (this.o == null) {
            this.o = new f();
        }
        return this.o.a(bVar2);
    }
}
