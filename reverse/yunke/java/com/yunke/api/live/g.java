package com.yunke.api.live;
public final class g {
    public static final com.yunke.api.live.g a;

    static g()
    {
        com.yunke.api.live.g.a = new com.yunke.api.live.g();
        return;
    }

    private g()
    {
        return;
    }

    public final boolean a()
    {
        boolean v3_0 = new java.io.File;
        String v0_3 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append(v0_3);
        v2_1.append(java.io.File.separator);
        v2_1.append("Android/yunke/disableVoip");
        v3_0(v2_1.toString());
        return v3_0.exists();
    }

    public final void b(boolean p4)
    {
        try {
            String v0_3 = new StringBuilder();
            v0_3.append("setVoipDisable:");
            v0_3.append(p4);
            String v1_3 = new Object[0];
            timber.log.Timber.a.a(v0_3.toString(), v1_3);
            Throwable v3_1 = new java.io.File;
            String v0_2 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append(v0_2);
            v2_1.append(java.io.File.separator);
            v2_1.append("Android/yunke/disableVoip");
            v3_1(v2_1.toString());
        } catch (Throwable v3_2) {
            timber.log.Timber.a.s(v3_2);
            return;
        }
        if (!p4) {
            if (v3_1.exists()) {
                v3_1.delete();
            }
        } else {
            if (!v3_1.exists()) {
                v3_1.mkdirs();
                return;
            } else {
            }
        }
        return;
    }
}
