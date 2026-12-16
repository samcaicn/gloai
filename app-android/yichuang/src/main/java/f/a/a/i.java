package f.a.a;

import android.opengl.GLES20;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class i {
    public static final float[] n = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    public static final float[] o = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
    public static float[] p = {1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f};
    public static float[] q = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    public static float[] r = {1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f};
    public static float[] s = {0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f};
    public int a;
    public int b;

    /* renamed from: c, reason: collision with root package name */
    public FloatBuffer f371c;

    /* renamed from: d, reason: collision with root package name */
    public FloatBuffer f372d;

    /* renamed from: e, reason: collision with root package name */
    public FloatBuffer f373e;

    /* renamed from: f, reason: collision with root package name */
    public int f374f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l = 0;
    public int m;

    public i(boolean z, boolean z2, boolean z3) {
        String str;
        float[] c2;
        if (z) {
            this.b = 36197;
            str = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying highp vec2 textureCoordinate;\n varying highp vec2 textureCoordinate2;\nuniform samplerExternalOES sTexture;\n uniform sampler2D inputImageTexture2;\n\n void main()\n {\n   lowp vec4 textureColor = texture2D(sTexture, textureCoordinate);\n   lowp vec4 textureColor2 = texture2D(inputImageTexture2, textureCoordinate2);\n   gl_FragColor = vec4(textureColor.rgb * textureColor2.a + vec3(0., 0., 0.) * (1. - textureColor2.a), textureColor2.a);\n }";
        } else {
            this.b = 3553;
            str = "precision mediump float;\nvarying highp vec2 textureCoordinate;\n varying highp vec2 textureCoordinate2;\nuniform sampler2D sTexture;\n uniform sampler2D inputImageTexture2;\n\n void main()\n {\n   lowp vec4 textureColor = texture2D(sTexture, textureCoordinate);\n   lowp vec4 textureColor2 = texture2D(inputImageTexture2, textureCoordinate2);\n   gl_FragColor = vec4(textureColor.rgb * textureColor2.a + vec3(0., 0., 0.) * (1. - textureColor2.a), textureColor2.a);\n }";
        }
        int b = e.b("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\nattribute vec4 inputTextureCoordinate2;\n \nvarying vec2 textureCoordinate;\nvarying vec2 textureCoordinate2;\n \nvoid main()\n{\n    gl_Position =  position;\n    textureCoordinate =  inputTextureCoordinate.xy;\n    textureCoordinate2 = inputTextureCoordinate2.xy;\n}", str);
        this.a = b;
        this.i = GLES20.glGetAttribLocation(b, "position");
        this.j = GLES20.glGetAttribLocation(this.a, "inputTextureCoordinate");
        this.k = GLES20.glGetAttribLocation(this.a, "inputTextureCoordinate2");
        this.m = GLES20.glGetUniformLocation(this.a, "inputImageTexture2");
        this.f371c = e.c(n);
        if (z3) {
            c2 = c(z2 ? s : r, true, false);
        } else {
            c2 = c(z2 ? p : q, false, true);
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(c2.length << 2);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        this.f372d = asFloatBuffer;
        asFloatBuffer.put(c2);
        this.f372d.position(0);
        float[] fArr = o;
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(32);
        allocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer2 = allocateDirect2.asFloatBuffer();
        asFloatBuffer2.put(fArr);
        asFloatBuffer2.position(0);
        this.f373e = asFloatBuffer2;
        this.f374f = 2;
        this.g = 2 << 2;
        this.h = 8;
    }

    public static float a(float f2) {
        return f2 == 0.0f ? 1.0f : 0.0f;
    }

    public static float[] c(float[] fArr, boolean z, boolean z2) {
        if (z) {
            fArr = new float[]{a(fArr[0]), fArr[1], a(fArr[2]), fArr[3], a(fArr[4]), fArr[5], a(fArr[6]), fArr[7]};
        }
        return z2 ? new float[]{fArr[0], a(fArr[1]), fArr[2], a(fArr[3]), fArr[4], a(fArr[5]), fArr[6], a(fArr[7])} : fArr;
    }

    public final void b() {
        GLES20.glDeleteProgram(this.a);
        this.a = -1;
    }
}
