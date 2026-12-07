package com.yunke.base.probe;
public final class j {
    public static final com.yunke.base.probe.j a;

    static j()
    {
        com.yunke.base.probe.j.a = new com.yunke.base.probe.j();
        return;
    }

    private j()
    {
        return;
    }

    public final long a(java.io.File p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "dir");
        long v0 = 0;
        if (p5.exists()) {
            java.util.Iterator v4_3 = kotlin.io.h.g(p5).iterator();
            while (v4_3.hasNext()) {
                java.io.File v5_3 = ((java.io.File) v4_3.next());
                if (v5_3.isFile()) {
                    v0 += v5_3.length();
                }
            }
            return v0;
        } else {
            return 0;
        }
    }

    public final java.io.File b(android.content.Context p5, String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "sessionId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "sessionJson");
        if (this.c(p5)) {
            String v6_1 = this.f(p5, p6);
            if ((v6_1.isDirectory()) || ((v6_1.mkdirs()) || (v6_1.isDirectory()))) {
                boolean v2_4 = new java.io.File(v6_1, "session.json");
                if (!v2_4.exists()) {
                    this.i(v2_4, p7);
                }
                this.h(this.e(p5));
                return v6_1;
            } else {
                String v4_1 = v6_1.getAbsolutePath();
                StringBuilder v5_3 = new StringBuilder();
                v5_3.append("mkdirs failed: ");
                v5_3.append(v4_1);
                android.util.Log.w("ProbeStorage", v5_3.toString());
                return 0;
            }
        } else {
            android.util.Log.w("ProbeStorage", "skip session, free space below 536870912");
            return 0;
        }
    }

    public final boolean c(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        try {
            if (new android.os.StatFs(this.e(p4).getAbsolutePath()).getAvailableBytes() < 536870912) {
                return 0;
            } else {
                return 1;
            }
        } catch (Throwable) {
            return 1;
        }
    }

    public final String d(char p5)
    {
        String v4_0 = new java.text.SimpleDateFormat;
        v4_0("yyyyMMdd_HHmmss", java.util.Locale.US);
        String v4_3 = v4_0.format(new java.util.Date());
        int v0_1 = (android.os.Process.myPid() % 1000);
        String v1_4 = Integer.toString(new java.util.Random().nextInt(65536), kotlin.text.a.a(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "toString(...)");
        String v1_5 = kotlin.text.StringsKt__StringsKt.g0(v1_4, 4, 48);
        StringBuilder v2_6 = new StringBuilder();
        v2_6.append(v4_3);
        v2_6.append("_");
        v2_6.append(p5);
        v2_6.append(v0_1);
        v2_6.append("_");
        v2_6.append(v1_5);
        return v2_6.toString();
    }

    public final java.io.File e(android.content.Context p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        return com.yunke.base.utils.n.a.e(p1);
    }

    public final java.io.File f(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "sessionId");
        return new java.io.File(this.g(p2), p3);
    }

    public final java.io.File g(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        return new java.io.File(this.e(p2), "sessions");
    }

    public final void h(java.io.File p2)
    {
        try {
            this = new java.io.File;
            this(p2, ".nomedia");
        } catch (Throwable) {
            return;
        }
        if (this.exists()) {
            return;
        } else {
            this.createNewFile();
            return;
        }
    }

    public final boolean i(java.io.File p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "file");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "json");
        Throwable v0_4 = p5.getParentFile();
        if ((v0_4 == null) || ((v0_4.isDirectory()) || ((v0_4.mkdirs()) || (v0_4.isDirectory())))) {
            boolean v1_1 = p5.getParentFile();
            String v2_0 = p5.getName();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append(v2_0);
            v3_1.append(".tmp");
            Throwable v0_2 = new java.io.File(v1_1, v3_1.toString());
            boolean v1_3 = new java.io.FileOutputStream(v0_2);
            try {
                boolean v6_1 = p6.getBytes(kotlin.text.c.b);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "getBytes(...)");
                v1_3.write(v6_1);
                v1_3.flush();
                v1_3.getFD().sync();
            } catch (boolean v6_4) {
                try {
                    throw v6_4;
                } catch (Throwable v0_3) {
                    kotlin.io.b.a(v1_3, v6_4);
                    throw v0_3;
                }
            }
            kotlin.io.b.a(v1_3, 0);
            if (!v0_2.renameTo(p5)) {
                p5.delete();
                if (!v0_2.renameTo(p5)) {
                    v0_2.delete();
                    return 0;
                }
            }
            return 1;
        } else {
            return 0;
        }
    }
}
