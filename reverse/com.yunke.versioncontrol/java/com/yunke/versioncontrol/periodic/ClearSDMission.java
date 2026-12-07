package com.yunke.versioncontrol.periodic;
public class ClearSDMission extends com.yunke.versioncontrol.periodic.Mission {
    private static final long CLEAR_INTERVAL_MS = 7200000;
    private static final long FORCE_CLEAR_INTERVAL_MS = 86400000;
    private static final String KEY_LAST_CLEAR_TIME = "last_clear_time";
    private static final String KEY_LAST_FORCE_CLEAR_TIME = "last_force_clear_time";
    private static final long LARGE_FILE_THRESHOLD = 104857600;
    private static final String NOMEDIA_FILE = ".nomedia";
    private static final String PREFS_NAME = "clear_sd_mission_prefs";
    private static final long SUPER_LARGE_FILE_THRESHOLD = 524288000;
    private static final String TAG = "ClearSDMission";
    private android.content.Context mContext;

    private ClearSDMission(android.content.Context p2)
    {
        super(p2, 7);
        super.mContext = p2;
        return;
    }

    public static synthetic void access$000(com.yunke.versioncontrol.periodic.ClearSDMission p0)
    {
        p0.createNomedia();
        return;
    }

    public static synthetic void access$100(com.yunke.versioncontrol.periodic.ClearSDMission p0)
    {
        p0.clearSDApk();
        return;
    }

    public static synthetic void access$200(com.yunke.versioncontrol.periodic.ClearSDMission p0)
    {
        p0.clearLargeFiles();
        return;
    }

    public static com.yunke.versioncontrol.periodic.Mission build(android.content.Context p1)
    {
        return new com.yunke.versioncontrol.periodic.ClearSDMission(p1);
    }

    private void checkAndCleanLargeFiles(java.io.File p12)
    {
        java.io.File[] v12_1 = p12.listFiles();
        if ((v12_1 != null) && (v12_1.length != 0)) {
            int v0_1 = v12_1.length;
            int v1 = 0;
            while (v1 < v0_1) {
                java.io.File v2 = v12_1[v1];
                if (v2.exists()) {
                    if (!v2.isDirectory()) {
                        android.content.ContentResolver v3_4 = v2.length();
                        if (v3_4 <= 524288000) {
                            if (v3_4 > 104857600) {
                                if (!v2.getName().endsWith(".apk")) {
                                    String v7_3 = new StringBuilder("delete large file: ");
                                    v7_3.append(v2.getName());
                                    v7_3.append(", size: ");
                                    v7_3.append(com.yunke.versioncontrol.utils.FileUtils.covert2BKBMG(v3_4));
                                    com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.ClearSDMission.TAG, v7_3.toString());
                                    v2.delete();
                                } else {
                                    String[] v5_7 = com.yunke.versioncontrol.utils.FileUtils.getApkPackageInfo(v2.getAbsolutePath(), this.mContext);
                                    if ((v5_7 != null) && (!android.text.TextUtils.isEmpty(v5_7.packageName))) {
                                        String v7_8 = com.yunke.versioncontrol.utils.PhoneUtil.getPackageVersionCode(this.mContext, v5_7.packageName);
                                        if ((v7_8 > 0) && (((long) v5_7.versionCode) <= v7_8)) {
                                            StringBuilder v8_4 = new StringBuilder("delete large apk: ");
                                            v8_4.append(v2.getName());
                                            v8_4.append(", size: ");
                                            v8_4.append(com.yunke.versioncontrol.utils.FileUtils.covert2BKBMG(v3_4));
                                            v8_4.append(", pkg: ");
                                            v8_4.append(v5_7.packageName);
                                            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.ClearSDMission.TAG, v8_4.toString());
                                            this.mContext.getContentResolver().delete(com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWNLOADINFO, " pkg = ? ", new String[] {v5_7.packageName}));
                                            v2.delete();
                                        }
                                    }
                                }
                            }
                        } else {
                            String v7_12 = new StringBuilder("delete super large file: ");
                            v7_12.append(v2.getName());
                            v7_12.append(", size: ");
                            v7_12.append(com.yunke.versioncontrol.utils.FileUtils.covert2BKBMG(v3_4));
                            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.ClearSDMission.TAG, v7_12.toString());
                            v2.delete();
                        }
                    } else {
                        this.checkAndCleanLargeFiles(v2);
                    }
                }
                v1++;
            }
        }
        return;
    }

    private void checkClearDir(String p9)
    {
        int v0_1 = new java.io.File(p9);
        if ((v0_1.exists()) && (v0_1.isDirectory())) {
            java.io.File[] v9_3 = v0_1.listFiles();
            if ((v9_3 != null) && (v9_3.length > 0)) {
                int v0_3 = v9_3.length;
                int v1 = 0;
                while (v1 < v0_3) {
                    java.io.File v2 = v9_3[v1];
                    if ((v2.exists()) && ((v2.isFile()) && (v2.getName().endsWith(".apk")))) {
                        String[] v3_5 = com.yunke.versioncontrol.utils.FileUtils.getApkPackageInfo(v2.getAbsolutePath(), this.mContext);
                        if ((v3_5 != null) && (!android.text.TextUtils.isEmpty(v3_5.packageName))) {
                            android.net.Uri v5_1 = new StringBuilder("packageName:");
                            v5_1.append(v3_5.packageName);
                            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.ClearSDMission.TAG, v5_1.toString());
                            if (((long) v3_5.versionCode) < com.yunke.versioncontrol.utils.PhoneUtil.getPackageVersionCode(this.mContext, v3_5.packageName)) {
                                this.mContext.getContentResolver().delete(com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWNLOADINFO, " pkg = ? ", new String[] {v3_5.packageName}));
                                v2.delete();
                            }
                        }
                    }
                    v1++;
                }
            }
        }
        return;
    }

    private void clearLargeFiles()
    {
        com.elvishew.xlog.XLog$Log.v(com.yunke.versioncontrol.periodic.ClearSDMission.TAG, "version control clear large files");
        try {
            String v0_4 = new java.io.File("/storage/emulated/0/backup_yunke/app");
        } catch (String v0_1) {
            StringBuilder v2_1 = new StringBuilder("clearLargeFiles exception:");
            v2_1.append(v0_1);
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.ClearSDMission.TAG, v2_1.toString());
            return;
        }
        if ((!v0_4.exists()) || (!v0_4.isDirectory())) {
            return;
        } else {
            this.checkAndCleanLargeFiles(v0_4);
            return;
        }
    }

    private void clearSDApk()
    {
        com.elvishew.xlog.XLog$Log.v(com.yunke.versioncontrol.periodic.ClearSDMission.TAG, "version control clear download apk");
        try {
            this.checkClearDir("/storage/emulated/0/backup_yunke/app");
            return;
        } catch (String v0_3) {
            StringBuilder v2_0 = new StringBuilder("clearSDApk exception:");
            v2_0.append(v0_3);
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.ClearSDMission.TAG, v2_0.toString());
            return;
        }
    }

    private void createNomedia()
    {
        String v1_0 = com.yunke.versioncontrol.periodic.ClearSDMission.TAG;
        com.elvishew.xlog.XLog$Log.v(v1_0, "create .nomedia in: /storage/emulated/0/backup_yunke/");
        StringBuilder v2_4 = new java.io.File("/storage/emulated/0/backup_yunke/");
        if (!v2_4.exists()) {
            String v3_0 = v2_4.mkdirs();
            StringBuilder v4_1 = new StringBuilder("create root dir: ");
            v4_1.append(v3_0);
            com.elvishew.xlog.XLog$Log.d(v1_0, v4_1.toString());
            if (v3_0 == null) {
                return;
            }
        }
        this.createNomediaRecursive(v2_4);
        return;
    }

    private void createNomediaRecursive(java.io.File p5)
    {
        if ((p5 != null) && ((p5.exists()) && (p5.isDirectory()))) {
            String v1_0 = new java.io.File(p5, ".nomedia");
            if (!v1_0.exists()) {
                String v0_3;
                String v1_1 = v1_0.createNewFile();
                String v3_1 = new StringBuilder("create .nomedia in ");
                v3_1.append(p5.getAbsolutePath());
                v3_1.append(" - ");
                if (v1_1 == null) {
                    v0_3 = "failed";
                } else {
                    v0_3 = "success";
                }
                v3_1.append(v0_3);
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.ClearSDMission.TAG, v3_1.toString());
                return;
            }
        }
        return;
    }

    private static void deleteFolderRecursive(java.io.File p4)
    {
        if ((p4 != null) && (p4.exists())) {
            if (p4.isDirectory()) {
                boolean v0_3 = p4.listFiles();
                if (v0_3) {
                    int v1_0 = v0_3.length;
                    int v2_0 = 0;
                    while (v2_0 < v1_0) {
                        com.yunke.versioncontrol.periodic.ClearSDMission.deleteFolderRecursive(v0_3[v2_0]);
                        v2_0++;
                    }
                }
            }
            String v4_3;
            boolean v0_0 = p4.delete();
            int v2_2 = new StringBuilder("delete: ");
            v2_2.append(p4.getName());
            v2_2.append(" - ");
            if (!v0_0) {
                v4_3 = "failed";
            } else {
                v4_3 = "success";
            }
            v2_2.append(v4_3);
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.ClearSDMission.TAG, v2_2.toString());
        }
        return;
    }

    public static void forceDeleteFolder()
    {
        String v0_0 = com.yunke.versioncontrol.periodic.ClearSDMission.TAG;
        com.elvishew.xlog.XLog$Log.v(v0_0, "force delete folder: /storage/emulated/0/backup_yunke/app");
        try {
            String v1_4 = new java.io.File("/storage/emulated/0/backup_yunke/app");
        } catch (String v0_1) {
            boolean v2_2 = new StringBuilder("forceDeleteFolder exception:");
            v2_2.append(v0_1);
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.ClearSDMission.TAG, v2_2.toString());
            return;
        }
        if ((!v1_4.exists()) || (!v1_4.isDirectory())) {
            return;
        } else {
            com.yunke.versioncontrol.periodic.ClearSDMission.deleteFolderRecursive(v1_4);
            com.elvishew.xlog.XLog$Log.d(v0_0, "force delete folder completed");
            return;
        }
    }

    public boolean doMission()
    {
        String v0_4 = this.mContext.getSharedPreferences("clear_sd_mission_prefs", 0);
        String v1_7 = System.currentTimeMillis();
        long v6_0 = v0_4.getLong("last_force_clear_time", 0);
        long v9 = v0_4.getLong("last_clear_time", 0);
        if (((v1_7 - v6_0) < 86400000) && (v6_0 != 0)) {
            long v6_2 = (v1_7 - v9);
            if ((v6_2 >= 7200000) || (v9 == 0)) {
                String v0_1 = v0_4.edit();
                v0_1.putLong("last_clear_time", v1_7);
                v0_1.apply();
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.ClearSDMission.TAG, "start clear mission");
                com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.periodic.ClearSDMission$2(this));
                return 1;
            } else {
                String v1_5 = new StringBuilder("skip clear mission, time interval not reached. Last clear: ");
                v1_5.append(((v6_2 / 1000) / 60));
                v1_5.append(" minutes ago");
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.ClearSDMission.TAG, v1_5.toString());
                return 1;
            }
        } else {
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.periodic.ClearSDMission.TAG, "start force clear mission - delete entire folder");
            String v0_6 = v0_4.edit();
            v0_6.putLong("last_force_clear_time", v1_7);
            v0_6.putLong("last_clear_time", v1_7);
            v0_6.apply();
            com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.periodic.ClearSDMission$1(this));
            return 1;
        }
    }
}
