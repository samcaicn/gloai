package com.bytedance.android.dy.saas.auth.utils;

import android.util.Base64;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.charset.Charset;
import java.security.Key;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.e.d;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: EncryptUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004J\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¨\u0006\r"}, d2 = {"Lcom/bytedance/android/dy/saas/auth/utils/EncryptUtils;", "", "()V", "decrypt", "", "content", "key", "encrypt", "hashString", "type", "input", "md5Hex", "sha1Hex", "ds_douyin_auth_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.dy.saas.auth.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class EncryptUtils {

    /* renamed from: a, reason: collision with root package name */
    public static final EncryptUtils f2007a = new EncryptUtils();

    private EncryptUtils() {
    }

    public final String a(String str) {
        l.d(str, "input");
        return c("SHA-1", str);
    }

    private final String c(String str, String str2) {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        Charset charset = d.b;
        if (str2 == null) {
            throw new u("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = str2.getBytes(charset);
        l.b(bytes, "(this as java.lang.String).getBytes(charset)");
        byte[] digest = messageDigest.digest(bytes);
        StringBuilder sb = new StringBuilder(digest.length * 2);
        l.b(digest, "bytes");
        for (byte b2 : digest) {
            sb.append("0123456789ABCDEF".charAt((b2 >> 4) & 15));
            sb.append("0123456789ABCDEF".charAt(b2 & 15));
        }
        String sb2 = sb.toString();
        l.b(sb2, "result.toString()");
        return sb2;
    }

    public final String a(String str, String str2) {
        l.d(str, "content");
        l.d(str2, "key");
        Charset forName = Charset.forName("UTF8");
        l.b(forName, "Charset.forName(charsetName)");
        byte[] bytes = str2.getBytes(forName);
        l.b(bytes, "(this as java.lang.String).getBytes(charset)");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        byte[] decode = Base64.decode(str, 2);
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(2, (Key) ZeusTransformUtils.preCheckCast(secretKeySpec, Key.class, "com.byted.broadcast.lite"));
        byte[] doFinal = cipher.doFinal(decode);
        l.b(doFinal, "cipher.doFinal(input)");
        Charset forName2 = Charset.forName("UTF8");
        l.b(forName2, "Charset.forName(charsetName)");
        return new String(doFinal, forName2);
    }

    public final String b(String str, String str2) {
        l.d(str, "content");
        l.d(str2, "key");
        Charset forName = Charset.forName("UTF8");
        l.b(forName, "Charset.forName(charsetName)");
        byte[] bytes = str2.getBytes(forName);
        l.b(bytes, "(this as java.lang.String).getBytes(charset)");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        Charset forName2 = Charset.forName("UTF8");
        l.b(forName2, "Charset.forName(charsetName)");
        byte[] bytes2 = str.getBytes(forName2);
        l.b(bytes2, "(this as java.lang.String).getBytes(charset)");
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(1, (Key) ZeusTransformUtils.preCheckCast(secretKeySpec, Key.class, "com.byted.broadcast.lite"));
        String encodeToString = Base64.encodeToString(cipher.doFinal(bytes2), 2);
        l.b(encodeToString, "Base64.encodeToString(ci…l(input), Base64.NO_WRAP)");
        return encodeToString;
    }
}
