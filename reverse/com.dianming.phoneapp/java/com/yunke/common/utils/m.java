package com.yunke.common.utils;
public class m {
    private static java.util.HashMap a = None;
    private static java.util.HashMap b = None;
    private static java.util.HashMap c = None;
    public static final String d = "documents";

    static m()
    {
        com.yunke.common.utils.m.a = new java.util.HashMap();
        com.yunke.common.utils.m.b = new java.util.HashMap();
        com.yunke.common.utils.m.c = new java.util.HashMap();
        return;
    }

    public m()
    {
        return;
    }

    public static void A(String p1, String p2)
    {
        com.yunke.common.utils.m.a.put(p1, p2);
        return;
    }

    public static void B(String p1, String p2)
    {
        com.yunke.common.utils.m.b.put(p1, p2);
        return;
    }

    private static void C(android.content.Context p3, android.net.Uri p4, String p5)
    {
        int v0_0 = 0;
        try {
            java.io.InputStream v3_2 = p3.getContentResolver().openInputStream(p4);
            try {
                int v4_1 = new java.io.BufferedOutputStream(new java.io.FileOutputStream(p5, 0));
                try {
                    Throwable v5_3 = new byte[1024];
                    v3_2.read(v5_3);
                } catch (Throwable v5_2) {
                    v0_0 = v3_2;
                    try {
                        if (v0_0 == 0) {
                            if (v4_1 != 0) {
                                v4_1.close();
                            }
                        } else {
                            v0_0.close();
                        }
                    } catch (java.io.IOException) {
                    }
                    throw v5_2;
                }
                do {
                    v4_1.write(v5_3);
                } while(v3_2.read(v5_3) != -1);
                v3_2.close();
                v4_1.close();
                return;
            } catch (java.io.IOException) {
                v4_1 = 0;
                v0_0 = v3_2;
                if (v0_0 != 0) {
                    v0_0.close();
                }
                if (v4_1 == 0) {
                    return;
                } else {
                    v4_1.close();
                    return;
                }
            } catch (Throwable v5_2) {
                v4_1 = 0;
            } catch (java.io.IOException) {
            }
        } catch (java.io.IOException) {
            v4_1 = 0;
        } catch (Throwable v5_2) {
            v4_1 = 0;
        } catch (java.io.IOException) {
            return;
        }
    }

    public static void D(android.content.Context p4, String p5)
    {
        try {
            android.media.MediaScannerConnection.scanFile(p4, new String[] {p5}), new String[] {com.yunke.common.utils.m.u(p5)}), new com.yunke.common.utils.m$a());
        } catch (String v1_0) {
            String v2_1 = new StringBuilder();
            v2_1.append("scanFile failed: ");
            v2_1.append(v1_0.getMessage());
            com.yunke.util.j.a("FileUtils", v2_1.toString());
        }
        if (android.os.Build$VERSION.SDK_INT < 30) {
            try {
                p4.sendBroadcast(new android.content.Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", android.net.Uri.fromFile(new java.io.File(p5))));
            } catch (String v4_1) {
                StringBuilder v5_3 = new StringBuilder();
                v5_3.append("sendBroadcast failed: ");
                v5_3.append(v4_1.getMessage());
                com.yunke.util.j.a("FileUtils", v5_3.toString());
            }
        }
        return;
    }

    public static void E(String p3)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p3)) {
                String v1_2 = com.blankj.utilcode.util.h0.n("/storage/emulated/0/.yunke/shenlan");
                String v3_2 = com.blankj.utilcode.util.g0.T(new java.io.File("/storage/emulated/0/.yunke/shenlan"), p3);
                StringBuilder v0_2 = new StringBuilder();
                v0_2.append("createFile:");
                v0_2.append(v1_2);
                v0_2.append(" updateFile:");
                v0_2.append(v3_2);
                com.yunke.util.j.d(v0_2.toString());
            }
        } catch (Exception) {
        }
        return;
    }

    private static String F(android.content.Context p8, android.net.Uri p9)
    {
        java.io.IOException v8_6;
        if (!p9.getScheme().equals("file")) {
            java.io.File v1_0 = 0;
            if (p9.getScheme().equals("content")) {
                java.io.File v2_0 = p8.getContentResolver();
                String v9_1 = v2_0.query(p9, 0, 0, 0, 0);
                if (v9_1.moveToFirst()) {
                    String v9_2 = v9_1.getString(v9_1.getColumnIndex("_display_name"));
                    try {
                        java.io.IOException v0_5 = v2_0.openInputStream(p9);
                        java.io.IOException v8_2 = p8.getExternalCacheDir().getAbsolutePath();
                        StringBuilder v3_2 = new StringBuilder();
                        v3_2.append(Math.round(((Math.random() + 4607182418800017408) * 4652007308841189376)));
                        v3_2.append(v9_2);
                        java.io.File v2_2 = new java.io.File(v8_2, v3_2.toString());
                        java.io.IOException v8_4 = new java.io.FileOutputStream(v2_2);
                        com.yunke.common.utils.l.a(v0_5, v8_4);
                        try {
                            v8_4.close();
                            v0_5.close();
                            v8_6 = v2_2;
                        } catch (java.io.IOException v0_8) {
                            java.io.IOException v8_5 = v0_8;
                            v1_0 = v2_2;
                            v8_5.getMessage();
                        }
                        if (v8_6 == null) {
                            return "";
                        } else {
                            return v8_6.getAbsolutePath();
                        }
                    } catch (java.io.IOException v0_7) {
                        v8_5 = v0_7;
                    }
                }
            }
            v8_6 = v1_0;
        } else {
            v8_6 = new java.io.File(p9.getPath());
        }
    }

    public static void a(java.io.File p5)
    {
        if ((p5 != null) && ((p5.exists()) && ((p5.isDirectory()) && ((p5.listFiles() != null) && (p5.listFiles().length != 0))))) {
            java.io.File[] v0_2 = p5.listFiles();
            int v1 = v0_2.length;
            int v2 = 0;
            while (v2 < v1) {
                java.io.File v3 = v0_2[v2];
                if (v3.isDirectory()) {
                    com.yunke.common.utils.m.a(v3);
                }
                v3.delete();
                v2++;
            }
            p5.delete();
        }
        return;
    }

    public static boolean b(java.io.InputStream p4, java.io.OutputStream p5)
    {
        int v0 = 0;
        try {
            byte[] v1_1 = new byte[1024];
        } catch (java.io.FileNotFoundException) {
            if (p4 != null) {
                p4.close();
            }
            if (p5 == null) {
                return v0;
            } else {
                p5.close();
                return v0;
            }
        } catch (java.io.FileNotFoundException) {
            if (p4 != null) {
                p4.close();
            }
            if (p5 == null) {
                return v0;
            } else {
            }
        } catch (java.io.FileNotFoundException) {
            if (p4 != null) {
                p4.close();
            }
            if (p5 == null) {
                return v0;
            } else {
            }
        } catch (java.io.IOException) {
            return v0;
        }
        while(true) {
            int v2 = p4.read(v1_1);
            if (v2 == -1) {
                break;
            }
            p5.write(v1_1, 0, v2);
        }
        p5.flush();
    }

    public static boolean c(String p4, String p5)
    {
        int v0_1 = new java.io.File(p5);
        if (!v0_1.exists()) {
            v0_1.getParentFile().mkdirs();
        }
        int v0_3 = 0;
        int v1_1 = 0;
        try {
            java.io.FileInputStream v2_1 = new java.io.FileInputStream(p4);
            try {
                int v4_1 = new java.io.FileOutputStream(p5);
            } catch (java.io.FileNotFoundException) {
                v4_1 = 0;
            } catch (java.io.IOException) {
                v4_1 = 0;
            } catch (Exception) {
                v4_1 = 0;
            } catch (Throwable v5_1) {
                v4_1 = 0;
                v0_3 = v2_1;
                try {
                    if (v0_3 != 0) {
                        v0_3.close();
                    }
                    try {
                        if (v4_1 != 0) {
                            v4_1.close();
                        }
                    } catch (java.io.IOException) {
                    }
                    throw v5_1;
                } catch (java.io.IOException) {
                }
            }
            Throwable v5_3 = new byte[1024];
            while(true) {
                int v0_2 = v2_1.read(v5_3);
                if (v0_2 == -1) {
                    break;
                }
                v4_1.write(v5_3, 0, v0_2);
            }
            v4_1.flush();
            v2_1.close();
            try {
                v4_1.close();
            } catch (java.io.IOException) {
            }
            v1_1 = 1;
            return v1_1;
        } catch (java.io.FileNotFoundException) {
            v4_1 = 0;
            try {
                if (v0_3 != 0) {
                    v0_3.close();
                }
            } catch (java.io.IOException) {
            }
            if (v4_1 == 0) {
                return v1_1;
            } else {
                v4_1.close();
                return v1_1;
            }
        } catch (java.io.IOException) {
            v4_1 = 0;
            try {
                if (v0_3 != 0) {
                    v0_3.close();
                }
            } catch (java.io.IOException) {
            }
            if (v4_1 == 0) {
                return v1_1;
            } else {
            }
        } catch (Exception) {
            v4_1 = 0;
            try {
                if (v0_3 != 0) {
                    v0_3.close();
                }
            } catch (java.io.IOException) {
            }
            if (v4_1 == 0) {
                return v1_1;
            } else {
            }
        } catch (Throwable v5_1) {
            v4_1 = 0;
        } catch (java.io.IOException) {
            return v1_1;
        }
    }

    public static String d(java.io.File p7)
    {
        String v0_1 = new java.text.DecimalFormat("#.##");
        if (!p7.exists()) {
            return "";
        } else {
            double v1_1 = ((double) p7.length());
            long v3 = 4652218415073722368;
            if (v1_1 >= 4652218415073722368) {
                if (v1_1 >= 4697254411347427328) {
                    if (v1_1 >= 4742290407621132288) {
                        String v7_5 = v1_1 cmp 0;
                        if (v7_5 >= null) {
                            if (v7_5 >= null) {
                                if (v7_5 >= null) {
                                    return "huge";
                                } else {
                                    String v7_8 = new StringBuilder();
                                    v7_8.append(v0_1.format((((((v1_1 / v3) / v3) / v3) / v3) / 4652218415073722368)));
                                    v7_8.append("P");
                                    return v7_8.toString();
                                }
                            } else {
                                String v7_11 = new StringBuilder();
                                v7_11.append(v0_1.format(((((v1_1 / v3) / 4652218415073722368) / v3) / v3)));
                                v7_11.append("T");
                                return v7_11.toString();
                            }
                        } else {
                            String v7_14 = new StringBuilder();
                            v7_14.append(v0_1.format((((v1_1 / v3) / v3) / v3)));
                            v7_14.append("G");
                            return v7_14.toString();
                        }
                    } else {
                        String v7_18 = new StringBuilder();
                        v7_18.append(v0_1.format(((v1_1 / v3) / 4652218415073722368)));
                        v7_18.append("M");
                        return v7_18.toString();
                    }
                } else {
                    String v7_21 = new StringBuilder();
                    v7_21.append(v0_1.format((v1_1 / 4652218415073722368)));
                    v7_21.append("K");
                    return v7_21.toString();
                }
            } else {
                String v7_24 = new StringBuilder();
                v7_24.append(v0_1.format(v1_1));
                v7_24.append("B");
                return v7_24.toString();
            }
        }
    }

    public static java.io.File e(String p5, java.io.File p6)
    {
        if (p5 != null) {
            java.io.File v1_2 = new java.io.File(p6, p5);
            if (v1_2.exists()) {
                String v2_0;
                String v2_3 = p5.lastIndexOf(46);
                int v3 = 0;
                if (v2_3 <= null) {
                    v2_0 = "";
                } else {
                    v2_0 = p5.substring(v2_3);
                    p5 = p5.substring(0, v2_3);
                }
                while (v1_2.exists()) {
                    v3++;
                    java.io.File v1_3 = new StringBuilder();
                    v1_3.append(p5);
                    v1_3.append(40);
                    v1_3.append(v3);
                    v1_3.append(41);
                    v1_3.append(v2_0);
                    v1_2 = new java.io.File(p6, v1_3.toString());
                }
            }
            try {
                if (v1_2.createNewFile()) {
                    return v1_2;
                } else {
                    return 0;
                }
            } catch (java.io.IOException) {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private static String f(android.content.Context p8, android.net.Uri p9, String p10, String[] p11)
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

    public static java.io.File g(android.content.Context p2)
    {
        java.io.File v0_1 = new java.io.File(p2.getCacheDir(), "documents");
        if (!v0_1.exists()) {
            v0_1.mkdirs();
        }
        return v0_1;
    }

    public static String h(android.content.Context p7, android.net.Uri p8)
    {
        android.net.Uri v0 = 0;
        if ((p7 != null) && (p8 != null)) {
            boolean v1_1 = android.os.Build$VERSION.SDK_INT;
            if ((v1_1 < 29) && (android.provider.DocumentsContract.isDocumentUri(p7, p8))) {
                if (!com.yunke.common.utils.m.w(p8)) {
                    if (!com.yunke.common.utils.m.v(p8)) {
                        if (com.yunke.common.utils.m.y(p8)) {
                            String[] v8_5 = android.provider.DocumentsContract.getDocumentId(p8).split(":");
                            boolean v1_0 = v8_5[0];
                            if (!"image".equals(v1_0)) {
                                if (!"video".equals(v1_0)) {
                                    if ("audio".equals(v1_0)) {
                                        v0 = android.provider.MediaStore$Audio$Media.EXTERNAL_CONTENT_URI;
                                    }
                                } else {
                                    v0 = android.provider.MediaStore$Video$Media.EXTERNAL_CONTENT_URI;
                                }
                            } else {
                                v0 = android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI;
                            }
                            return com.yunke.common.utils.m.f(p7, v0, "_id=?", new String[] {v8_5[1]}));
                        }
                    } else {
                        return com.yunke.common.utils.m.f(p7, android.content.ContentUris.withAppendedId(android.net.Uri.parse("content://downloads/public_downloads"), Long.valueOf(android.provider.DocumentsContract.getDocumentId(p8)).longValue()), 0, 0);
                    }
                } else {
                    boolean v3_4 = android.provider.DocumentsContract.getDocumentId(p8).split(":");
                    if ("primary".equalsIgnoreCase(v3_4[0])) {
                        String v7_1 = new StringBuilder();
                        v7_1.append(android.os.Environment.getExternalStorageDirectory());
                        v7_1.append("/");
                        v7_1.append(v3_4[1]);
                        return v7_1.toString();
                    }
                }
            }
            if (v1_1 < 29) {
                if (!"content".equalsIgnoreCase(p8.getScheme())) {
                    if ("file".equalsIgnoreCase(p8.getScheme())) {
                        return p8.getPath();
                    }
                } else {
                    if (!com.yunke.common.utils.m.x(p8)) {
                        return com.yunke.common.utils.m.f(p7, p8, 0, 0);
                    } else {
                        return p8.getLastPathSegment();
                    }
                }
            } else {
                return com.yunke.common.utils.m.F(p7, p8);
            }
        }
        return 0;
    }

    public static int i(String p1)
    {
        int v1_2 = ((Integer) com.yunke.common.utils.m.c.get(p1));
        if (v1_2 != 0) {
            return v1_2.intValue();
        } else {
            return 2;
        }
    }

    private static String j(android.content.Context p8, android.net.Uri p9)
    {
        if (p9 != null) {
            String[] v4 = new String[] {"_data", "_display_name"});
            String v8_1 = p8.getContentResolver().query(p9, v4, 0, 0, 0);
            if (v8_1 != null) {
                v8_1.moveToFirst();
                try {
                    Throwable v9_4 = v8_1.getString(v8_1.getColumnIndex(v4[0]));
                    v8_1.close();
                    return v9_4;
                } catch (Exception) {
                    v8_1.close();
                } catch (Throwable v0_1) {
                    Throwable v9_5 = v0_1;
                    v8_1.close();
                    throw v9_5;
                }
            }
            return "";
        } else {
            return 0;
        }
    }

    public static String k(android.content.Context p6, android.net.Uri p7)
    {
        if (p6.getContentResolver().getType(p7) != null) {
            int v6_1 = p6.getContentResolver().query(p7, 0, 0, 0, 0);
            if (v6_1 == 0) {
                return 0;
            } else {
                String v7_2 = v6_1.getColumnIndex("_display_name");
                v6_1.moveToFirst();
                String v7_3 = v6_1.getString(v7_2);
                v6_1.close();
                return v7_3;
            }
        } else {
            int v6_3 = com.yunke.common.utils.m.o(p6, p7);
            if (v6_3 != 0) {
                return new java.io.File(v6_3).getName();
            } else {
                return com.yunke.common.utils.m.n(p7.toString());
            }
        }
    }

    public static String l(String p2)
    {
        int v0_4 = ((String) com.yunke.common.utils.m.a.get(p2));
        if (!android.text.TextUtils.isEmpty(v0_4)) {
            return v0_4;
        } else {
            return p2.substring((p2.lastIndexOf("/") + 1));
        }
    }

    public static String m(android.content.Context p7, android.net.Uri p8)
    {
        android.net.Uri v0_0 = 0;
        if ((p7 != null) && (p8 != null)) {
            com.yunke.util.GsonUtils.a.d(p8);
            boolean v1_5 = android.os.Build$VERSION.SDK_INT;
            if ((v1_5 < 29) && (android.provider.DocumentsContract.isDocumentUri(p7, p8))) {
                if (!com.yunke.common.utils.m.w(p8)) {
                    if (!com.yunke.common.utils.m.v(p8)) {
                        if (com.yunke.common.utils.m.y(p8)) {
                            String[] v8_5 = android.provider.DocumentsContract.getDocumentId(p8).split(":");
                            boolean v1_1 = v8_5[0];
                            if (!"image".equals(v1_1)) {
                                if (!"video".equals(v1_1)) {
                                    if ("audio".equals(v1_1)) {
                                        v0_0 = android.provider.MediaStore$Audio$Media.EXTERNAL_CONTENT_URI;
                                    }
                                } else {
                                    v0_0 = android.provider.MediaStore$Video$Media.EXTERNAL_CONTENT_URI;
                                }
                            } else {
                                v0_0 = android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI;
                            }
                            return com.yunke.common.utils.m.f(p7, v0_0, "_id=?", new String[] {v8_5[1]}));
                        }
                    } else {
                        return com.yunke.common.utils.m.f(p7, android.content.ContentUris.withAppendedId(android.net.Uri.parse("content://downloads/public_downloads"), Long.valueOf(android.provider.DocumentsContract.getDocumentId(p8)).longValue()), 0, 0);
                    }
                } else {
                    boolean v3_4 = android.provider.DocumentsContract.getDocumentId(p8).split(":");
                    if ("primary".equalsIgnoreCase(v3_4[0])) {
                        String v7_3 = new StringBuilder();
                        v7_3.append(android.os.Environment.getExternalStorageDirectory());
                        v7_3.append("/");
                        v7_3.append(v3_4[1]);
                        return v7_3.toString();
                    }
                }
            }
            if (v1_5 < 29) {
                if (!"content".equalsIgnoreCase(p8.getScheme())) {
                    if ("file".equalsIgnoreCase(p8.getScheme())) {
                        return p8.getPath();
                    }
                } else {
                    if (!com.yunke.common.utils.m.x(p8)) {
                        return com.yunke.common.utils.m.f(p7, p8, 0, 0);
                    } else {
                        return p8.getLastPathSegment();
                    }
                }
            } else {
                android.net.Uri v0_1 = com.yunke.common.utils.m.j(p7, p8);
                if (!android.text.TextUtils.isEmpty(v0_1)) {
                    return v0_1;
                } else {
                    return com.yunke.common.utils.m.F(p7, p8);
                }
            }
        }
        return 0;
    }

    public static String n(String p1)
    {
        if (p1 != null) {
            return p1.substring((p1.lastIndexOf(47) + 1));
        } else {
            return 0;
        }
    }

    public static String o(android.content.Context p8, android.net.Uri p9)
    {
        android.net.Uri v2 = 0;
        if (!android.provider.DocumentsContract.isDocumentUri(p8, p9)) {
            if (!"content".equalsIgnoreCase(p9.getScheme())) {
                if ("file".equalsIgnoreCase(p9.getScheme())) {
                    return p9.getPath();
                }
            } else {
                boolean v0_5 = com.yunke.common.utils.m.f(p8, p9, 0, 0);
                if ((!v0_5) || (v0_5.equals(""))) {
                    boolean v0_7 = com.yunke.common.utils.m.e(com.yunke.common.utils.m.k(p8, p9), com.yunke.common.utils.m.g(p8));
                    if (!v0_7) {
                        return 0;
                    } else {
                        boolean v0_8 = v0_7.getAbsolutePath();
                        com.yunke.common.utils.m.C(p8, p9, v0_8);
                        return v0_8;
                    }
                } else {
                    return v0_5;
                }
            }
        } else {
            int v5 = 0;
            if (!com.yunke.common.utils.m.w(p9)) {
                if (!com.yunke.common.utils.m.v(p9)) {
                    if (com.yunke.common.utils.m.y(p9)) {
                        String[] v9_6 = android.provider.DocumentsContract.getDocumentId(p9).split(":");
                        boolean v0_12 = v9_6[0];
                        if (!"image".equals(v0_12)) {
                            if (!"video".equals(v0_12)) {
                                if ("audio".equals(v0_12)) {
                                    v2 = android.provider.MediaStore$Audio$Media.EXTERNAL_CONTENT_URI;
                                }
                            } else {
                                v2 = android.provider.MediaStore$Video$Media.EXTERNAL_CONTENT_URI;
                            }
                        } else {
                            v2 = android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI;
                        }
                        return com.yunke.common.utils.m.f(p8, v2, "_id=?", new String[] {v9_6[1]}));
                    }
                } else {
                    boolean v0_16 = android.provider.DocumentsContract.getDocumentId(p9);
                    if ((v0_16) && (v0_16.startsWith("raw:"))) {
                        return v0_16.substring(4);
                    }
                    while (v5 < 2) {
                        try {
                            String v4_3 = com.yunke.common.utils.m.f(p8, android.content.ContentUris.withAppendedId(android.net.Uri.parse(new String[] {"content://downloads/public_downloads", "content://downloads/my_downloads"})[v5]), Long.valueOf(v0_16).longValue()), 0, 0);
                        } catch (Exception) {
                            v5++;
                        }
                        if ((v4_3 == null) || (v4_3.equals(""))) {
                        } else {
                            return v4_3;
                        }
                    }
                    boolean v0_19 = com.yunke.common.utils.m.e(com.yunke.common.utils.m.k(p8, p9), com.yunke.common.utils.m.g(p8));
                    if (v0_19) {
                        v2 = v0_19.getAbsolutePath();
                        com.yunke.common.utils.m.C(p8, p9, v2);
                    }
                    return v2;
                }
            } else {
                String v8_5 = android.provider.DocumentsContract.getDocumentId(p9).split(":");
                if ("primary".equalsIgnoreCase(v8_5[0])) {
                    String[] v9_4 = new StringBuilder();
                    v9_4.append(android.os.Environment.getExternalStorageDirectory());
                    v9_4.append("/");
                    v9_4.append(v8_5[1]);
                    return v9_4.toString();
                }
            }
        }
        return 0;
    }

    private static String p(android.content.Context p8, android.net.Uri p9)
    {
        String v0 = 0;
        if (p9 != 0) {
            int v1_2 = p9.getScheme();
            if (v1_2 != 0) {
                if (!"file".equals(v1_2)) {
                    if ("content".equals(v1_2)) {
                        android.database.Cursor v8_1 = p8.getContentResolver().query(p9, new String[] {"_data"}), 0, 0, 0);
                        if (v8_1 != null) {
                            if (v8_1.moveToFirst()) {
                                int v9_2 = v8_1.getColumnIndex("_data");
                                if (v9_2 > -1) {
                                    v0 = v8_1.getString(v9_2);
                                }
                            }
                            v8_1.close();
                        }
                    }
                    return v0;
                } else {
                    return p9.getPath();
                }
            } else {
                return p9.getPath();
            }
        } else {
            return 0;
        }
    }

    public static String q()
    {
        String v0_3;
        if (!android.os.Environment.getExternalStorageState().equals("mounted")) {
            v0_3 = 0;
        } else {
            v0_3 = android.os.Environment.getExternalStorageDirectory();
        }
        return v0_3.toString();
    }

    public static String r()
    {
        try {
            if (!new java.io.File("/storage/emulated/0/.yunke/shenlan").exists()) {
                return "File does not exist";
            } else {
                String[] v2_0 = new String[0];
                return new String(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get("/storage/emulated/0/.yunke/shenlan", v2_0)));
            }
        } catch (java.io.IOException) {
            return "";
        }
    }

    public static long s(String p6)
    {
        StringBuilder v1_3 = new android.media.MediaMetadataRetriever();
        StringBuilder v2_0 = -1;
        try {
            v1_3.setDataSource(p6);
            String v6_15 = v1_3.extractMetadata(9);
        } catch (String v6_4) {
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("---获取语音文件时长失败: ");
            v4_1.append(v6_4.getMessage());
            com.yunke.util.j.d(v4_1.toString());
            try {
                v1_3.release();
            } catch (String v6_8) {
                StringBuilder v1_6 = new StringBuilder();
                v1_6.append("---释放 MediaMetadataRetriever 失败: ");
                v1_6.append(v6_8.getMessage());
                com.yunke.util.j.d(v1_6.toString());
            }
            return v2_0;
        } catch (String v6_7) {
            try {
                v1_3.release();
            } catch (StringBuilder v1_4) {
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append("---释放 MediaMetadataRetriever 失败: ");
                v2_2.append(v1_4.getMessage());
                com.yunke.util.j.d(v2_2.toString());
            }
            throw v6_7;
        }
        if (v6_15 == null) {
            try {
                v1_3.release();
                return -1;
            } catch (String v6_1) {
                StringBuilder v1_2 = new StringBuilder();
                v1_2.append("---释放 MediaMetadataRetriever 失败: ");
                v1_2.append(v6_1.getMessage());
                com.yunke.util.j.d(v1_2.toString());
                return -1;
            }
        } else {
            v2_0 = Long.parseLong(v6_15);
        }
    }

    public static String t(String p1)
    {
        String v1_2 = ((String) com.yunke.common.utils.m.b.get(p1));
        if (android.text.TextUtils.isEmpty(v1_2)) {
            v1_2 = " ";
        }
        return v1_2;
    }

    public static String u(String p3)
    {
        if (p3 != null) {
            int v1_0;
            String v3_2 = new java.io.File(p3).getName();
            int v1_7 = v3_2.lastIndexOf(46);
            if ((v1_7 < 0) || (v1_7 >= (v3_2.length() - 1))) {
                v1_0 = "";
            } else {
                v1_0 = v3_2.substring((v1_7 + 1)).toLowerCase(java.util.Locale.ROOT);
            }
            int v1_4;
            if (v1_0.isEmpty()) {
                v1_4 = 0;
            } else {
                v1_4 = android.webkit.MimeTypeMap.getSingleton().getMimeTypeFromExtension(v1_0);
            }
            if (v1_4 == 0) {
                String v3_1 = java.net.URLConnection.guessContentTypeFromName(v3_2);
                if (v3_1 == null) {
                    return "application/octet-stream";
                } else {
                    return v3_1;
                }
            } else {
                return v1_4;
            }
        } else {
            return "application/octet-stream";
        }
    }

    private static boolean v(android.net.Uri p1)
    {
        return "com.android.providers.downloads.documents".equals(p1.getAuthority());
    }

    private static boolean w(android.net.Uri p1)
    {
        return "com.android.externalstorage.documents".equals(p1.getAuthority());
    }

    private static boolean x(android.net.Uri p1)
    {
        return "com.google.android.apps.photos.content".equals(p1.getAuthority());
    }

    private static boolean y(android.net.Uri p1)
    {
        return "com.android.providers.media.documents".equals(p1.getAuthority());
    }

    public static void z(String p1, int p2)
    {
        com.yunke.common.utils.m.c.put(p1, Integer.valueOf(p2));
        return;
    }
}
