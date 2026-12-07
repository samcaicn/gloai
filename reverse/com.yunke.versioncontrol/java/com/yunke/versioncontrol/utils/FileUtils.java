package com.yunke.versioncontrol.utils;
public class FileUtils {
    private static final char[] HEX_DIGITS = None;
    private static final String TAG = "FileUtils";
    public static final String YUNKE_APP = "/storage/emulated/0/backup_yunke/app";
    public static final String YUNKE_APP_ROOT = "/storage/emulated/0/backup_yunke/";

    static FileUtils()
    {
        com.yunke.versioncontrol.utils.FileUtils.HEX_DIGITS = "0123456789abcdef".toCharArray();
        return;
    }

    public FileUtils()
    {
        return;
    }

    private static String bytesToHexString(byte[] p6)
    {
        if ((p6 != null) && (p6.length != 0)) {
            StringBuilder v0_2 = new StringBuilder((p6.length * 2));
            int v1_2 = p6.length;
            int v2 = 0;
            while (v2 < v1_2) {
                char v3_0 = p6[v2];
                char[] v5 = com.yunke.versioncontrol.utils.FileUtils.HEX_DIGITS;
                v0_2.append(v5[((v3_0 & 255) >> 4)]);
                v0_2.append(v5[(v3_0 & 15)]);
                v2++;
            }
            return v0_2.toString();
        } else {
            return 0;
        }
    }

    public static boolean copyFile(String p4, String p5, boolean p6)
    {
        java.nio.file.StandardCopyOption v2_4 = new String[0];
        String v4_6 = java.nio.file.Paths.get(p4, v2_4);
        java.nio.file.StandardCopyOption v2_5 = new String[0];
        java.io.PrintStream v5_2 = java.nio.file.Paths.get(p5, v2_5);
        java.nio.file.StandardCopyOption v2_6 = new java.nio.file.LinkOption[0];
        if (!java.nio.file.Files.notExists(v4_6, v2_6)) {
            java.nio.file.StandardCopyOption v2_1 = new java.nio.file.LinkOption[0];
            if ((!java.nio.file.Files.exists(v5_2, v2_1)) || (p6 != null)) {
                java.nio.file.CopyOption[] v6_1 = new java.nio.file.CopyOption[1];
                v6_1[0] = java.nio.file.StandardCopyOption.REPLACE_EXISTING;
                java.nio.file.Files.copy(v4_6, v5_2, v6_1);
                return 1;
            } else {
                com.elvishew.xlog.XLog$Log.i("FileUtils", "copyFile target file exists");
                return 0;
            }
        } else {
            com.elvishew.xlog.XLog$Log.i("FileUtils", "copyFile source file not exists");
            return 0;
        }
    }

    public static String covert2BKBMG(long p3)
    {
        String v3_7 = ((((double) p3) / 4652218415073722368) / 4652218415073722368);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append((((double) Math.round((v3_7 * 4636737291354636288))) / 4636737291354636288));
        v0_2.append("M/S");
        return v0_2.toString();
    }

    public static boolean createDir(String p1)
    {
        java.io.File v0_1 = new java.io.File(p1);
        if ((v0_1.exists()) && (v0_1.isDirectory())) {
            return 1;
        } else {
            return v0_1.mkdirs();
        }
    }

    public static void deleteFile(String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            java.io.File v0_2 = new java.io.File(p5);
            if (v0_2.exists()) {
                if (v0_2.isDirectory()) {
                    java.io.File[] v5_1 = v0_2.listFiles();
                    if ((v5_1 != null) && (v5_1.length > 0)) {
                        int v1_1 = v5_1.length;
                        int v2 = 0;
                        while (v2 < v1_1) {
                            String v3_0 = v5_1[v2];
                            if (v3_0.exists()) {
                                if (!v3_0.isDirectory()) {
                                    v3_0.delete();
                                } else {
                                    com.yunke.versioncontrol.utils.FileUtils.deleteFile(v3_0.getAbsolutePath());
                                }
                            }
                            v2++;
                        }
                    }
                }
                v0_2.delete();
                return;
            }
        }
        return;
    }

    public static String getApkMD5(java.io.File p7)
    {
        if ((p7 != null) && ((p7.isFile()) && (p7.exists()))) {
            try {
                Throwable v1_0 = java.security.MessageDigest.getInstance("MD5");
                java.io.FileInputStream v2_1 = new java.io.FileInputStream(p7);
                try {
                    byte[] v3 = new byte[8192];
                } catch (String v7_2) {
                    try {
                        v2_1.close();
                    } catch (Throwable v1_1) {
                        v7_2.addSuppressed(v1_1);
                    }
                    throw v7_2;
                }
                while(true) {
                    int v5 = v2_1.read(v3, 0, 8192);
                    if (v5 == -1) {
                        break;
                    }
                    v1_0.update(v3, 0, v5);
                }
                v2_1.close();
                return com.yunke.versioncontrol.utils.FileUtils.bytesToHexString(v1_0.digest());
            } catch (String v7_5) {
                v7_5.printStackTrace();
            }
        }
        return 0;
    }

    public static android.content.pm.PackageInfo getApkPackageInfo(String p1, android.content.Context p2)
    {
        try {
            return p2.getPackageManager().getPackageArchiveInfo(p1, 1);
        } catch (int v1_3) {
            B2.a.v(v1_3, new StringBuilder("getApkPackageName caught > "), "FileUtils", v1_3);
            return 0;
        }
    }

    public static String getApkPackageName(String p1, android.content.Context p2)
    {
        try {
            String v1_4 = p2.getPackageManager().getPackageArchiveInfo(p1, 1);
        } catch (String v1_5) {
            B2.a.v(v1_5, new StringBuilder("getApkPackageName caught > "), "FileUtils", v1_5);
            return "";
        }
        if (v1_4 == null) {
            return "";
        } else {
            String v1_2 = v1_4.applicationInfo.packageName;
            if (android.text.TextUtils.isEmpty(v1_2)) {
                return "";
            } else {
                return v1_2;
            }
        }
    }

    public static String getFileNameFromInfo(com.yunke.versioncontrol.model.DownloadInfo p5)
    {
        String v0_1 = new StringBuilder();
        String v1_2 = cn.hutool.crypto.digest.MD5.create();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append(p5.pkg);
        v2_1.append(p5.url);
        v2_1.append(p5.version);
        v2_1.append(p5.versionCode);
        v0_1.append(v1_2.digestHex(v2_1.toString()));
        v0_1.append(".apk");
        String v5_4 = v0_1.toString();
        String v0_3 = new StringBuilder("getFileNameFromDownloadInfo:");
        v0_3.append(v5_4);
        com.elvishew.xlog.XLog$Log.d("FileUtils", v0_3.toString());
        return v5_4;
    }

    public static String getFilePath()
    {
        return "/storage/emulated/0/backup_yunke/app";
    }

    public static boolean parseUninstallApkInfo(android.content.Context p5, String p6)
    {
        if (!android.text.TextUtils.isEmpty(p6)) {
            int v1_4 = new java.io.File(p6);
            if ((v1_4.exists()) && (v1_4.isFile())) {
                if (v1_4.canRead()) {
                    String v5_2 = p5.getPackageManager().getPackageArchiveInfo(p6, 1);
                    if (v5_2 == null) {
                        com.elvishew.xlog.XLog$Log.w("FileUtils", "parseUninstallApkInfo: getPackageArchiveInfo returns null");
                        return 0;
                    } else {
                        String v6_2 = new StringBuilder("parseUninstallApkInfo success: ");
                        v6_2.append(v5_2.packageName);
                        com.elvishew.xlog.XLog$Log.d("FileUtils", v6_2.toString());
                        return 1;
                    }
                } else {
                    String v5_8 = new StringBuilder("parseUninstallApkInfo: apk file cannot read: ");
                    v5_8.append(p6);
                    com.elvishew.xlog.XLog$Log.w("FileUtils", v5_8.toString());
                    return 0;
                }
            } else {
                String v5_11 = new StringBuilder("parseUninstallApkInfo: apk file not exists: ");
                v5_11.append(p6);
                com.elvishew.xlog.XLog$Log.w("FileUtils", v5_11.toString());
                return 0;
            }
        } else {
            com.elvishew.xlog.XLog$Log.w("FileUtils", "parseUninstallApkInfo: archiveFilePath is empty");
            return 0;
        }
    }

    public static String readContentFromFile(java.io.File p3)
    {
        String v0_7;
        String v0_5 = new StringBuilder("check file.exists():");
        v0_5.append(p3.exists());
        com.elvishew.xlog.XLog$Log.d("FileUtils", v0_5.toString());
        if ((!p3.exists()) || (!p3.isFile())) {
            v0_7 = "";
        } else {
            try {
                String v0_4 = new java.io.FileInputStream(p3);
                Exception v3_2 = new byte[v0_4.available()];
                v0_4.read(v3_2);
                v0_7 = new String(v3_2, "UTF-8");
            } catch (Exception v3_3) {
                v3_3.printStackTrace();
            }
        }
        com.elvishew.xlog.XLog$Log.d("FileUtils", "readContentFromFile is :".concat(v0_7));
        return v0_7;
    }

    public static void shareLogFile(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.versioncontrol.activity.ShareLogActivity));
        return;
    }
}
