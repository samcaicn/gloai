package f.s.a.l;

import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* compiled from: NveTextureHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class e {
    public int[] a;
    public FloatBuffer b;
    public FloatBuffer c;
    public int d;
    public int e;

    /* compiled from: NveTextureHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public static final e a = new e();
    }

    public static e d() {
        return b.a;
    }

    public int a(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        if (this.d <= 0) {
            this.d = f.s.a.l.a.f();
            float[] fArr = f.s.a.l.a.a;
            FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.c = asFloatBuffer;
            asFloatBuffer.put(fArr).position(0);
            float[] fArr2 = f.s.a.l.a.b;
            FloatBuffer asFloatBuffer2 = ByteBuffer.allocateDirect(fArr2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.b = asFloatBuffer2;
            asFloatBuffer2.clear();
            this.b.put(fArr2).position(0);
        }
        if (this.d < 0) {
            return -1;
        }
        float[] d = f.s.a.l.a.d(i4, z, z2);
        this.b.clear();
        this.b.put(d).position(0);
        f.s.a.l.a.b("preProcess");
        GLES20.glUseProgram(this.d);
        f.s.a.l.a.b("glUseProgram");
        if (this.e <= 0) {
            int b2 = b(i2, i3);
            this.e = b2;
            f.s.a.l.a.a(b2, this.a[0], i2, i3);
        }
        GLES20.glBindTexture(3553, this.e);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glBindFramebuffer(36160, this.a[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.e, 0);
        this.c.position(0);
        int glGetAttribLocation = GLES20.glGetAttribLocation(this.d, "position");
        GLES20.glVertexAttribPointer(glGetAttribLocation, 2, 5126, false, 0, (Buffer) this.c);
        GLES20.glEnableVertexAttribArray(glGetAttribLocation);
        f.s.a.l.a.b("glEnableVertexAttributeArray");
        this.b.clear();
        int glGetAttribLocation2 = GLES20.glGetAttribLocation(this.d, "inputTextureCoordinate");
        GLES20.glVertexAttribPointer(glGetAttribLocation2, 2, 5126, false, 0, (Buffer) this.b);
        GLES20.glEnableVertexAttribArray(glGetAttribLocation2);
        f.s.a.l.a.b("glEnableVertexAttributeArray");
        if (i != -1) {
            GLES20.glBindTexture(36197, i);
            int glGetUniformLocation = GLES20.glGetUniformLocation(this.d, "inputImageTexture");
            GLES20.glActiveTexture(33984);
            GLES20.glUniform1i(glGetUniformLocation, 0);
            f.s.a.l.a.b("glBindTexture");
        }
        GLES20.glActiveTexture(33984);
        GLES20.glViewport(0, 0, i2, i3);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(glGetAttribLocation);
        GLES20.glDisableVertexAttribArray(glGetAttribLocation2);
        GLES20.glBindTexture(36197, 0);
        f.s.a.l.a.b("glBindTexture");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glUseProgram(0);
        return this.e;
    }

    public int b(int i, int i2) {
        GLES20.glActiveTexture(33984);
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i3 = iArr[0];
        GLES20.glBindTexture(3553, i3);
        if (this.a == null) {
            int[] iArr2 = new int[1];
            this.a = iArr2;
            GLES20.glGenFramebuffers(1, iArr2, 0);
        }
        GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
        f.s.a.l.a.a(i3, this.a[0], i, i2);
        return i3;
    }

    public void c(int i) {
        if (i <= 0) {
            return;
        }
        GLES20.glDeleteTextures(1, new int[]{i}, 0);
    }

    public void e() {
        int[] iArr = this.a;
        if (iArr != null) {
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.a = null;
        }
        int i = this.d;
        if (i > 0) {
            GLES20.glDeleteProgram(i);
        }
        this.d = -1;
        this.e = -1;
        f.a();
    }

    public e() {
        this.a = null;
        this.d = -1;
        this.e = -1;
    }
}
