package f.a.c;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class d1 {
    public static final float[] a;

    static {
        float[] fArr = new float[16];
        a = fArr;
        Matrix.setIdentityM(fArr, 0);
    }

    public static int a(int i, String str) {
        int B = i1.B(i);
        GLES20.glShaderSource(B, str);
        i1.A(B);
        int[] iArr = new int[1];
        i1.v(B, iArr);
        if (iArr[0] != 0) {
            return B;
        }
        s.d("Could not compile shader " + i + ":");
        StringBuilder sb = new StringBuilder(" ");
        sb.append(i1.F(B));
        s.d(sb.toString());
        i1.C(B);
        return 0;
    }

    public static int b(Bitmap bitmap, int i, boolean z) {
        int[] iArr = new int[1];
        if (bitmap == null || bitmap.isRecycled()) {
            return i;
        }
        if (i == -1) {
            i1.r(iArr, 0);
            i1.p(3553, iArr[0]);
            i1.e(10240, 9729.0f);
            i1.e(10241, 9729.0f);
            i1.e(10242, 33071.0f);
            i1.e(10243, 33071.0f);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
        } else {
            i1.p(3553, i);
            GLUtils.texSubImage2D(3553, 0, 0, 0, bitmap);
            iArr[0] = i;
        }
        if (z) {
            bitmap.recycle();
        }
        return iArr[0];
    }

    public static int c(String str, String str2) {
        int a2;
        int a3 = a(35633, str);
        if (a3 == 0 || (a2 = a(35632, str2)) == 0) {
            return 0;
        }
        int s = i1.s();
        if (s == 0) {
            s.d("Could not create program");
        }
        i1.f(s, a3);
        i1.f(s, a2);
        GLES20.glLinkProgram(s);
        GLES20.glDeleteShader(a3);
        GLES20.glDeleteShader(a2);
        int[] iArr = new int[1];
        i1.q(s, iArr);
        if (iArr[0] == 1) {
            return s;
        }
        s.d("Could not link program: ");
        s.d(GLES20.glGetProgramInfoLog(s));
        GLES20.glDeleteProgram(s);
        return 0;
    }

    public static int d(Buffer buffer, int i, int i2, int i3) {
        int[] iArr = new int[1];
        if (i3 == -1) {
            i1.r(iArr, 0);
            i1.p(3553, iArr[0]);
            i1.e(10240, 9729.0f);
            i1.e(10241, 9729.0f);
            i1.e(10242, 33071.0f);
            i1.e(10243, 33071.0f);
            i1.g(6408, i, i2, 6408, 5121, buffer);
        } else {
            i1.p(3553, i3);
            i1.h(i, i2, 5121, buffer);
            iArr[0] = i3;
        }
        return iArr[0];
    }

    public static FloatBuffer e(float[] fArr) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length << 2);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(fArr);
        asFloatBuffer.position(0);
        return asFloatBuffer;
    }

    public static void f(int i) {
        if (i != -1) {
            i1.j(1, new int[]{i});
        }
    }

    public static void g(int i) {
        f(i);
    }
}
