package com.yunke.util;
public final class FunctionalFrequencyUtil {
    public static final com.yunke.util.FunctionalFrequencyUtil a;

    static FunctionalFrequencyUtil()
    {
        com.yunke.util.FunctionalFrequencyUtil.a = new com.yunke.util.FunctionalFrequencyUtil();
        return;
    }

    private FunctionalFrequencyUtil()
    {
        return;
    }

    private final int q(android.content.Context p21, String p22, com.yunke.repository.entity.FunctionalFrequencyType p23, kotlin.jvm.functions.Function1 p24, kotlin.jvm.functions.Function1 p25)
    {
        int v1_2 = com.yunke.repository.db.AppDB.Companion.get(p21);
        com.yunke.repository.db.table.FunctionalFrequencyModel v2_0 = v1_2.getFunctionalFrequencyDao().getModel(com.yunke.repository.entity.FunctionalFrequencyType.WXZ_FUNCTIONAL.name());
        if (v2_0 != null) {
            if (!android.text.TextUtils.isEmpty(p22)) {
                com.yunke.repository.db.table.DailyExecutionFrequencyModel v4_2 = v1_2.getDailyExecutionFrequencyDao().getDailyExecutionFrequencyByType(p23.name(), p22);
                kotlin.Unit v5_1 = 0;
                if (v4_2 != null) {
                    if (v4_2.getLastDayTime() != null) {
                        com.yunke.repository.db.table.DailyExecutionFrequencyModel v6_1 = v4_2.getLastDayTime();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_1);
                        if (v4_2.isToday(v6_1)) {
                            if (((Number) p24.invoke(v2_0)).intValue() <= 0) {
                                v5_1 = kotlin.Unit.INSTANCE;
                                if (v5_1 != null) {
                                    return 0;
                                } else {
                                    int v1_3 = v1_2.getDailyExecutionFrequencyDao();
                                    com.yunke.repository.db.table.DailyExecutionFrequencyModel v6_4 = new com.yunke.repository.db.table.DailyExecutionFrequencyModel(p22, p23.name(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 2044, 0);
                                    v6_4.setLastDayTime(new java.util.Date());
                                    v6_4.setUpdateTime(new java.util.Date());
                                    v1_3.insert(v6_4);
                                    return ((Number) p24.invoke(v2_0)).intValue();
                                }
                            } else {
                                return kotlin.ranges.RangesKt.coerceAtLeast((((Number) p24.invoke(v2_0)).intValue() - ((Number) p25.invoke(v4_2)).intValue()), 0);
                            }
                        }
                    }
                    v4_2.setLastDayTime(new java.util.Date());
                    v4_2.setUpdateTime(new java.util.Date());
                    v4_2.setLastHourTime(0);
                    v4_2.setLastBatchTime(0);
                    v4_2.setDayCount(0);
                    v4_2.setHourCount(0);
                    v4_2.setBatchCount(0);
                    v4_2.setSearchHourCount(0);
                    v1_2.getDailyExecutionFrequencyDao().insert(v4_2);
                    return ((Number) p24.invoke(v2_0)).intValue();
                }
            } else {
                return ((Number) p24.invoke(v2_0)).intValue();
            }
        } else {
            return 0;
        }
    }

    public static synthetic int s(com.yunke.util.FunctionalFrequencyUtil p7, android.content.Context p8, String p9, com.yunke.repository.entity.FunctionalFrequencyType p10, kotlin.jvm.functions.Function1 p11, kotlin.jvm.functions.Function1 p12, kotlin.jvm.functions.Function1 p13, int p14, Object p15)
    {
        if ((p14 & 16) != 0) {
            p12 = com.yunke.util.FunctionalFrequencyUtil$a0.a;
        }
        return p7.r(p8, p9, p10, p11, p12, p13);
    }

    private final com.yunke.repository.db.table.DailyExecutionFrequencyModel x(com.yunke.repository.db.table.DailyExecutionFrequencyModel p2)
    {
        p2.setLastDayTime(new java.util.Date());
        p2.setUpdateTime(new java.util.Date());
        p2.setLastHourTime(0);
        p2.setLastBatchTime(0);
        p2.setDayCount(0);
        p2.setHourCount(0);
        p2.setBatchCount(0);
        p2.setSearchHourCount(0);
        p2.setSearchBatchCount(0);
        return p2;
    }

    private final com.yunke.repository.db.table.DailyExecutionFrequencyModel y(com.yunke.repository.db.table.DailyExecutionFrequencyModel p2)
    {
        p2.setLastDayTime(new java.util.Date());
        p2.setLastHourTime(new java.util.Date());
        p2.setHourCount(0);
        p2.setSearchHourCount(0);
        return p2;
    }

    public final void A(android.content.Context p2, com.yunke.repository.entity.FunctionalFrequencyType p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "frequencyType");
        com.yunke.repository.db.AppDB.Companion.get(p2).getDailyExecutionFrequencyDao().restAddSearchBatchCount(p3.name());
        return;
    }

    public final void a(android.content.Context p2, String p3, com.yunke.repository.entity.FunctionalFrequencyType p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "wechatId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "frequencyType");
        this.c(p2, p3, p4, com.yunke.util.FunctionalFrequencyUtil$a.a);
        return;
    }

    public final void b(android.content.Context p2, String p3, com.yunke.repository.entity.FunctionalFrequencyType p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "wechatId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "frequencyType");
        this.c(p2, p3, p4, com.yunke.util.FunctionalFrequencyUtil$b.a);
        return;
    }

    public final void c(android.content.Context p17, String p18, com.yunke.repository.entity.FunctionalFrequencyType p19, kotlin.jvm.functions.Function1 p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "wechatId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "frequencyType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "updateFields");
        com.yunke.repository.db.dao.DailyExecutionFrequencyDao v15 = com.yunke.repository.db.AppDB.Companion.get(p17).getDailyExecutionFrequencyDao();
        com.yunke.repository.db.table.DailyExecutionFrequencyModel v0_3 = v15.getDailyExecutionFrequencyByType(p19.name(), p18);
        if (v0_3 == null) {
            com.yunke.repository.db.table.DailyExecutionFrequencyModel v0_5 = new com.yunke.repository.db.table.DailyExecutionFrequencyModel(p18, p19.name(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 2044, 0);
            v0_5.setLastDayTime(new java.util.Date());
            v0_5.setUpdateTime(new java.util.Date());
            p20.invoke(v0_5);
            v15.insert(v0_5);
            return;
        } else {
            p20.invoke(v0_3);
            v15.insert(v0_3);
            return;
        }
    }

    public final void d(android.content.Context p2, String p3, com.yunke.repository.entity.FunctionalFrequencyType p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "wechatId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "frequencyType");
        this.c(p2, p3, p4, com.yunke.util.FunctionalFrequencyUtil$c.a);
        return;
    }

    public final void e(android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "wechatId");
        this.c(p3, p4, com.yunke.repository.entity.FunctionalFrequencyType.ADD_FRIEND, com.yunke.util.FunctionalFrequencyUtil$d.a);
        return;
    }

    public final int f(android.content.Context p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "wechatId");
        return this.q(p8, p9, com.yunke.repository.entity.FunctionalFrequencyType.ADD_FRIEND, com.yunke.util.FunctionalFrequencyUtil$e.a, com.yunke.util.FunctionalFrequencyUtil$f.a);
    }

    public final int g(android.content.Context p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "wechatId");
        return this.q(p8, p9, com.yunke.repository.entity.FunctionalFrequencyType.ADD_FRIEND, com.yunke.util.FunctionalFrequencyUtil$g.a, com.yunke.util.FunctionalFrequencyUtil$h.a);
    }

    public final int h(android.content.Context p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "wechatId");
        return this.q(p8, p9, com.yunke.repository.entity.FunctionalFrequencyType.ADD_FRIEND, com.yunke.util.FunctionalFrequencyUtil$i.a, com.yunke.util.FunctionalFrequencyUtil$j.a);
    }

    public final int i(android.content.Context p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "wechatId");
        return this.q(p8, p9, com.yunke.repository.entity.FunctionalFrequencyType.ADD_FRIEND, com.yunke.util.FunctionalFrequencyUtil$k.a, com.yunke.util.FunctionalFrequencyUtil$l.a);
    }

    public final int j(android.content.Context p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "wechatId");
        return com.yunke.util.FunctionalFrequencyUtil.s(this, p11, p12, com.yunke.repository.entity.FunctionalFrequencyType.ADD_FRIEND, com.yunke.util.FunctionalFrequencyUtil$m.a, 0, com.yunke.util.FunctionalFrequencyUtil$n.a, 16, 0);
    }

    public final int k(android.content.Context p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "wechatId");
        return this.q(p8, p9, com.yunke.repository.entity.FunctionalFrequencyType.ADD_FRIEND, com.yunke.util.FunctionalFrequencyUtil$o.a, com.yunke.util.FunctionalFrequencyUtil$p.a);
    }

    public final int l(android.content.Context p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "wechatId");
        return com.yunke.util.FunctionalFrequencyUtil.s(this, p11, p12, com.yunke.repository.entity.FunctionalFrequencyType.ASS_FRIEND, com.yunke.util.FunctionalFrequencyUtil$q.a, 0, com.yunke.util.FunctionalFrequencyUtil$r.a, 16, 0);
    }

    public final int m(android.content.Context p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "wechatId");
        return this.q(p8, p9, com.yunke.repository.entity.FunctionalFrequencyType.ASS_FRIEND, com.yunke.util.FunctionalFrequencyUtil$s.a, com.yunke.util.FunctionalFrequencyUtil$t.a);
    }

    public final int n(android.content.Context p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "wechatId");
        return com.yunke.util.FunctionalFrequencyUtil.s(this, p11, p12, com.yunke.repository.entity.FunctionalFrequencyType.ASS_FRIEND, com.yunke.util.FunctionalFrequencyUtil$u.a, 0, com.yunke.util.FunctionalFrequencyUtil$v.a, 16, 0);
    }

    public final int o(android.content.Context p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "wechatId");
        return this.q(p8, p9, com.yunke.repository.entity.FunctionalFrequencyType.AUTO_VERIFY, com.yunke.util.FunctionalFrequencyUtil$w.a, com.yunke.util.FunctionalFrequencyUtil$x.a);
    }

    public final int p(android.content.Context p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "wechatId");
        return this.q(p8, p9, com.yunke.repository.entity.FunctionalFrequencyType.BATCH_MSG, com.yunke.util.FunctionalFrequencyUtil$y.a, com.yunke.util.FunctionalFrequencyUtil$z.a);
    }

    public final int r(android.content.Context p18, String p19, com.yunke.repository.entity.FunctionalFrequencyType p20, kotlin.jvm.functions.Function1 p21, kotlin.jvm.functions.Function1 p22, kotlin.jvm.functions.Function1 p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "wechatId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "frequencyType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "getMaxHourCount");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "getHourInterval");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "executionHourModel");
        if (!android.text.TextUtils.isEmpty(p19)) {
            int v0_14 = com.yunke.repository.db.AppDB.Companion.get(p18);
            com.yunke.repository.db.table.FunctionalFrequencyModel v15 = v0_14.getFunctionalFrequencyDao().getModel(com.yunke.repository.entity.FunctionalFrequencyType.WXZ_FUNCTIONAL.name());
            if (v15 != null) {
                int v4_7 = v0_14.getDailyExecutionFrequencyDao().getDailyExecutionFrequencyByType(p20.name(), p19);
                if (v4_7 == 0) {
                    v0_14.getDailyExecutionFrequencyDao().insert(this.x(new com.yunke.repository.db.table.DailyExecutionFrequencyModel(p19, p20.name(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 2044, 0)));
                    return ((Number) p21.invoke(v15)).intValue();
                } else {
                    int v1_18 = ((Number) p22.invoke(v15)).longValue();
                    if (v4_7.getLastDayTime() != null) {
                        java.util.Date v5_4 = v4_7.getLastDayTime();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_4);
                        if (v4_7.isToday(v5_4)) {
                            if ((v4_7.getLastHourTime() != null) && (!v4_7.isIntervalGreaterThan(v4_7.getLastHourTime(), v1_18))) {
                                com.yunke.util.j.d("当前一切正常，返回剩余次数");
                                return (((Number) p21.invoke(v15)).intValue() - ((Number) p23.invoke(v4_7)).intValue());
                            } else {
                                com.yunke.util.j.d("超过间隔时间，重置，返回最大数量");
                                v0_14.getDailyExecutionFrequencyDao().insert(com.yunke.util.FunctionalFrequencyUtil.a.y(v4_7));
                                return ((Number) p21.invoke(v15)).intValue();
                            }
                        }
                    }
                    com.yunke.util.j.d("超过每天时间，重置，返回最大数量");
                    v0_14.getDailyExecutionFrequencyDao().insert(com.yunke.util.FunctionalFrequencyUtil.a.x(v4_7));
                    return ((Number) p21.invoke(v15)).intValue();
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final com.yunke.repository.db.table.FunctionalFrequencyModel t(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        return com.yunke.repository.db.AppDB.Companion.get(p2).getFunctionalFrequencyDao().getModel(com.yunke.repository.entity.FunctionalFrequencyType.WXZ_FUNCTIONAL.name());
    }

    public final int u(android.content.Context p2, kotlin.jvm.functions.Function1 p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "getCount");
        return ((Number) p3.invoke(com.yunke.repository.db.AppDB.Companion.get(p2).getFunctionalFrequencyDao().getModel(com.yunke.repository.entity.FunctionalFrequencyType.WXZ_FUNCTIONAL.name()))).intValue();
    }

    public final int v(android.content.Context p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "wechatId");
        return com.yunke.util.FunctionalFrequencyUtil.s(this, p11, p12, com.yunke.repository.entity.FunctionalFrequencyType.BATCH_MSG, com.yunke.util.FunctionalFrequencyUtil$b0.a, 0, com.yunke.util.FunctionalFrequencyUtil$c0.a, 16, 0);
    }

    public final int w(android.content.Context p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "wechatId");
        return this.q(p8, p9, com.yunke.repository.entity.FunctionalFrequencyType.SNS_LIKE, com.yunke.util.FunctionalFrequencyUtil$d0.a, com.yunke.util.FunctionalFrequencyUtil$e0.a);
    }

    public final void z(android.content.Context p2, com.yunke.repository.entity.FunctionalFrequencyType p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "frequencyType");
        com.yunke.repository.db.AppDB.Companion.get(p2).getDailyExecutionFrequencyDao().restAddBatchCount(p3.name());
        return;
    }
}
