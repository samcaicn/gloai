package com.lansosdk.svga;

import android.content.Context;
import glide.q_.b.j.f.c_;
import java.io.File;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import l.m.b.f;
import l.m.b.i;

/* compiled from: SVGACache.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class SVGACache {
    public static final SVGACache c = new SVGACache();
    public static Type a = Type.DEFAULT;
    public static String b = "/";

    /* compiled from: SVGACache.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public enum Type {
        DEFAULT,
        FILE
    }

    public final File a(String str) {
        glide.f(str, "audio");
        return new File(f() + str + ".mp3");
    }

    public final File b(String str) {
        glide.f(str, "cacheKey");
        return new File(f() + str + '/');
    }

    public final String c(String str) {
        glide.f(str, "str");
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        Charset forName = Charset.forName("UTF-8");
        glide.b(forName, "Charset.forName(charsetName)");
        byte[] bytes = str.getBytes(forName);
        glide.b(bytes, "(this as java.lang.String).getBytes(charset)");
        messageDigest.update(bytes);
        String str2 = "";
        for (byte b2 : messageDigest.digest()) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            i iVar = i.a;
            String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b2)}, 1));
            glide.b(format, "java.lang.String.format(format, *args)");
            sb.append(format);
            str2 = sb.toString();
        }
        return str2;
    }

    public final File d(String str) {
        glide.f(str, "cacheKey");
        return new File(f() + str + ".svga");
    }

    public final void e(String str) {
        File[] listFiles;
        glide.f(str, "path");
        try {
            File file = new File(str);
            if (!file.exists()) {
                file = null;
            }
            if (file == null || (listFiles = file.listFiles()) == null) {
                return;
            }
            for (File file2 : listFiles) {
                if (file2.exists()) {
                    glide.b(file2, "file");
                    if (file2.isDirectory()) {
                        SVGACache sVGACache = c;
                        String absolutePath = file2.getAbsolutePath();
                        glide.b(absolutePath, "file.absolutePath");
                        sVGACache.e(absolutePath);
                    }
                    file2.delete();
                }
            }
        } catch (Exception e) {
            c.a.c("SVGACache", "Clear svga cache path: " + str + " fail", e);
        }
    }

    public final String f() {
        if (!glide.a(b, "/")) {
            File file = new File(b);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return b;
    }

    public final boolean g() {
        return a == Type.DEFAULT;
    }

    public final boolean h() {
        return (glide.a("/", f()) ^ true) && new File(f()).exists();
    }

    public final void i(Context context) {
        j(context, Type.DEFAULT);
    }

    public final void j(Context context, Type type) {
        glide.f(type, "type");
        if (h() || context == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        File externalFilesDir = context.getExternalFilesDir(null);
        sb.append(externalFilesDir != null ? externalFilesDir.getAbsolutePath() : null);
        sb.append("/svga/");
        b = sb.toString();
        File file = new File(f());
        File file2 = file.exists() ^ true ? file : null;
        if (file2 != null) {
            file2.mkdirs();
        }
        a = type;
    }
}
