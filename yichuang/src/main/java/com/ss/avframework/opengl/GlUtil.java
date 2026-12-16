package com.ss.avframework.opengl;

import android.opengl.EGL14;
import android.opengl.GLES20;
import android.os.Build;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.JNINamespace;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class GlUtil {
    private static int a = -1;

    public static native int nativeAttachThreadToOpenGl(long j, int i, long j2);

    public static native void nativeDetachThreadToOpenGl();

    public static native boolean nativeIsOpenGlThread();

    private GlUtil() {
    }

    public static void a(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError == 0) {
            return;
        }
        throw new RuntimeException(str + ": GLES20 error: " + glGetError);
    }

    public static void b(String str) {
        if (Build.VERSION.SDK_INT >= 17) {
            int eglGetError = EGL14.eglGetError();
            if (eglGetError != 12288) {
                throw new AndroidRuntimeException("EGL error: " + str + " (code :" + eglGetError + ")");
            }
            if (EGL14.eglGetCurrentDisplay() == EGL14.EGL_NO_DISPLAY) {
                throw new AndroidRuntimeException("Bad EGL display:" + str);
            }
            if (EGL14.eglGetCurrentContext() == EGL14.EGL_NO_CONTEXT) {
                throw new AndroidRuntimeException("Bad EGL context:" + str);
            }
            int glGetError = GLES20.glGetError();
            if (glGetError == 0) {
                return;
            }
            throw new AndroidRuntimeException("GLES error:" + str + " (code :" + glGetError + ")");
        }
    }

    public static void a() {
        boolean z = true;
        String str = "";
        int i = 0;
        while (z) {
            int i2 = i + 1;
            if (i >= 10) {
                break;
            }
            try {
                b("clearAllGLError");
                i = i2;
                z = false;
            } catch (Exception e2) {
                str = str + "|" + e2.getMessage();
                i = i2;
            }
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AVLog.b(6, "GlUtil", "clearAllGLError:" + str, new AndroidRuntimeException("clearAllGLError"));
    }

    public static FloatBuffer a(float[] fArr) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(fArr);
        asFloatBuffer.position(0);
        return asFloatBuffer;
    }

    public static int a(int i) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i2 = iArr[0];
        GLES20.glBindTexture(i, i2);
        GLES20.glTexParameterf(i, 10241, b(9729));
        GLES20.glTexParameterf(i, 10240, b(9729));
        GLES20.glTexParameterf(i, 10242, 33071.0f);
        GLES20.glTexParameterf(i, 10243, 33071.0f);
        GLES20.glPixelStorei(3317, 2);
        a("generateTexture");
        return i2;
    }

    public static int c(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -2025410270:
                if (str.equals("linear_mipmap_linear")) {
                    c = 0;
                    break;
                }
                break;
            case -1580272728:
                if (str.equals("nearest_mipmap_nearest")) {
                    c = 1;
                    break;
                }
                break;
            case -1009299967:
                if (str.equals("linear_mipmap_nearest")) {
                    c = 2;
                    break;
                }
                break;
            case -796902757:
                if (str.equals("nearest_mipmap_linear")) {
                    c = 3;
                    break;
                }
                break;
            case 1825779806:
                if (str.equals("nearest")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 9987;
            case 1:
                return 9984;
            case 2:
                return 9985;
            case 3:
                return 9986;
            case 4:
                return 9728;
            default:
                return 9729;
        }
    }

    public static int b(int i) {
        int i2 = a;
        return (i2 == 9729 || i2 == 9728) ? i2 : i;
    }

    public static boolean b() {
        return nativeAttachThreadToOpenGl(GLThreadManager.k(), 0, 0L) != 0;
    }
}
