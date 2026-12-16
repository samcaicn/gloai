package f.a.c;

import android.opengl.GLES20;
import java.nio.Buffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a7 extends GLES20 {
    public static int a() {
        return GLES20.glCheckFramebufferStatus(36160);
    }

    public static int b(int i, String str) {
        return GLES20.glGetAttribLocation(i, str);
    }

    public static void c(int i) {
        GLES20.glUseProgram(i);
    }

    public static void d(int i, float f2) {
        GLES20.glTexParameterf(3553, i, f2);
    }

    public static void e(int i, int i2) {
        GLES20.glBindTexture(i, i2);
    }

    public static void f(int i, int i2, int i3, int i4, Buffer buffer) {
        GLES20.glTexImage2D(3553, 0, i, i2, i3, 0, i4, 5121, buffer);
    }

    public static void g(int i, int[] iArr) {
        GLES20.glDeleteTextures(i, iArr, 0);
    }

    public static void h(int[] iArr) {
        GLES20.glGenFramebuffers(1, iArr, 0);
    }

    public static void i() {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public static void j(int i) {
        GLES20.glActiveTexture(i);
    }

    public static void k(int i, float f2) {
        GLES20.glUniform1f(i, f2);
    }

    public static void l(int i, int i2) {
        GLES20.glTexParameteri(3553, i, i2);
    }

    public static void m(int i, int[] iArr) {
        GLES20.glGenTextures(i, iArr, 0);
    }

    public static void n() {
        GLES20.glDrawArrays(5, 0, 4);
    }

    public static void o(int i) {
        GLES20.glDisableVertexAttribArray(i);
    }

    public static void p(int i, int i2) {
        GLES20.glUniform1i(i, i2);
    }

    public static void q(int i) {
        GLES20.glBindFramebuffer(36160, i);
    }

    public static void r(int i) {
        GLES20.glClear(i);
    }

    public static void s(int i) {
        GLES20.glEnableVertexAttribArray(i);
    }

    public static void t(int i) {
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
    }
}
