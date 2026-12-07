package com.yunke.helper.util;
public class a {

    public a()
    {
        return;
    }

    public static String a(android.content.Context p8, android.net.Uri p9, String p10, String[] p11)
    {
        android.database.Cursor v7 = 0;
        try {
            android.database.Cursor v8_1 = p8.getContentResolver().query(p9, new String[] {"_data"}), p10, p11, 0);
            try {
                if ((v8_1 == null) || (!v8_1.moveToFirst())) {
                    if (v8_1 != null) {
                        v8_1.close();
                    }
                    return 0;
                } else {
                    String v9_4 = v8_1.getString(v8_1.getColumnIndexOrThrow("_data"));
                    v8_1.close();
                    return v9_4;
                }
            } catch (Throwable v0_2) {
                String v9_1 = v0_2;
                v7 = v8_1;
                if (v7 != null) {
                    v7.close();
                }
                throw v9_1;
            }
        } catch (Throwable v0_1) {
            v9_1 = v0_1;
        }
    }

    public static String b(android.content.Context p5, android.net.Uri p6)
    {
        android.net.Uri v1 = 0;
        if (!android.provider.DocumentsContract.isDocumentUri(p5, p6)) {
            if (!"content".equalsIgnoreCase(p6.getScheme())) {
                if ("file".equalsIgnoreCase(p6.getScheme())) {
                    return p6.getPath();
                }
            } else {
                if (!com.yunke.helper.util.a.e(p6)) {
                    return com.yunke.helper.util.a.a(p5, p6, 0, 0);
                } else {
                    return p6.getLastPathSegment();
                }
            }
        } else {
            if (!com.yunke.helper.util.a.d(p6)) {
                if (!com.yunke.helper.util.a.c(p6)) {
                    if (com.yunke.helper.util.a.f(p6)) {
                        String[] v6_2 = android.provider.DocumentsContract.getDocumentId(p6).split(":");
                        boolean v0_6 = v6_2[0];
                        if (!"image".equals(v0_6)) {
                            if (!"video".equals(v0_6)) {
                                if ("audio".equals(v0_6)) {
                                    v1 = android.provider.MediaStore$Audio$Media.EXTERNAL_CONTENT_URI;
                                }
                            } else {
                                v1 = android.provider.MediaStore$Video$Media.EXTERNAL_CONTENT_URI;
                            }
                        } else {
                            v1 = android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI;
                        }
                        return com.yunke.helper.util.a.a(p5, v1, "_id=?", new String[] {v6_2[1]}));
                    }
                } else {
                    return com.yunke.helper.util.a.a(p5, android.content.ContentUris.withAppendedId(android.net.Uri.parse("content://downloads/public_downloads"), Long.valueOf(android.provider.DocumentsContract.getDocumentId(p6)).longValue()), 0, 0);
                }
            } else {
                String v5_10 = android.provider.DocumentsContract.getDocumentId(p6).split(":");
                if ("primary".equalsIgnoreCase(v5_10[0])) {
                    String[] v6_11 = new StringBuilder();
                    v6_11.append(android.os.Environment.getExternalStorageDirectory());
                    v6_11.append("/");
                    v6_11.append(v5_10[1]);
                    return v6_11.toString();
                }
            }
        }
        return 0;
    }

    public static boolean c(android.net.Uri p1)
    {
        return "com.android.providers.downloads.documents".equals(p1.getAuthority());
    }

    public static boolean d(android.net.Uri p1)
    {
        return "com.android.externalstorage.documents".equals(p1.getAuthority());
    }

    public static boolean e(android.net.Uri p1)
    {
        return "com.google.android.apps.photos.content".equals(p1.getAuthority());
    }

    public static boolean f(android.net.Uri p1)
    {
        return "com.android.providers.media.documents".equals(p1.getAuthority());
    }
}
