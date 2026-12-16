package f.r.a.c;

import android.content.Context;
import android.opengl.GLES20;
import android.util.Log;
import com.luxin.yichuang.R;
import com.luxin.yichuang.camera.MagicFilterType;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.LinkedList;

/* compiled from: GPUImageFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public boolean a;
    public Context b;
    public final LinkedList<Runnable> c;
    public final int d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public int f349f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public FloatBuffer o;
    public FloatBuffer p;
    public int[] q;
    public int[] r;
    public float[] s;
    public int[] t;
    public int[] u;
    public IntBuffer v;

    public a(MagicFilterType magicFilterType) {
        this(magicFilterType, R.raw.vertex, R.raw.fragment);
    }

    public static int g(String str, String str2) {
        int[] iArr = new int[1];
        int i = i(str, 35633);
        if (i == 0) {
            Log.d("Load Program", "Vertex Shader Failed");
            return 0;
        }
        int i2 = i(str2, 35632);
        if (i2 == 0) {
            Log.d("Load Program", "Fragment Shader Failed");
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(glCreateProgram, i);
        GLES20.glAttachShader(glCreateProgram, i2);
        GLES20.glLinkProgram(glCreateProgram);
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] <= 0) {
            Log.d("Load Program", "Linking Failed");
            return 0;
        }
        GLES20.glDeleteShader(i);
        GLES20.glDeleteShader(i2);
        return glCreateProgram;
    }

    public static int i(String str, int i) {
        int[] iArr = new int[1];
        int glCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        Log.e("Load Shader Failed", "Compilation\n" + GLES20.glGetShaderInfoLog(glCreateShader));
        return 0;
    }

    public static String q(Context context, int i) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().openRawResource(i)));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                    sb.append('\n');
                } else {
                    return sb.toString();
                }
            } catch (IOException unused) {
                return null;
            }
        }
    }

    public final void a() {
        int[] iArr = this.u;
        if (iArr != null) {
            GLES20.glDeleteTextures(1, iArr, 0);
            this.u = null;
        }
        int[] iArr2 = this.t;
        if (iArr2 != null) {
            GLES20.glDeleteFramebuffers(1, iArr2, 0);
            this.t = null;
        }
    }

    public Context b() {
        return this.b;
    }

    public IntBuffer c() {
        return this.v;
    }

    public void d(Context context) {
        this.b = context;
        n();
        o();
    }

    public final void e(int i, int i2) {
        if (this.t != null && (this.k != i || this.l != i2)) {
            a();
        }
        this.t = new int[1];
        this.u = new int[1];
        this.v = IntBuffer.allocate(i * i2);
        GLES20.glGenFramebuffers(1, this.t, 0);
        GLES20.glGenTextures(1, this.u, 0);
        GLES20.glBindTexture(3553, this.u[0]);
        GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glBindFramebuffer(36160, this.t[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.u[0], 0);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public final void f() {
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.o = asFloatBuffer;
        asFloatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}).position(0);
        FloatBuffer asFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.p = asFloatBuffer2;
        asFloatBuffer2.put(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f}).position(0);
        int[] iArr = new int[1];
        this.q = iArr;
        this.r = new int[1];
        GLES20.glGenBuffers(1, iArr, 0);
        GLES20.glBindBuffer(34962, this.q[0]);
        GLES20.glBufferData(34962, this.o.capacity() * 4, this.o, 35044);
        GLES20.glGenBuffers(1, this.r, 0);
        GLES20.glBindBuffer(34962, this.r[0]);
        GLES20.glBufferData(34962, this.p.capacity() * 4, this.p, 35044);
    }

    public final void h() {
        int g = g(q(b(), this.d), q(b(), this.e));
        this.f349f = g;
        this.g = GLES20.glGetAttribLocation(g, "position");
        this.i = GLES20.glGetAttribLocation(this.f349f, "inputTextureCoordinate");
        this.j = GLES20.glGetUniformLocation(this.f349f, "textureTransform");
        this.h = GLES20.glGetUniformLocation(this.f349f, "inputImageTexture");
    }

    public void j(int i, int i2) {
        this.m = i;
        this.n = i2;
    }

    public void k() {
    }

    public void l() {
    }

    public int m(int i) {
        if (!this.a || this.t == null) {
            return -1;
        }
        GLES20.glUseProgram(this.f349f);
        r();
        GLES20.glBindBuffer(34962, this.q[0]);
        GLES20.glEnableVertexAttribArray(this.g);
        GLES20.glVertexAttribPointer(this.g, 2, 5126, false, 8, 0);
        GLES20.glBindBuffer(34962, this.r[0]);
        GLES20.glEnableVertexAttribArray(this.i);
        GLES20.glVertexAttribPointer(this.i, 2, 5126, false, 8, 0);
        GLES20.glUniformMatrix4fv(this.j, 1, false, this.s, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i);
        GLES20.glUniform1i(this.h, 0);
        l();
        GLES20.glViewport(0, 0, this.k, this.l);
        GLES20.glBindFramebuffer(36160, this.t[0]);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glReadPixels(0, 0, this.k, this.l, 6408, 5121, this.v);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, this.m, this.n);
        GLES20.glDrawArrays(5, 0, 4);
        k();
        GLES20.glBindTexture(36197, 0);
        GLES20.glDisableVertexAttribArray(this.g);
        GLES20.glDisableVertexAttribArray(this.i);
        GLES20.glBindBuffer(34962, 0);
        return this.u[0];
    }

    public void n() {
        f();
        h();
    }

    public void o() {
        this.a = true;
    }

    public void p(int i, int i2) {
        this.k = i;
        this.l = i2;
        e(i, i2);
    }

    public final void r() {
        while (!this.c.isEmpty()) {
            this.c.removeFirst().run();
        }
    }

    public void s(float[] fArr) {
        this.s = fArr;
    }

    public a(MagicFilterType magicFilterType, int i, int i2) {
        this.c = new LinkedList<>();
        this.d = i;
        this.e = i2;
    }
}
