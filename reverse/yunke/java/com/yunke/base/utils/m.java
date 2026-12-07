package com.yunke.base.utils;
public class m {

    public m()
    {
        return;
    }

    public static android.graphics.Bitmap a(String p8, android.graphics.Bitmap p9)
    {
        try {
            android.graphics.Bitmap v8_5 = new android.media.ExifInterface(p8).getAttributeInt("Orientation", 1);
            android.graphics.Matrix v6_1 = new android.graphics.Matrix();
            switch (v8_5) {
                case 2:
                    v6_1.postScale(-1082130432, 1065353216);
                    android.graphics.Bitmap v1_0 = p9;
                    try {
                        android.graphics.Bitmap v8_4 = android.graphics.Bitmap.createBitmap(p9, 0, 0, p9.getWidth(), p9.getHeight(), v6_1, 1);
                    } catch (java.io.IOException v0_3) {
                        android.graphics.Bitmap v8_2 = v0_3;
                    }
                    if (v8_4 == p9) {
                        return v8_4;
                    } else {
                        p9.recycle();
                        return v8_4;
                    }
                case 3:
                    v6_1.postRotate(1127481344);
                    break;
                case 4:
                    v6_1.postScale(1065353216, -1082130432);
                    break;
                case 5:
                    v6_1.postRotate(1119092736);
                    v6_1.postScale(-1082130432, 1065353216);
                    break;
                case 6:
                    v6_1.postRotate(1119092736);
                    break;
                case 7:
                    v6_1.postRotate(1132920832);
                    v6_1.postScale(-1082130432, 1065353216);
                    break;
                case 8:
                    v6_1.postRotate(1132920832);
                    break;
                default:
                    return p9;
            }
        } catch (java.io.IOException v0_3) {
            v1_0 = p9;
        }
        v8_2.printStackTrace();
        return v1_0;
    }

    public static void b(android.content.Context p5, String p6, String p7)
    {
        android.content.Intent v0_0 = 0;
        try {
            Exception v6_3 = ((java.net.HttpURLConnection) new java.net.URL(p6).openConnection());
            v6_3.setDoInput(1);
            v6_3.connect();
            Exception v6_1 = v6_3.getInputStream();
        } catch (Throwable v5_2) {
            java.io.FileOutputStream v7_1 = 0;
            try {
                v5_2.printStackTrace();
            } catch (Throwable v5_1) {
                if (v0_0 == null) {
                    if (v7_1 != null) {
                        v7_1.close();
                    }
                } else {
                    v0_0.close();
                }
                throw v5_1;
            }
            if (v0_0 != null) {
                v0_0.close();
            }
            if (v7_1 == null) {
                return;
            } else {
                v7_1.close();
                return;
            }
        } catch (Throwable v5_1) {
            v7_1 = 0;
        } catch (Throwable v5_3) {
            v5_3.printStackTrace();
            return;
        }
        String v1_1 = android.graphics.BitmapFactory.decodeStream(v6_1);
        android.net.Uri v3_1 = new java.io.File(android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES).toString());
        if (!v3_1.exists()) {
            v3_1.mkdirs();
        }
        android.net.Uri v2_5 = new java.io.File(v3_1, p7);
        v7_1 = new java.io.FileOutputStream(v2_5);
        try {
            v1_1.compress(android.graphics.Bitmap$CompressFormat.PNG, 100, v7_1);
            android.content.Intent v0_3 = new android.content.ContentValues();
            v0_3.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            v0_3.put("mime_type", "image/png");
            v0_3.put("_data", v2_5.getAbsolutePath());
            p5.getContentResolver().insert(android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI, v0_3);
            p5.sendBroadcast(new android.content.Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", android.net.Uri.fromFile(v2_5)));
        } catch (Throwable v5_2) {
            v0_0 = v6_1;
        } catch (Throwable v5_1) {
            v0_0 = v6_1;
        }
        if (v6_1 != null) {
            v6_1.close();
        }
        v7_1.close();
        return;
    }

    public static void c(android.content.Context p6, int p7)
    {
        java.io.FileOutputStream v0_0 = 0;
        try {
            android.net.Uri v2_8 = new java.io.File(android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES).toString());
        } catch (java.io.IOException v6_3) {
            v6_3.printStackTrace();
            return;
        }
        if (!v2_8.exists()) {
            v2_8.mkdirs();
        }
        java.io.FileOutputStream v1_3 = new java.text.SimpleDateFormat("yyyyMMdd_HHmmss", java.util.Locale.getDefault()).format(new java.util.Date());
        java.io.File v3_4 = new StringBuilder();
        v3_4.append("IMG_");
        v3_4.append(v1_3);
        v3_4.append(".png");
        java.io.File v3_6 = new java.io.File(v2_8, v3_4.toString());
        java.io.FileOutputStream v1_8 = new java.io.FileOutputStream(v3_6);
        try {
            new android.graphics.BitmapFactory$Options().inSampleSize = 1;
            android.graphics.BitmapFactory.decodeResource(p6.getResources(), p7).compress(android.graphics.Bitmap$CompressFormat.PNG, 100, v1_8);
            java.io.IOException v7_3 = new android.content.ContentValues();
            v7_3.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            v7_3.put("mime_type", "image/png");
            v7_3.put("_data", v3_6.getAbsolutePath());
            p6.getContentResolver().insert(android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI, v7_3);
            p6.sendBroadcast(new android.content.Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", android.net.Uri.fromFile(v3_6)));
        } catch (java.io.IOException v6_2) {
            v0_0 = v1_8;
            v6_2.printStackTrace();
            if (v0_0 == null) {
                return;
            } else {
                v0_0.close();
                return;
            }
        } catch (java.io.IOException v6_1) {
            v0_0 = v1_8;
            if (v0_0 != null) {
                try {
                    v0_0.close();
                } catch (java.io.IOException v7_6) {
                    v7_6.printStackTrace();
                }
            }
            throw v6_1;
        }
        v1_8.close();
        return;
    }

    public static void d(android.content.Context p6, String p7)
    {
        String v0_0 = 0;
        try {
            if (new java.io.File(p7).exists()) {
                java.io.FileOutputStream v1_15 = new android.graphics.BitmapFactory$Options();
                v1_15.inJustDecodeBounds = 1;
                android.graphics.BitmapFactory.decodeFile(p7, v1_15);
                java.io.File v3_1 = new java.io.File(android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES).toString());
                if (!v3_1.exists()) {
                    v3_1.mkdirs();
                }
                java.io.FileOutputStream v1_8 = new java.text.SimpleDateFormat("yyyyMMdd_HHmmss", java.util.Locale.getDefault()).format(new java.util.Date());
                java.io.File v4_4 = new StringBuilder();
                v4_4.append("IMG_");
                v4_4.append(v1_8);
                v4_4.append(".png");
                java.io.File v4_6 = new java.io.File(v3_1, v4_4.toString());
                java.io.FileOutputStream v1_13 = new java.io.FileOutputStream(v4_6);
                try {
                    String v0_2 = new android.graphics.BitmapFactory$Options();
                    v0_2.inSampleSize = 1;
                    String v0_3 = android.graphics.BitmapFactory.decodeFile(p7, v0_2);
                } catch (java.io.IOException v6_3) {
                    v0_0 = v1_13;
                    v6_3.printStackTrace();
                    if (v0_0 != null) {
                        v0_0.close();
                    }
                } catch (java.io.IOException v6_2) {
                    v0_0 = v1_13;
                    if (v0_0 != null) {
                        try {
                            v0_0.close();
                        } catch (android.content.Intent v7_6) {
                            v7_6.printStackTrace();
                        }
                    }
                    throw v6_2;
                }
                if (v0_3 != null) {
                    com.yunke.base.utils.m.a(p7, v0_3).compress(android.graphics.Bitmap$CompressFormat.PNG, 100, v1_13);
                    android.content.Intent v7_3 = new android.content.ContentValues();
                    v7_3.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                    v7_3.put("mime_type", "image/png");
                    v7_3.put("_data", v4_6.getAbsolutePath());
                    p6.getContentResolver().insert(android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI, v7_3);
                    p6.sendBroadcast(new android.content.Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", android.net.Uri.fromFile(v4_6)));
                    v1_13.close();
                    return;
                } else {
                    try {
                        v1_13.close();
                        return;
                    } catch (java.io.IOException v6_4) {
                        v6_4.printStackTrace();
                        return;
                    }
                }
            } else {
            }
        } catch (java.io.IOException v6_1) {
            v6_1.printStackTrace();
        }
        return;
    }
}
