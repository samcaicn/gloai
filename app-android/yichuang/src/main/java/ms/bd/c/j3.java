package ms.bd.c;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class j3 {
    private static String a;
    private static final String b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static final class a {
        private EGLDisplay a;
        private EGLContext b;

        public a(EGLContext eGLContext, int i) {
            EGLConfig a;
            EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
            this.a = eGLDisplay;
            this.b = EGL14.EGL_NO_CONTEXT;
            if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                throw new RuntimeException((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "be792b", new byte[]{86, 64, 104, 13, 12, 121, 115, 65, 103, 109, 106, 39, 87, 72, 25, 53, 116, 84}), String.class, "com.byted.broadcast.lite"));
            }
            EGLContext eGLContext2 = EGL14.EGL_NO_CONTEXT;
            EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
            this.a = eglGetDisplay;
            if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                throw new RuntimeException((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "5249bb", new byte[]{49, 62, 70, 79, 81, 112, 118, 7, 106, 41, 35, 53, 83, 13, 120, 82, 26, 66, 49, 41, 32, 57, 84, 93, 81, 116, 47}), String.class, "com.byted.broadcast.lite"));
            }
            int[] iArr = new int[2];
            if (!EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1)) {
                this.a = null;
                throw new RuntimeException((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "d4bed7", new byte[]{96, 56, 16, 19, 87, 37, 39, 1, 60, 117, 124, 56, 24, 5, 82, 33, 107, 28, 41, 48, 53, 19, 54, 61, 10, 116}), String.class, "com.byted.broadcast.lite"));
            }
            if ((i & 2) != 0 && (a = a(i, 3)) != null) {
                EGLContext eglCreateContext = EGL14.eglCreateContext(this.a, a, eGLContext2, new int[]{12440, 3, 12344}, 0);
                if (EGL14.eglGetError() == 12288) {
                    this.b = eglCreateContext;
                }
            }
            if (this.b == EGL14.EGL_NO_CONTEXT) {
                EGLConfig a2 = a(i, 2);
                if (a2 == null) {
                    throw new RuntimeException((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "718c79", new byte[]{19, 61, 74, 21, 4, 43, 116, 4, 102, 115, 32, 58, 69, 19, 72, 47, 116, 3, 124, 58, 50, 50, 73, 27, 13, 110, 17, 55, 69, 16, 41, 61, 77, 30, 15}), String.class, "com.byted.broadcast.lite"));
                }
                EGLContext eglCreateContext2 = EGL14.eglCreateContext(this.a, a2, eGLContext2, new int[]{12440, 2, 12344}, 0);
                a((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "7bfafe", new byte[]{35, 103, 25, 54, 75, 119, 53, 87, 50, 18, 41, 110, 1, 16, 65, 102}), String.class, "com.byted.broadcast.lite"));
                this.b = eglCreateContext2;
            }
            EGL14.eglQueryContext(this.a, this.b, 12440, new int[1], 0);
        }

        private EGLConfig a(int i, int i2) {
            int[] iArr = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, i2 >= 3 ? 68 : 4, 12344, 0, 12344};
            if ((i & 1) != 0) {
                iArr[10] = 12610;
                iArr[11] = 1;
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (EGL14.eglChooseConfig(this.a, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                return eGLConfigArr[0];
            }
            return null;
        }

        private void a(String str) {
            int eglGetError = EGL14.eglGetError();
            if (eglGetError == 12288) {
                return;
            }
            throw new RuntimeException(str + ((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "7e7229", new byte[]{124, 39, 97, 97, 33, 110, 49, 86, 116, 109, 52, 61, 4, 22, 21}), String.class, "com.byted.broadcast.lite")) + Integer.toHexString(eglGetError));
        }

        public void a() {
            EGLDisplay eGLDisplay = this.a;
            if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                EGL14.eglDestroyContext(eGLDisplay, this.b);
                EGL14.eglReleaseThread();
                EGL14.eglTerminate(this.a);
            }
            this.a = EGL14.EGL_NO_DISPLAY;
            this.b = EGL14.EGL_NO_CONTEXT;
        }

        public void a(EGLSurface eGLSurface) {
            if (!EGL14.eglMakeCurrent(this.a, eGLSurface, eGLSurface, this.b)) {
                throw new RuntimeException((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "44e3c1", new byte[]{32, 49, 26, 106, 93, 45, 50, 54, 33, 113, 55, 51, 24, 83, 28, 32, 54, 28, 56, 102, 33}), String.class, "com.byted.broadcast.lite"));
            }
        }

        public void finalize() throws Throwable {
            try {
                if (this.a != EGL14.EGL_NO_DISPLAY) {
                    a();
                }
            } finally {
                super.finalize();
            }
        }
    }

    static {
        b = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "ad3b66", new byte[]{49, 99, 82, 4, 72}), String.class, "com.byted.broadcast.lite");
    }

    public static String a() {
        String str = a;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        try {
            a aVar = new a(null, 2);
            aVar.a(EGL14.EGL_NO_SURFACE);
            sb.append(GLES20.glGetString(7936));
            sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "063743", new byte[]{61}), String.class, "com.byted.broadcast.lite"));
            sb.append(GLES20.glGetString(7937));
            sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "e5b4d5", new byte[]{104}), String.class, "com.byted.broadcast.lite"));
            sb.append(GLES20.glGetString(7938));
            a = sb.toString();
            aVar.a();
        } catch (Exception unused) {
            a = b;
        }
        return a;
    }
}
