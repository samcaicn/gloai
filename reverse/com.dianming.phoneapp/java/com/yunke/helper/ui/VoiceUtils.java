package com.yunke.helper.ui;
public class VoiceUtils {

    public VoiceUtils()
    {
        return;
    }

    static bridge synthetic java.util.Date a(String p0)
    {
        return com.yunke.helper.ui.VoiceUtils.n(p0);
    }

    public static void b(android.content.Context p3, android.content.Intent p4, String p5, boolean p6)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("typeName", "collect");
        v0_1.putString("name", p5);
        v0_1.putBoolean("collect", p6);
        p4.putExtras(v0_1);
        p3.startService(p4);
        return;
    }

    public static void c(android.content.Context p3, android.content.Intent p4, String p5)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("typeName", "delete");
        v0_1.putString("name", p5);
        p4.putExtras(v0_1);
        p3.startService(p4);
        return;
    }

    public static boolean d(String p2)
    {
        java.io.File v0_1 = new java.io.File(p2);
        if ((!v0_1.exists()) || ((!v0_1.isFile()) || (!v0_1.delete()))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean e(String p7)
    {
        java.io.File[] v0_3 = new java.io.File(p7).getParentFile().listFiles();
        int v1 = v0_3.length;
        int v3 = 0;
        while (v3 < v1) {
            boolean v4_1 = v0_3[v3].getPath();
            String v5_1 = new StringBuilder();
            v5_1.append(p7);
            v5_1.append(".mp3");
            if (!v4_1.equals(v5_1.toString())) {
                v3++;
            } else {
                return 1;
            }
        }
        return 0;
    }

    public static Long f()
    {
        Long v0_1 = new java.util.Date();
        new java.util.Date();
        java.util.Calendar v1_1 = java.util.Calendar.getInstance();
        v1_1.setTime(v0_1);
        v1_1.add(5, -7);
        return Long.valueOf(v1_1.getTime().getTime());
    }

    public static boolean g(String p2, Long p3)
    {
        if (new java.util.Date(new java.io.File(p2).lastModified()).getTime() <= p3.longValue()) {
            return 0;
        } else {
            return 1;
        }
    }

    public static String h()
    {
        return new java.text.SimpleDateFormat("yyy年MM月dd日").format(new java.util.Date());
    }

    public static void i(android.content.Context p3, android.content.Intent p4, String p5, String p6)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("typeName", "note");
        v0_1.putString("name", p5);
        v0_1.putString("note", p6);
        p4.putExtras(v0_1);
        p3.startService(p4);
        return;
    }

    public static java.util.ArrayList j(java.util.ArrayList p1)
    {
        java.util.Collections.sort(p1, new com.yunke.helper.ui.VoiceUtils$1());
        return p1;
    }

    public static java.util.List k(java.util.List p1)
    {
        java.util.Collections.sort(p1, new com.yunke.helper.ui.VoiceUtils$4());
        return p1;
    }

    public static java.util.ArrayList l(java.util.ArrayList p1)
    {
        java.util.Collections.sort(p1, new com.yunke.helper.ui.VoiceUtils$2());
        return p1;
    }

    public static java.util.ArrayList m(java.util.ArrayList p1)
    {
        java.util.Collections.sort(p1, new com.yunke.helper.ui.VoiceUtils$3());
        return p1;
    }

    private static java.util.Date n(String p3)
    {
        return new java.text.SimpleDateFormat("yyyy年MM月dd日").parse(p3, new java.text.ParsePosition(0));
    }

    public static String o(String p4)
    {
        String v4_1 = p4.substring(p4.indexOf("msg_"), p4.length()).substring(10, 16);
        String v0_3 = v4_1.substring((v4_1.length() - 2), v4_1.length());
        String v2_2 = v4_1.substring(0, 2);
        String v4_2 = v4_1.substring(2, 4);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("20");
        v1_2.append(v0_3);
        v1_2.append("年");
        v1_2.append(v2_2);
        v1_2.append("月");
        v1_2.append(v4_2);
        v1_2.append("日");
        return v1_2.toString();
    }

    public static String p(String p1)
    {
        android.media.MediaPlayer v0_1 = new android.media.MediaPlayer();
        try {
            v0_1.setDataSource(p1);
            v0_1.prepare();
            String v1_1 = v0_1.getDuration();
        } catch (Exception) {
            v1_1 = 0;
        }
        return String.valueOf((v1_1 / 1000));
    }
}
