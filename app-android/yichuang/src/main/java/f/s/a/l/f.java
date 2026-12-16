package f.s.a.l;

import android.opengl.GLES20;
import java.nio.FloatBuffer;

/* compiled from: RotateGLTexture.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class f {
    public static int a = 0;
    public static int b = 0;
    public static int c = -1;
    public static FloatBuffer d;
    public static FloatBuffer e;

    public static void a() {
        int i = a;
        if (i != 0) {
            GLES20.glDeleteProgram(i);
            a = 0;
        }
        int i2 = b;
        if (i2 != 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i2}, 0);
            b = 0;
        }
        int i3 = c;
        if (i3 > 0) {
            GLES20.glDeleteTextures(1, new int[]{i3}, 0);
            c = -1;
        }
        FloatBuffer floatBuffer = d;
        if (floatBuffer != null) {
            floatBuffer.clear();
            d = null;
        }
        FloatBuffer floatBuffer2 = e;
        if (floatBuffer2 != null) {
            floatBuffer2.clear();
            e = null;
        }
    }
}
