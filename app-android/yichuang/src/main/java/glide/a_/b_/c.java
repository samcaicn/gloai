package glide.a_.b_;

import android.opengl.GLES20;
import glide.a_.c_.s;
import glide.a_.j.a;
import java.io.IOException;
import java.util.LinkedList;

/* JADX WARN: Classes with same name are omitted:
  /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex
 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList<Runnable> f75005a;

    /* renamed from: b, reason: collision with root package name */
    public String f75006b;

    /* renamed from: c, reason: collision with root package name */
    public String f75007c;

    /* renamed from: d, reason: collision with root package name */
    public int f75008d;

    /* renamed from: e, reason: collision with root package name */
    public int f75009e;

    /* renamed from: f, reason: collision with root package name */
    public int f75010f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f75011g;

    /* renamed from: h, reason: collision with root package name */
    public Object f75012h;

    /* renamed from: i, reason: collision with root package name */
    public int f75013i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f75014j;

    /* compiled from: RealConnection.java */
    /* renamed from: glide.a_.b_.c$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class AnonymousClass1 extends a.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f75015a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f75016b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        AnonymousClass1(glide.a_.b_.c r3, boolean r4, g.e r5, g.d r6, glide.a_.b_.g r7) {
            /*
                r2 = this;
                java.lang.Class<g.e> r0 = g.e.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                g.e r5 = (g.e) r5
                java.lang.Class<g.d> r0 = g.d.class
                java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
                g.d r6 = (g.d) r6
                r2.f75016b = r3
                r2.f75015a = r7
                r2.<init>(r4, r5, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: glide.a_.b_.c.AnonymousClass1.<init>(glide.a_.b_.c, boolean, g.e, g.d, glide.a_.b_.g):void");
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            g gVar = this.f75015a;
            gVar.a(true, gVar.a(), -1L, null);
        }
    }

    public c() {
        this("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\nattribute vec4 inputTextureCoordinate2;\n \nvarying vec2 textureCoordinate;\nvarying vec2 textureCoordinate2;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n    textureCoordinate2 = inputTextureCoordinate2.xy;\n}", "varying vec2 textureCoordinate;\nuniform sampler2D inputImageTexture2;\nuniform sampler2D inputImageTexture3;\nuniform sampler2D inputImageTexture4;\n \n uniform lowp float alphaPercent;\n uniform lowp float redPercent;\n uniform lowp float greenPercent;\n uniform lowp float bluePercent;\n\nvoid main() {\n    vec4 color = texture2D(inputImageTexture, textureCoordinate);\n    gl_FragColor=vec4(color.r*redPercent,color.g *greenPercent,color.b *bluePercent,color.a*alphaPercent);}\n");
    }

    public c(String str, String str2) {
        this.f75008d = -1;
        this.f75012h = new Object();
        this.f75013i = 0;
        this.f75014j = false;
        this.f75005a = new LinkedList<>();
        this.f75006b = str;
        this.f75007c = str2;
    }

    public boolean a() {
        synchronized (this.f75012h) {
            int i2 = this.f75013i;
            boolean z = true;
            if (i2 <= 0) {
                return true;
            }
            int i3 = i2 - 1;
            this.f75013i = i3;
            if (i3 != 0) {
                z = false;
            }
            return z;
        }
    }

    public String b() {
        return this.f75007c;
    }

    public int c() {
        return this.f75008d;
    }

    public int d() {
        return this.f75008d;
    }

    public String e() {
        return this.f75006b;
    }

    public final void f(int i2) {
        if (this.f75008d != -1 || this.f75011g) {
            s.d("current filter is initialized: " + getClass().getName());
        } else {
            this.f75008d = i2;
            l(i2);
            m();
            this.f75011g = true;
        }
    }

    public boolean g() {
        return this.f75011g;
    }

    public void h(long j2) {
    }

    public void i() {
        if (this.f75011g) {
            GLES20.glDeleteProgram(this.f75008d);
            this.f75008d = -1;
            this.f75011g = false;
        }
    }

    public void j() {
    }

    public void k() {
    }

    public void l(int i2) {
        this.f75008d = i2;
    }

    public void m() {
        this.f75011g = true;
    }

    public void n(int i2, int i3) {
        this.f75009e = i2;
        this.f75010f = i3;
    }

    public void o() {
        synchronized (this.f75005a) {
            while (!this.f75005a.isEmpty()) {
                this.f75005a.removeFirst().run();
            }
        }
    }

    public void p(Runnable runnable) {
        synchronized (this.f75005a) {
            this.f75005a.addLast(runnable);
        }
    }

    public void q(int i2, float f2) {
        p(new h(this, i2, f2));
    }

    public void r(int i2, float[] fArr) {
        p(new i(this, i2, fArr));
    }

    public void s() {
        synchronized (this.f75012h) {
            this.f75013i++;
        }
    }
}
