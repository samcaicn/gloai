package com.yunke.lib_common.util;
public final class Base64Util {
    public static final com.yunke.lib_common.util.Base64Util INSTANCE;

    static Base64Util()
    {
        com.yunke.lib_common.util.Base64Util.INSTANCE = new com.yunke.lib_common.util.Base64Util();
        return;
    }

    private Base64Util()
    {
        return;
    }

    public final void base64ToFileAndroid(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        try {
            Exception v0_1 = new java.io.File;
            v0_1(p2);
            byte[] v1_2 = android.util.Base64.decode(kotlin.text.StringsKt.f0(p1, ","), 0);
            v1_2.getClass();
            kotlin.io.FilesKt.writeBytes(v0_1, v1_2);
            return;
        } catch (Exception v0_0) {
            v0_0.printStackTrace();
            return;
        }
    }

    public final byte[] bigEndianPcm16ToLittleEndian(byte[] p4)
    {
        p4.getClass();
        if ((p4.length % 2) != 0) {
            dw2.g("PCM16 字节数必须为偶数");
            return 0;
        } else {
            int v3_1 = ((byte[]) p4.clone());
            int v4_1 = 0;
            while (v4_1 < v3_1.length) {
                int v0_1 = v3_1[v4_1];
                int v1 = (v4_1 + 1);
                v3_1[v4_1] = v3_1[v1];
                v3_1[v1] = v0_1;
                v4_1 += 2;
            }
            return v3_1;
        }
    }
}
