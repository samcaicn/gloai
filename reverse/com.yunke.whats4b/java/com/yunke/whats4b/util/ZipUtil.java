package com.yunke.whats4b.util;
public final class ZipUtil {

    private ZipUtil()
    {
        return;
    }

    private static void addEntry(String p7, java.io.File p8, java.util.zip.ZipOutputStream p9)
    {
        java.io.Closeable[] v7_6 = new StringBuilder().append(p7).append(p8.getName()).toString();
        int v1 = 0;
        if (!p8.isDirectory()) {
            int v3_0 = 0;
            try {
                byte[] v5 = new byte[10240];
                String v6_1 = new java.io.FileInputStream(p8);
                try {
                    java.io.Closeable[] v8_2 = new java.io.BufferedInputStream(v6_1, 10240);
                    try {
                        p9.putNextEntry(new java.util.zip.ZipEntry(v7_6));
                    } catch (java.io.Closeable[] v7_1) {
                        v3_0 = v8_2;
                        java.io.Closeable[] v8_3 = new java.io.Closeable[2];
                        v8_3[0] = v3_0;
                        v8_3[1] = v6_1;
                        com.yunke.whats4b.util.IOUtil.closeQuietly(v8_3);
                        throw v7_1;
                    }
                    while(true) {
                        java.io.Closeable[] v7_3 = v8_2.read(v5, 0, 10240);
                        if (v7_3 == -1) {
                            break;
                        }
                        p9.write(v5, 0, v7_3);
                    }
                    p9.closeEntry();
                    java.io.Closeable[] v7_4 = new java.io.Closeable[2];
                    v7_4[0] = v8_2;
                    v7_4[1] = v6_1;
                    com.yunke.whats4b.util.IOUtil.closeQuietly(v7_4);
                } catch (java.io.Closeable[] v7_1) {
                }
            } catch (java.io.Closeable[] v7_1) {
                v6_1 = 0;
            }
        } else {
            java.io.Closeable[] v8_4 = p8.listFiles();
            int v0_4 = v8_4.length;
            while (v1 < v0_4) {
                com.yunke.whats4b.util.ZipUtil.addEntry(new StringBuilder().append(v7_6).append("/").toString(), v8_4[v1], p9);
                v1++;
            }
        }
        return;
    }

    public static void unzip(String p9)
    {
        Throwable v0_1 = new java.io.File(p9);
        if (v0_1.exists()) {
            java.io.BufferedOutputStream v2_1 = 0;
            try {
                RuntimeException v4_0 = new java.util.zip.ZipInputStream(new java.io.FileInputStream(v0_1));
                try {
                    while(true) {
                        java.io.BufferedOutputStream v5_3 = v4_0.getNextEntry();
                        java.io.BufferedOutputStream v5_2.flush();
                        v2_1 = v5_2;
                    }
                    v4_0.closeEntry();
                    Throwable v0_4 = new java.io.Closeable[2];
                    v0_4[0] = v4_0;
                    v0_4[1] = v2_1;
                    com.yunke.whats4b.util.IOUtil.closeQuietly(v0_4);
                } catch (Throwable v0_3) {
                    v5_2 = v2_1;
                    v2_1 = v4_0;
                    try {
                        com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("ZipUtil unzip caught >").append(v0_3.toString()).toString(), v0_3);
                        throw new RuntimeException(v0_3);
                    } catch (Throwable v0_2) {
                        java.io.Closeable[] v1_1 = new java.io.Closeable[2];
                        v1_1[0] = v2_1;
                        v1_1[1] = v5_2;
                        com.yunke.whats4b.util.IOUtil.closeQuietly(v1_1);
                        throw v0_2;
                    }
                } catch (Throwable v0_2) {
                    v5_2 = v2_1;
                    v2_1 = v4_0;
                }
                if ((v5_3 == null) || (v5_3.isDirectory())) {
                } else {
                    byte[] v6_2 = new java.io.File(v0_1.getParent(), v5_3.getName());
                    if (!v6_2.getParentFile().exists()) {
                        v6_2.getParentFile().mkdirs();
                    }
                    v5_2 = new java.io.BufferedOutputStream(new java.io.FileOutputStream(v6_2));
                    try {
                        byte[] v6_3 = new byte[10240];
                    } catch (Throwable v0_3) {
                    } catch (Throwable v0_2) {
                    }
                    while(true) {
                        int v7_3 = v4_0.read(v6_3, 0, 10240);
                        if (v7_3 == -1) {
                            break;
                        }
                        v5_2.write(v6_3, 0, v7_3);
                    }
                }
            } catch (Throwable v0_3) {
                v5_2 = 0;
            } catch (Throwable v0_2) {
                v5_2 = 0;
            }
        }
        return;
    }

    public static boolean zip(String p8)
    {
        java.io.Closeable[] v0_1 = new java.io.File(p8);
        if (v0_1.exists()) {
            Throwable v2_2 = new java.io.File(v0_1.getParent(), new StringBuilder().append(v0_1.getName()).append(".zip").toString());
            if (v2_2.exists()) {
                v2_2.delete();
            }
            try {
                int v5_1 = new java.io.FileOutputStream(v2_2);
                try {
                    Throwable v2_3 = new java.util.zip.ZipOutputStream(new java.io.BufferedOutputStream(v5_1));
                    try {
                        com.yunke.whats4b.util.ZipUtil.addEntry("/", v0_1, v2_3);
                        Throwable v8_10 = new java.io.Closeable[2];
                        v8_10[0] = v2_3;
                        v8_10[1] = v5_1;
                        com.yunke.whats4b.util.IOUtil.closeQuietly(v8_10);
                    } catch (Throwable v8_8) {
                        com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("ZipUtil zip caught >").append(v8_8.toString()).toString(), v8_8);
                        Throwable v8_12 = new java.io.Closeable[2];
                        v8_12[0] = v2_3;
                        v8_12[1] = v5_1;
                        com.yunke.whats4b.util.IOUtil.closeQuietly(v8_12);
                        return 0;
                    }
                } catch (java.io.Closeable[] v0_3) {
                    v2_3 = 0;
                    v8_8 = v0_3;
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("ZipUtil zip caught >").append(v8_8.toString()).toString(), v8_8);
                    v8_12 = new java.io.Closeable[2];
                    v8_12[0] = v2_3;
                    v8_12[1] = v5_1;
                    com.yunke.whats4b.util.IOUtil.closeQuietly(v8_12);
                    return 0;
                } catch (java.io.Closeable[] v0_2) {
                    v2_3 = 0;
                    Throwable v8_7 = v0_2;
                    java.io.Closeable[] v0_5 = new java.io.Closeable[2];
                    v0_5[0] = v2_3;
                    v0_5[1] = v5_1;
                    com.yunke.whats4b.util.IOUtil.closeQuietly(v0_5);
                    throw v8_7;
                }
            } catch (java.io.Closeable[] v0_3) {
                v2_3 = 0;
                v5_1 = 0;
            } catch (java.io.Closeable[] v0_2) {
                v2_3 = 0;
                v5_1 = 0;
            } catch (Throwable v8_7) {
            }
        }
        return 1;
    }

    public static boolean zip1(String p8, String p9)
    {
        java.io.Closeable[] v0_1 = new java.io.File(p8);
        if (v0_1.exists()) {
            com.yunke.whats4b.util.YunkeUtil.detectUploadDir();
            Exception v8_9 = new java.io.File(com.yunke.whats4b.other.MyDBConsts.DOU_YIN_FILE_PATH, p9);
            if (v8_9.exists()) {
                v8_9.delete();
            }
            try {
                Exception v4_1 = new java.io.FileOutputStream(v8_9);
                try {
                    Exception v8_2 = new java.util.zip.ZipOutputStream(new java.io.BufferedOutputStream(v4_1));
                    try {
                        com.yunke.whats4b.util.ZipUtil.addEntry("/", v0_1, v8_2);
                        Exception v9_6 = new java.io.Closeable[2];
                        v9_6[0] = v8_2;
                        v9_6[1] = v4_1;
                        com.yunke.whats4b.util.IOUtil.closeQuietly(v9_6);
                    } catch (Exception v9_4) {
                        com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("ZipUtil zip caught >").append(v9_4.toString()).toString(), v9_4);
                        Exception v9_7 = new java.io.Closeable[2];
                        v9_7[0] = v8_2;
                        v9_7[1] = v4_1;
                        com.yunke.whats4b.util.IOUtil.closeQuietly(v9_7);
                        return 0;
                    }
                } catch (Exception v8_7) {
                    v9_4 = v8_7;
                    v8_2 = 0;
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("ZipUtil zip caught >").append(v9_4.toString()).toString(), v9_4);
                    v9_7 = new java.io.Closeable[2];
                    v9_7[0] = v8_2;
                    v9_7[1] = v4_1;
                    com.yunke.whats4b.util.IOUtil.closeQuietly(v9_7);
                    return 0;
                } catch (Exception v8_6) {
                    Exception v9_3 = v8_6;
                    v8_2 = 0;
                    java.io.Closeable[] v0_3 = new java.io.Closeable[2];
                    v0_3[0] = v8_2;
                    v0_3[1] = v4_1;
                    com.yunke.whats4b.util.IOUtil.closeQuietly(v0_3);
                    throw v9_3;
                }
            } catch (Exception v8_3) {
                v4_1 = 0;
                v9_4 = v8_3;
                v8_2 = 0;
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("ZipUtil zip caught >").append(v9_4.toString()).toString(), v9_4);
                v9_7 = new java.io.Closeable[2];
                v9_7[0] = v8_2;
                v9_7[1] = v4_1;
                com.yunke.whats4b.util.IOUtil.closeQuietly(v9_7);
                return 0;
            } catch (Exception v8_1) {
                v4_1 = 0;
                v9_3 = v8_1;
                v8_2 = 0;
            } catch (Exception v9_3) {
            }
        }
        return 1;
    }

    public static void zipFiles(java.io.File[] p10, java.io.File p11)
    {
        if (!p11.exists()) {
            try {
                p11.createNewFile();
            } catch (java.io.FileInputStream v0_3) {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("ZipUtil zipFiles caught >").append(v0_3.toString()).toString(), v0_3);
            }
        }
        java.io.FileInputStream v0_1 = 0;
        try {
            java.io.FileOutputStream v3_4 = new java.io.FileOutputStream(p11);
            String v11_2 = new java.util.zip.ZipOutputStream(v3_4);
            int v5 = 0;
        } catch (Exception v10_1) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("ZipUtil zipFiles caught >").append(v10_1.toString()).toString(), v10_1);
            return;
        }
        while (v5 < p10.length) {
            v0_1 = new java.io.FileInputStream(p10[v5]);
            v11_2.putNextEntry(new java.util.zip.ZipEntry(new StringBuilder().append(System.currentTimeMillis()).append("_zip_").append(p10[v5].getName()).toString()));
            byte[] v6_5 = new byte[1024];
            while(true) {
                int v7_6 = v0_1.read(v6_5);
                if (v7_6 <= 0) {
                    break;
                }
                v11_2.write(v6_5, 0, v7_6);
            }
            v5++;
        }
        v11_2.closeEntry();
        v11_2.close();
        v0_1.close();
        v3_4.close();
        return;
    }

    public static void zipHead(java.util.List p15, java.io.File p16, boolean p17, android.content.Context p18)
    {
        if (p16.exists()) {
            p16.delete();
        }
        if ((p15 != null) && (p15.size() > 0)) {
            try {
                p16.createNewFile();
            } catch (java.io.FileInputStream v0_3) {
                java.io.FileOutputStream v5_0 = v0_3;
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("ZipUtil zipHead caught >").append(v5_0.toString()).toString(), v5_0);
            }
            java.io.FileInputStream v0_1 = 0;
            try {
                java.io.FileOutputStream v5_2 = new java.io.FileOutputStream(p16);
                java.util.zip.ZipOutputStream v6_3 = new java.util.zip.ZipOutputStream(v5_2);
            } catch (java.io.FileInputStream v0_46) {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("ZipUtil zipHead caught >").append(v0_46.toString()).toString(), v0_46);
            }
            if (p17 == null) {
                java.io.File v17_1;
                int v10_28 = com.yunke.whats4b.util.YunkeUtil.getWhatsAppLoginUserByPath(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH, p18);
                java.io.FileInputStream v1_14 = com.yunke.whats4b.util.YunkeUtil.getWhatsAppLoginUserByPath(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_DIR_PATH, p18);
                if ((v10_28 == 0) || (android.text.TextUtils.isEmpty(v10_28.getUid()))) {
                    v17_1 = v10_28;
                } else {
                    long v12_9 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_HEAD_DIR_PATH).append("me.j").toString());
                    if (!v12_9.exists()) {
                    } else {
                        java.io.FileInputStream v0_49 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_HEAD_DIR_PATH).append(v10_28.getUid()).toString());
                        v12_9.renameTo(v0_49);
                        long v12_11 = new java.io.FileInputStream(v0_49);
                        v17_1 = v10_28;
                        v6_3.putNextEntry(new java.util.zip.ZipEntry(new StringBuilder().append(System.currentTimeMillis()).append("_zip_").append(v0_49.getName()).toString()));
                        java.io.FileInputStream v0_53 = new byte[1024];
                        while(true) {
                            int v9_21 = v12_11.read(v0_53);
                            if (v9_21 <= 0) {
                                break;
                            }
                            v6_3.write(v0_53, 0, v9_21);
                        }
                        v6_3.closeEntry();
                        v0_1 = v12_11;
                    }
                }
                if ((v1_14 != null) && (!android.text.TextUtils.isEmpty(v1_14.getUid()))) {
                    java.io.FileInputStream v1_4 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_HEAD_DIR_PATH).append("me.j").toString());
                    if (v1_4.exists()) {
                        java.io.FileInputStream v0_4 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_HEAD_DIR_PATH).append(v17_1.getUid()).toString());
                        v1_4.renameTo(v0_4);
                        java.io.FileInputStream v1_6 = new java.io.FileInputStream(v0_4);
                        v6_3.putNextEntry(new java.util.zip.ZipEntry(new StringBuilder().append(System.currentTimeMillis()).append("_zip_").append(v0_4.getName()).toString()));
                        java.io.FileInputStream v0_9 = new byte[1024];
                        while(true) {
                            int v9_13 = v1_6.read(v0_9);
                            if (v9_13 <= 0) {
                                break;
                            }
                            v6_3.write(v0_9, 0, v9_13);
                        }
                        v6_3.closeEntry();
                        v0_1 = v1_6;
                    }
                }
            }
            java.io.FileInputStream v1_7 = p15.iterator();
            int v9_14 = v0_1;
            while (v1_7.hasNext()) {
                java.io.FileInputStream v0_20 = ((com.yunke.whats4b.bean.WhatsAppHead) v1_7.next());
                com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("ZipUtil zipHead uid:").append(v0_20.getUid()).toString());
                int v10_13 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_HEAD_DIR_PATH).append(v0_20.getUid()).append(".j").toString());
                if (!v10_13.exists()) {
                    com.yunke.util.YunkeLog.v("WhatsAppBusiness", "ZipUtil zipHead1");
                    v10_13 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_HEAD_DIR_PATH).append(v0_20.getUid()).append(".j").toString());
                }
                if (v10_13.exists()) {
                    java.io.FileInputStream v0_28 = v10_13.getAbsolutePath();
                    int v11_14 = new java.io.File(v0_28.substring(0, (v0_28.length() - 2)));
                    v10_13.renameTo(v11_14);
                    com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("ZipUtil zipHead3:").append(v11_14.getAbsolutePath()).toString());
                    if (v11_14.exists()) {
                        com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("ZipUtil zipHead5:").append(v11_14.getName()).toString());
                        v9_14 = new java.io.FileInputStream(v11_14);
                        v6_3.putNextEntry(new java.util.zip.ZipEntry(new StringBuilder().append(System.currentTimeMillis()).append("_zip_").append(v11_14.getName()).toString()));
                        java.io.FileInputStream v0_43 = new byte[1024];
                        while(true) {
                            int v10_24 = v9_14.read(v0_43);
                            if (v10_24 <= 0) {
                                break;
                            }
                            v6_3.write(v0_43, 0, v10_24);
                        }
                    } else {
                        com.yunke.util.YunkeLog.v("WhatsAppBusiness", "ZipUtil zipHead4");
                    }
                } else {
                    com.yunke.util.YunkeLog.v("WhatsAppBusiness", "ZipUtil zipHead2");
                }
            }
            try {
                v6_3.close();
            } catch (java.io.FileInputStream v0_12) {
                java.io.FileInputStream v1_8 = v0_12;
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("ZipUtil zipHead zipOutputStream close caught >").append(v1_8.toString()).toString(), v1_8);
            }
            if (v9_14 != 0) {
                v9_14.close();
            }
            v5_2.close();
        }
        return;
    }
}
