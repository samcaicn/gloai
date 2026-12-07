package com.yunke.base.utils;
public final class XLogTree extends timber.log.Timber$b {
    public static final com.yunke.base.utils.XLogTree$Companion Companion;
    public static final java.util.regex.Pattern f;
    public final android.content.Context b;
    public final boolean c;
    public final ThreadLocal d;
    public final java.util.List e;

    static XLogTree()
    {
        com.yunke.base.utils.XLogTree.Companion = new com.yunke.base.utils.XLogTree$Companion(0);
        java.util.regex.Pattern v0_3 = java.util.regex.Pattern.compile("(\\$\\d+)+$");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "compile(...)");
        com.yunke.base.utils.XLogTree.f = v0_3;
        return;
    }

    public XLogTree(android.content.Context p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        this.b = p4;
        this.c = p5;
        this.d = new ThreadLocal();
        this.e = kotlin.collections.o.m(new String[] {timber.log.Timber.getName(), timber.log.Timber$a.getName(), timber.log.Timber$b.getName(), timber.log.Timber$DebugTree.getName(), com.yunke.base.utils.XLogTree.getName()}));
        this.y();
        return;
    }

    public static final synthetic String u(com.yunke.base.utils.XLogTree p0)
    {
        return p0.w();
    }

    private final String v(StackTraceElement p3)
    {
        String v2_0 = p3.getClassName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "getClassName(...)");
        String v2_2 = kotlin.text.StringsKt__StringsKt.N0(v2_0, 46, 0, 2, 0);
        String v3_1 = com.yunke.base.utils.XLogTree.f.matcher(v2_2);
        if (v3_1.find()) {
            v2_2 = v3_1.replaceAll("");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "replaceAll(...)");
        }
        v2_2.length();
        return v2_2;
    }

    public void n(int p4, String p5, String p6, Throwable p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "message");
        if (p5 == null) {
            p5 = this.x();
        }
        if (p4 == 3) {
            if (p6.length() > 6400) {
                String v3_3 = p6.substring(0, 6400);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "substring(...)");
                h0.e$a.a(p5, v3_3, p7);
                String v3_5 = p6.substring(6400, p6.length());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "substring(...)");
                if (v3_5.length() > 6400) {
                    String v3_6 = v3_5.substring(0, 6400);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "substring(...)");
                    h0.e$a.a(p5, v3_6, p7);
                    return;
                } else {
                    h0.e$a.a(p5, v3_5, p7);
                    return;
                }
            } else {
                h0.e$a.a(p5, p6, p7);
                return;
            }
        } else {
            if (p4 == 4) {
                if (p6.length() > 6400) {
                    String v3_9 = p6.substring(0, 6400);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_9, "substring(...)");
                    h0.e$a.c(p5, v3_9, p7);
                    String v3_11 = p6.substring(6400, p6.length());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_11, "substring(...)");
                    if (v3_11.length() > 6400) {
                        String v3_13 = v3_11.substring(0, 6400);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_13, "substring(...)");
                        h0.e$a.c(p5, v3_13, p7);
                        return;
                    } else {
                        h0.e$a.c(p5, v3_11, p7);
                        return;
                    }
                } else {
                    h0.e$a.c(p5, p6, p7);
                    return;
                }
            } else {
                if (p4 == 5) {
                    if (p6.length() > 6400) {
                        String v3_16 = p6.substring(0, 6400);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_16, "substring(...)");
                        h0.e$a.d(p5, v3_16, p7);
                        String v3_18 = p6.substring(6400, p6.length());
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_18, "substring(...)");
                        if (v3_18.length() > 6400) {
                            String v3_19 = v3_18.substring(0, 6400);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_19, "substring(...)");
                            h0.e$a.d(p5, v3_19, p7);
                            return;
                        } else {
                            h0.e$a.d(p5, v3_18, p7);
                            return;
                        }
                    } else {
                        h0.e$a.d(p5, p6, p7);
                        return;
                    }
                } else {
                    if (p4 == 6) {
                        if (p6.length() > 6400) {
                            String v3_22 = p6.substring(0, 6400);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_22, "substring(...)");
                            h0.e$a.b(p5, v3_22, p7);
                            String v3_24 = p6.substring(6400, p6.length());
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_24, "substring(...)");
                            if (v3_24.length() > 6400) {
                                String v3_1 = v3_24.substring(0, 6400);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "substring(...)");
                                h0.e$a.b(p5, v3_1, p7);
                                return;
                            } else {
                                h0.e$a.b(p5, v3_24, p7);
                                return;
                            }
                        } else {
                            h0.e$a.b(p5, p6, p7);
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final String w()
    {
        String v2_0 = new java.text.SimpleDateFormat;
        v2_0("yyyy-MM-dd", java.util.Locale.ROOT);
        String v2_1 = v2_0.format(new java.util.Date());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "format(...)");
        return v2_1;
    }

    public final synthetic String x()
    {
        String v0_5 = ((String) this.d.get());
        if (v0_5 != null) {
            this.d.remove();
        }
        if (v0_5 != null) {
            return v0_5;
        } else {
            String v0_2 = new Throwable().getStackTrace();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "getStackTrace(...)");
            int v2 = 0;
            while (v2 < v0_2.length) {
                StackTraceElement v3 = v0_2[v2];
                if (this.e.contains(v3.getClassName())) {
                    v2++;
                } else {
                    return this.v(v3);
                }
            }
            String v6_1 = new java.util.NoSuchElementException;
            v6_1("Array contains no element matching the predicate.");
            throw v6_1;
        }
    }

    public final void y()
    {
        h0.a v0_4 = new h0.a$a().A(3).D("director").q();
        v0.a v4_5 = new v0.a$b(com.yunke.base.utils.n.a.d(this.b, this.c).getAbsolutePath()).d(new com.yunke.base.utils.XLogTree$a(this)).c(new x0.b(1728000000)).g(new i0.a()).a(new w0.d()).b();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "build(...)");
        u0.a[] v1_14 = new u0.a[1];
        v1_14[0] = v4_5;
        h0.e.b(v0_4, v1_14);
        return;
    }
}
