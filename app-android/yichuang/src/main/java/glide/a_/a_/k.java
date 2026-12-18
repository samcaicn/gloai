package glide.a_.a_;

import android.opengl.GLES11Ext;
import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class k {

    /* renamed from: g, reason: collision with root package name */
    public static float[] f74979g = {1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f};

    /* renamed from: h, reason: collision with root package name */
    public static float[] f74980h = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    /* renamed from: i, reason: collision with root package name */
    public static float[] f74981i = {1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f};

    /* renamed from: j, reason: collision with root package name */
    public static float[] f74982j = {0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f};

    /* renamed from: k, reason: collision with root package name */
    public static float[] f74983k = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    public FloatBuffer f74984a;

    /* renamed from: b, reason: collision with root package name */
    public FloatBuffer f74985b;

    /* renamed from: c, reason: collision with root package name */
    public int f74986c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f74987d;

    /* renamed from: e, reason: collision with root package name */
    public int f74988e;

    /* renamed from: f, reason: collision with root package name */
    public int f74989f;

    public k(boolean z, boolean z2) {
        float[] e2;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        this.f74984a = asFloatBuffer;
        asFloatBuffer.put(f74983k);
        this.f74984a.position(0);
        if (z) {
            e2 = e(z2 ? f74982j : f74981i, true, false);
        } else {
            e2 = e(z2 ? f74979g : f74980h, false, true);
        }
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(e2.length << 2);
        allocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer2 = allocateDirect2.asFloatBuffer();
        this.f74985b = asFloatBuffer2;
        asFloatBuffer2.put(e2);
        this.f74985b.position(0);
    }

    public static float a(float f2) {
        return f2 == 0.0f ? 1.0f : 0.0f;
    }

    public static float[] e(float[] fArr, boolean z, boolean z2) {
        if (z) {
            fArr = new float[]{a(fArr[0]), fArr[1], a(fArr[2]), fArr[3], a(fArr[4]), fArr[5], a(fArr[6]), fArr[7]};
        }
        return z2 ? new float[]{fArr[0], a(fArr[1]), fArr[2], a(fArr[3]), fArr[4], a(fArr[5]), fArr[6], a(fArr[7])} : fArr;
    }

    public final int b(boolean z) {
        String str;
        if (z) {
            this.f74989f = GLES11Ext.GL_TEXTURE_EXTERNAL_OES;
            str = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;uniform samplerExternalOES inputImageTexture;\nvarying vec2 textureCoordinate;\nvoid main() {\n    gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}\n";
        } else {
            this.f74989f = 3553;
            str = "precision mediump float;uniform sampler2D inputImageTexture;\nvarying vec2 textureCoordinate;\nvoid main() {\n    gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}\n";
        }
        int b2 = e.b("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\nvarying vec2 textureCoordinate;\nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", str);
        this.f74986c = b2;
        this.f74987d = GLES20.glGetAttribLocation(b2, "position");
        this.f74988e = GLES20.glGetAttribLocation(this.f74986c, "inputTextureCoordinate");
        return this.f74986c;
    }

    public final void c() {
        int i2 = this.f74986c;
        if (i2 != -1) {
            GLES20.glDeleteProgram(i2);
            this.f74986c = -1;
        }
    }

    public final void d(int i2) {
        int i3 = this.f74986c;
        if (i3 == -1) {
            return;
        }
        GLES20.glUseProgram(i3);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.f74989f, i2);
        GLES20.glEnableVertexAttribArray(this.f74987d);
        GLES20.glVertexAttribPointer(this.f74987d, 2, 5126, false, 8, (Buffer) this.f74984a);
        GLES20.glEnableVertexAttribArray(this.f74988e);
        GLES20.glVertexAttribPointer(this.f74988e, 2, 5126, false, 8, (Buffer) this.f74985b);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.f74987d);
        GLES20.glDisableVertexAttribArray(this.f74988e);
        GLES20.glBindTexture(this.f74989f, 0);
        GLES20.glUseProgram(0);
    }
}
