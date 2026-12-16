package f.a.c;

import android.opengl.GLES20;
import java.nio.Buffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class j6 {
    public n6 a = null;
    public k6 b;

    public final int a(int i, int i2, int i3, boolean z, int i4, int i5) {
        if (this.b == null) {
            this.a = new n6(i2, i3);
            k6 k6Var = new k6(i, z, i4, i5);
            this.b = k6Var;
            k6Var.o = null;
            k6Var.o = new f.a.b.c();
            int c2 = d1.c(k6Var.o.e(), "#extension GL_OES_EGL_image_external : require\nprecision mediump float;uniform samplerExternalOES inputImageTexture;\nvarying vec2 textureCoordinate;\nuniform sampler2D inputImageTexture2;\nuniform sampler2D inputImageTexture3;\nuniform sampler2D inputImageTexture4;\n \n uniform lowp float alphaPercent;\n uniform lowp float redPercent;\n uniform lowp float greenPercent;\n uniform lowp float bluePercent;\n\nvoid main() {\n    vec4 color = texture2D(inputImageTexture, textureCoordinate);\n    gl_FragColor=vec4(color.r*redPercent,color.g *greenPercent,color.b *bluePercent,color.a*alphaPercent);}\n");
            k6Var.p = c2;
            k6Var.o.f(c2);
            k6Var.o.n(k6Var.f481e, k6Var.f482f);
            k6Var.q = a7.b(k6Var.p, "position");
            k6Var.r = a7.b(k6Var.p, "inputTextureCoordinate");
            k6Var.g = GLES20.glGetUniformLocation(k6Var.p, "alphaPercent");
            k6Var.i = GLES20.glGetUniformLocation(k6Var.p, "redPercent");
            k6Var.k = GLES20.glGetUniformLocation(k6Var.p, "greenPercent");
            k6Var.m = GLES20.glGetUniformLocation(k6Var.p, "bluePercent");
        }
        this.a.a();
        k6 k6Var2 = this.b;
        int i6 = k6Var2.p;
        if (i6 != -1) {
            a7.c(i6);
            int i7 = k6Var2.g;
            if (i7 != -1) {
                a7.k(i7, k6Var2.h);
            }
            int i8 = k6Var2.i;
            if (i8 != -1) {
                a7.k(i8, k6Var2.j);
            }
            int i9 = k6Var2.k;
            if (i9 != -1) {
                a7.k(i9, k6Var2.l);
            }
            int i10 = k6Var2.m;
            if (i10 != -1) {
                a7.k(i10, k6Var2.n);
            }
            f.a.b.c cVar = k6Var2.o;
            if (cVar != null) {
                cVar.o();
            }
            a7.j(33984);
            a7.e(36197, k6Var2.f480d);
            a7.s(k6Var2.q);
            GLES20.glVertexAttribPointer(k6Var2.q, 2, 5126, false, 8, (Buffer) k6Var2.a);
            a7.s(k6Var2.r);
            GLES20.glVertexAttribPointer(k6Var2.r, 2, 5126, false, 8, (Buffer) k6Var2.b);
            f.a.b.c cVar2 = k6Var2.o;
            if (cVar2 != null) {
                cVar2.n(k6Var2.f481e, k6Var2.f482f);
                k6Var2.o.k();
            }
            a7.n();
            f.a.b.c cVar3 = k6Var2.o;
            if (cVar3 != null) {
                cVar3.j();
            }
            a7.o(k6Var2.q);
            a7.o(k6Var2.r);
            a7.e(36197, 0);
            a7.c(0);
        }
        a7.q(0);
        return this.a.b[0];
    }

    public final void b() {
        k6 k6Var = this.b;
        if (k6Var != null) {
            k6Var.p = -1;
            this.a.b();
            this.b = null;
        }
    }
}
