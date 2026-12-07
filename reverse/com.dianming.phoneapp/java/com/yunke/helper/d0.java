package com.yunke.helper;
public class d0 {
    public static final String a = "/yunke_log/mydb/";
    private static final String b = ".hprof";
    private static final int c = 10;
    private static final String d;

    static d0()
    {
        com.yunke.helper.d0.d = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        return;
    }

    public d0()
    {
        return;
    }

    private static void a()
    {
        boolean v1_2 = new StringBuilder();
        v1_2.append(com.yunke.helper.d0.d);
        v1_2.append("/yunke_log/mydb/");
        java.io.File v0_1 = new java.io.File(v1_2.toString());
        if (!v0_1.exists()) {
            v0_1.mkdirs();
        }
        return;
    }

    private static int b()
    {
        String v1_3 = new StringBuilder();
        v1_3.append(com.yunke.helper.d0.d);
        v1_3.append("/yunke_log/mydb/");
        String v0_1 = new java.io.File(v1_3.toString()).listFiles();
        String v1_2 = new java.util.ArrayList(10);
        if (v0_1.length > 0) {
            Long v4_1 = v0_1.length;
            boolean v7_0 = 0;
            while (v7_0 < v4_1) {
                String v9_1 = v0_1[v7_0];
                String v10 = v9_1.getName();
                if ((v10 != null) && ((v10.length() != 0) && ((v10.length() > 6) && (v10.endsWith(".hprof"))))) {
                    v1_2.add(v9_1);
                }
                v7_0++;
            }
            if (v1_2.size() >= 10) {
                String v0_4 = new java.util.ArrayList(10);
                Object v3_1 = v1_2.iterator();
                while (v3_1.hasNext()) {
                    Long v4_5 = ((java.io.File) v3_1.next()).getName();
                    Long v4_11 = v4_5.substring(0, (v4_5.length() - 6)).trim().replaceAll("-", "").replaceAll(":", "").replaceAll(",", "").trim();
                    if (!android.text.TextUtils.isEmpty(v4_11)) {
                        v0_4.add(Long.valueOf(v4_11));
                    }
                }
                com.yunke.helper.d0.c(((java.io.File) v1_2.get(v0_4.indexOf(java.util.Collections.min(v0_4)))).toString());
            }
        }
        String v0_10 = new StringBuilder();
        v0_10.append(com.yunke.helper.d0.d);
        v0_10.append("/yunke_log/mydb/");
        v0_10.append(com.yunke.helper.d0.f());
        v0_10.append(".hprof");
        com.yunke.helper.d0.g(v0_10.toString());
        return -1;
    }

    private static void c(String p1)
    {
        try {
            java.io.File v0_1 = new java.io.File(p1);
        } catch (Exception) {
            return;
        }
        if (!v0_1.exists()) {
            return;
        } else {
            v0_1.delete();
            return;
        }
    }

    private static String d(int p2)
    {
        if (p2 >= 10) {
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append(p2);
            v0_4.append("");
            return v0_4.toString();
        } else {
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append("0");
            v0_2.append(p2);
            return v0_2.toString();
        }
    }

    public static void e()
    {
        com.yunke.helper.d0.a();
        com.yunke.helper.d0.b();
        return;
    }

    private static String f()
    {
        String v0_0 = java.util.Calendar.getInstance();
        String v2_1 = v0_0.get(1);
        String v3_3 = v0_0.get(2);
        String v4_0 = v0_0.get(5);
        String v5_1 = v0_0.get(11);
        StringBuilder v6_1 = v0_0.get(12);
        String v0_1 = v0_0.get(13);
        String v1_1 = com.yunke.helper.d0.d((v3_3 + 1));
        String v3_1 = com.yunke.helper.d0.d(v4_0);
        String v4_1 = com.yunke.helper.d0.d(v5_1);
        String v5_2 = com.yunke.helper.d0.d(v6_1);
        String v0_2 = com.yunke.helper.d0.d(v0_1);
        StringBuilder v6_3 = new StringBuilder();
        v6_3.append(v2_1);
        v6_3.append("-");
        v6_3.append(v1_1);
        v6_3.append("-");
        v6_3.append(v3_1);
        v6_3.append(",");
        v6_3.append(v4_1);
        v6_3.append(":");
        v6_3.append(v5_2);
        v6_3.append(":");
        v6_3.append(v0_2);
        return v6_3.toString();
    }

    public static boolean g(String p0)
    {
        try {
            android.os.Debug.dumpHprofData(p0);
            return 1;
        } catch (java.io.IOException) {
            return 0;
        }
    }
}
