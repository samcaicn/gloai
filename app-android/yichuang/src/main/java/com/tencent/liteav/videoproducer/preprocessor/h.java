package com.tencent.liteav.videoproducer.preprocessor;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.tencent.liteav.base.util.CommonUtil;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.utils.OpenGlUtils;
import com.tencent.liteav.videobase.utils.Rotation;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import com.tencent.liteav.videobase.videobase.e;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class h implements com.tencent.liteav.videobase.base.a {

    @NonNull
    public final IVideoReporter a;

    @NonNull
    public final BeautyProcessor c;
    public com.tencent.liteav.videobase.b.e e;
    public com.tencent.liteav.videobase.a.a f;

    @NonNull
    private final Context g;
    private Object n;
    private com.tencent.liteav.videobase.frame.j o;
    private com.tencent.liteav.videobase.frame.e p;
    private com.tencent.liteav.videobase.videobase.e r;

    @NonNull
    private final com.tencent.liteav.videobase.a.b[] j = new com.tencent.liteav.videobase.a.b[b.a().length];

    @NonNull
    public final com.tencent.liteav.videobase.utils.e b = new com.tencent.liteav.videobase.utils.e();

    @NonNull
    private final com.tencent.liteav.videobase.a.h k = new com.tencent.liteav.videobase.a.h();

    @NonNull
    public final com.tencent.liteav.base.b.a d = new com.tencent.liteav.base.b.a(TimeUnit.SECONDS.toMillis(1));
    private int l = 128;
    private int m = 128;

    @NonNull
    private final com.tencent.liteav.videobase.videobase.e q = new com.tencent.liteav.videobase.videobase.e();

    @NonNull
    private final List<c> s = new ArrayList();
    private final List<c> t = new ArrayList();
    private Boolean u = null;

    @NonNull
    private final FloatBuffer h = OpenGlUtils.createNormalCubeVerticesBuffer();

    @NonNull
    private final FloatBuffer i = OpenGlUtils.createTextureCoordsBuffer(Rotation.NORMAL, false, false);

    /* renamed from: com.tencent.liteav.videoproducer.preprocessor.h$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.a().length];
            a = iArr;
            try {
                iArr[b.e - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.b - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.c - 1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.d - 1] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class a extends com.tencent.liteav.videobase.a.a {
        private final com.tencent.liteav.videobase.videobase.e b;

        public a(com.tencent.liteav.videobase.videobase.e eVar) {
            this.b = eVar;
        }

        @Override // com.tencent.liteav.videobase.a.a
        public final com.tencent.liteav.videobase.frame.d a(long j, com.tencent.liteav.videobase.frame.d dVar) {
            com.tencent.liteav.videobase.videobase.e eVar = this.b;
            if (eVar != null) {
                eVar.a(j, dVar);
            }
            return dVar;
        }
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static final class b {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;
        public static final int d = 4;
        public static final int e = 5;
        private static final /* synthetic */ int[] f = {1, 2, 3, 4, 5};

        public static int[] a() {
            return (int[]) f.clone();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class c implements e.a {
        public int a;
        public com.tencent.liteav.videobase.videobase.a b;
        public GLConstants.PixelBufferType c;
        public GLConstants.PixelFormatType d;
        public ah e;

        public c(int i, com.tencent.liteav.videobase.videobase.a aVar, GLConstants.PixelBufferType pixelBufferType, GLConstants.PixelFormatType pixelFormatType, ah ahVar) {
            this.a = i;
            this.b = aVar;
            this.d = pixelFormatType;
            this.c = pixelBufferType;
            this.e = ahVar;
        }

        @Override // com.tencent.liteav.videobase.videobase.e.a
        public final void onFrameConverted(int i, PixelFrame pixelFrame) {
            ah ahVar = this.e;
            if (ahVar == null || h.this.e == null) {
                return;
            }
            ahVar.didProcessFrame(i, pixelFrame);
            h hVar = h.this;
            try {
                com.tencent.liteav.videobase.b.e eVar = hVar.e;
                if (eVar != null) {
                    eVar.a();
                }
            } catch (com.tencent.liteav.videobase.b.g e) {
                if (hVar.d.a()) {
                    LiteavLog.e("GPUPreprocessor", "makeCurrent failed. ", e.getMessage());
                }
            }
        }
    }

    public h(@NonNull Context context, @NonNull BeautyProcessor beautyProcessor, @NonNull IVideoReporter iVideoReporter) {
        this.g = context.getApplicationContext();
        this.c = beautyProcessor;
        this.a = iVideoReporter;
        beautyProcessor.setAIDetectListener(this);
    }

    public final void a(int i, int i2) {
        if (this.l == i && this.m == i2) {
            return;
        }
        this.l = i;
        this.m = i2;
        LiteavLog.i("GPUPreprocessor", "process size update to %dx%d", Integer.valueOf(i), Integer.valueOf(i2));
        com.tencent.liteav.videobase.frame.j jVar = this.o;
        if (jVar != null) {
            jVar.a();
            this.o = null;
        }
        com.tencent.liteav.videobase.frame.e eVar = this.p;
        if (eVar != null) {
            eVar.a();
        }
        this.k.onOutputSizeChanged(i, i2);
    }

    public final <T> T b(int i) {
        return (T) this.j[i - 1];
    }

    public final void c(int i) {
        com.tencent.liteav.videobase.a.b bVar;
        com.tencent.liteav.videobase.a.b[] bVarArr = this.j;
        int i2 = i - 1;
        if (bVarArr[i2] == null || (bVar = bVarArr[i2]) == null) {
            return;
        }
        bVarArr[i2] = null;
        bVar.uninitialize();
        b();
    }

    public final void b() {
        this.k.removeAllFilterAndInterceptor();
        this.k.uninitialize();
        c();
        for (int i : b.a()) {
            if (i == b.e) {
                this.k.addInterceptor(this.f);
                this.k.addInterceptor(new a(this.r));
            }
            if (i == b.a) {
                this.k.addFilter(this.c);
            } else {
                this.k.addFilter(this.j[i - 1]);
            }
        }
        this.k.addInterceptor(new a(this.q));
        this.k.initialize(this.p);
        this.k.onOutputSizeChanged(this.l, this.m);
    }

    private void c() {
        if (this.e == null) {
            return;
        }
        if (this.j[b.e - 1] != null) {
            if (this.r == null) {
                com.tencent.liteav.videobase.videobase.e eVar = new com.tencent.liteav.videobase.videobase.e();
                this.r = eVar;
                eVar.a(this.p);
            }
            for (c cVar : this.s) {
                this.q.a(cVar.a, cVar);
                this.r.a(cVar.b, cVar.c, cVar.d, cVar.a, cVar);
            }
        } else {
            for (c cVar2 : this.s) {
                com.tencent.liteav.videobase.videobase.e eVar2 = this.r;
                if (eVar2 != null) {
                    eVar2.a(cVar2.a, cVar2);
                }
                this.q.a(cVar2.b, cVar2.c, cVar2.d, cVar2.a, cVar2);
            }
            com.tencent.liteav.videobase.videobase.e eVar3 = this.r;
            if (eVar3 != null) {
                eVar3.a();
                this.r = null;
            }
        }
        for (c cVar3 : this.t) {
            this.q.a(cVar3.b, cVar3.c, cVar3.d, cVar3.a, cVar3);
        }
    }

    public final void a(PixelFrame pixelFrame, GLConstants.GLScaleType gLScaleType) {
        PixelFrame a2;
        pixelFrame.getGLContext();
        Object gLContext = pixelFrame.getGLContext();
        if (!CommonUtil.equals(this.n, gLContext)) {
            this.n = gLContext;
            a();
            LiteavLog.i("GPUPreprocessor", "set unique eglcore: %s", gLContext);
        }
        try {
            if (this.e == null) {
                Object gLContext2 = pixelFrame.getGLContext();
                LiteavLog.i("GPUPreprocessor", "initialize internal, eglContextFromPixelFrame: %s", gLContext2);
                com.tencent.liteav.videobase.b.e eVar = new com.tencent.liteav.videobase.b.e();
                this.e = eVar;
                eVar.a(gLContext2, null, 128, 128);
                this.e.a();
                com.tencent.liteav.videobase.frame.e eVar2 = new com.tencent.liteav.videobase.frame.e();
                this.p = eVar2;
                this.q.a(eVar2);
                this.c.initialize(this.p);
                b();
            }
            this.e.a();
            this.b.a();
            if (this.o == null) {
                this.o = new com.tencent.liteav.videobase.frame.j(this.l, this.m);
            }
            OpenGlUtils.glViewport(0, 0, this.l, this.m);
            if (pixelFrame.getHeight() == this.m && pixelFrame.getWidth() == this.l && pixelFrame.getRotation() == Rotation.NORMAL && !pixelFrame.isMirrorVertical() && !pixelFrame.isMirrorHorizontal() && pixelFrame.getPixelBufferType() == GLConstants.PixelBufferType.TEXTURE_2D) {
                pixelFrame.retain();
                a2 = pixelFrame;
            } else {
                com.tencent.liteav.videobase.frame.d a3 = this.p.a(this.l, this.m);
                this.o.a(pixelFrame, gLScaleType, a3);
                a2 = a3.a(this.e.c());
                a3.release();
            }
            this.k.setTimestamp(pixelFrame.getTimestamp());
            com.tencent.liteav.videobase.frame.d a4 = this.p.a(this.l, this.m);
            a4.a(pixelFrame.getMetaData());
            this.k.onDraw(a2.getTextureId(), a4, this.h, this.i);
            a2.release();
            a4.release();
        } catch (com.tencent.liteav.videobase.b.g e) {
            if (this.d.a()) {
                LiteavLog.e("GPUPreprocessor", "initializeEGL failed. " + e.getMessage());
            }
            a();
        }
    }

    public final void a(int i, com.tencent.liteav.videobase.videobase.a aVar, GLConstants.PixelBufferType pixelBufferType, GLConstants.PixelFormatType pixelFormatType, boolean z, ah ahVar) {
        c cVar = new c(i, aVar, pixelBufferType, pixelFormatType, ahVar);
        if (!z) {
            a(cVar, this.s);
        } else {
            a(cVar, this.t);
        }
        c();
        LiteavLog.i("GPUPreprocessor", "register listener, identity:%d, bufferType:%s, formatType:%s, withWatermark:%b, listener:%s", Integer.valueOf(i), pixelBufferType, pixelFormatType, Boolean.valueOf(z), ahVar);
    }

    public final void a(int i, ah ahVar) {
        c a2 = a(i, ahVar, this.s);
        if (a2 == null && (a2 = a(i, ahVar, this.t)) == null) {
            return;
        }
        this.q.a(i, a2);
        com.tencent.liteav.videobase.videobase.e eVar = this.r;
        if (eVar != null) {
            eVar.a(i, a2);
        }
        LiteavLog.i("GPUPreprocessor", "unregister listener: identity: %d, listener: %s", Integer.valueOf(i), ahVar);
    }

    public final void a(com.tencent.liteav.videobase.a.a aVar) {
        this.b.a(i.a(this, aVar));
    }

    public final void a(Bitmap bitmap, float f, float f2, float f3) {
        LiteavLog.d("GPUPreprocessor", "setWatermark xOffsetRatio: %.2f, yOffsetRatio: %.2f, widthRatio: %.2f", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3));
        this.b.a(j.a(this, bitmap, f, f2, f3));
    }

    public final void a(float f) {
        this.b.a(m.a(this, f));
    }

    public final void a(float f, Bitmap bitmap, float f2, Bitmap bitmap2, float f3) {
        this.b.a(n.a(this, bitmap, bitmap2, f, f2, f3));
    }

    public final void a(String str, boolean z) {
        this.b.a(o.a(this, str, z));
    }

    public final void a() {
        this.q.a();
        com.tencent.liteav.videobase.videobase.e eVar = this.r;
        if (eVar != null) {
            eVar.a();
            this.r = null;
        }
        this.c.uninitialize();
        com.tencent.liteav.videobase.frame.e eVar2 = this.p;
        if (eVar2 != null) {
            eVar2.a();
            this.p.b();
            this.p = null;
        }
        com.tencent.liteav.videobase.frame.j jVar = this.o;
        if (jVar != null) {
            jVar.a();
            this.o = null;
        }
        this.k.uninitialize();
        com.tencent.liteav.videobase.b.e.a(this.e);
        this.e = null;
        LiteavLog.i("GPUPreprocessor", "uninitialize opengl components");
    }

    public final <T> T a(int i) {
        Object obj;
        Object[] objArr = this.j;
        int i2 = i - 1;
        if (objArr[i2] != null) {
            return (T) objArr[i2];
        }
        int i3 = AnonymousClass1.a[i2];
        if (i3 == 1) {
            obj = (T) new com.tencent.liteav.beauty.b.n();
        } else if (i3 == 2) {
            obj = (T) new com.tencent.liteav.beauty.b.f(0.8f);
        } else if (i3 == 3) {
            obj = (T) new com.tencent.liteav.beauty.b.i();
        } else if (i3 == 4) {
            obj = (T) new com.tencent.liteav.beauty.b.h(this.g);
        } else {
            throw new RuntimeException("unknown filter type");
        }
        ((com.tencent.liteav.videobase.a.b) obj).initialize(this.p);
        ((com.tencent.liteav.videobase.a.b) obj).onOutputSizeChanged(this.l, this.m);
        this.j[i2] = obj;
        b();
        return (T) obj;
    }

    private static void a(c cVar, List<c> list) {
        for (c cVar2 : list) {
            if (cVar2.a == cVar.a && cVar2.e == cVar.e) {
                return;
            }
        }
        list.add(cVar);
    }

    private static c a(int i, ah ahVar, List<c> list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            c cVar = list.get(i2);
            if (cVar.a == i && cVar.e == ahVar) {
                list.remove(i2);
                return cVar;
            }
        }
        return null;
    }
}
