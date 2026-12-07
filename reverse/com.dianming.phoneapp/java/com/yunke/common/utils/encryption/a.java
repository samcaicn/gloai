package com.yunke.common.utils.encryption;
public class a {
    public static final String f = "AES";
    private static final String g = "YunkeLogKeyDeviation";
    private static final String h = "YunkeLogKey";
    private static String i = "";
    private static final String j = "SY457CMbd9l4evTr";
    private static final String k = "bdOtzfn5Q7o0wZHC";
    private final String a;
    private javax.crypto.spec.SecretKeySpec b;
    private byte[] c;
    private javax.crypto.spec.IvParameterSpec d;
    private String e;

    static a()
    {
        return;
    }

    private a()
    {
        this.a = "AES/CBC/PKCS5Padding";
        this.b = 0;
        this.c = com.yunke.common.utils.encryption.a.i.getBytes();
        this.e = "";
        javax.crypto.spec.IvParameterSpec v0_2 = com.yunke.librarykeystorage.KeyStorage.getKeyNative("YunkeLogKeyDeviation");
        com.yunke.common.utils.encryption.a.i = v0_2;
        if (v0_2 == null) {
            com.yunke.common.utils.encryption.a.i = "SY457CMbd9l4evTr";
        }
        this.c = com.yunke.common.utils.encryption.a.i.getBytes();
        javax.crypto.spec.IvParameterSpec v0_7 = com.yunke.librarykeystorage.KeyStorage.getKeyNative("YunkeLogKey");
        this.e = v0_7;
        if (v0_7 == null) {
            com.yunke.util.LogUtils.a.c("AES.AES: get key invalid key.");
            this.e = "bdOtzfn5Q7o0wZHC";
        }
        this.b = new javax.crypto.spec.SecretKeySpec(this.e.getBytes("ASCII"), "AES");
        this.d = new javax.crypto.spec.IvParameterSpec(this.c);
        return;
    }

    synthetic a(com.yunke.common.utils.encryption.b p1)
    {
        return;
    }

    private byte[] b(String p2, javax.crypto.SecretKey p3, javax.crypto.spec.IvParameterSpec p4, byte[] p5)
    {
        try {
            int v2_1 = javax.crypto.Cipher.getInstance(p2);
            v2_1.init(2, p3, p4);
            return v2_1.doFinal(p5);
        } catch (int v2_5) {
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("AES.decrypt: caught exception.");
            v4_1.append(v2_5);
            com.yunke.util.LogUtils.a.c(v4_1.toString());
            return 0;
        }
    }

    private byte[] d(String p2, javax.crypto.SecretKey p3, javax.crypto.spec.IvParameterSpec p4, byte[] p5)
    {
        try {
            int v2_1 = javax.crypto.Cipher.getInstance(p2);
            v2_1.init(1, p3, p4);
            return v2_1.doFinal(p5);
        } catch (int v2_5) {
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("AES.encrypt: caught exception.");
            v4_1.append(v2_5);
            com.yunke.util.LogUtils.a.c(v4_1.toString());
            return 0;
        }
    }

    public static com.yunke.common.utils.encryption.a e()
    {
        return com.yunke.common.utils.encryption.a$a.a();
    }

    public String a(String p5)
    {
        return new String(this.b("AES/CBC/PKCS5Padding", this.b, this.d, com.yunke.common.utils.encryption.c.b(p5)));
    }

    public String c(byte[] p4)
    {
        String v4_3 = this.d("AES/CBC/PKCS5Padding", this.b, this.d, p4);
        if ((v4_3 != null) && (v4_3.length != 0)) {
            return com.yunke.common.utils.encryption.d.b(v4_3);
        } else {
            com.yunke.util.LogUtils.a.c("AES.encrypt: AES encode got 0 bytes. ");
            return "AES encode got 0 bytes";
        }
    }
}
