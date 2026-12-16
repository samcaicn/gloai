package org.webrtc;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.microedition.khronos.egl.EGLContext;
import org.webrtc.b;
import org.webrtc.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface EglBase {
    public static final Object a = new Object();
    public static final int[] b = {12324, 8, 12323, 8, 12322, 8, 12352, 4, 12344};
    public static final int[] c = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f1802d = {12324, 8, 12323, 8, 12322, 8, 12352, 4, 12339, 1, 12344};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f1803e = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12339, 1, 12344};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f1804f = {12324, 8, 12323, 8, 12322, 8, 12352, 4, 12610, 1, 12344};

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface Context {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a();

        void b();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class b {
        public static boolean a = true;
    }

    void d();

    Context e();

    void f();

    void g();

    void h();

    /* renamed from: org.webrtc.EglBase$-CC, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public final /* synthetic */ class CC {
        public static EglBase a(Context context, int[] iArr) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            return (c.i() && (context2 == null || ZeusTransformUtils.instanceOf(context2, c.a.class))) ? new c((c.a) ZeusTransformUtils.preCheckCast(context2, c.a.class, "com.byted.broadcast.lite"), iArr) : new org.webrtc.b((b.a) ZeusTransformUtils.preCheckCast(context2, b.a.class, "com.byted.broadcast.lite"), iArr);
        }

        public static EglBase a() {
            return a((Context) null, EglBase.b);
        }

        public static EglBase a(EGLContext eGLContext, int[] iArr) {
            return new org.webrtc.b(new b.a(eGLContext), iArr);
        }

        public static EglBase a(android.opengl.EGLContext eGLContext, int[] iArr) {
            return new c(new c.a(eGLContext), iArr);
        }

        public static void b() {
            d.a();
        }

        public static void c() {
            d.b();
        }
    }
}
