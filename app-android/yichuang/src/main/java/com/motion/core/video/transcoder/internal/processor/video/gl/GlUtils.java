package com.motion.core.video.transcoder.internal.processor.video.gl;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.util.Log;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class GlUtils {
    private static final int PIC_QUALITY = 100;
    private static final int RGBA_CHANNEL_COUNT = 4;
    private static final String TAG = "GlUtils";

    public static int createProgram(int vertexShader, int fragmentShader) {
        int program = GLES20.glCreateProgram();
        checkGlError("glCreateProgram");
        if (program == 0) {
            Log.e(TAG, "Could not create glProgram");
        }
        GLES20.glAttachShader(program, vertexShader);
        checkGlError("glAttachShader");
        GLES20.glAttachShader(program, fragmentShader);
        checkGlError("glAttachShader");
        GLES20.glLinkProgram(program);
        int[] linkStatus = new int[1];
        GLES20.glGetProgramiv(program, 35714, linkStatus, 0);
        if (linkStatus[0] != 1) {
            Log.e(TAG, "Could not link glProgram: ");
            Log.e(TAG, GLES20.glGetProgramInfoLog(program));
            GLES20.glDeleteProgram(program);
            return 0;
        }
        return program;
    }

    public static int loadShader(int shaderType, String source) {
        int shader = GLES20.glCreateShader(shaderType);
        checkGlError("glCreateShader type=" + shaderType);
        GLES20.glShaderSource(shader, source);
        GLES20.glCompileShader(shader);
        int[] compiled = new int[1];
        GLES20.glGetShaderiv(shader, 35713, compiled, 0);
        if (compiled[0] == 0) {
            Log.e(TAG, "Could not compile shader " + shaderType + ":");
            Log.e(TAG, " " + GLES20.glGetShaderInfoLog(shader));
            GLES20.glDeleteShader(shader);
            return 0;
        }
        return shader;
    }

    public static void dumpFrame(String path, int width, int height) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(path);
            try {
                createArgb8888BitmapFromFocusedGlFramebuffer(width, height).compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.close();
            } finally {
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static Bitmap createArgb8888BitmapFromFocusedGlFramebuffer(int width, int height) {
        return createBitmapFromFocusedGlFrameBuffer(width, height, 4, 5121, Bitmap.Config.ARGB_8888);
    }

    private static Bitmap createBitmapFromFocusedGlFrameBuffer(int width, int height, int pixelSize, int glReadPixelsFormat, Bitmap.Config bitmapConfig) {
        ByteBuffer pixelBuffer = ByteBuffer.allocateDirect(width * height * pixelSize);
        GLES20.glReadPixels(0, 0, width, height, 6408, glReadPixelsFormat, pixelBuffer);
        checkGlError("glReadPixels");
        Bitmap bitmap = Bitmap.createBitmap(width, height, bitmapConfig);
        bitmap.copyPixelsFromBuffer(pixelBuffer);
        return flipBitmapVertically(bitmap);
    }

    private static Bitmap flipBitmapVertically(Bitmap bitmap) {
        boolean wasPremultiplied = bitmap.isPremultiplied();
        if (!wasPremultiplied) {
            bitmap.setPremultiplied(true);
        }
        Matrix flip = new Matrix();
        flip.postScale(1.0f, -1.0f);
        Bitmap flippedBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), flip, true);
        flippedBitmap.setPremultiplied(wasPremultiplied);
        return flippedBitmap;
    }

    public static void checkGlError(String message) {
        int error = GLES20.glGetError();
        if (error != 0) {
            Log.e(TAG, message + ": glError " + Integer.toHexString(error));
            throw new RuntimeException(message + ": glError " + Integer.toHexString(error));
        }
    }

    public static void checkEglError(String message) {
        int error = EGL14.eglGetError();
        if (error != 12288) {
            throw new RuntimeException(message + ": EGL error: 0x" + Integer.toHexString(error));
        }
    }

    public static int createFboForTexture(int texId) {
        int[] fboId = new int[1];
        GLES20.glGenFramebuffers(1, fboId, 0);
        checkGlError("glGenFramebuffers");
        GLES20.glBindFramebuffer(36160, fboId[0]);
        checkGlError("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, texId, 0);
        checkGlError("glFramebufferTexture2D");
        return fboId[0];
    }

    public static void deleteTexture(int textureId) {
        GLES20.glDeleteTextures(1, new int[]{textureId}, 0);
        checkGlError("glDeleteTextures");
    }

    public static void blitFrameBuffer(int readFboId, GlRect readRect, int drawFboId, GlRect drawRect) {
        int[] boundFramebuffer = new int[1];
        GLES20.glGetIntegerv(36006, boundFramebuffer, 0);
        checkGlError("get GL_FRAMEBUFFER_BINDING");
        GLES30.glBindFramebuffer(36008, readFboId);
        checkGlError("glBindFramebuffer");
        GLES30.glBindFramebuffer(36009, drawFboId);
        checkGlError("glBindFramebuffer");
        GLES30.glBlitFramebuffer(readRect.left, readRect.bottom, readRect.right, readRect.top, drawRect.left, drawRect.bottom, drawRect.right, drawRect.top, 16384, 9729);
        checkGlError("glBlitFramebuffer");
        GLES20.glBindFramebuffer(36160, boundFramebuffer[0]);
        checkGlError("glBindFramebuffer");
    }

    public static int createOESTexture() {
        int[] textures = new int[1];
        GLES20.glGenTextures(1, textures, 0);
        int textureID = textures[0];
        GLES20.glBindTexture(36197, textureID);
        checkGlError("glBindTexture textureID");
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        checkGlError("glTexParameter");
        return textureID;
    }

    public static int createRGBA10102Texture(int width, int height) {
        int[] textures = new int[1];
        GLES20.glGenTextures(1, textures, 0);
        int textureID = textures[0];
        GLES20.glBindTexture(3553, textureID);
        checkGlError("glBindTexture textureID");
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        checkGlError("glTexParameter");
        GLES20.glTexImage2D(3553, 0, 32857, width, height, 0, 6408, 33640, null);
        checkGlError("glTexImage2D");
        return textureID;
    }

    public static int createRGBA8888Texture(int width, int height) {
        int[] textures = new int[1];
        GLES20.glGenTextures(1, textures, 0);
        int textureID = textures[0];
        GLES20.glBindTexture(3553, textureID);
        checkGlError("glBindTexture textureID");
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        checkGlError("glTexParameter");
        GLES20.glTexImage2D(3553, 0, 32856, width, height, 0, 6408, 5121, null);
        checkGlError("glTexImage2D");
        return textureID;
    }
}
