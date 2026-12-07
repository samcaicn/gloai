package com.yunke.helper.vip;
public class b {

    public b()
    {
        return;
    }

    public static android.graphics.Bitmap a(String p8, int p9, int p10)
    {
        return com.yunke.helper.vip.b.b(p8, p9, p10, "UTF-8", "H", "0", -16777216, -1);
    }

    public static android.graphics.Bitmap b(String p9, int p10, int p11, String p12, String p13, String p14, int p15, int p16)
    {
        if (!android.text.TextUtils.isEmpty(p9)) {
            try {
                if ((p10 >= 0) && (p11 >= 0)) {
                    int v5_3 = new java.util.Hashtable();
                    if (!android.text.TextUtils.isEmpty(p12)) {
                        v5_3.put(com.google.zxing.g.b, p12);
                    }
                    if (!android.text.TextUtils.isEmpty(p13)) {
                        v5_3.put(com.google.zxing.g.a, p13);
                    }
                    if (!android.text.TextUtils.isEmpty(p14)) {
                        v5_3.put(com.google.zxing.g.f, p14);
                    }
                    android.graphics.Bitmap v0_8 = new com.google.zxing.qrcode.b().a(p9, com.google.zxing.a.l, p10, p11, v5_3);
                    int[] v1_2 = new int[(p10 * p11)];
                    int v5_0 = 0;
                    while (v5_0 < p11) {
                        int v6_1 = 0;
                        while (v6_1 < p10) {
                            if (!v0_8.e(v6_1, v5_0)) {
                                v1_2[((v5_0 * p10) + v6_1)] = p16;
                            } else {
                                v1_2[((v5_0 * p10) + v6_1)] = p15;
                            }
                            v6_1++;
                        }
                        v5_0++;
                    }
                    android.graphics.Bitmap v0_10 = android.graphics.Bitmap.createBitmap(p10, p11, android.graphics.Bitmap$Config.ARGB_8888);
                    v0_10.setPixels(v1_2, 0, p10, 0, 0, p10, p11);
                    return v0_10;
                } else {
                    return 0;
                }
            } catch (com.google.zxing.w) {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
