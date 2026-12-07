package com.yunke.whats4b.util;
public class FileOpreateUtils {

    public FileOpreateUtils()
    {
        return;
    }

    private static boolean checkFileCanRead(java.io.File p8)
    {
        Throwable v2_1 = 0;
        if (p8 != null) {
            if (p8.canRead()) {
                Exception v3_6 = 0;
                try {
                    StringBuilder v4_0 = new java.io.RandomAccessFile(p8, "rws");
                    try {
                        com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("FileOpreateUtils.checkFileCanRead: file cann be read. ").append(p8.getAbsolutePath()).toString());
                        v2_1 = 1;
                        try {
                            v4_0.close();
                        } catch (Exception v3_10) {
                            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("FileOpreateUtils.checkFileCanRead: close random file caught exception. ").append(p8.getAbsolutePath()).toString(), v3_10);
                        }
                        return 1;
                    } catch (Exception v3_0) {
                        com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("FileOpreateUtils.checkFileCanRead: create random file caught exception. ").append(p8.getAbsolutePath()).toString(), v3_0);
                        if (v4_0 != null) {
                            try {
                                v4_0.close();
                            } catch (Exception v3_9) {
                                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("FileOpreateUtils.checkFileCanRead: close random file caught exception. ").append(p8.getAbsolutePath()).toString(), v3_9);
                            }
                        }
                        return v2_1;
                    }
                } catch (StringBuilder v4_1) {
                    v4_0 = 0;
                    v3_0 = v4_1;
                } catch (Throwable v2_0) {
                    if (v3_6 != null) {
                        try {
                            v3_6.close();
                        } catch (Exception v3_7) {
                            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("FileOpreateUtils.checkFileCanRead: close random file caught exception. ").append(p8.getAbsolutePath()).toString(), v3_7);
                        }
                    }
                    throw v2_0;
                } catch (Throwable v2_0) {
                    v3_6 = v4_0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static boolean checkFileCanRead(String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            int v0_4 = new java.io.File(p5);
            if (v0_4.exists()) {
                if (!v0_4.isDirectory()) {
                    return com.yunke.whats4b.util.FileOpreateUtils.checkFileCanRead(v0_4);
                } else {
                    int v5_3 = v0_4.listFiles();
                    if ((v5_3 != 0) && (v5_3.length != 0)) {
                        int v2 = 0;
                        while (v2 < v5_3.length) {
                            boolean v3_0 = v5_3[v2];
                            if (!v3_0.isDirectory()) {
                                if (!com.yunke.whats4b.util.FileOpreateUtils.checkFileCanRead(v3_0)) {
                                    return 0;
                                }
                            } else {
                                if (!com.yunke.whats4b.util.FileOpreateUtils.checkFileCanRead(v3_0.getAbsolutePath())) {
                                    return 0;
                                }
                            }
                            v2++;
                        }
                        return 1;
                    } else {
                        return 0;
                    }
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private static boolean checkFileCanReadWithLock(String p12)
    {
        Exception v3_0 = 0;
        java.nio.channels.FileChannel v4 = 0;
        try {
            int v5_0 = new java.io.FileInputStream(p12);
            try {
                v4 = v5_0.getChannel();
            } catch (Exception v12_6) {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", "FileOpreateUtils.checkFileCanReadWithLock: caught exception. ", v12_6);
                if (v4 != null) {
                    try {
                        v4.close();
                    } catch (Exception v12_8) {
                        com.yunke.util.YunkeLog.e("WhatsAppBusiness", "FileOpreateUtils.checkFileCanReadWithLock: close channel caught exception. ", v12_8);
                    }
                }
                if (v5_0 != 0) {
                    try {
                        v5_0.close();
                    } catch (Exception v12_9) {
                        com.yunke.util.YunkeLog.e("WhatsAppBusiness", "FileOpreateUtils.checkFileCanReadWithLock: close file caught exception. ", v12_9);
                    }
                }
                return v3_0;
            }
            Exception v12_1 = v4.tryLock(0, 9223372036854775807, 1);
            v3_0 = 1;
            if (v12_1 != null) {
                try {
                    v12_1.release();
                } catch (Exception v12_12) {
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", "FileOpreateUtils.checkFileCanReadWithLock: close lock caught exception. ", v12_12);
                }
            }
            if (v4 != null) {
                try {
                    v4.close();
                } catch (Exception v12_13) {
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", "FileOpreateUtils.checkFileCanReadWithLock: close channel caught exception. ", v12_13);
                }
                v5_0.close();
                return 1;
            }
            try {
            } catch (Exception v12_14) {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", "FileOpreateUtils.checkFileCanReadWithLock: close file caught exception. ", v12_14);
            }
            return 1;
        } catch (Exception v12_6) {
            v5_0 = 0;
        } catch (Exception v12_7) {
            v5_0 = 0;
            if (v4 != null) {
                try {
                    v4.close();
                } catch (Exception v3_1) {
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", "FileOpreateUtils.checkFileCanReadWithLock: close channel caught exception. ", v3_1);
                }
            }
            if (v5_0 != 0) {
                try {
                    v5_0.close();
                } catch (Exception v1_1) {
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", "FileOpreateUtils.checkFileCanReadWithLock: close file caught exception. ", v1_1);
                }
            }
            throw v12_7;
        } catch (Exception v12_7) {
        }
    }

    public static boolean copyDir(String p5, String p6, Boolean p7, String p8)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            if (!android.text.TextUtils.isEmpty(p6)) {
                String v0_6 = new java.io.File(p5);
                java.io.File v2_0 = new java.io.File(p6);
                if (v0_6.exists()) {
                    if (v2_0.exists()) {
                        if (!v0_6.isFile()) {
                            if (!v0_6.isDirectory()) {
                                com.yunke.util.YunkeLog.e(p8, new StringBuilder().append("copyDir: src is unknown type. from=").append(p5).append(" to=").append(p6).toString());
                                return 0;
                            } else {
                                if (!v2_0.isFile()) {
                                    if (!v2_0.isDirectory()) {
                                        com.yunke.util.YunkeLog.e(p8, new StringBuilder().append("copyDir: dest is unknown type. from=").append(p5).append(" to=").append(p6).toString());
                                        return 0;
                                    } else {
                                        return com.yunke.whats4b.util.FileOpreateUtils.doCopyDir(v0_6, v2_0, p7, p8);
                                    }
                                } else {
                                    com.yunke.util.YunkeLog.e(p8, new StringBuilder().append("copyDir: src is dir, but dest is file. from=").append(p5).append(" to=").append(p6).toString());
                                    return 0;
                                }
                            }
                        } else {
                            return com.yunke.whats4b.util.FileOpreateUtils.copyfile(p5, p6, p7, p8);
                        }
                    } else {
                        com.yunke.util.YunkeLog.v(p8, new StringBuilder().append("copyDir: dest does not exit. from=").append(p5).append(" to=").append(p6).toString());
                        return 0;
                    }
                } else {
                    com.yunke.util.YunkeLog.e(p8, new StringBuilder().append("copyDir: src does not exit. from=").append(p5).append(" to=").append(p6).toString());
                    return 0;
                }
            } else {
                com.yunke.util.YunkeLog.e(p8, "copyDir: invalid to file name.");
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e(p8, "copyDir: invalid from file name.");
            return 0;
        }
    }

    public static boolean copyfile(java.io.File p6, java.io.File p7, Boolean p8, String p9)
    {
        if (p6.exists()) {
            if (p6.isFile()) {
                if (p6.canRead()) {
                    if (!p7.getParentFile().exists()) {
                        p7.getParentFile().mkdirs();
                    }
                    if ((p7.exists()) && (p8.booleanValue())) {
                        p7.delete();
                    }
                    String v8_14 = 0;
                    try {
                        String v1_7 = new java.io.FileInputStream(p6);
                        try {
                            int v3_0 = new java.io.FileOutputStream(p7);
                            try {
                                int v6_11;
                                if (p6.length() < 209715200) {
                                    v6_11 = new byte[20971520];
                                } else {
                                    v6_11 = new byte[104857600];
                                }
                            } catch (int v6_7) {
                                v8_14 = v1_7;
                                try {
                                    com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("copyfile caught > ").append(v6_7.toString()).toString(), v6_7);
                                } catch (int v6_6) {
                                    if (v8_14 != null) {
                                        try {
                                            v8_14.close();
                                        } catch (Exception v7_18) {
                                            com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("copyfile caught > ").append(v7_18.toString()).toString(), v7_18);
                                        }
                                    }
                                    if (v3_0 != 0) {
                                        try {
                                            v3_0.close();
                                        } catch (Exception v7_19) {
                                            com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("copyfile caught > ").append(v7_19.toString()).toString(), v7_19);
                                        }
                                    }
                                    throw v6_6;
                                }
                                if (v8_14 != null) {
                                    try {
                                        v8_14.close();
                                    } catch (int v6_13) {
                                        com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("copyfile caught > ").append(v6_13.toString()).toString(), v6_13);
                                    }
                                }
                                if (v3_0 != 0) {
                                    try {
                                        v3_0.close();
                                    } catch (int v6_1) {
                                        com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("copyfile caught > ").append(v6_1.toString()).toString(), v6_1);
                                    }
                                }
                                return 0;
                            } catch (int v6_6) {
                                v8_14 = v1_7;
                            }
                            while(true) {
                                Exception v7_12 = v1_7.read(v6_11);
                                if (v7_12 <= null) {
                                    break;
                                }
                                v3_0.write(v6_11, 0, v7_12);
                            }
                            try {
                                v1_7.close();
                                try {
                                    v3_0.close();
                                } catch (Exception v7_11) {
                                    com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("copyfile caught > ").append(v7_11.toString()).toString(), v7_11);
                                }
                                return 1;
                            } catch (Exception v7_10) {
                                com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("copyfile caught > ").append(v7_10.toString()).toString(), v7_10);
                            }
                        } catch (int v6_7) {
                            v3_0 = 0;
                        } catch (int v6_6) {
                            v3_0 = 0;
                        }
                    } catch (int v6_7) {
                        v3_0 = 0;
                    } catch (int v6_6) {
                        v3_0 = 0;
                    }
                } else {
                    com.yunke.util.YunkeLog.e(p9, "copyfile fromFile can not read");
                    return 0;
                }
            } else {
                com.yunke.util.YunkeLog.e(p9, "copyfile fromFile is not a file.");
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e(p9, "copyfile fromFile not exist");
            return 0;
        }
    }

    public static boolean copyfile(String p2, String p3, Boolean p4, String p5)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            if (!android.text.TextUtils.isEmpty(p3)) {
                return com.yunke.whats4b.util.FileOpreateUtils.copyfile(new java.io.File(p2), new java.io.File(p3), p4, p5);
            } else {
                com.yunke.util.YunkeLog.e(p5, "copyfile: invalid to file.");
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e(p5, "copyfile: invalid from file.");
            return 0;
        }
    }

    private static boolean doCopyDir(java.io.File p9, java.io.File p10, Boolean p11, String p12)
    {
        String v0_0 = p9.listFiles();
        int v1 = 0;
        if ((v0_0 != null) && (v0_0.length != 0)) {
            String v3_2 = p10.getAbsolutePath();
            if (!v3_2.endsWith("/")) {
                v3_2 = new StringBuilder().append(v3_2).append("/").toString();
            }
            int v5_3 = v0_0.length;
            while (v1 < v5_3) {
                String v6_2 = v0_0[v1];
                if ((v6_2 != null) && (v6_2.exists())) {
                    String v7_3 = new StringBuilder().append(v3_2).append(v6_2.getName()).toString();
                    if (!v6_2.isFile()) {
                        if (v6_2.isDirectory()) {
                            if (!v7_3.endsWith("/")) {
                                v7_3 = new StringBuilder().append(v7_3).append("/").toString();
                            }
                            com.yunke.whats4b.util.FileUtil.makeDir(v7_3);
                            if (!com.yunke.whats4b.util.FileOpreateUtils.copyDir(v6_2.getAbsolutePath(), v7_3, p11, p12)) {
                                com.yunke.util.YunkeLog.e(p12, new StringBuilder().append("doCopyDir: copy src dir failed. from=").append(p9.getAbsolutePath()).append(" to=").append(p10.getAbsolutePath()).toString());
                            }
                        }
                    } else {
                        if (!com.yunke.whats4b.util.FileOpreateUtils.copyfile(v6_2.getAbsolutePath(), v7_3, p11, p12)) {
                            com.yunke.util.YunkeLog.e(p12, new StringBuilder().append("doCopyDir: copy src file failed. from=").append(p9.getAbsolutePath()).append(" to=").append(p10.getAbsolutePath()).toString());
                        }
                    }
                }
                v1++;
            }
            return 1;
        } else {
            com.yunke.util.YunkeLog.e(p12, new StringBuilder().append("doCopyDir: src dir is empty. from=").append(p9.getAbsolutePath()).append(" to=").append(p10.getAbsolutePath()).toString());
            return 0;
        }
    }
}
