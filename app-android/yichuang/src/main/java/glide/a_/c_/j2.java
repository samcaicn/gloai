package glide.a_.c_;

import android.opengl.GLES20;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class j2 extends glide.a_.b_.c {
    public int A;
    public int B;
    public boolean C;

    /* renamed from: k, reason: collision with root package name */
    public int f75353k;

    /* renamed from: l, reason: collision with root package name */
    public int f75354l;

    /* renamed from: m, reason: collision with root package name */
    public int f75355m;

    /* renamed from: n, reason: collision with root package name */
    public int f75356n;

    /* renamed from: o, reason: collision with root package name */
    public float f75357o;

    /* renamed from: p, reason: collision with root package name */
    public float f75358p;

    /* renamed from: q, reason: collision with root package name */
    public float f75359q;

    /* renamed from: r, reason: collision with root package name */
    public float f75360r;

    /* renamed from: s, reason: collision with root package name */
    public int f75361s;

    /* renamed from: t, reason: collision with root package name */
    public int f75362t;
    public int u;
    public int v;
    public float w;
    public boolean x;
    public int y;
    public int z;

    public j2() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\nattribute vec4 inputTextureCoordinate2;\n \nvarying vec2 textureCoordinate;\nvarying vec2 textureCoordinate2;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n    textureCoordinate2 = inputTextureCoordinate2.xy;\n}", "attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\nattribute vec4 inputTextureCoordinate2;\n \nvarying vec2 textureCoordinate;\nvarying vec2 textureCoordinate2;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n    textureCoordinate2 = inputTextureCoordinate2.xy;\n}");
        this.f75357o = 0.0f;
        this.f75358p = 0.0f;
        this.f75359q = 1.0f;
        this.f75360r = 1.0f;
        this.w = 1.0f;
        this.x = false;
        this.C = false;
        this.w = 1.0f;
    }

    public j2(boolean z) {
        this();
        this.x = z;
    }

    @Override // glide.a_.b_.c
    public final void l(int i2) {
        super.l(i2);
        this.f75353k = GLES20.glGetUniformLocation(c(), "startX");
        this.f75354l = GLES20.glGetUniformLocation(c(), "endX");
        this.f75355m = GLES20.glGetUniformLocation(c(), "startY");
        this.f75356n = GLES20.glGetUniformLocation(c(), "endY");
        this.y = GLES20.glGetUniformLocation(c(), "texelWidthOffset");
        this.z = GLES20.glGetUniformLocation(c(), "texelHeightOffset");
    }

    @Override // glide.a_.b_.c
    public final void n(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        super.n(i2, i3);
        if (!this.C) {
            this.C = true;
            t();
            this.A = i2;
            this.B = i3;
            int i7 = this.f75361s;
            if (i7 >= 0 && (i4 = this.f75362t) >= 0 && (i5 = this.u) > 0 && (i6 = this.v) > 0 && i2 > 0 && i3 > 0) {
                this.f75357o = i7 / i2;
                this.f75358p = i4 / i3;
                this.f75359q = (i7 + i5) / i2;
                this.f75360r = (i4 + i6) / i3;
            }
            q(this.f75353k, this.f75357o);
            q(this.f75354l, this.f75359q);
            q(this.f75355m, this.f75358p);
            q(this.f75356n, this.f75360r);
        }
        t();
    }

    public final void t() {
        int i2;
        float f2 = 0.0f;
        if (this.x) {
            q(this.y, 0.0f);
            i2 = this.z;
            f2 = this.w / this.f75010f;
        } else {
            q(this.y, this.w / this.f75009e);
            i2 = this.z;
        }
        q(i2, f2);
    }
}
