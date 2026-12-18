package glide.s_.a.i;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.view.OrientationEventListener;
import com.meicam.effect.sdk.NvsEffect;
import com.meicam.effect.sdk.NvsEffectRenderCore;
import com.meicam.effect.sdk.NvsEffectSdkContext;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsVideoFrameInfo;
import com.meicam.sdk.NvsVideoResolution;
import com.meishe.nveffectkit.render.NveRenderConfig;
import com.meishe.nveffectkit.render.enumeration.NveCoreFlags;
import com.meishe.nveffectkit.render.enumeration.NveFormatType;
import com.meishe.nveffectkit.render.enumeration.NveRenderError;
import com.meishe.nveffectkit.render.enumeration.NveTextureLayout;
import com.meishe.nveffectkit.render.enumeration.NveTextureType;
import glide.s_.a.l.h;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: NveEffectRender.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public static final String j = "a";
    public NvsEffectRenderCore b;
    public NvsVideoResolution c;
    public long d;
    public OrientationEventListener g;
    public Context i;

    /* renamed from: f, reason: collision with root package name */
    public int f402f = 0;
    public int h = -1;
    public boolean e = false;
    public final List<d> a = new ArrayList();

    /* compiled from: NveEffectRender.java */
    /* renamed from: glide.s_.a.i.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class C0223a extends OrientationEventListener {
        public C0223a(Context context, int i) {
            super(context, i);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i) {
            a.this.f402f = i;
        }
    }

    /* compiled from: NveEffectRender.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[NveRenderConfig.NveRenderMode.values().length];
            a = iArr;
            try {
                iArr[NveRenderConfig.NveRenderMode.TEXTURE_TEXTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[NveRenderConfig.NveRenderMode.BUFFER_TEXTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[NveRenderConfig.NveRenderMode.BUFFER_BUFFER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public a() {
        this.d = -1L;
        this.d = 0L;
    }

    public final void b(int[] iArr) {
        GLES20.glGetIntegerv(36006, iArr, 0);
        glide.s_.a.l.a.b("glGetIntegerv");
    }

    public void c() {
        OrientationEventListener orientationEventListener = this.g;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        glide.s_.a.l.e.d().e();
        NvsEffectRenderCore nvsEffectRenderCore = this.b;
        if (nvsEffectRenderCore != null) {
            nvsEffectRenderCore.clearCacheResources();
            this.b.cleanUp();
            this.b = null;
        }
        for (d dVar : this.a) {
            if (dVar != null) {
                dVar.f(true);
                dVar.a();
            }
        }
        this.a.clear();
        this.e = false;
    }

    public final NveRenderError d(int i) {
        return i != -2 ? i != 0 ? NveRenderError.ERROR_UNKNOWN : NveRenderError.NO_ERROR : NveRenderError.INVALID_TEXTURE;
    }

    public final d e() {
        if (this.a.isEmpty()) {
            return new d();
        }
        int size = this.a.size() - 1;
        d dVar = this.a.get(size);
        this.a.remove(size);
        for (d dVar2 : this.a) {
            if (dVar2 != null) {
                dVar2.a();
            }
        }
        this.a.clear();
        return dVar == null ? new d() : dVar;
    }

    public NvsEffectRenderCore f() {
        if (this.b == null) {
            return null;
        }
        if (!this.e) {
            i();
        }
        return this.b;
    }

    public final boolean g(NveRenderConfig.NveRenderMode nveRenderMode, c cVar) {
        return nveRenderMode == NveRenderConfig.NveRenderMode.TEXTURE_TEXTURE ? cVar.f() != null && cVar.f().f() : cVar.b() != null && cVar.b().f();
    }

    public final int h(c cVar, int i, boolean z) {
        if (cVar.c() >= 0) {
            return cVar.c();
        }
        return h.b(this.i, cVar.a().b(), i, z);
    }

    public final void i() {
        if (this.e) {
            return;
        }
        if (this.h < 0) {
            this.h = NveCoreFlags.NVE_CORE_FLAGS_SUPPORT_4K.getFlags();
        }
        if (!this.b.initialize(this.h)) {
            glide.s_.a.l.d.c(j, "initRenderCore: initialize is failed!");
        } else {
            this.e = true;
            this.d = System.currentTimeMillis();
        }
    }

    public void j(d dVar) {
        if (dVar == null) {
            return;
        }
        this.a.add(0, dVar);
    }

    public d k(c cVar, List<NvsEffect> list) {
        String str;
        int[] iArr;
        d e = e();
        if (cVar == null) {
            glide.s_.a.l.d.c(j, "renderEffects: NvRenderInput is null!");
            e.d(NveRenderError.INVALID_INPUT_PARAM);
            return e;
        }
        NveRenderConfig a = cVar.a();
        if (a == null) {
            glide.s_.a.l.d.c(j, "renderEffects: NvRenderConfig is null!");
            e.d(NveRenderError.INVALID_INPUT_PARAM);
            return e;
        }
        NveRenderConfig.NveRenderMode c = a.c();
        NveRenderConfig.NveRenderMode nveRenderMode = NveRenderConfig.NveRenderMode.TEXTURE_TEXTURE;
        if (c == nveRenderMode && (cVar.f() == null || cVar.f().c() < 0)) {
            glide.s_.a.l.d.c(j, "renderEffects: input texture error");
            e.d(NveRenderError.INVALID_INPUT_PARAM);
            return e;
        }
        if ((c == NveRenderConfig.NveRenderMode.BUFFER_TEXTURE || c == NveRenderConfig.NveRenderMode.BUFFER_BUFFER) && (cVar.b() == null || cVar.b().a() == null)) {
            glide.s_.a.l.d.c(j, "renderEffects: input image buffer is null!");
            e.d(NveRenderError.INVALID_INPUT_PARAM);
            return e;
        }
        if ((c == nveRenderMode || c == NveRenderConfig.NveRenderMode.BUFFER_BUFFER) && (list == null || list.isEmpty())) {
            e.a();
            f c2 = e.c();
            c2.h(cVar.f().f());
            c2.j(cVar.f().c());
            c2.l(cVar.f().e());
            c2.k(cVar.f().d());
            c2.i(cVar.f().b());
            e.e(cVar.b());
            e.f(false);
            e.d(NveRenderError.NO_ERROR);
            return e;
        }
        i();
        boolean g = g(c, cVar);
        int b2 = cVar.b() == null ? 0 : cVar.b().b();
        int h = h(cVar, this.f402f, g);
        long currentTimeMillis = (System.currentTimeMillis() - this.d) * 1000;
        if (cVar.e() >= 0) {
            currentTimeMillis = cVar.e();
        }
        long j2 = currentTimeMillis;
        NvsVideoFrameInfo nvsVideoFrameInfo = new NvsVideoFrameInfo();
        nvsVideoFrameInfo.displayRotation = b2;
        nvsVideoFrameInfo.flipHorizontally = g;
        nvsVideoFrameInfo.isRec601 = true;
        nvsVideoFrameInfo.isFullRangeYuv = true;
        nvsVideoFrameInfo.pixelFormat = cVar.d();
        glide.s_.a.i.b b3 = cVar.b();
        if (b3 != null) {
            nvsVideoFrameInfo.frameWidth = b3.e().b();
            nvsVideoFrameInfo.frameHeight = b3.e().a();
            int d = cVar.d();
            if (d == NveFormatType.VIDEO_FRAME_PIXEL_FROMAT_NV21.getType() || d == NveFormatType.VIDEO_FRAME_PIXEL_FROMAT_YUV420.getType() || d == NveFormatType.VIDEO_FRAME_PIXEL_FROMAT_NV12.getType()) {
                nvsVideoFrameInfo.rowPitchY = b3.d();
                nvsVideoFrameInfo.rowPitchUV = b3.c();
            }
        } else {
            b3 = new glide.s_.a.i.b();
        }
        glide.s_.a.i.b bVar = b3;
        int[] iArr2 = new int[1];
        int i = b.a[a.c().ordinal()];
        if (i != 1) {
            if (i == 2) {
                e e2 = cVar.b().e();
                if (b2 == 90 || b2 == 270) {
                    int b4 = e2.b();
                    e2.d(e2.a());
                    e2.c(b4);
                }
                this.c.imageWidth = e2.b();
                this.c.imageHeight = e2.a();
                if (e.c().c() <= 0) {
                    e.c().j(glide.s_.a.l.e.d().b(e2.b(), e2.a()));
                    e.f(true);
                }
                b(iArr2);
                if (a.d()) {
                    h.c(bVar.a(), e2.a(), e2.b());
                }
                int uploadVideoFrameToTexture = this.b.uploadVideoFrameToTexture(bVar.a(), nvsVideoFrameInfo, e.c().c());
                if (uploadVideoFrameToTexture != 0) {
                    glide.s_.a.l.d.c(j, "renderEffects: uploadVideoFrameToTexture texture error:" + uploadVideoFrameToTexture);
                }
                if (!list.isEmpty()) {
                    int b5 = glide.s_.a.l.e.d().b(e2.b(), e2.a());
                    int renderEffects = this.b.renderEffects((NvsEffect[]) list.toArray(new NvsEffect[0]), e.c().c(), glide.s_.a.l.c.b(bVar.a()), nvsVideoFrameInfo, h, this.c, b5, j2, 0);
                    glide.s_.a.l.e.d().c(e.c().c());
                    e.c().j(b5);
                    uploadVideoFrameToTexture = renderEffects;
                }
                o(a, e.c().c(), e2.b(), e2.a());
                if (uploadVideoFrameToTexture != 0) {
                    glide.s_.a.l.d.c(j, "renderEffects: renderEffects texture error:" + uploadVideoFrameToTexture);
                }
                e.d(d(uploadVideoFrameToTexture));
            } else if (i != 3) {
                e.d(NveRenderError.INVALID_INPUT_PARAM);
                e.f(true);
            } else {
                e.a();
                if (bVar.a() == null) {
                    glide.s_.a.l.d.c(j, "renderEffects: input buffer is null!");
                    return null;
                }
                b(iArr2);
                ByteBuffer renderEffects2 = this.b.renderEffects((NvsEffect[]) list.toArray(new NvsEffect[0]), bVar.a(), nvsVideoFrameInfo, h, cVar.d(), true, j2, 0);
                if (renderEffects2 == null) {
                    glide.s_.a.l.d.c(j, "renderEffects: renderEffects out buffer is null!");
                    e.d(NveRenderError.ERROR_UNKNOWN);
                    e.f(true);
                    return e;
                }
                e.d(NveRenderError.NO_ERROR);
                glide.s_.a.i.b bVar2 = new glide.s_.a.i.b();
                bVar2.g(glide.s_.a.l.c.a(renderEffects2));
                e.e(bVar2);
            }
            iArr = iArr2;
        } else {
            f f2 = cVar.f();
            e b6 = f2.b();
            this.c.imageWidth = b6.b();
            this.c.imageHeight = b6.a();
            if (e != null && e.c() != null) {
                f c3 = e.c();
                int b7 = c3.b().b();
                int a2 = c3.b().a();
                if (b7 != b6.b() || a2 != b6.a()) {
                    glide.s_.a.l.e.d().c(c3.c());
                    c3.j(-1);
                }
            }
            if (e.c().c() <= 0 || f2.c() == e.c().c()) {
                e.c().j(glide.s_.a.l.e.d().b(b6.b(), b6.a()));
                e.f(true);
            }
            if (f2.e() == NveTextureType.NV_OES_TEXTURE) {
                str = "renderEffects: renderEffects texture error:";
                iArr = iArr2;
                f2.j(glide.s_.a.l.e.d().a(f2.c(), b6.b(), b6.a(), f2.a(), g, f2.g()));
            } else {
                str = "renderEffects: renderEffects texture error:";
                iArr = iArr2;
            }
            b(iArr);
            o(a, cVar.f().c(), b6.b(), b6.a());
            int renderEffects3 = this.b.renderEffects((NvsEffect[]) list.toArray(new NvsEffect[0]), cVar.f().c(), glide.s_.a.l.c.b(bVar.a()), nvsVideoFrameInfo, h, this.c, e.c().c(), j2, cVar.f().d() == NveTextureLayout.DOWN_SIDE_UP ? 0 : 1);
            o(a, e.c().c(), b6.b(), b6.a());
            if (renderEffects3 != 0) {
                glide.s_.a.l.d.c(j, str + renderEffects3);
            }
            e.d(d(renderEffects3));
            e.c().i(cVar.f().b());
            e.c().k(cVar.f().d());
        }
        l(iArr);
        return e;
    }

    public final void l(int[] iArr) {
        GLES20.glBindFramebuffer(36160, iArr[0]);
    }

    public void m(int i) {
        this.h = i;
    }

    public void n(Context context, NvsEffectSdkContext nvsEffectSdkContext) {
        this.i = context;
        this.b = nvsEffectSdkContext.createEffectRenderCore();
        NvsVideoResolution nvsVideoResolution = new NvsVideoResolution();
        this.c = nvsVideoResolution;
        nvsVideoResolution.imagePAR = new NvsRational(1, 1);
        if (context != null) {
            C0223a c0223a = new C0223a(context, 3);
            this.g = c0223a;
            if (c0223a.canDetectOrientation()) {
                this.g.enable();
            }
        }
    }

    public final void o(NveRenderConfig nveRenderConfig, int i, int i2, int i3) {
        if (nveRenderConfig.d()) {
            NvsVideoResolution nvsVideoResolution = new NvsVideoResolution();
            nvsVideoResolution.imageWidth = i2;
            nvsVideoResolution.imageHeight = i3;
            nvsVideoResolution.imagePAR = new NvsRational(1, 1);
            int[] iArr = new int[1];
            GLES20.glGetIntegerv(36006, iArr, 0);
            ByteBuffer downloadFromTexture = this.b.downloadFromTexture(i, nvsVideoResolution, 2, 0);
            GLES20.glBindFramebuffer(36160, iArr[0]);
            Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
            createBitmap.copyPixelsFromBuffer(downloadFromTexture);
            createBitmap.recycle();
        }
    }
}
