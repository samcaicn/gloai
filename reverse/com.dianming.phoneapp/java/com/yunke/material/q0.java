package com.yunke.material;
public class q0 {
    public static long a = 1024;

    static q0()
    {
        return;
    }

    public q0()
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

    public static String b(String p7, String p8)
    {
        android.graphics.Bitmap v0 = com.yunke.material.q0.c(p7);
        String v7_3 = com.yunke.material.q0.d(p7);
        if (v7_3 != null) {
            v0 = com.yunke.material.q0.e(v0, v7_3);
        }
        String v7_6 = new java.io.ByteArrayOutputStream();
        int v2 = 100;
        v0.compress(android.graphics.Bitmap$CompressFormat.JPEG, 100, v7_6);
        while ((v2 > 40) && (((long) (v7_6.toByteArray().length / 1024)) > com.yunke.material.q0.a)) {
            v7_6.reset();
            v0.compress(android.graphics.Bitmap$CompressFormat.JPEG, v2, v7_6);
            v2 -= 5;
        }
        v7_6.reset();
        String v7_2 = new java.io.File(p8);
        try {
            if (v7_2.exists()) {
                v7_2.delete();
                v0.compress(android.graphics.Bitmap$CompressFormat.JPEG, v2, new java.io.FileOutputStream(v7_2));
                if (!v0.isRecycled()) {
                    v0.recycle();
                }
            } else {
                v7_2.getParentFile().mkdirs();
            }
        } catch (Exception) {
        }
        return v7_2.getPath();
    }

    public static android.graphics.Bitmap c(String p3)
    {
        android.graphics.BitmapFactory$Options v0_1 = new android.graphics.BitmapFactory$Options();
        v0_1.inJustDecodeBounds = 1;
        android.graphics.BitmapFactory.decodeFile(p3, v0_1);
        v0_1.inSampleSize = com.yunke.material.q0.a(v0_1, 480, 800);
        v0_1.inJustDecodeBounds = 0;
        return android.graphics.BitmapFactory.decodeFile(p3, v0_1);
    }

    public static int d(String p2)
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

    public static android.graphics.Bitmap e(android.graphics.Bitmap p7, int p8)
    {
        if (p7 == null) {
            return p7;
        } else {
            android.graphics.Matrix v5_1 = new android.graphics.Matrix();
            v5_1.postRotate(((float) p8));
            return android.graphics.Bitmap.createBitmap(p7, 0, 0, p7.getWidth(), p7.getHeight(), v5_1, 1);
        }
    }

    private void f(String p3)
    {
        try {
            android.media.ExifInterface v0_1 = new android.media.ExifInterface(p3);
            v0_1.setAttribute("Orientation", "no");
            v0_1.saveAttributes();
        } catch (java.io.IOException) {
        }
        return;
    }
}
