package f.a.c;

import android.graphics.PointF;
import android.opengl.GLES20;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class z4 {
    public int a;
    public int b;

    /* renamed from: c, reason: collision with root package name */
    public int f624c;

    /* renamed from: d, reason: collision with root package name */
    public int f625d;

    /* renamed from: e, reason: collision with root package name */
    public int f626e;

    /* renamed from: f, reason: collision with root package name */
    public int f627f;
    public int g;
    public int h;
    public int j;
    public int l;
    public int n;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public float i = 1.0f;
    public float k = 1.0f;
    public float m = 1.0f;
    public float o = 1.0f;
    public float y = 0.02f;
    public PointF z = new PointF(0.5f, 0.5f);
    public float A = 0.2f;
    public float B = 1.0f;
    public float C = 0.25f;
    public float D = 0.75f;
    public float E = 0.25f;
    public float F = 0.75f;

    public z4() {
        this.h = -1;
        this.j = -1;
        this.l = -1;
        this.n = -1;
        this.p = -1;
        this.q = -1;
        this.r = -1;
        this.s = -1;
        this.t = -1;
        this.u = -1;
        this.v = -1;
        this.w = -1;
        this.x = -1;
        int b = LSONativeShaderLib.b(0);
        this.a = b;
        if (b == 0) {
            s.d("Unable to create program");
            return;
        }
        this.f625d = LSONativeShaderLib.getPosition(b);
        this.f626e = LSONativeShaderLib.getTexCoord(this.a);
        this.b = LSONativeShaderLib.getPMatrix(this.a);
        this.f624c = LSONativeShaderLib.getTMatrix(this.a);
        GLES20.glGetUniformLocation(this.a, "uTexMatrix2");
        int alphaHandler = LSONativeShaderLib.getAlphaHandler(this.a);
        this.h = alphaHandler;
        if (alphaHandler < 0) {
            this.h = -1;
        }
        int redHandler = LSONativeShaderLib.getRedHandler(this.a);
        this.j = redHandler;
        if (redHandler < 0) {
            this.j = -1;
        }
        int greenHandler = LSONativeShaderLib.getGreenHandler(this.a);
        this.l = greenHandler;
        if (greenHandler < 0) {
            this.l = -1;
        }
        int blueHandler = LSONativeShaderLib.getBlueHandler(this.a);
        this.n = blueHandler;
        if (blueHandler < 0) {
            this.n = -1;
        }
        this.p = LSONativeShaderLib.cen1(this.a);
        this.q = LSONativeShaderLib.cen2(this.a);
        this.r = LSONativeShaderLib.cen3(this.a);
        this.s = LSONativeShaderLib.cen4(this.a);
        this.t = LSONativeShaderLib.cen5(this.a);
        this.u = LSONativeShaderLib.cen6(this.a);
        this.v = LSONativeShaderLib.cen7(this.a);
        this.w = LSONativeShaderLib.cen8(this.a);
        this.x = LSONativeShaderLib.cen9(this.a);
        LSONativeShaderLib.cen10(this.a);
        LSONativeShaderLib.cen11(this.a);
        LSONativeShaderLib.cen12(this.a);
        LSONativeShaderLib.cen13(this.a);
        LSONativeShaderLib.cen14(this.a);
        LSONativeShaderLib.cen15(this.a);
        LSONativeShaderLib.cen16(this.a);
    }

    public final void a(int i, int i2) {
        this.f627f = i;
        this.g = i2;
        if (i2 <= 0 || i <= 0) {
            return;
        }
        this.B = i2 / i;
    }
}
