package com.yunke.common.utils;
public class z {

    public z()
    {
        return;
    }

    private static String a(android.content.Context p0, android.net.Uri p1)
    {
        String v0_7 = p0.getContentResolver().getType(p1);
        if (v0_7 != null) {
            if (!v0_7.contains("png")) {
                if (!v0_7.contains("webp")) {
                    if (v0_7.contains("gif")) {
                        return ".gif";
                    }
                } else {
                    return ".webp";
                }
            } else {
                return ".png";
            }
        }
        return ".jpg";
    }

    public static String b(android.content.Context p7, String p8)
    {
        try {
            if ((!android.text.TextUtils.isEmpty(p8)) && (p8.startsWith("content"))) {
                byte[] v0_5 = android.net.Uri.parse(p8);
                java.io.InputStream v1_1 = p7.getContentResolver().openInputStream(v0_5);
                if (v1_1 != null) {
                    int v2_1 = new java.io.File(p7.getCacheDir(), "picture_cache");
                    if (!v2_1.exists()) {
                        v2_1.mkdirs();
                    }
                    int v4_2 = new StringBuilder();
                    v4_2.append("pick_");
                    v4_2.append(System.currentTimeMillis());
                    v4_2.append(com.yunke.common.utils.z.a(p7, v0_5));
                    java.io.File v3_3 = new java.io.File(v2_1, v4_2.toString());
                    String v7_4 = new java.io.FileOutputStream(v3_3);
                    byte[] v0_3 = new byte[8192];
                    while(true) {
                        int v2_2 = v1_1.read(v0_3);
                        if (v2_2 <= 0) {
                            break;
                        }
                        v7_4.write(v0_3, 0, v2_2);
                    }
                    v7_4.close();
                    v1_1.close();
                    return v3_3.getAbsolutePath();
                } else {
                }
            }
        } catch (Exception) {
        }
        return p8;
    }
}
