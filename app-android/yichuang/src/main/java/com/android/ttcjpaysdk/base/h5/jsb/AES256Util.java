package com.android.ttcjpaysdk.base.h5.jsb;

import android.util.Base64;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.charset.Charset;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.c.h;
import kotlin.e.d;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.u;

/* compiled from: JSBMediaUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0004H\u0002J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R#\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/jsb/AES256Util;", "", "()V", AES256Util.AES, "", "CIPHER_ALGORITHM", "DEFAULT_SECRET_KEY", "", "kotlin.jvm.PlatformType", "getDEFAULT_SECRET_KEY", "()[B", "DEFAULT_SECRET_KEY$delegate", "Lkotlin/Lazy;", "KEY_VI", "Ljavax/crypto/spec/IvParameterSpec;", "getKEY_VI", "()Ljavax/crypto/spec/IvParameterSpec;", "KEY_VI$delegate", "decode", "key", "content", "encode", "base-h5_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AES256Util {
    private static final String AES = "AES";
    private static final String CIPHER_ALGORITHM = "AES/CBC/PKCS5Padding";
    static final /* synthetic */ h[] $$delegatedProperties = {(h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(AES256Util.class), "DEFAULT_SECRET_KEY", "getDEFAULT_SECRET_KEY()[B")), h.class, "com.byted.broadcast.lite"), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(AES256Util.class), "KEY_VI", "getKEY_VI()Ljavax/crypto/spec/IvParameterSpec;")), h.class, "com.byted.broadcast.lite")};
    public static final AES256Util INSTANCE = new AES256Util();
    private static final g DEFAULT_SECRET_KEY$delegate = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(AES256Util$DEFAULT_SECRET_KEY$2.INSTANCE, Function0.class, "com.byted.broadcast.lite"));
    private static final g KEY_VI$delegate = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(AES256Util$KEY_VI$2.INSTANCE, Function0.class, "com.byted.broadcast.lite"));

    private final byte[] getDEFAULT_SECRET_KEY() {
        g gVar = DEFAULT_SECRET_KEY$delegate;
        h hVar = $$delegatedProperties[0];
        return (byte[]) gVar.a();
    }

    private final IvParameterSpec getKEY_VI() {
        g gVar = KEY_VI$delegate;
        h hVar = $$delegatedProperties[1];
        return (IvParameterSpec) ZeusTransformUtils.preCheckCast(gVar.a(), IvParameterSpec.class, "com.byted.broadcast.lite");
    }

    private AES256Util() {
    }

    public final String encode(String content) {
        l.d(content, "content");
        byte[] default_secret_key = getDEFAULT_SECRET_KEY();
        l.b(default_secret_key, "DEFAULT_SECRET_KEY");
        return encode(default_secret_key, content);
    }

    private final String encode(byte[] key, String content) {
        try {
            SecretKey secretKey = (SecretKey) ZeusTransformUtils.preCheckCast(new SecretKeySpec(key, AES), SecretKey.class, "com.byted.broadcast.lite");
            Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM);
            cipher.init(1, (Key) ZeusTransformUtils.preCheckCast(secretKey, Key.class, "com.byted.broadcast.lite"), (AlgorithmParameterSpec) ZeusTransformUtils.preCheckCast(getKEY_VI(), AlgorithmParameterSpec.class, "com.byted.broadcast.lite"));
            Charset charset = d.b;
            if (content == null) {
                throw new u("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = content.getBytes(charset);
            l.b(bytes, "(this as java.lang.String).getBytes(charset)");
            return Base64.encodeToString(cipher.doFinal(bytes), 2);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final String decode(String content) {
        byte[] default_secret_key = getDEFAULT_SECRET_KEY();
        l.b(default_secret_key, "DEFAULT_SECRET_KEY");
        return decode(default_secret_key, content);
    }

    private final String decode(byte[] key, String content) {
        try {
            SecretKey secretKey = (SecretKey) ZeusTransformUtils.preCheckCast(new SecretKeySpec(key, AES), SecretKey.class, "com.byted.broadcast.lite");
            Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM);
            cipher.init(2, (Key) ZeusTransformUtils.preCheckCast(secretKey, Key.class, "com.byted.broadcast.lite"), (AlgorithmParameterSpec) ZeusTransformUtils.preCheckCast(getKEY_VI(), AlgorithmParameterSpec.class, "com.byted.broadcast.lite"));
            byte[] doFinal = cipher.doFinal(Base64.decode(content, 2));
            l.b(doFinal, "byteDecode");
            return new String(doFinal, d.b);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
