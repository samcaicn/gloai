package glide.a_.c_;

import android.opengl.GLES20;
import java.nio.Buffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class i1 extends GLES20 {
    public static void A(int i2) {
        GLES20.glCompileShader(i2);
    }

    public static int B(int i2) {
        return GLES20.glCreateShader(i2);
    }

    public static void C(int i2) {
        GLES20.glDeleteShader(i2);
    }

    public static void D(int i2) {
        GLES20.glEnableVertexAttribArray(i2);
    }

    public static void E(int i2) {
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i2, 0);
    }

    public static String F(int i2) {
        return GLES20.glGetShaderInfoLog(i2);
    }

    public static int a() {
        return GLES20.glCheckFramebufferStatus(36160);
    }

    public static int b(int i2, String str) {
        return GLES20.glGetAttribLocation(i2, str);
    }

    public static void c(float f2) {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, f2);
    }

    public static void d(int i2) {
        GLES20.glUseProgram(i2);
    }

    public static void e(int i2, float f2) {
        GLES20.glTexParameterf(3553, i2, f2);
    }

    public static void f(int i2, int i3) {
        GLES20.glAttachShader(i2, i3);
    }

    public static void g(int i2, int i3, int i4, int i5, int i6, Buffer buffer) {
        GLES20.glTexImage2D(3553, 0, i2, i3, i4, 0, i5, i6, buffer);
    }

    public static void h(int i2, int i3, int i4, Buffer buffer) {
        GLES20.glTexSubImage2D(3553, 0, 0, 0, i2, i3, 6408, i4, buffer);
    }

    public static void i(int i2, float[] fArr) {
        GLES20.glUniform2fv(i2, 1, fArr, 0);
    }

    public static void j(int i2, int[] iArr) {
        GLES20.glDeleteTextures(i2, iArr, 0);
    }

    public static void k(int[] iArr) {
        GLES20.glGenRenderbuffers(1, iArr, 0);
    }

    public static void l(int[] iArr, int i2) {
        GLES20.glGenFramebuffers(1, iArr, i2);
    }

    public static void m() {
        GLES20.glClear(16640);
    }

    public static void n(int i2) {
        GLES20.glActiveTexture(i2);
    }

    public static void o(int i2, float f2) {
        GLES20.glUniform1f(i2, f2);
    }

    public static void p(int i2, int i3) {
        GLES20.glBindTexture(i2, i3);
    }

    public static void q(int i2, int[] iArr) {
        GLES20.glGetProgramiv(i2, GLES20.GL_LINK_STATUS, iArr, 0);
    }

    public static void r(int[] iArr, int i2) {
        GLES20.glGenTextures(1, iArr, i2);
    }

    public static int s() {
        return GLES20.glCreateProgram();
    }

    public static void t(int i2) {
        GLES20.glDisableVertexAttribArray(i2);
    }

    public static void u(int i2, int i3) {
        GLES20.glTexParameteri(3553, i2, i3);
    }

    public static void v(int i2, int[] iArr) {
        GLES20.glGetShaderiv(i2, GLES20.GL_COMPILE_STATUS, iArr, 0);
    }

    public static void w(int i2) {
        GLES20.glBindFramebuffer(36160, i2);
    }

    public static void x(int i2, int i3) {
        GLES20.glUniform1i(i2, i3);
    }

    public static void y(int i2, float[] fArr) {
        GLES20.glUniformMatrix4fv(i2, 1, false, fArr, 0);
    }

    public static int z() {
        return GLES20.glGetError();
    }
}
