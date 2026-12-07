package com.yunke.whats4b.util;
public class MemoryUtil {
    private static final String ENV_STORAGE_PATH = "";
    private static final int MAX_MYDP_FILE_LENGTH = 10;
    public static final String MYDB_HPROF_PATH = "/yunke_log/mydb_hprof/";
    private static final String MYDB_PATH_EXT = ".hprof";

    static MemoryUtil()
    {
        com.yunke.whats4b.util.MemoryUtil.ENV_STORAGE_PATH = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        return;
    }

    public MemoryUtil()
    {
        return;
    }

    private static void createLogPath()
    {
        String v0_1 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.util.MemoryUtil.ENV_STORAGE_PATH).append("/yunke_log/mydb_hprof/").toString());
        if (v0_1.exists()) {
            com.yunke.util.YunkeLog.v("Memory", "hprof createLogPath：存在");
        } else {
            com.yunke.util.YunkeLog.v("Memory", "hprof createLogPath：不存在");
            v0_1.mkdirs();
        }
        return;
    }

    private static int creteAndremoveEarlyHprofFile()
    {
        String v0_2 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.util.MemoryUtil.ENV_STORAGE_PATH).append("/yunke_log/mydb_hprof/").toString()).listFiles();
        com.yunke.util.YunkeLog.v("Memory", "hprof creteAndremoveEarlyHprofFile：开始");
        if (v0_2 != null) {
            java.util.ArrayList v4_1 = new java.util.ArrayList(10);
            if (v0_2.length > 0) {
                com.yunke.util.YunkeLog.v("Memory", new StringBuilder().append("hprof creteAndremoveEarlyHprofFile：fs.length ").append(v0_2.length).toString());
                Long v6_13 = v0_2.length;
                boolean v8_4 = 0;
                while (v8_4 < v6_13) {
                    String v10_1 = v0_2[v8_4];
                    String v11 = v10_1.getName();
                    if ((v11 != null) && ((v11.length() != 0) && ((v11.length() > 6) && (v11.endsWith(".hprof"))))) {
                        v4_1.add(v10_1);
                    }
                    v8_4++;
                }
                if (v4_1.size() >= 10) {
                    com.yunke.util.YunkeLog.v("Memory", "hprof creteAndremoveEarlyHprofFile：MAX_MYDP_FILE_LENGTH ");
                    String v0_7 = new java.util.ArrayList(10);
                    String v5_1 = v4_1.iterator();
                    while (v5_1.hasNext()) {
                        Long v6_17 = ((java.io.File) v5_1.next()).getName();
                        Long v6_5 = v6_17.substring(0, (v6_17.length() - 6)).trim().replaceAll("-", "").replaceAll(":", "").replaceAll(",", "").trim();
                        if (!android.text.TextUtils.isEmpty(v6_5)) {
                            v0_7.add(Long.valueOf(v6_5));
                        }
                    }
                    String v0_8 = v0_7.indexOf(java.util.Collections.min(v0_7));
                    com.yunke.util.YunkeLog.v("Memory", new StringBuilder().append("hprof creteAndremoveEarlyHprofFile：开始删除 ").append(v0_8).toString());
                    com.yunke.whats4b.util.MemoryUtil.deleteFile(((java.io.File) v4_1.get(v0_8)).toString());
                }
            }
            com.yunke.whats4b.util.MemoryUtil.outputHprof(new StringBuilder().append(com.yunke.whats4b.util.MemoryUtil.ENV_STORAGE_PATH).append("/yunke_log/mydb_hprof/").append(com.yunke.whats4b.util.MemoryUtil.getTimeString()).append(".hprof").toString());
            com.yunke.util.YunkeLog.v("Memory", "hprof creteAndremoveEarlyHprofFile：success ");
            return -1;
        } else {
            com.yunke.util.YunkeLog.v("Memory", "hprof creteAndremoveEarlyHprofFile：fs is null");
            return 0;
        }
    }

    private static void deleteFile(String p3)
    {
        com.yunke.util.YunkeLog.v("Memory", "hprof deleteFile：开始 ");
        try {
            String v1_9 = new java.io.File(p3);
        } catch (String v3_6) {
            com.yunke.util.YunkeLog.e("Memory", new StringBuilder().append("hprof deleteFile：错误 ").append(v3_6.toString()).toString(), v3_6);
            return;
        }
        if (!v1_9.exists()) {
            com.yunke.util.YunkeLog.v("Memory", new StringBuilder().append("hprof deleteFile： ").append(p3).append("不存在").toString());
            return;
        } else {
            com.yunke.util.YunkeLog.v("Memory", "hprof deleteFile：f存在 ");
            v1_9.delete();
            com.yunke.util.YunkeLog.v("Memory", "hprof deleteFile：删除 ");
            return;
        }
    }

    private static String formatTimeToString(int p2)
    {
        if (p2 >= 10) {
            return new StringBuilder().append(p2).append("").toString();
        } else {
            return new StringBuilder().append("0").append(p2).toString();
        }
    }

    public static void getHprof()
    {
        com.yunke.whats4b.util.MemoryUtil.createLogPath();
        com.yunke.whats4b.util.MemoryUtil.creteAndremoveEarlyHprofFile();
        return;
    }

    private static String getTimeString()
    {
        String v0_0 = java.util.Calendar.getInstance();
        return new StringBuilder().append(v0_0.get(1)).append("-").append(com.yunke.whats4b.util.MemoryUtil.formatTimeToString((v0_0.get(2) + 1))).append("-").append(com.yunke.whats4b.util.MemoryUtil.formatTimeToString(v0_0.get(5))).append(",").append(com.yunke.whats4b.util.MemoryUtil.formatTimeToString(v0_0.get(11))).append(":").append(com.yunke.whats4b.util.MemoryUtil.formatTimeToString(v0_0.get(12))).append(":").append(com.yunke.whats4b.util.MemoryUtil.formatTimeToString(v0_0.get(13))).toString();
    }

    public static boolean outputHprof(String p3)
    {
        try {
            com.yunke.util.YunkeLog.v("Memory", "hprof outputHprof：开始");
            android.os.Debug.dumpHprofData(p3);
            return 1;
        } catch (int v3_3) {
            com.yunke.util.YunkeLog.e("Memory", new StringBuilder().append("hprof outputHprof：e").append(v3_3.toString()).toString(), v3_3);
            return 0;
        }
    }
}
