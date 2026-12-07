package com.yunke.whats4b.util;
public class FileUtil {
    private static final String TAG = "FileUtil";

    public FileUtil()
    {
        return;
    }

    private static String addRetryUploadCount(String p0, String p1)
    {
        return com.yunke.whats4b.util.FileUtil.parseRetryUploadTimesFileName(com.yunke.whats4b.util.FileUtil.removeExtFileName(p0), p1);
    }

    public static void backupChatRecord(String p16, android.content.Context p17)
    {
        String v6_10 = new Object[1];
        v6_10[0] = Integer.valueOf(0);
        if (com.yunke.whats4b.util.OtherUtils.getIntFromString(com.yunke.whats4b.util.YunkeUtil.getConfigStringValue("BACKUP_CHAT_RECORD", p17, String.format("%d", v6_10)), 0) != 0) {
            if (!android.text.TextUtils.isEmpty(p16)) {
                if (new java.io.File(p16).exists()) {
                    String v6_7 = com.yunke.whats4b.other.MyDBConsts.MYDB_CHAT_RECORD_BACKUP_PATH;
                    String v9_2 = new java.io.File(v6_7);
                    if (!v9_2.exists()) {
                        v9_2.mkdirs();
                    }
                    String v9_3 = com.yunke.whats4b.util.FileUtil.parseFileName(p16);
                    String v6_13 = new StringBuilder().append(v6_7).append(com.yunke.whats4b.util.FileUtil.removeExtFileName(v9_3)).append("_").append(new java.text.SimpleDateFormat("yyyy-MM-dd-HH-mm-ss-SSS").format(java.util.Calendar.getInstance().getTime())).append(com.yunke.whats4b.util.FileUtil.parseExtFileName(v9_3, 1)).toString();
                    com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("backupChatRecord: from ").append(p16).append(" to ").append(v6_13).toString());
                    int v11_2 = 0;
                    try {
                        int v12_1 = new java.io.FileInputStream(p16);
                        try {
                            int v13_0 = new java.io.InputStreamReader(v12_1);
                            try {
                                String v14_1 = new java.io.BufferedReader(v13_0);
                                try {
                                    int v15_0 = new java.io.FileWriter(v6_13);
                                    try {
                                        while(true) {
                                            StringBuilder v0_3 = v14_1.readLine();
                                            StringBuilder v0_38 = new StringBuilder().append(com.yunke.util.AES.getInstance().encrypt(v0_3.getBytes("UTF8"))).append("\n").toString();
                                            v15_0.write(v0_38, 0, v0_38.length());
                                        }
                                        v15_0.flush();
                                        try {
                                            v14_1.close();
                                            try {
                                                v13_0.close();
                                                try {
                                                    v12_1.close();
                                                    try {
                                                        v15_0.close();
                                                    } catch (StringBuilder v0_31) {
                                                        Exception v3_0 = v0_31;
                                                        StringBuilder v0_33 = new StringBuilder();
                                                        com.yunke.util.YunkeLog.e("WhatsAppBusiness", v0_33.append("backupChatRecord: from ").append(p16).append(" to ").append(v6_13).append(" close fw caught exception.").toString(), v3_0);
                                                    }
                                                    com.yunke.whats4b.util.FileUtil.removeEarlyBackupChatRecord();
                                                    return;
                                                } catch (StringBuilder v0_22) {
                                                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("backupChatRecord: from ").append(p16).append(" to ").append(v6_13).append(" close fis caught exception.").toString(), v0_22);
                                                }
                                            } catch (StringBuilder v0_13) {
                                                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("backupChatRecord: from ").append(p16).append(" to ").append(v6_13).append(" close isr caught exception.").toString(), v0_13);
                                            }
                                        } catch (StringBuilder v0_4) {
                                            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("backupChatRecord: from ").append(p16).append(" to ").append(v6_13).append(" close br caught exception.").toString(), v0_4);
                                        }
                                    } catch (StringBuilder v0_1) {
                                        v11_2 = v14_1;
                                        try {
                                            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("backupChatRecord: from ").append(p16).append(" to ").append(v6_13).append(" caught exception.").toString(), v0_1);
                                        } catch (StringBuilder v0_40) {
                                            Exception v7_0 = v0_40;
                                            if (v11_2 != 0) {
                                                try {
                                                    v11_2.close();
                                                } catch (StringBuilder v0_41) {
                                                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("backupChatRecord: from ").append(p16).append(" to ").append(v6_13).append(" close br caught exception.").toString(), v0_41);
                                                }
                                            }
                                            if (v13_0 != 0) {
                                                try {
                                                    v13_0.close();
                                                } catch (StringBuilder v0_50) {
                                                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("backupChatRecord: from ").append(p16).append(" to ").append(v6_13).append(" close isr caught exception.").toString(), v0_50);
                                                }
                                            }
                                            if (v12_1 != 0) {
                                                try {
                                                    v12_1.close();
                                                } catch (StringBuilder v0_59) {
                                                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("backupChatRecord: from ").append(p16).append(" to ").append(v6_13).append(" close fis caught exception.").toString(), v0_59);
                                                }
                                            }
                                            if (v15_0 != 0) {
                                                try {
                                                    v15_0.close();
                                                } catch (StringBuilder v0_68) {
                                                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("backupChatRecord: from ").append(p16).append(" to ").append(v6_13).append(" close fw caught exception.").toString(), v0_68);
                                                }
                                            }
                                            throw v7_0;
                                        }
                                        if (v11_2 != 0) {
                                            try {
                                                v11_2.close();
                                            } catch (StringBuilder v0_77) {
                                                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("backupChatRecord: from ").append(p16).append(" to ").append(v6_13).append(" close br caught exception.").toString(), v0_77);
                                            }
                                        }
                                        if (v13_0 != 0) {
                                            try {
                                                v13_0.close();
                                            } catch (StringBuilder v0_86) {
                                                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("backupChatRecord: from ").append(p16).append(" to ").append(v6_13).append(" close isr caught exception.").toString(), v0_86);
                                            }
                                        }
                                        if (v12_1 != 0) {
                                            try {
                                                v12_1.close();
                                            } catch (StringBuilder v0_95) {
                                                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("backupChatRecord: from ").append(p16).append(" to ").append(v6_13).append(" close fis caught exception.").toString(), v0_95);
                                            }
                                        }
                                        if (v15_0 == 0) {
                                            com.yunke.whats4b.util.FileUtil.removeEarlyBackupChatRecord();
                                            return;
                                        } else {
                                            try {
                                                v15_0.close();
                                            } catch (StringBuilder v0_104) {
                                                v3_0 = v0_104;
                                                v0_33 = new StringBuilder();
                                            }
                                            com.yunke.whats4b.util.FileUtil.removeEarlyBackupChatRecord();
                                            return;
                                        }
                                    } catch (StringBuilder v0_39) {
                                        v7_0 = v0_39;
                                        v11_2 = v14_1;
                                    }
                                    if (v0_3 != null) {
                                    }
                                } catch (StringBuilder v0_1) {
                                    v15_0 = 0;
                                } catch (StringBuilder v0_2) {
                                    v7_0 = v0_2;
                                    v15_0 = 0;
                                }
                            } catch (StringBuilder v0_1) {
                                v15_0 = 0;
                            } catch (StringBuilder v0_0) {
                                v7_0 = v0_0;
                                v15_0 = 0;
                            }
                        } catch (StringBuilder v0_1) {
                            v13_0 = 0;
                            v15_0 = v13_0;
                        } catch (StringBuilder v0_129) {
                            v7_0 = v0_129;
                            v13_0 = 0;
                            v15_0 = v13_0;
                        }
                    } catch (StringBuilder v0_1) {
                        v12_1 = 0;
                        v13_0 = 0;
                    } catch (StringBuilder v0_128) {
                        v7_0 = v0_128;
                        v12_1 = 0;
                        v13_0 = 0;
                    }
                } else {
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("backupChatRecord: src not exist. ").append(p16).toString());
                    return;
                }
            } else {
                return;
            }
        } else {
            com.yunke.util.YunkeLog.v("WhatsAppBusiness", "backupChatRecord: disable.");
            return;
        }
    }

    public static String changeTmpZip2Zip(String p1)
    {
        return new StringBuilder().append(com.yunke.whats4b.util.FileUtil.removeExtFileName(p1)).append(".zip").toString();
    }

    private static String constructDefaultWxids(android.content.Context p4)
    {
        String v4_1 = com.yunke.whats4b.util.SharedPreferenceUtil.getWxidSP(p4);
        if ((v4_1 != null) && (v4_1.length != 0)) {
            StringBuffer v0_2 = new StringBuffer();
            int v1 = v4_1.length;
            int v2 = 0;
            while (v2 < v1) {
                v0_2.append(v4_1[v2]);
                v0_2.append("-");
                v2++;
            }
            v0_2.deleteCharAt((v0_2.length() - 1));
            return v0_2.toString();
        } else {
            return 0;
        }
    }

    private static String constructRetryFileName(String p2, String p3, int p4, long p5)
    {
        StringBuffer v0_1 = new StringBuffer();
        v0_1.append(p2);
        v0_1.append("_");
        v0_1.append("reupload");
        v0_1.append("_");
        v0_1.append(p4);
        v0_1.append("_");
        v0_1.append(p5);
        v0_1.append(p3);
        v0_1.append(".");
        v0_1.append("reupload");
        return v0_1.toString();
    }

    public static boolean createPath(String p3)
    {
        if ((p3 != null) && (p3.length() != 0)) {
            String v1_3 = new java.io.File(p3);
            if (!v1_3.exists()) {
                try {
                    v1_3.mkdirs();
                    return 1;
                } catch (Exception v3_1) {
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", "createPath: caught exception -> ", v3_1);
                }
            } else {
                return 1;
            }
        }
        return 0;
    }

    public static boolean deleteFile(java.io.File p6, String p7)
    {
        int v0_0 = 0;
        if (p6) {
            if (p6.exists()) {
                if (!p6.isFile()) {
                    if (!p6.isDirectory()) {
                        com.yunke.util.YunkeLog.v(p7, "deleteFile: not valid file or directory.");
                        return 0;
                    } else {
                        com.yunke.util.YunkeLog.v(p7, new StringBuilder().append("deleteFile delete dir. ").append(p6.getAbsolutePath()).toString());
                        java.io.File[] v1_5 = p6.listFiles();
                        if ((v1_5 == null) || (v1_5.length <= 0)) {
                            com.yunke.util.YunkeLog.e(p7, "deleteFile dir file list is null");
                        } else {
                            int v2_3 = v1_5.length;
                            while (v0_0 < v2_3) {
                                String v3_0 = v1_5[v0_0];
                                if (!com.yunke.whats4b.util.FileUtil.deleteFile(v3_0, p7)) {
                                    com.yunke.util.YunkeLog.e(p7, new StringBuilder().append("deleteFile failed to delete ").append(v3_0.getAbsolutePath()).toString());
                                }
                                v0_0++;
                            }
                        }
                        return p6.delete();
                    }
                } else {
                    com.yunke.util.YunkeLog.v(p7, new StringBuilder().append("deleteFile delete file. ").append(p6.getAbsolutePath()).toString());
                    return p6.delete();
                }
            } else {
                com.yunke.util.YunkeLog.e(p7, new StringBuilder().append("deleteFile file not exist. ").append(p6.getAbsolutePath()).toString());
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e(p7, "deleteFile invalid file. ");
            return 0;
        }
    }

    public static boolean deleteFile(String p1, String p2)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            return com.yunke.whats4b.util.FileUtil.deleteFile(new java.io.File(p1), p2);
        } else {
            return 0;
        }
    }

    public static void deleteOldYunkeLogPath(String p6, String p7)
    {
        StringBuilder v0_1 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        int v3 = 0;
        if (v0_1.endsWith("/")) {
            v0_1 = v0_1.substring(0, (v0_1.length() - 1));
        }
        if (!p6.startsWith("/")) {
            p6 = new StringBuilder().append("/").append(p6).toString();
        }
        String v6_3 = new StringBuilder().append(v0_1).append(p6).toString();
        if (!v6_3.endsWith("/")) {
            v6_3 = new StringBuilder().append(v6_3).append("/").toString();
        }
        com.yunke.util.YunkeLog.v(p7, new StringBuilder().append("FileUtil.deleteOldYunkeLogPath: old path=").append(v6_3).toString());
        if (com.yunke.whats4b.util.FileUtil.isExist(v6_3)) {
            StringBuilder v0_12 = com.yunke.whats4b.other.MyDBConsts.WECHAT_OLD_LOGS;
            String v1_2 = v0_12.length;
            while (v3 < v1_2) {
                String v2_11 = new StringBuilder().append(v6_3).append(v0_12[v3]).toString();
                com.yunke.util.YunkeLog.v(p7, new StringBuilder().append("FileUtil.deleteOldYunkeLogPath: delete old mydb old path ").append(v2_11).toString());
                com.yunke.whats4b.util.FileUtil.deleteFile(v2_11, "Weixin");
                v3++;
            }
            if (!com.yunke.whats4b.util.FileUtil.isEmptyDir(v6_3, p7)) {
                com.yunke.util.YunkeLog.v(p7, new StringBuilder().append("FileUtil.moveOldYunkeLog2NewPath: old path is not empty. ").append(v6_3).toString());
            } else {
                com.yunke.whats4b.util.FileUtil.deleteFile(v6_3, p7);
            }
            return;
        } else {
            return;
        }
    }

    private static void dumpBackupChatRecordFileList(java.util.ArrayList p3)
    {
        String v0_1 = new StringBuffer();
        String v3_4 = p3.iterator();
        while (v3_4.hasNext()) {
            v0_1.append(new StringBuilder().append(com.yunke.whats4b.util.FileUtil.parseFileName(((String) v3_4.next()))).append("\n").toString());
        }
        com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("dumpBackupChatRecordFileList: ").append(v0_1.toString()).toString());
        return;
    }

    public static void dumpTxtFile2Log(String p8, String p9, String p10)
    {
        if (!android.text.TextUtils.isEmpty(p8)) {
            StringBuilder v3_6 = new java.io.File(p8);
            if (v3_6.exists()) {
                if (v3_6.isFile()) {
                    StringBuilder v4_3 = 0;
                    try {
                        int v5_1 = new java.io.FileInputStream(v3_6);
                        try {
                            StringBuilder v3_2 = new java.io.InputStreamReader(v5_1);
                            try {
                                StringBuilder v6_1 = new java.io.BufferedReader(v3_2);
                                try {
                                    StringBuilder v4_5 = new StringBuffer();
                                    v4_5.append(p10);
                                    v4_5.append("dumpTxtFile2Log: ");
                                    v4_5.append(p8);
                                    v4_5.append("\n");
                                } catch (Exception v10_11) {
                                    v4_3 = v6_1;
                                    com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("dumpTxtFile2Log: caught exception with file ").append(p8).toString(), v10_11);
                                    if (v4_3 != null) {
                                        try {
                                            v4_3.close();
                                        } catch (Exception v10_1) {
                                            com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("dumpTxtFile2Log: close buffered stream caught exception with file ").append(p8).toString(), v10_1);
                                        }
                                    }
                                    if (v3_2 != null) {
                                        try {
                                            v3_2.close();
                                        } catch (Exception v10_2) {
                                            com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("dumpTxtFile2Log: close input stream reader caught exception with file ").append(p8).toString(), v10_2);
                                        }
                                    }
                                    if (v5_1 == 0) {
                                        return;
                                    } else {
                                        try {
                                            v5_1.close();
                                        } catch (Exception v10_3) {
                                            StringBuilder v1_9 = new StringBuilder();
                                            com.yunke.util.YunkeLog.e(p9, v1_9.append("dumpTxtFile2Log: close input stream caught exception with file ").append(p8).toString(), v10_3);
                                        }
                                        return;
                                    }
                                } catch (Exception v10_7) {
                                    v4_3 = v6_1;
                                    if (v4_3 != null) {
                                        try {
                                            v4_3.close();
                                        } catch (StringBuilder v4_9) {
                                            com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("dumpTxtFile2Log: close buffered stream caught exception with file ").append(p8).toString(), v4_9);
                                        }
                                    }
                                    if (v3_2 != null) {
                                        try {
                                            v3_2.close();
                                        } catch (StringBuilder v2_0) {
                                            com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("dumpTxtFile2Log: close input stream reader caught exception with file ").append(p8).toString(), v2_0);
                                        }
                                    }
                                    if (v5_1 != 0) {
                                        try {
                                            v5_1.close();
                                        } catch (StringBuilder v1_4) {
                                            com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("dumpTxtFile2Log: close input stream caught exception with file ").append(p8).toString(), v1_4);
                                        }
                                    }
                                    throw v10_7;
                                }
                                while(true) {
                                    Exception v10_14 = v6_1.readLine();
                                    if (v10_14 == null) {
                                        break;
                                    }
                                    v4_5.append(v10_14);
                                }
                                com.yunke.util.YunkeDumpChatLog.v(p9, v4_5.toString());
                                try {
                                    v6_1.close();
                                    try {
                                        v3_2.close();
                                        try {
                                            v5_1.close();
                                        } catch (Exception v10_3) {
                                            v1_9 = new StringBuilder();
                                        }
                                        return;
                                    } catch (Exception v10_17) {
                                        com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("dumpTxtFile2Log: close input stream reader caught exception with file ").append(p8).toString(), v10_17);
                                    }
                                } catch (Exception v10_16) {
                                    com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("dumpTxtFile2Log: close buffered stream caught exception with file ").append(p8).toString(), v10_16);
                                }
                            } catch (Exception v10_11) {
                            }
                        } catch (Exception v10_11) {
                            v3_2 = 0;
                        } catch (Exception v10_7) {
                            v3_2 = 0;
                        }
                    } catch (Exception v10_11) {
                        v3_2 = 0;
                        v5_1 = 0;
                    } catch (Exception v10_7) {
                        v3_2 = 0;
                        v5_1 = 0;
                    } catch (Exception v10_7) {
                    }
                } else {
                    com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("dumpTxtFile2Log: not file. ").append(p8).toString());
                    return;
                }
            } else {
                com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("dumpTxtFile2Log: file not exist. ").append(p8).toString());
                return;
            }
        } else {
            return;
        }
    }

    public static boolean fileExist(String p1)
    {
        return new java.io.File(p1).exists();
    }

    public static java.io.File[] getAllFileList(String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            String v0_6 = new java.io.File(p3);
            if (v0_6.isDirectory()) {
                return v0_6.listFiles();
            } else {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("FileUtil.getAllFileList: not a directory ").append(p3).toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static String getCallRecordFileInPath(String p6, String p7)
    {
        if (!android.text.TextUtils.isEmpty(p6)) {
            if (com.yunke.whats4b.util.FileUtil.isExist(p6)) {
                StringBuilder v0_1 = new java.io.File(p6).listFiles();
                if ((v0_1 != null) && (v0_1.length != 0)) {
                    int v3 = 0;
                    while (v3 < v0_1.length) {
                        StringBuilder v4 = v0_1[v3];
                        if ((v4 == null) || ((!v4.isFile()) || (!com.yunke.whats4b.util.FileUtil.isMyDBCallRecord(v4.getAbsolutePath())))) {
                            v3++;
                        } else {
                            return v4.getAbsolutePath();
                        }
                    }
                    com.yunke.util.YunkeLog.e(p7, new StringBuilder().append("FileUtil.getCallRecordFileInPath: no mydb call record file. ").append(p6).toString());
                    return 0;
                } else {
                    com.yunke.util.YunkeLog.e(p7, new StringBuilder().append("FileUtil.getCallRecordFileInPath: empty path. ").append(p6).toString());
                    return 0;
                }
            } else {
                com.yunke.util.YunkeLog.e(p7, new StringBuilder().append("FileUtil.getCallRecordFileInPath: path not exist. ").append(p6).toString());
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e(p7, new StringBuilder().append("FileUtil.getCallRecordFileInPath: invalid path. ").append(p6).toString());
            return 0;
        }
    }

    public static String getCheckExistInfoFile(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            return new StringBuilder().append(com.yunke.whats4b.util.FileUtil.removeExtFileName(p1)).append(".").append("check_exit_info").toString();
        } else {
            return "";
        }
    }

    public static String getExternalSDCardFilePath()
    {
        String v0_0 = android.os.Environment.getExternalStorageDirectory();
        if (v0_0 != null) {
            String v0_3 = v0_0.getAbsolutePath();
            if ((v0_3 != null) && (v0_3.length() != 0)) {
                if (!v0_3.endsWith("/")) {
                    v0_3 = new StringBuilder().append(v0_3).append("/").toString();
                }
                return v0_3;
            } else {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", "getExternalSDCardFilePath: invalid sdcard path");
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", "getExternalSDCardFilePath: invalid sdcard path file.");
            return 0;
        }
    }

    public static String getFileExtName(String p2)
    {
        if (p2 != null) {
            int v1_1 = p2.lastIndexOf(46);
            if (v1_1 >= 0) {
                return p2.substring((v1_1 + 1));
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    public static long getFileSize(String p4)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            long v0_4 = new java.io.File(p4);
            if (v0_4.exists()) {
                return (v0_4.length() / 1024);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static long getFileSizeByte(String p2)
    {
        long v0_1;
        if (android.text.TextUtils.isEmpty(p2)) {
            v0_1 = 0;
        } else {
            long v0_3 = new java.io.File(p2);
            if (v0_3.exists()) {
                v0_1 = v0_3.length();
            }
        }
        return v0_1;
    }

    public static String getLowestDir(String p4)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            int v0_1 = p4.length();
            if (p4.endsWith("/")) {
                p4 = p4.substring(0, (v0_1 - 1));
            }
            if (!android.text.TextUtils.isEmpty(p4)) {
                int v1_1 = p4.lastIndexOf(47);
                if ((v1_1 >= 0) && (v1_1 < (p4.length() - 1))) {
                    p4 = p4.substring((v1_1 + 1), v0_1);
                }
                return p4;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static String getReuploadToOrg(String p4, String p5, boolean p6)
    {
        StringBuilder v0_0 = com.yunke.whats4b.util.FileUtil.parseFileName(p4);
        StringBuilder v2_3 = com.yunke.whats4b.util.FileUtil.parseExtFileName(v0_0, 1);
        StringBuilder v0_9 = com.yunke.whats4b.util.FileUtil.removeExtFileName(v0_0);
        String v5_13 = v0_9.indexOf(p5);
        if (v5_13 >= 2) {
            String v5_5 = new StringBuilder().append(v0_9.substring(0, (v5_13 - 1))).append(v2_3).toString();
            StringBuilder v0_5 = new java.io.File(p4).getParent();
            if (!v0_5.endsWith("/")) {
                v0_5 = new StringBuilder().append(v0_5).append("/").toString();
            }
            String v5_7 = new StringBuilder().append(v0_5).append(v5_5).toString();
            if (p6 != null) {
                com.yunke.whats4b.util.FileUtil.renameFile(p4, v5_7);
            }
            return v5_7;
        } else {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getReuploadToOrg: no reupload tail. ").append(p4).toString());
            return p4;
        }
    }

    public static boolean hasMyDBCallRecord(String p6, String p7)
    {
        if (!android.text.TextUtils.isEmpty(p6)) {
            if (com.yunke.whats4b.util.FileUtil.isExist(p6)) {
                StringBuilder v0_1 = new java.io.File(p6).listFiles();
                if ((v0_1 != null) && (v0_1.length != 0)) {
                    int v7_1 = 0;
                    while (v7_1 < v0_1.length) {
                        long v2_1 = v0_1[v7_1];
                        if ((v2_1 == 0) || ((!v2_1.isFile()) || ((!com.yunke.whats4b.util.FileUtil.isMyDBCallRecord(v2_1.getAbsolutePath())) || (new java.io.File(v2_1.getAbsolutePath()).length() <= 0)))) {
                            v7_1++;
                        } else {
                            return 1;
                        }
                    }
                    return 0;
                } else {
                    com.yunke.util.YunkeLog.e(p7, new StringBuilder().append("FileUtil.hasMyDBCallRecord: empty path. ").append(p6).toString());
                    return 0;
                }
            } else {
                com.yunke.util.YunkeLog.e(p7, new StringBuilder().append("FileUtil.hasMyDBCallRecord: path not exist. ").append(p6).toString());
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e(p7, "FileUtil.hasMyDBCallRecord: invalid path.");
            return 0;
        }
    }

    public static boolean isAMRFile(String p8, String p9)
    {
        if (!android.text.TextUtils.isEmpty(p8)) {
            Exception v1_12 = new java.io.File(p8);
            if (v1_12.exists()) {
                StringBuilder v3_0 = 0;
                try {
                    String v4_1 = new java.io.RandomAccessFile(v1_12, "r");
                    try {
                        Exception v1_4 = com.yunke.whats4b.other.MyDBConsts.AMR_HEAD.length;
                        StringBuilder v3_3 = new byte[v1_4];
                    } catch (Exception v1_2) {
                        v3_0 = v4_1;
                        com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("FileUtil.isAMRFile: read file caught exception. ").append(p8).toString(), v1_2);
                        try {
                            v3_0.close();
                            return 0;
                        } catch (Exception v1_17) {
                            com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("FileUtil.isAMRFile: close file caught exception. ").append(p8).toString(), v1_17);
                            return 0;
                        }
                    } catch (Exception v1_15) {
                        v3_0 = v4_1;
                        try {
                            v3_0.close();
                            throw v1_15;
                        } catch (Exception v1_16) {
                            com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("FileUtil.isAMRFile: close file caught exception. ").append(p8).toString(), v1_16);
                            return 0;
                        }
                    }
                    if (v4_1.read(v3_3, 0, v1_4) == v1_4) {
                        int v5_2 = 0;
                        while (v5_2 < v1_4) {
                            if (v3_3[v5_2] == com.yunke.whats4b.other.MyDBConsts.AMR_HEAD[v5_2]) {
                                v5_2++;
                            } else {
                                try {
                                    v4_1.close();
                                    return 0;
                                } catch (Exception v1_7) {
                                    com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("FileUtil.isAMRFile: close file caught exception. ").append(p8).toString(), v1_7);
                                    return 0;
                                }
                            }
                        }
                        try {
                            v4_1.close();
                            return 1;
                        } catch (Exception v1_6) {
                            com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("FileUtil.isAMRFile: close file caught exception. ").append(1).toString(), v1_6);
                            return 0;
                        }
                    } else {
                        com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("FileUtil.isAMRFile: read file head error. ").append(p8).toString());
                        try {
                            v4_1.close();
                            return 0;
                        } catch (Exception v1_0) {
                            com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("FileUtil.isAMRFile: close file caught exception. ").append(p8).toString(), v1_0);
                            return 0;
                        }
                    }
                } catch (Exception v1_2) {
                } catch (Exception v1_15) {
                }
            } else {
                com.yunke.util.YunkeLog.e(p9, new StringBuilder().append("FileUtil.isAMRFile: file not exist. ").append(p8).toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static boolean isCheckExistInfoFile(String p2)
    {
        boolean v1 = 0;
        if (!android.text.TextUtils.isEmpty(p2)) {
            String v2_1 = com.yunke.whats4b.util.FileUtil.parseExtFileName(p2, 0);
            if (!android.text.TextUtils.isEmpty(v2_1)) {
                v1 = v2_1.equals("check_exit_info");
            }
            return v1;
        } else {
            return 0;
        }
    }

    public static boolean isDirectory(String p2)
    {
        if (android.text.TextUtils.isEmpty(p2)) {
            java.io.File v0_2 = new java.io.File(p2);
            if (v0_2.exists()) {
                return v0_2.isDirectory();
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static boolean isEmptyDir(String p2, String p3)
    {
        int v1 = 1;
        if (!android.text.TextUtils.isEmpty(p2)) {
            java.io.File v0_2 = new java.io.File(p2);
            if (v0_2.exists()) {
                int v2_1 = v0_2.listFiles();
                if ((v2_1 != 0) && (v2_1.length != 0)) {
                    v1 = 0;
                }
                return v1;
            } else {
                com.yunke.util.YunkeLog.e(p3, "FileUtil.isEmptyDir: dir does not exist.");
                return 1;
            }
        } else {
            com.yunke.util.YunkeLog.e(p3, "FileUtil.isEmptyDir: invalid dir.");
            return 1;
        }
    }

    public static boolean isExceedUploadRetryCount(String p3)
    {
        int v3_3;
        int v0 = 0;
        if (!com.yunke.whats4b.util.FileUtil.parseExtFileName(p3, 0).equals("reupload")) {
            v3_3 = 0;
        } else {
            v3_3 = com.yunke.whats4b.util.FileUtil.removeExtFileName(p3);
        }
        if (com.yunke.whats4b.util.FileUtil.parseRetryUploadTimes(com.yunke.whats4b.util.FileUtil.removeExtFileName(v3_3)) >= 3) {
            v0 = 1;
        }
        return v0;
    }

    public static boolean isExist(String p1)
    {
        if ((p1) && (p1.length() != 0)) {
            return new java.io.File(p1).exists();
        } else {
            return 0;
        }
    }

    public static boolean isFileExist(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            return new java.io.File(p1).exists();
        } else {
            return 0;
        }
    }

    public static boolean isMP3File(String p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            boolean v2_2 = com.yunke.whats4b.util.FileUtil.parseExtFileName(p2, 1);
            if (!android.text.TextUtils.isEmpty(v2_2)) {
                return v2_2.equals(".mp3");
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static boolean isMyDBCallRecord(String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            int v5_2 = com.yunke.whats4b.util.FileUtil.parseExtFileName(p5, 0);
            if (!android.text.TextUtils.isEmpty(v5_2)) {
                String[] v0_2 = com.yunke.whats4b.other.MyDBConsts.MYDB_CALL_RECORD_FILE_EXT_NAMES;
                int v3 = 0;
                while (v3 < v0_2.length) {
                    if (!v5_2.equalsIgnoreCase(v0_2[v3])) {
                        v3++;
                    } else {
                        return 1;
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static boolean isMyDBCallTooLongTmpCompressFile(String p7)
    {
        int v1 = 0;
        if (p7.endsWith(".tmpzip")) {
            String v7_7 = com.yunke.whats4b.util.FileUtil.parseFileName(p7);
            long v0_11 = v7_7.split("_");
            if ((v0_11 != 0) && (v0_11.length >= 2)) {
                String v3_2 = com.yunke.whats4b.util.OtherUtils.getLongFromString(v0_11[1], -1);
                if (v3_2 >= 0) {
                    String v3_5;
                    long v5_2 = (System.currentTimeMillis() - v3_2);
                    StringBuilder vtmp10 = new StringBuilder().append("isMyDBCallTooLongTmpCompressFile: filePathName=").append(v7_7).append(" elasp_time=").append(v5_2).append(" is too long time ");
                    long v0_9 = v5_2 cmp 43200000;
                    if (v0_9 <= 0) {
                        v3_5 = 0;
                    } else {
                        v3_5 = 1;
                    }
                    com.yunke.util.YunkeLog.v("WhatsAppBusiness", vtmp10.append(v3_5).toString());
                    if (v0_9 > 0) {
                        v1 = 1;
                    }
                } else {
                    return 0;
                }
            }
            return v1;
        } else {
            return 0;
        }
    }

    public static boolean isOldYunkeLogPathExist(String p4, String p5)
    {
        boolean v0_1 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        if (v0_1.endsWith("/")) {
            v0_1 = v0_1.substring(0, (v0_1.length() - 1));
        }
        if (!p4.startsWith("/")) {
            p4 = new StringBuilder().append("/").append(p4).toString();
        }
        String v4_3 = new StringBuilder().append(v0_1).append(p4).toString();
        if (!v4_3.endsWith("/")) {
            v4_3 = new StringBuilder().append(v4_3).append("/").toString();
        }
        boolean v0_6 = com.yunke.whats4b.util.FileUtil.isExist(v4_3);
        com.yunke.util.YunkeLog.v(p5, new StringBuilder().append("FileUtil.isOldYunkeLogPathExist: old path=").append(v4_3).append(" res=").append(v0_6).toString());
        return v0_6;
    }

    public static boolean isTimeUpToReupload(String p10)
    {
        int v1_0 = 0;
        if (com.yunke.whats4b.util.FileUtil.isWeixinReuploadRecordFile(p10)) {
            String v10_3 = com.yunke.whats4b.util.FileUtil.removeReuploadExtName(p10);
            StringBuilder v0_11 = com.yunke.whats4b.util.FileUtil.parseReuploadStartTime(v10_3);
            if ((v0_11 != null) && (v0_11.length == 2)) {
                if ((v0_11[0] >= 0) && (v0_11[1] >= 0)) {
                    StringBuilder v4_6 = (v0_11[0] * 300000);
                    long v6_2 = System.currentTimeMillis();
                    if ((v6_2 - v0_11[1]) >= v4_6) {
                        v1_0 = 1;
                    }
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("sip call intercept isTimeUpToReupload: cur time=").append(v6_2).append(" start time=").append(v0_11[1]).append(" bRes=").append(v1_0).append(" ").append(v10_3).toString());
                    return v1_0;
                } else {
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("sip call intercept isTimeUpToReupload: invalid start time or upload times ").append(v10_3).toString());
                    return 1;
                }
            } else {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("sip call intercept isTimeUpToReupload: cannot get start time adnd upload times ").append(v10_3).toString());
                return 1;
            }
        } else {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("sip call intercept isTimeUpToReupload: not reupload file. ").append(p10).toString());
            return 0;
        }
    }

    public static boolean isValidFileByExtName(String p2, String p3, boolean p4)
    {
        if ((!android.text.TextUtils.isEmpty(p2)) && (!android.text.TextUtils.isEmpty(p3))) {
            boolean v2_2 = com.yunke.whats4b.util.FileUtil.parseExtFileName(p2, p4);
            if (!android.text.TextUtils.isEmpty(v2_2)) {
                return v2_2.equals(p3);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static boolean isWeixinReuploadRecordFile(String p4)
    {
        int v1 = 1;
        if (!p4.endsWith(".reupload")) {
            if (!com.yunke.whats4b.util.FileUtil.isZipFile(p4)) {
                return 0;
            } else {
                int v0_2 = p4.indexOf("reupload");
                if ((v0_2 <= -1) || (v0_2 >= p4.length())) {
                    v1 = 0;
                }
                return v1;
            }
        } else {
            return 1;
        }
    }

    public static boolean isZipFile(String p4)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            if (!p4.endsWith(".zip")) {
                int v4_1 = com.yunke.whats4b.util.FileUtil.parseExtFileName(p4, 0);
                if (v4_1.startsWith("z")) {
                    if (v4_1.length() >= 2) {
                        if (com.yunke.whats4b.util.OtherUtils.getIntFromString(v4_1.substring(1), -1) >= 0) {
                            return 1;
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static boolean makeDir(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            java.io.File v0_2 = new java.io.File(p1);
            if (!v0_2.exists()) {
                return v0_2.mkdirs();
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static void moveFailUploadMydbcallRecordFile(String p5)
    {
        if (com.yunke.whats4b.util.FileUtil.createPath(com.yunke.whats4b.other.MyDBConsts.YUYIN_UPLOAD_FAIL_PATH)) {
            String v0_2 = new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.YUYIN_UPLOAD_FAIL_PATH).append(com.yunke.whats4b.util.FileUtil.parseFileName(p5)).toString();
            com.yunke.whats4b.util.FileUtil.renameFile(p5, v0_2);
            com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("sip call intercept moveFailUploadMydbcallRecordFile: src=").append(p5).append(" dst=").append(v0_2).append(" fail name=").append(com.yunke.whats4b.util.FileUtil.renameBackRetryUploadFile(v0_2, 1, 1)).toString());
            com.yunke.whats4b.util.FileUtil.deleteFile(p5, "WhatsAppBusiness");
            return;
        } else {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", "sip call intercept moveFailUploadMydbcallRecordFile: failed to create path.");
            return;
        }
    }

    public static boolean moveOSSUploadElement(android.content.Context p14, String p15, String p16, int p17, String p18, int p19, String p20, String p21)
    {
        android.content.Context v2_7 = new Object[1];
        v2_7[0] = Long.valueOf(System.currentTimeMillis());
        android.content.Context v2_1 = String.format("%d", v2_7);
        String v12 = new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MYDB_OSS_UPLOAD_PATH).append(p16).append("/").toString();
        android.content.Context v2_6 = new StringBuilder().append(v12).append(v2_1).append("/").toString();
        boolean v3_17 = com.yunke.whats4b.util.FileUtil.parseFileName(p15);
        String v13 = new StringBuilder().append(v2_6).append(v3_17).toString();
        com.yunke.util.YunkeLog.v(p21, new StringBuilder().append("sip call intercept weixin upload NetRequest.moveOSSUploadElement: workPath=").append(v12).append(" uploadPath=").append(v2_6).append(" srcPathName=").append(p15).append(" destPathName=").append(v13).toString());
        if (com.yunke.whats4b.util.FileUtil.makeDir(v2_6)) {
            if (com.yunke.whats4b.util.FileUtil.saveOSSUploadFileCheckExistInfo(v2_6, v3_17, p18, p19, p20, p21)) {
                if (com.yunke.whats4b.util.FileOpreateUtils.copyfile(p15, v13, Boolean.valueOf(1), p21)) {
                    String v0_16 = new android.os.Bundle();
                    v0_16.putString("mydb.upload.para.workpath", v12);
                    android.content.Context v2_12 = new Object[1];
                    v2_12[0] = Integer.valueOf(p17);
                    v0_16.putString("mydb.upload.para.check_exit", String.format("%d", v2_12));
                    v0_16.putLong("mydb.upload.para.file_data_key", System.currentTimeMillis());
                    p16.hashCode();
                    android.content.Context v2_0 = -1;
                    switch (p16.hashCode()) {
                        case -577741570:
                            if (p16.equals("picture")) {
                                v2_0 = 0;
                            } else {
                            }
                            break;
                        case 3143036:
                            if (p16.equals("file")) {
                                v2_0 = 1;
                            } else {
                            }
                            break;
                        case 112202875:
                            if (p16.equals("video")) {
                                v2_0 = 2;
                            } else {
                            }
                            break;
                        case 112386354:
                            if (p16.equals("voice")) {
                                v2_0 = 3;
                            } else {
                            }
                            break;
                        default:
                    }
                    String v1_1;
                    switch (v2_0) {
                        case 0:
                            v1_1 = "mydb.ossupload.picture";
                            break;
                        case 1:
                            v1_1 = "mydb.ossupload.file";
                            break;
                        case 2:
                            v1_1 = "mydb.ossupload.video";
                            break;
                        case 3:
                            v1_1 = "mydb.ossupload.voice";
                            break;
                        default:
                            com.yunke.util.YunkeLog.v(p21, new StringBuilder().append("sip call intercept weixin upload NetRequest.moveOSSUploadElement: invalid media type ").append(p16).toString());
                            return 0;
                    }
                    com.yunke.whats4b.util.YunkeUtil.startUploadAction(v0_16, p14, v1_1, p21);
                    return 1;
                } else {
                    com.yunke.util.YunkeLog.e(p21, new StringBuilder().append("sip call intercept weixin upload NetRequest.moveOSSUploadElement: fail to copy src=").append(p15).append(" dst=").append(v13).toString());
                    return 0;
                }
            } else {
                com.yunke.util.YunkeLog.e(p21, "sip call intercept weixin upload NetRequest.moveOSSUploadElement: fail to save check exist info. ");
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e(p21, new StringBuilder().append("sip call intercept weixin upload NetRequest.moveOSSUploadElement: failed to make dir ").append(v2_6).toString());
            return 0;
        }
    }

    public static void moveOldYunkeLog2NewPath(String p10, String p11, String p12)
    {
        String[] v0_1 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        if (v0_1.endsWith("/")) {
            v0_1 = v0_1.substring(0, (v0_1.length() - 1));
        }
        if (!p11.startsWith("/")) {
            p11 = new StringBuilder().append("/").append(p11).toString();
        }
        String v11_3 = new StringBuilder().append(v0_1).append(p11).toString();
        if (!v11_3.endsWith("/")) {
            v11_3 = new StringBuilder().append(v11_3).append("/").toString();
        }
        if (!p10.startsWith("/")) {
            p10 = new StringBuilder().append("/").append(p10).toString();
        }
        String v10_3 = new StringBuilder().append(v0_1).append(p10).toString();
        if (!v10_3.endsWith("/")) {
            v10_3 = new StringBuilder().append(v10_3).append("/").toString();
        }
        com.yunke.util.YunkeLog.v(p12, new StringBuilder().append("FileUtil.moveOldYunkeLog2NewPath: old path=").append(v10_3).append(" new path=").append(v11_3).toString());
        String[] v0_13 = com.yunke.whats4b.other.MyDBConsts.WECHAT_LOGS;
        int v2_21 = v0_13.length;
        int v5 = 0;
        while (v5 < v2_21) {
            String v6_7 = v0_13[v5];
            String v7_1 = new StringBuilder().append(v10_3).append(v6_7).toString();
            String v6_1 = new StringBuilder().append(v11_3).append(v6_7).toString();
            if (v6_1.endsWith("/")) {
                v6_1 = v6_1.substring(0, (v6_1.length() - 1));
            }
            String v6_6 = new StringBuilder().append(v6_1).append("_").append("old").append("/").toString();
            com.yunke.whats4b.util.FileUtil.makeDir(v6_6);
            com.yunke.util.YunkeLog.v(p12, new StringBuilder().append("FileUtil.moveOldYunkeLog2NewPath: copy ").append(v7_1).append(" to ").append(v6_6).toString());
            com.yunke.whats4b.util.FileOpreateUtils.copyDir(v7_1, v6_6, Boolean.valueOf(1), "Weixin");
            v5++;
        }
        return;
    }

    private static long pareBackupChatRecordFileTime(String p6)
    {
        StringBuilder v0_2 = p6.split("_");
        if ((v0_2 != null) && (v0_2.length == 2)) {
            try {
                String v4_2 = new java.text.SimpleDateFormat("yyyy-MM-dd-HH-mm-ss-SSS").parse(v0_2[1]);
                String v5_1 = java.util.Calendar.getInstance();
                v5_1.setTime(v4_2);
                StringBuilder v0_3 = v5_1.getTimeInMillis();
                return v0_3;
            } catch (Exception) {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("pareBackupChatRecordFileTime: fail to parse time str. ").append(v0_3).append(" ").append(p6).toString());
                return -1;
            }
        } else {
            com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("pareBackupChatRecordFileTime: invalid backup file record file name. ").append(p6).toString());
            return -1;
        }
    }

    public static String pareOrgFileNameFromReuploadFileName(String p5, String p6)
    {
        String v1_0 = com.yunke.whats4b.util.FileUtil.parseExtFileName(p5, 1);
        String v5_5 = com.yunke.whats4b.util.FileUtil.removeExtFileName(p5);
        int v2_1 = v5_5.indexOf(p6);
        if (v2_1 >= 0) {
            if (v2_1 >= 2) {
                return new StringBuilder().append(v5_5.substring(0, (v2_1 - 1))).append(v1_0).toString();
            } else {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("pareOrgFileNameFromReuploadFileName: invalid reupload index ").append(v2_1).append(" with file name ").append(v5_5).toString());
                return v5_5;
            }
        } else {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("pareOrgFileNameFromReuploadFileName: no reupload tail ").append(p6).append(" with file name ").append(v5_5).toString());
            return v5_5;
        }
    }

    public static final String parseExtFileName(String p5, boolean p6)
    {
        if (p5 != null) {
            int v1_0 = p5.length();
            if (v1_0 != 0) {
                int v1_1 = (v1_0 - 1);
                int v2_0 = v1_1;
                while (v2_0 > -1) {
                    if (p5.charAt(v2_0) != 46) {
                        v2_0--;
                    } else {
                        if (!p6) {
                            if (v2_0 < v1_1) {
                                p5 = p5.substring((v2_0 + 1));
                            }
                            return p5;
                        } else {
                            return p5.substring(v2_0);
                        }
                    }
                }
            }
        }
        return "";
    }

    public static String parseFileName(String p4)
    {
        if ((p4 != null) && (p4.length() != 0)) {
            String v4_2 = p4.split("/");
            if ((v4_2 != null) && (v4_2.length != 0)) {
                return v4_2[(v4_2.length - 1)];
            } else {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", "parseFileName: invalid path name.");
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", "parseFileName: invalid path name.");
            return 0;
        }
    }

    public static String parseFilePath(String p3)
    {
        if ((p3 != null) && (p3.length() != 0)) {
            int v0_0 = (p3.length() - 1);
            while ((v0_0 > -1) && (p3.charAt(v0_0) != 47)) {
                v0_0--;
            }
            if (v0_0 >= 0) {
                return p3.substring(0, (v0_0 + 1));
            } else {
                return "./";
            }
        } else {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", "parseFileName: invalid path name.");
            return 0;
        }
    }

    public static long parseMyDBCallRecordStartTimeMili(String p4, String p5)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            StringBuilder v0_8 = com.yunke.whats4b.util.FileUtil.parseFileName(p4);
            if (!android.text.TextUtils.isEmpty(v0_8)) {
                StringBuilder v0_1 = v0_8.split("_");
                if ((v0_1 != null) && (v0_1.length != 0)) {
                    return com.yunke.whats4b.util.OtherUtils.getLongFromString(v0_1[0], -1);
                } else {
                    com.yunke.util.YunkeLog.e(p5, new StringBuilder().append("parseMyDBCallRecordStartTimeMili: invalid split result. ").append(p4).toString());
                    return -1;
                }
            } else {
                com.yunke.util.YunkeLog.e(p5, new StringBuilder().append("parseMyDBCallRecordStartTimeMili: invalid file name. ").append(p4).toString());
                return -1;
            }
        } else {
            return -1;
        }
    }

    private static String parseMyDBID(android.content.Context p10)
    {
        String v1_0 = new String[2];
        int v5_0 = 0;
        v1_0[0] = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/").append("mydbcall/").append("wxid/").append(0).append("_").append("com.tencent.mm_preferences.xml").toString();
        v1_0[1] = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/").append("mydbcall/").append("wxid_duo/").append(1).append("_").append("com.tencent.mm_preferences.xml").toString();
        boolean v2_20 = new String[2];
        v2_20[0] = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/loginDB/").append("com.tencent.mm_preferences.xml").toString();
        v2_20[1] = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/loginDB1/").append("com.tencent.mm_preferences.xml").toString();
        String[] v4_13 = new String[2];
        int v6_0 = 0;
        while(true) {
            String v7_0 = 0;
            if (v6_0 >= 2) {
                break;
            }
            v4_13[v6_0] = 0;
            if (new java.io.File(v1_0[v6_0]).exists()) {
                v4_13[v6_0] = com.yunke.whats4b.util.FileUtil.parseMyDBID(v1_0[v6_0]);
                com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("sip call intercept: FileUtil.parseMyDBID:  No.").append(v6_0).append(" is ").append(v4_13[v6_0]).toString());
                if (!android.text.TextUtils.isEmpty(v4_13[v6_0])) {
                    com.yunke.whats4b.util.SharedPreferenceUtil.addWxidSP(p10, v4_13[v6_0]);
                }
            } else {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("sip call intercept: FileUtil.parseMyDBID:  out put path not exist ").append(v1_0[v6_0]).toString());
                v1_0[v6_0] = v2_20[v6_0];
                if (new java.io.File(v1_0[v6_0]).exists()) {
                } else {
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("sip call intercept: FileUtil.parseMyDBID:  not exist ").append(v1_0[v6_0]).toString());
                }
            }
            v6_0++;
        }
        if ((!android.text.TextUtils.isEmpty(v4_13[0])) || (!android.text.TextUtils.isEmpty(v4_13[1]))) {
            String v10_2 = new StringBuffer();
            while (v5_0 < 2) {
                String v1_2 = v4_13[v5_0];
                if (!android.text.TextUtils.isEmpty(v1_2)) {
                    v10_2.append(v1_2);
                    v10_2.append("-");
                }
                v5_0++;
            }
            if (v10_2.length() > 0) {
                v10_2.deleteCharAt((v10_2.length() - 1));
                v7_0 = v10_2.toString();
            }
        } else {
            v7_0 = com.yunke.whats4b.util.FileUtil.constructDefaultWxids(p10);
        }
        if (android.text.TextUtils.isEmpty(v7_0)) {
            v7_0 = "0-1";
        }
        com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("sip call intercept: FileUtil.parseMyDBID:  res -> ").append(v7_0).toString());
        return v7_0;
    }

    private static String parseMyDBID(String p8)
    {
        String v1 = "";
        try {
            String v3_2 = javax.xml.parsers.DocumentBuilderFactory.newInstance().newDocumentBuilder();
            int v4_9 = new java.io.File(p8);
        } catch (String v8_16) {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: FileUtil.parseMyDBID: caught exception ", v8_16);
            return v1;
        }
        if (!v4_9.exists()) {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: FileUtil.parseMyDBID:  out put path not exist ").append(p8).toString());
            String v8_9 = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/").append("wxid/").append("com.tencent.mm_preferences.xml").toString();
            v4_9 = new java.io.File(v8_9);
            if (!v4_9.exists()) {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: FileUtil.parseMyDBID:  not exist ").append(v8_9).toString());
                return "";
            }
        }
        String v8_12 = v3_2.parse(v4_9).getDocumentElement().getChildNodes();
        String v3_1 = v8_12.getLength();
        int v4_10 = 0;
        while (v4_10 < v3_1) {
            org.w3c.dom.Element v5_3 = v8_12.item(v4_10);
            if ((v5_3 instanceof org.w3c.dom.Element)) {
                org.w3c.dom.Element v5_4 = ((org.w3c.dom.Element) v5_3);
                if ((v5_4.getAttribute("name") != null) && ("login_weixin_username".equals(v5_4.getAttribute("name")))) {
                    String v8_13 = v5_4.getTextContent();
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: FileUtil.parseMyDBID:  get wmydbid ").append(v8_13).toString());
                    v1 = v8_13;
                    break;
                }
            }
            v4_10++;
        }
        return v1;
    }

    private static int parseRetryUploadTimes(String p4)
    {
        StringBuilder v0_3 = p4.indexOf("reupload");
        if (v0_3 > null) {
            StringBuilder v0_16 = ((v0_3 + 8) + 1);
            if (v0_16 < p4.length()) {
                StringBuilder v0_1 = p4.substring(v0_16);
                if (!android.text.TextUtils.isEmpty(v0_1)) {
                    StringBuilder v0_2 = v0_1.split("_");
                    if ((v0_2 != null) && (v0_2.length != 0)) {
                        StringBuilder v0_5 = com.yunke.whats4b.util.OtherUtils.getIntFromString(v0_2[0], -1);
                        if (v0_5 >= null) {
                            return v0_5;
                        } else {
                            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("parseRetryUploadTimes: fail to get retry count ").append(p4).toString());
                            return 0;
                        }
                    } else {
                        com.yunke.util.YunkeLog.v("WhatsAppBusiness", "parseRetryUploadTimes: invalid split retry count string.");
                        return 0;
                    }
                } else {
                    com.yunke.util.YunkeLog.v("WhatsAppBusiness", "parseRetryUploadTimes: invalid retry count string.");
                    return 0;
                }
            } else {
                com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("parseRetryUploadTimes: retry count string error -> ").append(p4).toString());
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("parseRetryUploadTimes: first retry ").append(p4).toString());
            return 0;
        }
    }

    private static String parseRetryUploadTimesFileName(String p6, String p7)
    {
        int v0_8 = p6.indexOf("reupload");
        if (v0_8 > 0) {
            String v3_1 = p6.substring(0, (v0_8 - 1));
            int v0_6 = ((v0_8 + 8) + 1);
            if (v0_6 < p6.length()) {
                int v0_7 = p6.substring(v0_6);
                if (!android.text.TextUtils.isEmpty(v0_7)) {
                    int v0_9 = v0_7.split("_");
                    if ((v0_9 != 0) && (v0_9.length != 0)) {
                        int v0_11 = com.yunke.whats4b.util.OtherUtils.getIntFromString(v0_9[0], -1);
                        if (v0_11 >= 0) {
                            return com.yunke.whats4b.util.FileUtil.constructRetryFileName(v3_1, p7, (v0_11 + 1), System.currentTimeMillis());
                        } else {
                            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("parseRetryUploadTimesFileName: fail to get retry count ").append(p6).toString());
                            return com.yunke.whats4b.util.FileUtil.constructRetryFileName(v3_1, p7, 1, System.currentTimeMillis());
                        }
                    } else {
                        com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("parseRetryUploadTimesFileName: retry count string split error -> ").append(p6).toString());
                        return com.yunke.whats4b.util.FileUtil.constructRetryFileName(v3_1, p7, 1, System.currentTimeMillis());
                    }
                } else {
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("parseRetryUploadTimesFileName: retry count string error -> ").append(p6).toString());
                    return com.yunke.whats4b.util.FileUtil.constructRetryFileName(v3_1, p7, 1, System.currentTimeMillis());
                }
            } else {
                com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("parseRetryUploadTimesFileName: retry count string index error -> ").append(p6).toString());
                return com.yunke.whats4b.util.FileUtil.constructRetryFileName(v3_1, p7, 1, System.currentTimeMillis());
            }
        } else {
            com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("parseRetryUploadTimesFileName: first retry ").append(p6).toString());
            return com.yunke.whats4b.util.FileUtil.constructRetryFileName(p6, p7, 1, System.currentTimeMillis());
        }
    }

    public static android.os.Bundle parseReuploadFileCount(String p7)
    {
        String v7_1 = com.yunke.whats4b.util.FileUtil.removeReuploadExtName(p7);
        android.os.Bundle v0_1 = new android.os.Bundle();
        String v1_3 = v7_1.indexOf("reupload");
        com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("parseReuploadFileCount: filePathName=").append(v7_1).append(" reupload_index=").append(v1_3).toString());
        if (v1_3 >= 2) {
            String v1_0 = (v1_3 - 1);
            String v4_2 = v7_1.substring(0, v1_0);
            String v6 = com.yunke.whats4b.util.FileUtil.removeExtFileName(v7_1);
            String v7_2 = com.yunke.whats4b.util.FileUtil.parseExtFileName(v7_1, 1);
            v0_1.putString("parse_org_file_name", new StringBuilder().append(v4_2).append(v7_2).toString());
            String v1_2 = v6.substring(v1_0);
            com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("parseReuploadFileCount: fileOrgName=").append(v4_2).append(" extName=").append(v7_2).append(" fileReuploadName=").append(v6).append(" strTimes=").append(v1_2).toString());
            v0_1.putString("reupload_times", v1_2);
            return v0_1;
        } else {
            v0_1.putString("parse_org_file_name", v7_1);
            return v0_1;
        }
    }

    public static long[] parseReuploadStartTime(String p11)
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("sip call intercept parseReuploadStartTime: filePathName=").append(p11).toString());
        long v0_6 = com.yunke.whats4b.util.FileUtil.removeExtFileName(com.yunke.whats4b.util.FileUtil.parseFileName(p11));
        long[] v3_1 = v0_6.indexOf("reupload");
        if ((v3_1 >= null) && (v3_1 < v0_6.length())) {
            long[] v3_3 = ((v3_1 + 8) + 1);
            if (v3_3 < v0_6.length()) {
                long v0_7 = v0_6.substring(v3_3);
                com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("sip call intercept parseReuploadStartTime: str_count_time=").append(v0_7).toString());
                long v0_9 = v0_7.split("_");
                if ((v0_9 != 0) && (v0_9.length >= 2)) {
                    long[] v3_11 = new long[2];
                    v3_11[0] = com.yunke.whats4b.util.OtherUtils.getLongFromString(v0_9[0], -1);
                    v3_11[1] = com.yunke.whats4b.util.OtherUtils.getLongFromString(v0_9[1], -1);
                    com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("sip call intercept parseReuploadStartTime: filePathName=").append(p11).append(" upload times=").append(v3_11[0]).append(" upload start time=").append(v3_11[1]).toString());
                    return v3_11;
                } else {
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("sip call intercept parseReuploadStartTime: cannot split reupload count index ").append(p11).toString());
                    return 0;
                }
            } else {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("sip call intercept parseReuploadStartTime: cannot find reupload count index ").append(p11).toString());
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("sip call intercept parseReuploadStartTime: cannot find reupload index ").append(p11).toString());
            return 0;
        }
    }

    public static long parseReuploadTime(String p5, String p6)
    {
        String v5_1 = com.yunke.whats4b.util.FileUtil.removeExtFileName(p5);
        StringBuilder v6_8 = v5_1.indexOf(p6);
        if (v6_8 >= null) {
            StringBuilder v6_1 = v5_1.substring(v6_8).split("_");
            if ((v6_1 != null) && (v6_1.length >= 2)) {
                long v0_0 = com.yunke.whats4b.util.OtherUtils.getLongFromString(v6_1[1], -1);
                com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("sip call intercept weixin upload parseReuploadTime: last time=").append(v0_0).append(" file name=").append(v5_1).toString());
                return v0_0;
            } else {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("sip call intercept parseReuploadTime: invalid reupload string ele. ").append(v5_1).toString());
                return -1;
            }
        } else {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("sip call intercept parseReuploadTime: no reupload tail. ").append(v5_1).toString());
            return -1;
        }
    }

    public static long[] parseStartTimeAndEndTimeForMyDBCallRecord(String p6, String p7)
    {
        if (!android.text.TextUtils.isEmpty(p6)) {
            long v0_7 = p6.split("_");
            if ((v0_7 != 0) && (v0_7.length >= 2)) {
                long[] v6_1 = new long[2];
                v6_1[0] = com.yunke.whats4b.util.OtherUtils.getLongFromString(v0_7[0], -1);
                v6_1[1] = com.yunke.whats4b.util.OtherUtils.getLongFromString(v0_7[1], -1);
                return v6_1;
            } else {
                com.yunke.util.YunkeLog.e(p7, new StringBuilder().append("FileUtil.parseStartTimeAndEndTimeForMyDBCallRecord: file path name split error. ").append(p6).toString());
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e(p7, "FileUtil.parseStartTimeAndEndTimeForMyDBCallRecord: invalid file path name. ");
            return 0;
        }
    }

    public static String readContentFromFile(java.io.File p3)
    {
        String v0_8;
        com.yunke.util.YunkeLog.d("FileUtil", new StringBuilder().append("check file.exists():").append(p3.exists()).toString());
        if ((!p3.exists()) || (!p3.isFile())) {
            v0_8 = "";
        } else {
            try {
                String v0_6 = new java.io.FileInputStream(p3);
                Exception v3_2 = new byte[v0_6.available()];
                v0_6.read(v3_2);
                v0_8 = new String(v3_2, "UTF-8");
            } catch (Exception v3_3) {
                v3_3.printStackTrace();
            }
        }
        com.yunke.util.YunkeLog.d("FileUtil", new StringBuilder().append("readContentFromFile is :").append(v0_8).toString());
        return v0_8;
    }

    public static String readJsonStringFromFile(String p8)
    {
        java.io.IOException v4_1 = 0;
        if (!android.text.TextUtils.isEmpty(p8)) {
            java.io.IOException v3_7 = new java.io.File(p8);
            StringBuilder v5_0 = new StringBuffer();
            try {
                int v6_1 = new java.io.BufferedReader(new java.io.FileReader(v3_7));
                try {
                    while(true) {
                        java.io.IOException v3_2 = v6_1.readLine();
                        v5_0.append(v3_2);
                    }
                    java.io.IOException v3_3 = v5_0.toString();
                    try {
                        v6_1.close();
                    } catch (java.io.IOException v4_0) {
                        com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("FileUtil.readJsonStringFromFile: close json file ").append(p8).append(" caught exception. ").toString(), v4_0);
                    }
                    return v3_3;
                } catch (java.io.IOException v3_1) {
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("FileUtil.readJsonStringFromFile: read json file ").append(p8).append(" caught exception. ").toString(), v3_1);
                    if (v6_1 != 0) {
                        try {
                            v6_1.close();
                        } catch (java.io.IOException v3_6) {
                            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("FileUtil.readJsonStringFromFile: close json file ").append(p8).append(" caught exception. ").toString(), v3_6);
                        }
                    }
                    return 0;
                }
                if (v3_2 != null) {
                }
            } catch (java.io.IOException v3_1) {
                v6_1 = 0;
            } catch (java.io.IOException v3_0) {
                if (v4_1 != null) {
                    try {
                        v4_1.close();
                    } catch (java.io.IOException v4_2) {
                        com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("FileUtil.readJsonStringFromFile: close json file ").append(p8).append(" caught exception. ").toString(), v4_2);
                    }
                }
                throw v3_0;
            } catch (java.io.IOException v3_0) {
                v4_1 = v6_1;
            }
        } else {
            return 0;
        }
    }

    public static org.json.JSONObject readOSSUploadFileCheckExistInfo(String p8, String p9)
    {
        if (!android.text.TextUtils.isEmpty(p8)) {
            String v0_6 = com.yunke.whats4b.util.FileUtil.removeExtFileName(com.yunke.whats4b.util.FileUtil.parseFileName(p8));
            String v3 = com.yunke.whats4b.util.FileUtil.parseFilePath(p8);
            String v4_6 = new StringBuilder().append(v3).append(v0_6).append(".").append("check_exit_info").toString();
            String v5_2 = com.yunke.whats4b.util.FileUtil.readRandomStringFile(v4_6, p9);
            com.yunke.util.YunkeLog.v(p9, new StringBuilder().append("sip call intercept weixin upload NetRequest.readOSSUploadFileCheckExistInfo: filePathName=").append(p8).append(" fileName=").append(v0_6).append(" pathName=").append(v3).append(" infoFileName=").append(v4_6).append(" str=").append(v5_2).toString());
            if (!android.text.TextUtils.isEmpty(v5_2)) {
                try {
                    return new org.json.JSONObject(v5_2);
                } catch (Exception v8_14) {
                    com.yunke.util.YunkeLog.e(p9, "sip call intercept weixin upload NetRequest.readOSSUploadFileCheckExistInfo: construct result caught exception. ", v8_14);
                    return 0;
                }
            } else {
                com.yunke.util.YunkeLog.e(p9, "sip call intercept weixin upload NetRequest.readOSSUploadFileCheckExistInfo: invalid file path name.");
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e(p9, "sip call intercept weixin upload NetRequest.readOSSUploadFileCheckExistInfo: invalid file path name.");
            return 0;
        }
    }

    private static String readRandomStringFile(String p5, String p6)
    {
        Exception v1_4 = new java.io.File(p5);
        if (v1_4.exists()) {
            try {
                Exception v2_0 = new java.io.RandomAccessFile(v1_4, "r");
                try {
                    Exception v5_3 = v2_0.readInt();
                    com.yunke.util.YunkeLog.v(p6, new StringBuilder().append("sip call intercept weixin upload NetRequest.readRandomStringFile: read len=").append(v5_3).toString());
                } catch (Exception v5_2) {
                    com.yunke.util.YunkeLog.e(p6, "sip call intercept weixin upload NetRequest.readRandomStringFile: read info file caught exception. ", v5_2);
                    if (v2_0 != null) {
                        try {
                            v2_0.close();
                        } catch (Exception v5_9) {
                            com.yunke.util.YunkeLog.e(p6, "sip call intercept weixin upload NetRequest.readRandomStringFile: close info file caught exception. ", v5_9);
                        }
                    }
                    return "";
                }
                if (v5_3 > null) {
                    Exception v1_9 = new byte[v5_3];
                    if (v2_0.read(v1_9, 0, v5_3) == v5_3) {
                        Exception v5_5 = new String(v1_9, "UTF-8");
                        try {
                            v2_0.close();
                        } catch (Exception v1_10) {
                            com.yunke.util.YunkeLog.e(p6, "sip call intercept weixin upload NetRequest.readRandomStringFile: close info file caught exception. ", v1_10);
                        }
                        return v5_5;
                    } else {
                        com.yunke.util.YunkeLog.e(p6, "sip call intercept weixin upload NetRequest.readRandomStringFile: read string err. ");
                        try {
                            v2_0.close();
                        } catch (Exception v5_7) {
                            com.yunke.util.YunkeLog.e(p6, "sip call intercept weixin upload NetRequest.readRandomStringFile: close info file caught exception. ", v5_7);
                        }
                        return "";
                    }
                } else {
                    com.yunke.util.YunkeLog.e(p6, "sip call intercept weixin upload NetRequest.readRandomStringFile: invalid len.");
                    try {
                        v2_0.close();
                    } catch (Exception v5_10) {
                        com.yunke.util.YunkeLog.e(p6, "sip call intercept weixin upload NetRequest.readRandomStringFile: close info file caught exception. ", v5_10);
                    }
                    return "";
                }
            } catch (Exception v1_2) {
                v2_0 = 0;
                v5_2 = v1_2;
            } catch (Exception v1_1) {
                v2_0 = 0;
                Exception v5_1 = v1_1;
                if (v2_0 != null) {
                    try {
                        v2_0.close();
                    } catch (Exception v1_12) {
                        com.yunke.util.YunkeLog.e(p6, "sip call intercept weixin upload NetRequest.readRandomStringFile: close info file caught exception. ", v1_12);
                    }
                }
                throw v5_1;
            } catch (Exception v5_1) {
            }
        } else {
            com.yunke.util.YunkeLog.e(p6, new StringBuilder().append("sip call intercept weixin upload NetRequest.readRandomStringFile: exist info file not exist. ").append(p5).toString());
            return "";
        }
    }

    private static void removeEarlyBackupChatRecord()
    {
        int v1_4 = new java.io.File(com.yunke.whats4b.other.MyDBConsts.MYDB_CHAT_RECORD_BACKUP_PATH);
        if (v1_4.exists()) {
            java.util.ArrayList v0_13 = v1_4.listFiles();
            if ((v0_13 != null) && (v0_13.length != 0)) {
                int v1_3 = new java.util.ArrayList();
                int v3_1 = new java.util.ArrayList();
                java.util.ArrayList v4_0 = v0_13.length;
                int v6_0 = 0;
                while (v6_0 < v4_0) {
                    int v7_2 = v0_13[v6_0];
                    int v8_4 = v7_2.getName();
                    int v7_3 = v7_2.getAbsolutePath();
                    if ((!android.text.TextUtils.isEmpty(v8_4)) && (!android.text.TextUtils.isEmpty(v7_3))) {
                        String v9_0 = 0;
                        if (!v8_4.startsWith("ChatRoom")) {
                            if (v8_4.startsWith("WeiXin")) {
                                v9_0 = v3_1;
                            }
                        } else {
                            v9_0 = v1_3;
                        }
                        String v10_2 = com.yunke.whats4b.util.FileUtil.pareBackupChatRecordFileTime(v8_4);
                        if (v10_2 >= 0) {
                            int v8_1 = v9_0.size();
                            if (v8_1 != 0) {
                                int v12_1 = 0;
                                while (v12_1 < v8_1) {
                                    if (v10_2 > com.yunke.whats4b.util.FileUtil.pareBackupChatRecordFileTime(com.yunke.whats4b.util.FileUtil.parseFileName(((String) v9_0.get(v12_1))))) {
                                        v12_1++;
                                    } else {
                                        v9_0.add(v12_1, v7_3);
                                        int v8_2 = 1;
                                    }
                                    if (v8_2 == 0) {
                                        v9_0.add(v7_3);
                                    }
                                }
                                v8_2 = 0;
                            } else {
                                v9_0.add(v7_3);
                            }
                        }
                    }
                    v6_0++;
                }
                com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("removeEarlyBackupChatRecord: chat room ").append(v1_3.size()).append(" weixin ").append(v3_1.size()).toString());
                com.yunke.whats4b.util.FileUtil.dumpBackupChatRecordFileList(v1_3);
                com.yunke.whats4b.util.FileUtil.dumpBackupChatRecordFileList(v3_1);
                java.util.ArrayList v0_12 = new java.util.ArrayList();
                if (v1_3.size() > 30) {
                    v0_12.add(v1_3);
                }
                if (v3_1.size() > 30) {
                    v0_12.add(v3_1);
                }
                int v1_6 = v0_12.size();
                int v3_2 = 0;
                while (v3_2 < v1_6) {
                    java.util.ArrayList v4_7 = ((java.util.ArrayList) v0_12.get(v3_2));
                    int v7_1 = (v4_7.size() - 30);
                    int v8_3 = 0;
                    while (v8_3 < v7_1) {
                        String v9_2 = ((String) v4_7.get(v8_3));
                        if (!android.text.TextUtils.isEmpty(v9_2)) {
                            com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("removeEarlyBackupChatRecord: delete ").append(v9_2).toString());
                            com.yunke.whats4b.util.FileUtil.deleteFile(v9_2, "Weixin");
                        }
                        v8_3++;
                    }
                    v3_2++;
                }
                return;
            } else {
                com.yunke.util.YunkeLog.v("WhatsAppBusiness", "removeEarlyBackupChatRecord: no backup files.");
                return;
            }
        } else {
            com.yunke.util.YunkeLog.v("WhatsAppBusiness", "removeEarlyBackupChatRecord: no backup path.");
            return;
        }
    }

    public static final String removeExtFileName(String p4)
    {
        if (p4 != null) {
            int v1_1 = p4.length();
            if (v1_1 != 0) {
                int v1_0 = (v1_1 - 1);
                while (v1_0 > -1) {
                    if (p4.charAt(v1_0) != 46) {
                        v1_0--;
                    } else {
                        if (v1_0 != 0) {
                            return p4.substring(0, v1_0);
                        } else {
                            return "";
                        }
                    }
                }
                return p4;
            }
        }
        return "";
    }

    public static void removeOSSUploadFile(String p2, String p3)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            com.yunke.util.YunkeLog.v(p3, new StringBuilder().append("sip call intercept weixin upload NetRequest.removeOSSUploadFile: delete filePathName=").append(p2).toString());
            com.yunke.whats4b.util.FileUtil.deleteFile(p2, p3);
            String v2_1 = com.yunke.whats4b.util.FileUtil.getCheckExistInfoFile(p2);
            com.yunke.util.YunkeLog.v(p3, new StringBuilder().append("sip call intercept weixin upload NetRequest.removeOSSUploadFile: delete check exist info. checkExistInfoFile=").append(v2_1).toString());
            com.yunke.whats4b.util.FileUtil.deleteFile(v2_1, p3);
            return;
        } else {
            com.yunke.util.YunkeLog.e(p3, "sip call intercept weixin upload NetRequest.removeOSSUploadFile: invalid file path name. ");
            return;
        }
    }

    private static String removeReuploadExtName(String p2)
    {
        if (com.yunke.whats4b.util.FileUtil.parseExtFileName(p2, 0).equals("reupload")) {
            p2 = com.yunke.whats4b.util.FileUtil.removeExtFileName(p2);
        }
        return p2;
    }

    public static String renameBackRetryUploadFile(String p8, boolean p9, boolean p10)
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("sip call intercept renameBackRetryUploadFile: filePathName=").append(p8).append(" doRename=").append(p9).append(" isReseverCountTime=").append(p10).toString());
        if (!com.yunke.whats4b.util.FileUtil.isWeixinReuploadRecordFile(p8)) {
            return "";
        } else {
            String v10_7;
            if (p10 == null) {
                if (!com.yunke.whats4b.util.FileUtil.parseExtFileName(p8, 0).equals("reupload")) {
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("sip call intercept renameBackRetryUploadFile: filePathName=").append(p8).append(" is not reupload ext file name. else 1").toString());
                } else {
                    p8 = com.yunke.whats4b.util.FileUtil.removeExtFileName(p8);
                }
                String v10_16 = com.yunke.whats4b.util.FileUtil.parseFileName(p8);
                String v1_3 = com.yunke.whats4b.util.FileUtil.parseFilePath(p8);
                if ((v10_16 != null) && (v10_16.length() != 0)) {
                    String v6 = com.yunke.whats4b.util.FileUtil.parseExtFileName(v10_16, 1);
                    String v10_17 = com.yunke.whats4b.util.FileUtil.removeExtFileName(v10_16);
                    int v3_1 = v10_17.indexOf("reupload");
                    if ((v3_1 >= 0) && (v3_1 < v10_17.length())) {
                        int v3_2 = (v3_1 - 1);
                        if ((v3_2 >= 0) && (v3_2 < v10_17.length())) {
                            v10_7 = new StringBuilder().append(v1_3).append(v10_17.substring(0, v3_2)).append(v6).toString();
                            if (p9 != null) {
                                com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("sip call intercept renameBackRetryUploadFile: rename reupload file ").append(p8).append(" to ").append(v10_7).toString());
                                com.yunke.whats4b.util.FileUtil.renameFile(p8, v10_7);
                            }
                        } else {
                            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("sip call intercept renameBackRetryUploadFile: cannot find _reupload index ").append(p8).toString());
                            return p8;
                        }
                    } else {
                        com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("sip call intercept renameBackRetryUploadFile: cannot find reupload index ").append(p8).toString());
                        return p8;
                    }
                } else {
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("sip call intercept renameBackRetryUploadFile: failed to parse file name. ").append(p8).toString());
                    return p8;
                }
            } else {
                if (!com.yunke.whats4b.util.FileUtil.parseExtFileName(p8, 0).equals("reupload")) {
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("sip call intercept renameBackRetryUploadFile: filePathName=").append(p8).append(" is not reupload ext file name.").toString());
                    return p8;
                } else {
                    v10_7 = com.yunke.whats4b.util.FileUtil.removeExtFileName(p8);
                    if (p9 != null) {
                        com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("sip call intercept renameBackRetryUploadFile: rename reupload file with reupload count and last start time").append(p8).append(" to ").append(v10_7).toString());
                        com.yunke.whats4b.util.FileUtil.renameFile(p8, v10_7);
                    }
                }
            }
            return v10_7;
        }
    }

    public static String renameCompressInterceptFiles(String p8, boolean p9, android.content.Context p10)
    {
        String[] v0_1 = com.yunke.whats4b.util.FileUtil.removeExtFileName(p8).split("_");
        if ((v0_1 != null) && (v0_1.length != 0)) {
            String v10_1 = com.yunke.whats4b.util.FileUtil.parseMyDBID(p10);
            if ((v10_1 != null) && (v10_1.length() != 0)) {
                StringBuffer v2_1 = new StringBuffer();
                int v3_0 = v0_1.length;
                int v5_1 = 0;
                while ((v5_1 < v3_0) && (!v0_1[v5_1].equalsIgnoreCase("wxid"))) {
                    v2_1.append(v0_1[v5_1]);
                    v2_1.append("_");
                    v5_1++;
                }
                if (v5_1 >= v3_0) {
                    v2_1.append("wxid");
                    v2_1.append("_");
                }
                v2_1.append(v10_1);
                v2_1.append(".zip");
                if (p9 == null) {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: FileUtil.renameCompressInterceptFiles: end old compressed intercept file is ").append(p8).append(" while new one is ").append(v2_1.toString()).toString());
                } else {
                    com.yunke.whats4b.util.FileUtil.renameFile(p8, v2_1.toString());
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: FileUtil.renameCompressInterceptFiles: end rename compressed intercept file  from -> ").append(p8).append(" to ").append(v2_1.toString()).append(" size=").append(com.yunke.whats4b.util.FileUtil.getFileSize(v2_1.toString())).append("KB").toString());
                }
                return v2_1.toString();
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: FileUtil.renameCompressInterceptFiles:  invalid splits.");
                return "";
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: FileUtil.renameCompressInterceptFiles:  invalid splits.");
            return "";
        }
    }

    public static boolean renameFile(String p7, String p8)
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("renameFile: from").append(p7).append(" to ").append(p8).toString());
        String v0_5 = new java.io.File(p7);
        String v4_1 = new java.io.File(p8);
        try {
            if (!v0_5.exists()) {
                com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("file: ").append(p7).append(" not exist.").toString());
                return 0;
            } else {
                p7 = v0_5.renameTo(v4_1);
                return p7;
            }
        } catch (String v0_13) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("renameFile: from").append(p7).append(" to ").append(p8).append(" caught exception -> ").toString(), v0_13);
            return 0;
        }
    }

    public static String renameRetryUploadFile(String p0, String p1)
    {
        String v1_1 = com.yunke.whats4b.util.FileUtil.addRetryUploadCount(p0, p1);
        com.yunke.whats4b.util.FileUtil.renameFile(p0, v1_1);
        return v1_1;
    }

    public static String resetLastReuploadTime(String p8, String p9)
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("resetLastReuploadTime: filePathName=").append(p8).append(" reuploadNameTail=").append(p9).toString());
        String v3 = com.yunke.whats4b.util.FileUtil.parseExtFileName(p8, 1);
        String v8_1 = com.yunke.whats4b.util.FileUtil.removeExtFileName(p8);
        String v4_0 = v8_1.indexOf(p9);
        StringBuffer v5_1 = new StringBuffer();
        if (v4_0 >= null) {
            v5_1.append(v8_1.substring(0, ((v4_0 + p9.length()) + 1)));
        } else {
            v5_1.append(v8_1);
            v5_1.append("_");
            v5_1.append(p9);
            v5_1.append("_");
        }
        v5_1.append(System.currentTimeMillis());
        v5_1.append(v3);
        com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("resetLastReuploadTime: resetFilePathName=").append(v5_1.toString()).append(" filePathName=").append(v8_1).append(" extName=").append(v3).append(" reuploadNameTail=").append(p9).toString());
        return v5_1.toString();
    }

    public static boolean saveJsonString(String p5, String p6)
    {
        String v2_2 = new java.io.File(p6);
        Exception v6_1 = 0;
        try {
            v2_2.createNewFile();
            java.io.DataOutputStream v3_1 = new java.io.DataOutputStream(new java.io.FileOutputStream(v2_2));
            try {
                v3_1.writeBytes(p5);
                try {
                    v3_1.close();
                } catch (Exception v6_4) {
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", "FileUtil.saveJsonString: close file caught exception. ", v6_4);
                }
                return 1;
            } catch (Throwable v5_1) {
                v6_1 = v3_1;
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", "FileUtil.saveJsonString: caught exception. ", v5_1);
                if (v6_1 != null) {
                    try {
                        v6_1.close();
                    } catch (Exception v6_3) {
                        com.yunke.util.YunkeLog.e("WhatsAppBusiness", "FileUtil.saveJsonString: close file caught exception. ", v6_3);
                    }
                }
                return 0;
            } catch (Throwable v5_3) {
                v6_1 = v3_1;
                if (v6_1 != null) {
                    try {
                        v6_1.close();
                    } catch (Exception v6_2) {
                        com.yunke.util.YunkeLog.e("WhatsAppBusiness", "FileUtil.saveJsonString: close file caught exception. ", v6_2);
                    }
                }
                throw v5_3;
            }
        } catch (Throwable v5_1) {
        } catch (Throwable v5_3) {
        }
    }

    private static boolean saveOSSUploadFileCheckExistInfo(String p4, String p5, String p6, int p7, String p8, String p9)
    {
        String v0_5 = new StringBuilder().append(p4).append(new StringBuilder().append(com.yunke.whats4b.util.FileUtil.removeExtFileName(p5)).append(".").append("check_exit_info").toString()).toString();
        com.yunke.util.YunkeLog.v(p9, new StringBuilder().append("sip call intercept weixin upload NetRequest.saveOSSUploadFileCheckExistInfo: upload path=").append(p4).append(" file name=").append(p5).append(" save path name").append(v0_5).toString());
        String v4_8 = new org.json.JSONObject();
        try {
            v4_8.put("mydb.upload.para.msgsvrid", p6);
            Object[] v3 = new Object[1];
            v3[0] = Integer.valueOf(p7);
            v4_8.put("mydb.upload.para.check_exit_file_type", String.format("%d", v3));
            v4_8.put("mydb.upload.para.check_exit_wechat_id", p8);
        } catch (String v4_11) {
            com.yunke.util.YunkeLog.e(p9, "sip call intercept weixin upload NetRequest.saveOSSUploadFileCheckExistInfo: create json info caught exception. ", v4_11);
            return 0;
        }
        if (com.yunke.whats4b.util.FileUtil.saveRandomStringFile(v0_5, v4_8.toString(), p9)) {
            return 1;
        } else {
            com.yunke.util.YunkeLog.e(p9, "sip call intercept weixin upload NetRequest.saveOSSUploadFileCheckExistInfo: faile to save info. ");
            return 0;
        }
    }

    private static boolean saveRandomStringFile(String p6, String p7, String p8)
    {
        int v2 = 0;
        if (!android.text.TextUtils.isEmpty(p7)) {
            java.io.File v1_2 = new java.io.File(p6);
            if (!v1_2.exists()) {
                try {
                    v1_2.createNewFile();
                } catch (Exception v6_1) {
                    com.yunke.util.YunkeLog.e(p8, "sip call intercept weixin upload NetRequest.saveOSSUploadFileCheckExistInfo: create info file caught exception. ", v6_1);
                    return 0;
                }
                Exception v4_1 = new java.io.RandomAccessFile(v1_2, "rw");
                try {
                    v4_1.writeInt(p7.length());
                    v4_1.write(p7.getBytes("UTF-8"));
                } catch (Exception v6_4) {
                    com.yunke.util.YunkeLog.e(p8, "sip call intercept weixin upload NetRequest.saveOSSUploadFileCheckExistInfo: save info file caught exception. ", v6_4);
                    if (v4_1 == null) {
                        return v2;
                    } else {
                        v4_1.close();
                        return v2;
                    }
                }
                v4_1.close();
                v2 = 1;
                return v2;
            }
            try {
            } catch (Exception v7_3) {
                v4_1 = 0;
                v6_4 = v7_3;
            } catch (Exception v7_2) {
                v4_1 = 0;
                Exception v6_3 = v7_2;
                if (v4_1 != null) {
                    try {
                        v4_1.close();
                    } catch (Exception v7_5) {
                        com.yunke.util.YunkeLog.e(p8, "sip call intercept weixin upload NetRequest.saveOSSUploadFileCheckExistInfo: close info file caught exception. ", v7_5);
                    }
                }
                throw v6_3;
            } catch (Exception v6_3) {
            } catch (Exception v6_8) {
                com.yunke.util.YunkeLog.e(p8, "sip call intercept weixin upload NetRequest.saveOSSUploadFileCheckExistInfo: close info file caught exception. ", v6_8);
                return v2;
            }
        } else {
            com.yunke.util.YunkeLog.e(p8, "sip call intercept weixin upload NetRequest.saveOSSUploadFileCheckExistInfo: invalid string.");
            return 0;
        }
    }
}
