package com.yunke.oppo.voip;
public class Utils {

    public Utils()
    {
        return;
    }

    public static void creatNoMediaFile()
    {
        java.io.File v3_1 = new java.io.File("/storage/emulated/0/backup_wechat/.nomedia");
        if (!v3_1.exists()) {
            try {
                java.io.File v4_0 = v3_1.getParentFile();
            } catch (java.io.PrintStream v0_7) {
                v0_7.printStackTrace();
            }
            if ((v4_0.exists()) || (v4_0.mkdirs())) {
                if (!v3_1.createNewFile()) {
                    System.err.println(new StringBuilder("Failed to create file ").append(v3_1.getPath()).toString());
                    return;
                } else {
                    System.out.println(new StringBuilder("File created: ").append(v3_1.getPath()).toString());
                    return;
                }
            } else {
                System.err.println(new StringBuilder("Failed to create directory ").append(v4_0.getPath()).toString());
                return;
            }
        }
        return;
    }

    public static String formatDateTime(long p1)
    {
        return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date(p1));
    }
}
