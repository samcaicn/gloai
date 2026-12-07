package com.yunke.yunxiaozhi.common;
public final class DesUtil {
    private static final String CIPHER_ALGORITHM = "DES/CBC/PKCS5Padding";
    private static final String IV = "12345678";
    private static final String KEY = "login.security@yunkecn";
    private static final String KEY_ALGORITHM = "DES";
    private static final String Y_CODE_KEY = "ycode.security@yunkecn";

    private DesUtil()
    {
        return;
    }

    public static String encrypt(String p1)
    {
        return com.yunke.yunxiaozhi.common.DesUtil.encrypt(p1, "login.security@yunkecn");
    }

    private static String encrypt(String p3, String p4)
    {
        try {
            String v4_6 = javax.crypto.SecretKeyFactory.getInstance("DES").generateSecret(new javax.crypto.spec.DESKeySpec(p4.getBytes()));
            String v0_1 = javax.crypto.Cipher.getInstance("DES/CBC/PKCS5Padding");
            v0_1.init(1, v4_6, new javax.crypto.spec.IvParameterSpec("12345678".getBytes()));
            return android.util.Base64.encodeToString(v0_1.doFinal(p3.getBytes()), 2);
        } catch (String v3_4) {
            com.yunke.yunxiaozhi.common.XzLog.e("加密", "DES 加密失败", v3_4);
            return "";
        }
    }

    public static String encryptCode(String p1)
    {
        return com.yunke.yunxiaozhi.common.DesUtil.encrypt(p1, "ycode.security@yunkecn");
    }
}
