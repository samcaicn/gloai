package com.yunke.base.utils;
public final class n {
    public static final com.yunke.base.utils.n a;
    public static volatile java.io.File b;
    public static volatile java.io.File c;

    static n()
    {
        com.yunke.base.utils.n.a = new com.yunke.base.utils.n();
        return;
    }

    private n()
    {
        return;
    }

    public final java.io.File a(java.io.File p3, boolean p4)
    {
        String v2_0 = p3.getAbsolutePath();
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("resolved log dir: ");
        v0_1.append(v2_0);
        v0_1.append(", usedFallback=");
        v0_1.append(p4);
        android.util.Log.i("LogDirProvider", v0_1.toString());
        com.yunke.base.utils.n.b = p3;
        return p3;
    }

    public final java.io.File b(android.content.Context p3)
    {
        try {
            String v3_2 = p3.getExternalFilesDir(0);
        } catch (String v3_3) {
            String v3_4 = v3_3.getMessage();
            String v0_4 = new StringBuilder();
            v0_4.append("external files dir unavailable: ");
            v0_4.append(v3_4);
            android.util.Log.w("LogDirProvider", v0_4.toString());
            return 0;
        }
        if (v3_2 == null) {
            return 0;
        } else {
            return new java.io.File(v3_2, ".yunke_log");
        }
    }

    public final java.util.List c(android.content.Context p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        java.util.ArrayList v0_2 = new java.util.ArrayList(6);
        String v1_2 = this.g();
        if (v1_2 != null) {
            v0_2.add(new java.io.File(v1_2, ".yklive_log/director"));
            v0_2.add(new java.io.File(v1_2, ".yklive_log/director_live"));
        }
        java.io.File v4_1 = this.b(p5);
        if (v4_1 != null) {
            v0_2.add(new java.io.File(v4_1, "director"));
            v0_2.add(new java.io.File(v4_1, "director_live"));
        }
        java.io.File v4_2 = new java.io.File;
        v4_2(p5.getFilesDir(), ".yunke_log");
        v0_2.add(new java.io.File(v4_2, "director"));
        v0_2.add(new java.io.File(v4_2, "director_live"));
        return v0_2;
    }

    public final java.io.File d(android.content.Context p7, boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        com.yunke.base.utils.n v0_1 = com.yunke.base.utils.n.b;
        if (v0_1 == null) {
            com.yunke.base.utils.n v0_2 = com.yunke.base.utils.n.b;
            if (v0_2 == null) {
                String v8_2;
                if (p8 == null) {
                    v8_2 = "director_live";
                } else {
                    v8_2 = "director";
                }
                StringBuilder v3_0;
                com.yunke.base.utils.n v0_3 = com.yunke.base.utils.n.a;
                int v1_0 = v0_3.g();
                java.io.File v2_0 = 0;
                if (v1_0 == 0) {
                    v3_0 = 0;
                } else {
                    String v4_1 = new StringBuilder();
                    v4_1.append(".yklive_log/");
                    v4_1.append(v8_2);
                    v3_0 = new java.io.File(v1_0, v4_1.toString());
                }
                if ((v3_0 == null) || (!v0_3.f(v3_0))) {
                    int v1_2 = v0_3.b(p7);
                    if (v1_2 != 0) {
                        v2_0 = new java.io.File(v1_2, v8_2);
                    }
                    if ((v2_0 == null) || (!v0_3.f(v2_0))) {
                        java.io.File v7_1 = p7.getFilesDir();
                        StringBuilder v3_4 = new StringBuilder();
                        v3_4.append(".yunke_log/");
                        v3_4.append(v8_2);
                        java.io.File v2_3 = new java.io.File(v7_1, v3_4.toString());
                        v0_3.f(v2_3);
                        return v0_3.a(v2_3, 1);
                    } else {
                        return v0_3.a(v2_0, 1);
                    }
                } else {
                    return v0_3.a(v3_0, 0);
                }
            } else {
                return v0_2;
            }
        } else {
            return v0_1;
        }
    }

    public final java.io.File e(android.content.Context p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        String v0_1 = com.yunke.base.utils.n.c;
        if (v0_1 == null) {
            String v0_3 = com.yunke.base.utils.n.c;
            if (v0_3 == null) {
                String v3_0;
                String v0_7 = com.yunke.base.utils.n.a;
                StringBuilder v1_9 = v0_7.g();
                StringBuilder v2_1 = 0;
                if (v1_9 == null) {
                    v3_0 = 0;
                } else {
                    v3_0 = new java.io.File(v1_9, ".yklive_log/probe");
                }
                if ((v3_0 == null) || (!v0_7.f(v3_0))) {
                    StringBuilder v1_1 = v0_7.b(p6);
                    if (v1_1 != null) {
                        v2_1 = new java.io.File(v1_1, "probe");
                    }
                    if ((v2_1 == null) || (!v0_7.f(v2_1))) {
                        StringBuilder v1_4 = new java.io.File(p6.getFilesDir(), ".yunke_log/probe");
                        v0_7.f(v1_4);
                        String v0_2 = v1_4.getAbsolutePath();
                        StringBuilder v2_4 = new StringBuilder();
                        v2_4.append("resolved probe root (internal): ");
                        v2_4.append(v0_2);
                        android.util.Log.i("LogDirProvider", v2_4.toString());
                        com.yunke.base.utils.n.c = v1_4;
                        return v1_4;
                    } else {
                        String v0_5 = v2_1.getAbsolutePath();
                        StringBuilder v1_6 = new StringBuilder();
                        v1_6.append("resolved probe root (legacy): ");
                        v1_6.append(v0_5);
                        android.util.Log.i("LogDirProvider", v1_6.toString());
                        com.yunke.base.utils.n.c = v2_1;
                        return v2_1;
                    }
                } else {
                    String v0_8 = v3_0.getAbsolutePath();
                    StringBuilder v1_8 = new StringBuilder();
                    v1_8.append("resolved probe root: ");
                    v1_8.append(v0_8);
                    android.util.Log.i("LogDirProvider", v1_8.toString());
                    com.yunke.base.utils.n.c = v3_0;
                    return v3_0;
                }
            } else {
                return v0_3;
            }
        } else {
            return v0_1;
        }
    }

    public final boolean f(java.io.File p8)
    {
        if ((p8.isDirectory()) || ((p8.mkdirs()) || (p8.isDirectory()))) {
            int v2_0 = android.os.Process.myPid();
            Throwable v3_0 = System.nanoTime();
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append(".write_probe_");
            v5_1.append(v2_0);
            v5_1.append("_");
            v5_1.append(v3_0);
            String v1_1 = new java.io.File(p8, v5_1.toString());
            try {
                int v2_4 = new java.io.FileOutputStream(v1_1);
                try {
                    v2_4.write(0);
                    v2_4.flush();
                } catch (Throwable v3_2) {
                    try {
                        throw v3_2;
                    } catch (Throwable v4_0) {
                        kotlin.io.b.a(v2_4, v3_2);
                        throw v4_0;
                    }
                }
                kotlin.io.b.a(v2_4, 0);
                v1_1.delete();
                return 1;
            } catch (int v2_6) {
                v1_1.delete();
                throw v2_6;
            }
        } else {
            String v1_3 = p8.getAbsolutePath();
            int v2_8 = new StringBuilder();
            v2_8.append("mkdirs failed: ");
            v2_8.append(v1_3);
            android.util.Log.w("LogDirProvider", v2_8.toString());
            return 0;
        }
    }

    public final java.io.File g()
    {
        try {
            if (kotlin.jvm.internal.Intrinsics.areEqual(android.os.Environment.getExternalStorageState(), "mounted")) {
                return android.os.Environment.getExternalStorageDirectory();
            } else {
                return 0;
            }
        } catch (String v0_0) {
            String v0_1 = v0_0.getMessage();
            String v1_1 = new StringBuilder();
            v1_1.append("public storage unavailable: ");
            v1_1.append(v0_1);
            android.util.Log.w("LogDirProvider", v1_1.toString());
            return 0;
        }
    }
}
