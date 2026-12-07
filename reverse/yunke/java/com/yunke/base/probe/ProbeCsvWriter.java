package com.yunke.base.probe;
public final class ProbeCsvWriter implements java.io.Closeable {
    public static final com.yunke.base.probe.ProbeCsvWriter$Companion g;
    public final java.io.File a;
    public final String b;
    public final Object c;
    public java.io.BufferedWriter d;
    public boolean e;
    public boolean f;

    static ProbeCsvWriter()
    {
        com.yunke.base.probe.ProbeCsvWriter.g = new com.yunke.base.probe.ProbeCsvWriter$Companion(0);
        return;
    }

    public ProbeCsvWriter(java.io.File p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "file");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "header");
        this.a = p2;
        this.b = p3;
        this.c = new Object();
        return;
    }

    public static final synthetic String h(com.yunke.base.probe.ProbeCsvWriter p0, Object p1)
    {
        return p0.H(p1);
    }

    public final java.io.BufferedWriter F()
    {
        String v0_0 = this.d;
        if (v0_0 == null) {
            String v0_11 = this.a.getParentFile();
            if ((v0_11 != null) && (!v0_11.exists())) {
                String v0_2 = this.a.getParentFile();
                if ((v0_2 == null) || (v0_2.mkdirs() != 1)) {
                    return 0;
                }
            }
            if ((this.a.exists()) && (this.a.length() != 0)) {
                String v0_9 = 0;
            } else {
                v0_9 = 1;
            }
            java.io.BufferedWriter v2_2 = new java.io.BufferedWriter(new java.io.FileWriter(this.a, 1));
            if (v0_9 != null) {
                v2_2.write(this.b);
                v2_2.newLine();
            }
            this.d = v2_2;
            return v2_2;
        } else {
            return v0_0;
        }
    }

    public final String G(String p7)
    {
        if ((kotlin.text.StringsKt__StringsKt.T(p7, 44, 0, 0, 6, 0) >= 0) || ((kotlin.text.StringsKt__StringsKt.T(p7, 34, 0, 0, 6, 0) >= 0) || (kotlin.text.StringsKt__StringsKt.T(p7, 10, 0, 0, 6, 0) >= 0))) {
            int v6_2 = kotlin.text.t.B(p7, "\"", "\"\"", 0, 4, 0);
            StringBuilder v7_2 = new StringBuilder();
            v7_2.append("\"");
            v7_2.append(v6_2);
            v7_2.append("\"");
            return v7_2.toString();
        } else {
            return p7;
        }
    }

    public final String H(Object p5)
    {
        if (p5 != null) {
            if (!(p5 instanceof Double)) {
                if (!(p5 instanceof Float)) {
                    if (!(p5 instanceof Boolean)) {
                        if (!(p5 instanceof String)) {
                            return p5.toString();
                        } else {
                            return this.G(((String) p5));
                        }
                    } else {
                        if (!((Boolean) p5).booleanValue()) {
                            return "0";
                        } else {
                            return "1";
                        }
                    }
                } else {
                    String v4_7 = String.format(java.util.Locale.US, "%.4f", java.util.Arrays.copyOf(new Object[] {p5}), 1));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "format(...)");
                    return v4_7;
                }
            } else {
                String v4_9 = String.format(java.util.Locale.US, "%.4f", java.util.Arrays.copyOf(new Object[] {p5}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_9, "format(...)");
                return v4_9;
            }
        } else {
            return "";
        }
    }

    public void close()
    {
        try {
            this.f = 1;
        } catch (Throwable v3_1) {
            throw v3_1;
        }
        kotlin.l v2_1 = this.d;
    }

    public final varargs void y(Object[] p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "values");
        try {
            if ((!this.e) && (!this.f)) {
                try {
                    String v0_7 = this.F();
                } catch (String v0_1) {
                    String v12_2 = v0_1;
                    this.e = 1;
                    String v11_2 = this.a.getName();
                    String v12_3 = v12_2.getMessage();
                    StringBuilder v2_2 = new StringBuilder();
                    v2_2.append("append failed: ");
                    v2_2.append(v11_2);
                    v2_2.append(", ");
                    v2_2.append(v12_3);
                    android.util.Log.w("ProbeCsvWriter", v2_2.toString());
                    return;
                }
                if (v0_7 != null) {
                    v0_7.write(kotlin.collections.i.O(p12, ",", 0, 0, 0, 0, new com.yunke.base.probe.ProbeCsvWriter$append$1$1(this), 30, 0));
                    v0_7.newLine();
                    v0_7.flush();
                    this = kotlin.l.a;
                    return;
                } else {
                    return;
                }
            } else {
                return;
            }
        } catch (String v0_5) {
            throw v0_5;
        }
    }
}
