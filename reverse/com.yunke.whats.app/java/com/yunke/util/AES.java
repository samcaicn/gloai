package com.yunke.util;
public class AES {
    private static final String KEY_DEF = "bdOtzfn5Q7o0wZHC";
    private static final String KEY_NAME_YUNKE_LOG = "YunkeLogKey";
    private static final String KEY_NAME_YUNKE_LOG_DEVIATION = "YunkeLogKeyDeviation";
    public static final String TAG = "AES";
    private static String ivParameter = "";
    private static final String ivParameterDef = "SY457CMbd9l4evTr";
    private final String CIPHERMODEPADDING;
    private javax.crypto.spec.IvParameterSpec IV;
    private byte[] iv;
    private String sKey;
    private javax.crypto.spec.SecretKeySpec skforAES;

    static AES()
    {
        return;
    }

    private AES()
    {
        this.CIPHERMODEPADDING = "AES/CBC/PKCS5Padding";
        this.skforAES = 0;
        this.iv = com.yunke.util.AES.ivParameter.getBytes();
        this.sKey = "";
        try {
            byte[] v1_2 = com.yunke.librarykeystorage.KeyStorage.getKeyNative("YunkeLogKeyDeviation");
            com.yunke.util.AES.ivParameter = v1_2;
        } catch (byte[] v1_12) {
            com.yunke.util.YunkeLogLog.e("AES", "AES.AES: caught exception.", v1_12);
            this.IV = new javax.crypto.spec.IvParameterSpec(this.iv);
            return;
        }
        if (v1_2 == null) {
            com.yunke.util.YunkeLogLog.e("AES", "AES.AES: get key invalid iv.");
            com.yunke.util.AES.ivParameter = "SY457CMbd9l4evTr";
        }
        this.iv = com.yunke.util.AES.ivParameter.getBytes();
        byte[] v1_9 = com.yunke.librarykeystorage.KeyStorage.getKeyNative("YunkeLogKey");
        this.sKey = v1_9;
        if (v1_9 == null) {
            com.yunke.util.YunkeLogLog.e("AES", "AES.AES: get key invalid key.");
            this.sKey = "bdOtzfn5Q7o0wZHC";
        }
        this.skforAES = new javax.crypto.spec.SecretKeySpec(this.sKey.getBytes("ASCII"), "AES");
        this.IV = new javax.crypto.spec.IvParameterSpec(this.iv);
        return;
    }

    synthetic AES(com.yunke.util.AES$1 p1)
    {
        return;
    }

    private byte[] decrypt(String p2, javax.crypto.SecretKey p3, javax.crypto.spec.IvParameterSpec p4, byte[] p5)
    {
        try {
            int v2_1 = javax.crypto.Cipher.getInstance(p2);
            v2_1.init(2, p3, p4);
            return v2_1.doFinal(p5);
        } catch (int v2_4) {
            com.yunke.util.YunkeLogLog.e("AES", "AES.decrypt: caught exception.", v2_4);
            return 0;
        }
    }

    private byte[] encrypt(String p2, javax.crypto.SecretKey p3, javax.crypto.spec.IvParameterSpec p4, byte[] p5)
    {
        try {
            int v2_1 = javax.crypto.Cipher.getInstance(p2);
            v2_1.init(1, p3, p4);
            return v2_1.doFinal(p5);
        } catch (int v2_4) {
            com.yunke.util.YunkeLogLog.e("AES", "AES.encrypt: caught exception.", v2_4);
            return 0;
        }
    }

    public static com.yunke.util.AES getInstance()
    {
        return com.yunke.util.AES$AESHolder.access$000();
    }

    public String decrypt(String p5)
    {
        return new String(this.decrypt("AES/CBC/PKCS5Padding", this.skforAES, this.IV, com.yunke.util.Base64Decoder.decodeToBytes(p5)));
    }

    public String encrypt(byte[] p4)
    {
        String v4_3 = this.encrypt("AES/CBC/PKCS5Padding", this.skforAES, this.IV, p4);
        if ((v4_3 != null) && (v4_3.length != 0)) {
            return com.yunke.util.Base64Encoder.encode(v4_3);
        } else {
            com.yunke.util.YunkeLogLog.e("AES", "AES.encrypt: AES encode got 0 bytes. ");
            return "AES encode got 0 bytes";
        }
    }
}
