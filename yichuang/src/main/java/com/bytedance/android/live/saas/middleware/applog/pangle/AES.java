package com.bytedance.android.live.saas.middleware.applog.pangle;

import android.text.TextUtils;
import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
class AES {
    private static final String AES_MODE_CBC = "AES/CBC/PKCS5Padding";
    public static final int ENCRYPT_TYPE_CBC = 3;
    private static final String sAlgorithm = "AES";
    private static final String sCharset = "utf-8";
    private static final String sTransformation = "AES/ECB/PKCS5Padding";

    AES() {
    }

    public static String encryptWithCBC(String str, String str2, String str3) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str3.getBytes(), sAlgorithm);
        try {
            Cipher cipher = Cipher.getInstance(AES_MODE_CBC);
            cipher.init(1, secretKeySpec, new IvParameterSpec(str2.getBytes()));
            return Base64.encodeToString(cipher.doFinal(str.getBytes(sCharset)), 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String decryptWithCBC(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] decode = Base64.decode(str, 0);
            SecretKeySpec secretKeySpec = new SecretKeySpec(str3.getBytes(), sAlgorithm);
            Cipher cipher = Cipher.getInstance(AES_MODE_CBC);
            cipher.init(2, secretKeySpec, new IvParameterSpec(str2.getBytes()));
            return new String(cipher.doFinal(decode));
        } catch (Exception unused) {
            return null;
        }
    }
}
