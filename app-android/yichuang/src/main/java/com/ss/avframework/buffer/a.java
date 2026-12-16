package com.ss.avframework.buffer;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.os.Build;
import android.util.Log;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.utils.AVLog;
import com.ss.texturerender.TextureRenderKeys;
import io.reactivex.annotations.SchedulerSupport;

/* compiled from: GlTextureFrameBuffer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private int a;
    private int b;
    private final int c;

    /* renamed from: d, reason: collision with root package name */
    private int f443d;

    /* renamed from: e, reason: collision with root package name */
    private int f444e;

    /* renamed from: f, reason: collision with root package name */
    private final C0019a f445f;

    /* compiled from: GlTextureFrameBuffer.java */
    /* renamed from: com.ss.avframework.buffer.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class C0019a {
        public boolean a;
    }

    public a(int i) {
        this(i, null);
    }

    public a(int i, C0019a c0019a) {
        this.f445f = c0019a;
        switch (i) {
            case 6407:
            case 6408:
            case 6409:
                this.c = i;
                f();
                this.f443d = 0;
                this.f444e = 0;
                int[] iArr = new int[1];
                GLES20.glGenFramebuffers(1, iArr, 0);
                this.a = iArr[0];
                return;
            default:
                throw new IllegalArgumentException("Invalid pixel format: " + i);
        }
    }

    private void f() {
        String str;
        try {
            this.b = GlUtil.a(3553);
        } catch (Exception e2) {
            if (e2.getMessage() != null) {
                str = "exception:" + e2.getMessage();
            } else {
                str = "";
            }
            this.b = -1;
            Thread currentThread = Thread.currentThread();
            String name = currentThread != null ? currentThread.getName() : "";
            String str2 = SchedulerSupport.NONE;
            if (Build.VERSION.SDK_INT >= 17) {
                try {
                    EGLContext eglGetCurrentContext = EGL14.eglGetCurrentContext();
                    if (eglGetCurrentContext != null) {
                        str2 = eglGetCurrentContext + " handle " + GLThreadManager.a(eglGetCurrentContext);
                    }
                } catch (Exception e3) {
                    AVLog.h("OpenGL", "some error occurs:" + e3.getCause());
                }
            }
            int i = 0;
            String format = String.format("[thread:%s context info:%s] create texture failed:%s", str2, name, Log.getStackTraceString(new Throwable()));
            AVLog.h("OpenGL", format);
            int glGetError = GLES20.glGetError();
            while (glGetError != 0) {
                str = str + ", error code:" + glGetError;
                glGetError = GLES20.glGetError();
                i++;
                if (i >= 10) {
                    break;
                }
            }
            AVLog.b(6, "OpenGL", format + ", [opengl errors:" + str + "],loopCount:" + i, null);
        }
        if (this.b == -1) {
            this.b = GlUtil.a(3553);
        }
    }

    private void g() {
        int i = this.b;
        if (i > 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            this.b = 0;
        }
    }

    public void a(int i, int i2) {
        if (i == 0 || i2 == 0) {
            throw new IllegalArgumentException("Invalid size: " + i + TextureRenderKeys.KEY_IS_X + i2);
        }
        if (i == this.f443d && i2 == this.f444e) {
            return;
        }
        this.f443d = i;
        this.f444e = i2;
        GlUtil.a();
        C0019a c0019a = this.f445f;
        if (c0019a != null && c0019a.a) {
            g();
            f();
        }
        try {
            b(i, i2);
        } catch (Exception e2) {
            AVLog.a("GLTextureFrameBuffer", "try reSizeTextureInner first time with exception", e2);
            b(i, i2);
        }
        GLES20.glBindFramebuffer(36160, this.a);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.b, 0);
        int glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (glCheckFramebufferStatus != 36053) {
            throw new IllegalStateException("Framebuffer not complete, status: " + glCheckFramebufferStatus);
        }
        GLES20.glBindFramebuffer(36160, 0);
    }

    private void b(int i, int i2) {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.b);
        int i3 = this.c;
        GLES20.glTexImage2D(3553, 0, i3, i, i2, 0, i3, 5121, null);
        GLES20.glBindTexture(3553, 0);
        GlUtil.a("GlTextureFrameBuffer setSize");
    }

    public int a() {
        return this.f443d;
    }

    public int b() {
        return this.f444e;
    }

    public int c() {
        return this.a;
    }

    public int d() {
        return this.b;
    }

    public void e() {
        int i = this.a;
        if (i > 0) {
            GLES20.glBindFramebuffer(36160, i);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, 0, 0);
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glDeleteFramebuffers(1, new int[]{this.a}, 0);
        }
        g();
        this.a = 0;
        this.f443d = 0;
        this.f444e = 0;
    }
}
