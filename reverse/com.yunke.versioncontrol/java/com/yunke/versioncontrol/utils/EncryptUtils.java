package com.yunke.versioncontrol.utils;
public class EncryptUtils {
    public static final String SM4_LOG_KEY = "c23q567c901s345h";
    private static final String TAG = "EncryptUtils";

    public EncryptUtils()
    {
        return;
    }

    public static String decryptResponse(String p2, String p3)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            if (!android.text.TextUtils.isEmpty(p3)) {
                String v0_10 = new StringBuilder("version control decryptResponse: encrypt method=");
                v0_10.append(p3);
                com.elvishew.xlog.XLog$Log.v("VersionControl", v0_10.toString());
                if (!p3.equals("encrypt")) {
                    com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.EncryptUtils.TAG, "version control decryptResponse: unknown encrypt method. encrypt method=".concat(p3));
                    return 0;
                } else {
                    String v0_5 = java.nio.charset.StandardCharsets.UTF_8;
                    return cn.hutool.crypto.SmUtil.sm4(com.yunke.librarykeystorage.KeyStorage.getKeyNative("NATIONAL_SM4_API").getBytes()).decryptStr(p2.getBytes(v0_5), v0_5);
                }
            } else {
                com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.EncryptUtils.TAG, "version control decryptResponse: invalid encrypt method.");
                return p2;
            }
        } else {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.EncryptUtils.TAG, "version control decryptResponse: invalid encrypt content.");
            return p2;
        }
    }

    public static String sm4DecryptLog(String p1)
    {
        return cn.hutool.crypto.SmUtil.sm4("c23q567c901s345h".getBytes()).decryptStr(p1);
    }
}
