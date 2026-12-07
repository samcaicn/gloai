package com.yunke.rpa.business.scripts.douyin;
public final class f {
    public static final com.yunke.rpa.business.scripts.douyin.f a;

    static f()
    {
        com.yunke.rpa.business.scripts.douyin.f.a = new com.yunke.rpa.business.scripts.douyin.f();
        return;
    }

    public f()
    {
        return;
    }

    public static String b(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        try {
            String v3_1 = com.yunke.rpa.util.By.a.c("TextView").F(p3).s(1000);
        } catch (String v3_5) {
            timber.log.Timber.a.s(v3_5);
            return 0;
        }
        if (v3_1 == null) {
            return 0;
        } else {
            String v3_2 = v3_1.parent();
            if ((v3_2 == null) || (v3_2.getChildCount() < 2)) {
                return 0;
            } else {
                String v3_3 = v3_2.getChild(0);
                if (v3_3 != null) {
                    String v3_4 = v3_3.getText();
                    if (v3_4 != null) {
                        return v3_4.toString();
                    }
                }
                return 0;
            }
        }
    }

    public static Long c(String p8)
    {
        if ((p8 != null) && (!kotlin.text.StringsKt__StringsKt.W(p8))) {
            double v5_1 = kotlin.text.StringsKt__StringsKt.T0(p8).toString();
            if (!kotlin.text.t.t(v5_1, "+", 0, 2, 0)) {
                if (!kotlin.text.t.t(v5_1, "万", 0, 2, 0)) {
                    if (!kotlin.text.t.t(v5_1, "千", 0, 2, 0)) {
                        long v0_2 = v5_1.toLowerCase(java.util.Locale.ROOT);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "toLowerCase(...)");
                        if (!kotlin.text.t.t(v0_2, "k", 0, 2, 0)) {
                            return kotlin.text.s.n(v5_1);
                        } else {
                            long v0_6 = kotlin.text.r.j(kotlin.text.v.Y0(v5_1, 1));
                            if (v0_6 == 0) {
                                return 0;
                            } else {
                                p8 = Long.valueOf(((long) (v0_6.doubleValue() * ((double) 1000))));
                                return p8;
                            }
                        }
                    } else {
                        long v0_11 = kotlin.text.r.j(kotlin.text.StringsKt__StringsKt.o0(v5_1, "千"));
                        if (v0_11 == 0) {
                            return 0;
                        } else {
                            p8 = Long.valueOf(((long) (v0_11.doubleValue() * ((double) 1000))));
                            return p8;
                        }
                    }
                } else {
                    long v0_16 = kotlin.text.r.j(kotlin.text.StringsKt__StringsKt.o0(v5_1, "万"));
                    if (v0_16 == 0) {
                        return 0;
                    } else {
                        p8 = Long.valueOf(((long) (v0_16.doubleValue() * ((double) 10000))));
                        return p8;
                    }
                }
            } else {
                p8 = kotlin.text.s.n(kotlin.text.StringsKt__StringsKt.o0(v5_1, "+"));
                return p8;
            }
        }
        return 0;
    }

    public final Object a(kotlin.coroutines.jvm.internal.ContinuationImpl p8)
    {
        Object[] v0_2;
        if (!(p8 instanceof com.yunke.rpa.business.scripts.douyin.DyHelper$captureOnlineAudience$1)) {
            v0_2 = new com.yunke.rpa.business.scripts.douyin.DyHelper$captureOnlineAudience$1(this, p8);
        } else {
            v0_2 = ((com.yunke.rpa.business.scripts.douyin.DyHelper$captureOnlineAudience$1) p8);
            String v1_3 = ((com.yunke.rpa.business.scripts.douyin.DyHelper$captureOnlineAudience$1) p8).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.douyin.DyHelper$captureOnlineAudience$1) p8).label = (v1_3 - -2147483648);
            }
        }
        Long v7_1 = v0_2.result;
        timber.log.Timber$a v8_1 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = v0_2.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(v7_1);
                Long v7_4 = com.yunke.rpa.util.ByKt.a.a("android.widget.Button").k("在线观众");
                v0_2.label = 1;
                v7_1 = v7_4.v(1000, v0_2);
                if (v7_1 == v8_1) {
                    return v8_1;
                }
            } else {
                if (v1_1 != 1) {
                    Long v7_5 = new IllegalStateException;
                    v7_5("call to \'resume\' before \'invoke\' with coroutine");
                    throw v7_5;
                } else {
                    kotlin.e.b(v7_1);
                }
            }
        } catch (Long v7_9) {
            Object[] v0_4 = new Object[0];
            timber.log.Timber.a.t(v7_9, "捕获在线观众数量时发生异常", v0_4);
            return 0;
        }
        Long v7_6 = ((com.yunke.rpa.model.UiObject) v7_1);
        if (v7_6 == null) {
            return 0;
        } else {
            Long v7_8;
            Long v7_7 = v7_6.desc();
            if (v7_7 == null) {
                v7_8 = 0;
            } else {
                v7_8 = kotlin.text.StringsKt__StringsKt.o0(v7_7, "在线观众");
            }
            return com.yunke.rpa.business.scripts.douyin.f.c(v7_8);
        }
    }
}
