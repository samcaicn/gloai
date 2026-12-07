package com.yunke.helper.utils;
public class o {

    private o()
    {
        return;
    }

    synthetic o(com.yunke.helper.utils.p p1)
    {
        return;
    }

    public static final com.yunke.helper.utils.o c()
    {
        return com.yunke.helper.utils.o$a.a();
    }

    private int d()
    {
        int v0_2 = com.yunke.helper.utils.g.c().b("ro.secure");
        if (v0_2 != 0) {
            if (!"0".equals(v0_2)) {
                return 1;
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    private boolean f()
    {
        int v2 = "/system/xbin/su";
        java.io.File v4 = "/data/local/bin/su";
        v2 = 0;
        while (v2 < 8) {
            if (!new java.io.File(new String[] {"/sbin/su", "/data/local/su"})[v2]).exists()) {
                v2++;
            } else {
                return 1;
            }
        }
        return 0;
    }

    public boolean a(android.content.Context p1)
    {
        if ((p1.getApplicationInfo().flags & 2) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean b()
    {
        return android.os.Debug.isDebuggerConnected();
    }

    public boolean e()
    {
        if (this.d() != 0) {
            return this.f();
        } else {
            return 1;
        }
    }

    public boolean g()
    {
        try {
            int v3_7 = new StringBuilder();
            v3_7.append("/proc/");
            v3_7.append(android.os.Process.myPid());
            v3_7.append("/status");
            boolean v1_1 = new java.io.BufferedReader(new java.io.FileReader(v3_7.toString()));
        } catch (Exception) {
            return 0;
        }
        do {
            String v2_1 = v1_1.readLine();
        } while(!v2_1.contains("TracerPid"));
        String v2_4 = v2_1.substring((v2_1.indexOf(":") + 1), v2_1.length()).trim();
        v1_1.close();
        if (!"0".equals(v2_4)) {
            return 1;
        } else {
            return 0;
        }
    }
}
