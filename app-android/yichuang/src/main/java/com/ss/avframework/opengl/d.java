package com.ss.avframework.opengl;

import android.opengl.GLES20;
import com.ss.avframework.utils.AVLog;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* compiled from: GlShader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    private int a;

    private static int a(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        if (glCreateShader == 0) {
            throw new RuntimeException("glCreateShader() failed. GLES20 error: " + GLES20.glGetError());
        }
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            AVLog.d("GlShader", "Could not compile shader " + i + ":" + GLES20.glGetShaderInfoLog(glCreateShader));
            throw new RuntimeException(GLES20.glGetShaderInfoLog(glCreateShader));
        }
        GlUtil.a("compileShader");
        return glCreateShader;
    }

    public d(String str, String str2) {
        int a = a(35633, str);
        int a2 = a(35632, str2);
        int glCreateProgram = GLES20.glCreateProgram();
        this.a = glCreateProgram;
        if (glCreateProgram == 0) {
            throw new RuntimeException("glCreateProgram() failed. GLES20 error: " + GLES20.glGetError());
        }
        GLES20.glAttachShader(glCreateProgram, a);
        GLES20.glAttachShader(this.a, a2);
        GLES20.glLinkProgram(this.a);
        int[] iArr = {0};
        GLES20.glGetProgramiv(this.a, 35714, iArr, 0);
        if (iArr[0] != 1) {
            AVLog.d("GlShader", "Could not link program: " + GLES20.glGetProgramInfoLog(this.a));
            throw new RuntimeException(GLES20.glGetProgramInfoLog(this.a));
        }
        GLES20.glDeleteShader(a);
        GLES20.glDeleteShader(a2);
        GlUtil.a("Creating GlShader");
    }

    public int a(String str) {
        int i = this.a;
        if (i == -1) {
            throw new RuntimeException("The program has been released");
        }
        int glGetAttribLocation = GLES20.glGetAttribLocation(i, str);
        if (glGetAttribLocation >= 0) {
            return glGetAttribLocation;
        }
        throw new RuntimeException("Could not locate '" + str + "' in program");
    }

    public void a(String str, int i, FloatBuffer floatBuffer) {
        a(str, i, 0, floatBuffer);
    }

    public void a(String str, int i, int i2, FloatBuffer floatBuffer) {
        if (this.a == -1) {
            throw new RuntimeException("The program has been released");
        }
        int a = a(str);
        GLES20.glEnableVertexAttribArray(a);
        GLES20.glVertexAttribPointer(a, i, 5126, false, i2, (Buffer) floatBuffer);
        GlUtil.a("setVertexAttribArray");
    }

    public int b(String str) {
        int i = this.a;
        if (i == -1) {
            throw new RuntimeException("The program has been released");
        }
        int glGetUniformLocation = GLES20.glGetUniformLocation(i, str);
        if (glGetUniformLocation >= 0) {
            return glGetUniformLocation;
        }
        throw new RuntimeException("Could not locate uniform '" + str + "' in program");
    }

    public void a() {
        int i = this.a;
        if (i == -1) {
            throw new RuntimeException("The program has been released");
        }
        GLES20.glUseProgram(i);
        GlUtil.a("glUseProgram");
    }

    public void b() {
        AVLog.b("GlShader", "Deleting shader.");
        int i = this.a;
        if (i != -1) {
            GLES20.glDeleteProgram(i);
            this.a = -1;
        }
    }
}
