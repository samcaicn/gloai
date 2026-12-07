package com.yunke.common.utils;
public class o {

    public o()
    {
        return;
    }

    public static int a(android.graphics.BitmapFactory$Options p1, int p2, int p3)
    {
        float v0_0 = p1.outHeight;
        int v1_1 = p1.outWidth;
        if ((v0_0 <= p3) && (v1_1 <= p2)) {
            return 1;
        } else {
            int v3_1 = Math.round((((float) v0_0) / ((float) p3)));
            int v1_4 = Math.round((((float) v1_1) / ((float) p2)));
            if (v3_1 >= v1_4) {
                return v1_4;
            } else {
                return v3_1;
            }
        }
    }

    public static String b(String p2, String p3, int p4)
    {
        android.graphics.Bitmap v0 = com.yunke.common.utils.o.c(p2);
        String v2_2 = com.yunke.common.utils.o.l(p2);
        if (v2_2 != null) {
            v0 = com.yunke.common.utils.o.m(v0, v2_2);
        }
        String v2_4 = new java.io.File(p3);
        try {
            if (v2_4.exists()) {
                v2_4.delete();
            } else {
                v2_4.getParentFile().mkdirs();
            }
        } catch (Exception) {
            return v2_4.getPath();
        }
        v0.compress(android.graphics.Bitmap$CompressFormat.JPEG, p4, new java.io.FileOutputStream(v2_4));
        return v2_4.getPath();
    }

    public static android.graphics.Bitmap c(String p3)
    {
        android.graphics.BitmapFactory$Options v0_1 = new android.graphics.BitmapFactory$Options();
        v0_1.inJustDecodeBounds = 1;
        android.graphics.BitmapFactory.decodeFile(p3, v0_1);
        v0_1.inSampleSize = com.yunke.common.utils.o.a(v0_1, 480, 800);
        v0_1.inJustDecodeBounds = 0;
        return android.graphics.BitmapFactory.decodeFile(p3, v0_1);
    }

    public static String d(String p2)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("https://www.yunkecn.com/fileupload/fileupload");
        v0_1.append(p2);
        return v0_1.toString();
    }

    public static String e(String p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            if ((!p2.startsWith("http://")) && ((!p2.startsWith("https://")) && (!p2.startsWith("file://")))) {
                StringBuilder v0_4 = new StringBuilder();
                v0_4.append("https://www.yunkecn.com/fileupload/fileupload");
                v0_4.append(p2);
                p2 = v0_4.toString();
            }
            return p2;
        } else {
            return 0;
        }
    }

    public static String f(String p0, int p1)
    {
        if (!android.text.TextUtils.isEmpty(p0)) {
            if ((!p0.startsWith("http://")) && (!p0.startsWith("file://"))) {
                p0 = "";
            }
            return p0;
        } else {
            return 0;
        }
    }

    public static String g(String p0, Double p1)
    {
        if (!android.text.TextUtils.isEmpty(p0)) {
            if ((!p0.startsWith("http://")) && (!p0.startsWith("file://"))) {
                p0 = "";
            }
            return p0;
        } else {
            return 0;
        }
    }

    public static void h(android.app.Activity p2, android.widget.ImageView p3, String p4)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        v0_1.add(p3);
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        v1_1.add(p4);
        com.yunke.common.utils.o.i(p2, p3, v0_1, v1_1);
        return;
    }

    public static void i(android.app.Activity p0, android.widget.ImageView p1, java.util.ArrayList p2, java.util.ArrayList p3)
    {
        return;
    }

    public static void j(android.app.Activity p0, android.widget.ImageView p1, java.util.ArrayList p2, java.util.ArrayList p3)
    {
        return;
    }

    public static void k(android.content.Context p0, android.widget.ImageView p1, String p2, String p3)
    {
        return;
    }

    public static int l(String p2)
    {
        try {
            int v2_5 = new android.media.ExifInterface(p2).getAttributeInt("Orientation", 1);
        } catch (java.io.IOException) {
            return 0;
        }
        if (v2_5 == 3) {
            return 180;
        } else {
            if (v2_5 == 6) {
                return 90;
            } else {
                if (v2_5 == 8) {
                    return 270;
                } else {
                    return 0;
                }
            }
        }
    }

    public static android.graphics.Bitmap m(android.graphics.Bitmap p7, int p8)
    {
        if (p7 == null) {
            return p7;
        } else {
            android.graphics.Matrix v5_1 = new android.graphics.Matrix();
            v5_1.postRotate(((float) p8));
            return android.graphics.Bitmap.createBitmap(p7, 0, 0, p7.getWidth(), p7.getHeight(), v5_1, 1);
        }
    }

    public static String n(String p0)
    {
        if (!android.text.TextUtils.isEmpty(p0)) {
            return "";
        } else {
            return 0;
        }
    }

    public static android.graphics.Bitmap o(android.graphics.Bitmap p7, int p8)
    {
        if (p7 != null) {
            int v0_1;
            int v3 = p7.getWidth();
            int v4 = p7.getHeight();
            try {
                if ((v3 > 0) && ((v4 > 0) && (p8 > 0))) {
                    float v8_1;
                    int v0_0;
                    if (v3 <= v4) {
                        if (v3 > 0) {
                            v8_1 = ((float) p8);
                            v0_0 = ((float) v3);
                        } else {
                        }
                    } else {
                        if (v4 > 0) {
                            v8_1 = ((float) p8);
                            v0_0 = ((float) v4);
                        } else {
                        }
                    }
                    float v8_2 = (v8_1 / v0_0);
                    android.graphics.Matrix v5_1 = new android.graphics.Matrix();
                    v5_1.postScale(v8_2, v8_2);
                    if ((v3 > 0) && (v4 > 0)) {
                        v0_1 = p7;
                        return android.graphics.Bitmap.createBitmap(p7, 0, 0, v3, v4, v5_1, 1);
                    }
                }
            } catch (IllegalArgumentException) {
                return v0_1;
            }
            v0_1 = p7;
            return v0_1;
        } else {
            return 0;
        }
    }
}
