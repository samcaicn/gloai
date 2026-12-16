package com.bytedance.android.live.saas.middleware.applog.pangle;

import android.text.TextUtils;
import java.security.SecureRandom;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
class AESUtils {
    AESUtils() {
    }

    public static String encryptWithCBC(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String dynamic32BitKey = getDynamic32BitKey();
        String halfSwapStr = halfSwapStr(dynamic32BitKey, 32);
        String dynamic16BitIV = getDynamic16BitIV();
        String str2 = null;
        if (halfSwapStr != null && dynamic16BitIV != null) {
            str2 = AES.encryptWithCBC(str, dynamic16BitIV, halfSwapStr);
        }
        return 3 + dynamic32BitKey + dynamic16BitIV + str2;
    }

    public static JSONObject encryptBodyWithCBC(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject2;
        }
        try {
            try {
                String encryptWithCBC = encryptWithCBC(jSONObject.toString());
                if (!TextUtils.isEmpty(encryptWithCBC)) {
                    jSONObject2.put("message", encryptWithCBC);
                    jSONObject2.put("cypher", 3);
                } else {
                    jSONObject2.put("message", jSONObject.toString());
                    jSONObject2.put("cypher", 0);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            jSONObject2.put("message", jSONObject.toString());
            jSONObject2.put("cypher", 0);
        }
        return jSONObject2;
    }

    public static String decryptWithCBC(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String halfSwapStr = halfSwapStr(str.substring(1, 33), 32);
        String substring = str.substring(33, 49);
        return (substring == null || halfSwapStr == null) ? str : AES.decryptWithCBC(str.substring(49), substring, halfSwapStr);
    }

    public static String getDynamic32BitKey() {
        String produceRandomStr = produceRandomStr(16);
        if (produceRandomStr == null || produceRandomStr.length() != 32) {
            return null;
        }
        return produceRandomStr;
    }

    public static String halfSwapStr(String str, int i) {
        if (str == null || str.length() != i) {
            return null;
        }
        int i2 = i / 2;
        return str.substring(i2, i) + str.substring(0, i2);
    }

    public static String getDynamic16BitIV() {
        String produceRandomStr = produceRandomStr(8);
        if (produceRandomStr == null || produceRandomStr.length() != 16) {
            return null;
        }
        return produceRandomStr;
    }

    public static String produceRandomStr(int i) {
        try {
            byte[] bArr = new byte[i];
            new SecureRandom().nextBytes(bArr);
            return DigestUtils.toHexString(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
