package com.ss.ugc.effectplatform.util;

import android.os.Build;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.microedition.khronos.egl.EGL;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* compiled from: EGLUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000  2\u00020\u0001:\u0001 B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002J\u0006\u0010\u0018\u001a\u00020\u0017J\u0016\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bJ\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u0015*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/ss/ugc/effectplatform/util/EGLUtils;", "", "()V", "egl", "Ljavax/microedition/khronos/egl/EGL10;", "eglConfig", "Ljavax/microedition/khronos/egl/EGLConfig;", "eglContext", "Ljavax/microedition/khronos/egl/EGLContext;", "eglDisplay", "Ljavax/microedition/khronos/egl/EGLDisplay;", "eglSurface", "Ljavax/microedition/khronos/egl/EGLSurface;", "<set-?>", "Ljavax/microedition/khronos/opengles/GL10;", "gl10", "getGl10", "()Ljavax/microedition/khronos/opengles/GL10;", "isMiPlay", "", "shareContext", "kotlin.jvm.PlatformType", "checkError", "", "destroy", "eglInit", "width", "", "height", "logOrThrowException", "message", "", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.util.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class EGLUtils {
    public static final a a = new a(null);
    private EGL10 b;
    private EGLDisplay c;

    /* renamed from: d, reason: collision with root package name */
    private EGLConfig f1190d;

    /* renamed from: e, reason: collision with root package name */
    private EGLSurface f1191e;

    /* renamed from: f, reason: collision with root package name */
    private EGLContext f1192f;

    /* renamed from: g, reason: collision with root package name */
    private GL10 f1193g;
    private final EGLContext h = EGL10.EGL_NO_CONTEXT;
    private final boolean i;

    public EGLUtils() {
        String str;
        String str2 = Build.MODEL;
        if (str2 == null) {
            str = null;
        } else {
            if (str2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            str = str2.toLowerCase();
            kotlin.jvm.internal.l.b(str, "(this as java.lang.String).toLowerCase()");
        }
        this.i = kotlin.jvm.internal.l.a((Object) "mi play", (Object) str);
    }

    /* renamed from: a, reason: from getter */
    public final GL10 getF1193g() {
        return this.f1193g;
    }

    public final void a(int i, int i2) {
        int[] iArr = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};
        EGL egl = EGLContext.getEGL();
        if (!ZeusTransformUtils.instanceOf(egl, EGL10.class)) {
            egl = null;
        }
        EGL10 egl10 = (EGL10) ZeusTransformUtils.preCheckCast(egl, EGL10.class, "com.byted.broadcast.lite");
        if (egl10 != null) {
            EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.c = eglGetDisplay;
            if (eglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                a("unable to get EGL10 display");
            }
            a(egl10);
            if (!egl10.eglInitialize(this.c, new int[2])) {
                a("unable to initialize EGL10");
            }
            a(egl10);
            int[] iArr2 = new int[1];
            if (!egl10.eglChooseConfig(this.c, iArr, null, 0, iArr2)) {
                a("eglChooseConfig failed");
            }
            a(egl10);
            EGLConfig[] eGLConfigArr = new EGLConfig[iArr2[0]];
            if (!egl10.eglChooseConfig(this.c, iArr, eGLConfigArr, iArr2[0], iArr2)) {
                a("eglChooseConfig#2 failed");
            }
            a(egl10);
            EGLConfig eGLConfig = eGLConfigArr[0];
            this.f1190d = eGLConfig;
            if (eGLConfig == null) {
                a("Unable to find a suitable EGLConfig");
            }
            EGLSurface eglCreatePbufferSurface = egl10.eglCreatePbufferSurface(this.c, this.f1190d, new int[]{12375, i, 12374, i2, 12344});
            this.f1191e = eglCreatePbufferSurface;
            if (eglCreatePbufferSurface == EGL10.EGL_NO_SURFACE || this.f1191e == null) {
                a("surface was null");
            }
            a(egl10);
            EGLContext eglCreateContext = egl10.eglCreateContext(this.c, this.f1190d, this.h, new int[]{12440, 2, 12344});
            this.f1192f = eglCreateContext;
            if (eglCreateContext == EGL10.EGL_NO_CONTEXT || this.f1192f == null) {
                a("context was null");
            }
            a(egl10);
            EGLDisplay eGLDisplay = this.c;
            EGLSurface eGLSurface = this.f1191e;
            if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f1192f)) {
                a("eglMakeCurrent failed");
            }
            a(egl10);
            EGLContext eGLContext = this.f1192f;
            GL gl = eGLContext != null ? eGLContext.getGL() : null;
            this.f1193g = (GL10) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(gl, GL10.class) ? gl : null, GL10.class, "com.byted.broadcast.lite");
            this.b = egl10;
        }
    }

    public final void b() {
        EGL10 egl10 = this.b;
        if (egl10 != null) {
            if (!this.i) {
                egl10.eglMakeCurrent(this.c, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
                egl10.eglDestroySurface(this.c, this.f1191e);
                egl10.eglDestroyContext(this.c, this.f1192f);
                egl10.eglTerminate(this.c);
                return;
            }
            if (this.c != EGL10.EGL_NO_DISPLAY) {
                EGLSurface eGLSurface = this.f1191e;
                if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                    egl10.eglMakeCurrent(this.c, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
                    egl10.eglDestroySurface(this.c, this.f1191e);
                    this.f1191e = (EGLSurface) ZeusTransformUtils.preCheckCast(null, EGLSurface.class, "com.byted.broadcast.lite");
                }
                EGLContext eGLContext = this.f1192f;
                if (eGLContext != null) {
                    egl10.eglDestroyContext(this.c, eGLContext);
                    this.f1192f = (EGLContext) ZeusTransformUtils.preCheckCast(null, EGLContext.class, "com.byted.broadcast.lite");
                }
                EGLDisplay eGLDisplay = this.c;
                if (eGLDisplay != null) {
                    egl10.eglTerminate(eGLDisplay);
                    this.c = (EGLDisplay) ZeusTransformUtils.preCheckCast(null, EGLDisplay.class, "com.byted.broadcast.lite");
                }
            }
        }
    }

    private final void a(EGL10 egl10) {
        int eglGetError;
        EGL10 egl102 = (EGL10) ZeusTransformUtils.wrapperContextForParams(egl10, EGL10.class, "com.byted.broadcast.lite");
        if (egl102 == null || (eglGetError = egl102.eglGetError()) == 12288) {
            return;
        }
        a("EGL error: 0x" + Integer.toHexString(eglGetError));
    }

    private final void a(String str) {
        if (this.i) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException(str), Throwable.class, "com.byted.broadcast.lite"));
        }
        c.a.e.b.a(c.a.e.b.a, "EGLUtils", "get gpu info error:" + str, (Throwable) null, 4, (Object) null);
    }

    /* compiled from: EGLUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/ss/ugc/effectplatform/util/EGLUtils$Companion;", "", "()V", "COLOR_CHANNEL_BITS", "", "EGL_CONTEXT_CLIENT_VERSION", "TAG", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.util.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
