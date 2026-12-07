package com.yunke.live.interaction.filter;
public final class BarrageFilterManager implements kotlinx.coroutines.m0 {
    public static final com.yunke.live.interaction.filter.BarrageFilterManager$Companion Companion = None;
    private static final int DEFAULT_DUPLICATE_QUEUE_SIZE = 10;
    private static final String TAG = "BarrageFilterManager";
    private final java.util.concurrent.ConcurrentHashMap filterStats;
    private final java.util.concurrent.ConcurrentHashMap filters;
    private final kotlinx.coroutines.m0 scope;
    private final com.yunke.live.interaction.filter.ViolationWordCollector violationWordCollector;

    static BarrageFilterManager()
    {
        com.yunke.live.interaction.filter.BarrageFilterManager.Companion = new com.yunke.live.interaction.filter.BarrageFilterManager$Companion(0);
        return;
    }

    public BarrageFilterManager()
    {
        this(0, 1, 0);
        return;
    }

    public BarrageFilterManager(kotlinx.coroutines.m0 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "scope");
        this.scope = p2;
        this.filters = new java.util.concurrent.ConcurrentHashMap();
        this.filterStats = new java.util.concurrent.ConcurrentHashMap();
        this.violationWordCollector = new com.yunke.live.interaction.filter.ViolationWordCollector();
        return;
    }

    public synthetic BarrageFilterManager(kotlinx.coroutines.m0 p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = kotlinx.coroutines.n0.a(kotlinx.coroutines.x0.a());
        }
        this(p1);
        return;
    }

    public static final synthetic java.util.concurrent.ConcurrentHashMap access$getFilterStats$p(com.yunke.live.interaction.filter.BarrageFilterManager p0)
    {
        return p0.filterStats;
    }

    public static final synthetic java.util.concurrent.ConcurrentHashMap access$getFilters$p(com.yunke.live.interaction.filter.BarrageFilterManager p0)
    {
        return p0.filters;
    }

    public static final synthetic com.yunke.live.interaction.filter.ViolationWordCollector access$getViolationWordCollector$p(com.yunke.live.interaction.filter.BarrageFilterManager p0)
    {
        return p0.violationWordCollector;
    }

    private final double format(double p2, int p4)
    {
        double v1_0 = new StringBuilder;
        v1_0();
        v1_0.append("%.");
        v1_0.append(p4);
        v1_0.append("f");
        double v1_1 = String.format(v1_0.toString(), java.util.Arrays.copyOf(new Object[] {Double.valueOf(p2)}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "format(...)");
        return Double.parseDouble(v1_1);
    }

    private final String generateLiveTaskId(com.yunke.api.live.model.LiveInfo p4)
    {
        String v3_2 = p4.getTaskInfo().getTaskId();
        long v0 = System.currentTimeMillis();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append(v3_2);
        v2_1.append("_");
        v2_1.append(v0);
        return v2_1.toString();
    }

    private final kotlin.Pair getFilterParamsByStrength(com.yunke.live.interaction.FilterStrength p3)
    {
        kotlin.NoWhenBranchMatchedException v2_6 = com.yunke.live.interaction.filter.BarrageFilterManager$a.a[p3.ordinal()];
        if (v2_6 == 1) {
            return kotlin.f.a(Long.valueOf(45000), Integer.valueOf(8));
        } else {
            if (v2_6 == 2) {
                return kotlin.f.a(Long.valueOf(30000), Integer.valueOf(5));
            } else {
                if (v2_6 != 3) {
                    kotlin.NoWhenBranchMatchedException v2_5 = new kotlin.NoWhenBranchMatchedException;
                    v2_5();
                    throw v2_5;
                } else {
                    return kotlin.f.a(Long.valueOf(10000), Integer.valueOf(3));
                }
            }
        }
    }

    private final void updateStatistics(String p3, com.yunke.rpa.model.db.BarrageEntity p4)
    {
        if (p3 != null) {
            java.util.Set v2_4 = ((com.yunke.live.interaction.filter.a) this.filterStats.get(p3));
            if (v2_4 != null) {
                v2_4.e((v2_4.a() + 1));
                v2_4.d(System.currentTimeMillis());
                java.util.Set v2_2 = v2_4.c();
                String v3_1 = p4.getNickname();
                if (v3_1 == null) {
                    v3_1 = p4.getUid();
                    if (v3_1 == null) {
                        v3_1 = "unknown";
                    }
                }
                v2_2.add(v3_1);
            }
        }
        return;
    }

    public final void cleanupAfterLive(com.yunke.api.live.model.LiveInfo p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "liveInfo");
        String v7_1 = p7.getLiveTaskId();
        if (v7_1 != null) {
            kotlinx.coroutines.g.b(this.scope, 0, 0, new com.yunke.live.interaction.filter.BarrageFilterManager$cleanupAfterLive$1(this, v7_1, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void clearAll()
    {
        Object[] v0_4 = this.filters.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "<get-values>(...)");
        Object[] v0_7 = v0_4.iterator();
        while (v0_7.hasNext()) {
            ((com.yunke.live.interaction.filter.BarragePreFilter) v0_7.next()).b();
        }
        this.filters.clear();
        this.filterStats.clear();
        this.violationWordCollector.d();
        Object[] v0_6 = new Object[0];
        timber.log.Timber.a.v("BarrageFilterManager").a("清理所有过滤器资源", v0_6);
        return;
    }

    public final void clearFilter(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveTaskId");
        timber.log.Timber$b v2_4 = ((com.yunke.live.interaction.filter.BarragePreFilter) this.filters.get(p3));
        if (v2_4 != null) {
            v2_4.b();
        }
        timber.log.Timber$b v2_1 = timber.log.Timber.a.v("BarrageFilterManager");
        Object[] v0_2 = new StringBuilder();
        v0_2.append("手动清理过滤器: ");
        v0_2.append(p3);
        Object[] v0_4 = new Object[0];
        v2_1.a(v0_2.toString(), v0_4);
        return;
    }

    public final boolean filterBarrage(com.yunke.api.live.model.LiveInfo p5, com.yunke.rpa.model.db.BarrageEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "barrage");
        com.yunke.live.interaction.LiveContentType v0_3 = this.getOrCreateFilter(p5);
        boolean v1 = v0_3.e(p6);
        if (!v1) {
            this.violationWordCollector.f(p6.getMsg(), v0_3.c());
            this.updateStatistics(p5.getLiveTaskId(), p6);
        }
        return v1;
    }

    public final java.util.Map getAllStatisticsSummary()
    {
        kotlin.Pair v0_1 = this.filters.size();
        kotlin.Pair v1_7 = this.filterStats.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "<get-values>(...)");
        kotlin.Pair v1_8 = v1_7.iterator();
        String v3_0 = 0;
        double v4_0 = 0;
        while (v1_8.hasNext()) {
            v4_0 += ((com.yunke.live.interaction.filter.a) v1_8.next()).a();
        }
        kotlin.Pair v1_1 = this.filterStats.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "<get-values>(...)");
        kotlin.Pair v1_2 = v1_1.iterator();
        while (v1_2.hasNext()) {
            v3_0 += ((com.yunke.live.interaction.filter.a) v1_2.next()).b();
        }
        String v3_2;
        kotlin.Pair v0_3 = kotlin.f.a("activeFilters", Integer.valueOf(v0_1));
        kotlin.Pair v1_6 = kotlin.f.a("totalBlocked", Integer.valueOf(v4_0));
        kotlin.Pair v2_3 = kotlin.f.a("totalPassed", Integer.valueOf(v3_0));
        String v3_1 = (v3_0 + v4_0);
        if (v3_1 <= null) {
            v3_2 = 0;
        } else {
            v3_2 = this.format(((((double) v4_0) / ((double) v3_1)) * ((double) 100)), 2);
        }
        return kotlin.collections.e0.j(new kotlin.Pair[] {v0_3, v1_6, v2_3, kotlin.f.a("blockRate", Double.valueOf(v3_2))}));
    }

    public kotlin.coroutines.CoroutineContext getCoroutineContext()
    {
        return this.scope.getCoroutineContext();
    }

    public final com.yunke.live.interaction.filter.BarragePreFilter getOrCreateFilter(com.yunke.api.live.model.LiveInfo p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "liveInfo");
        java.util.concurrent.ConcurrentHashMap v0_1 = p14.getLiveTaskId();
        if (v0_1 == null) {
            v0_1 = this.generateLiveTaskId(p14);
        }
        String v2 = v0_1;
        java.util.concurrent.ConcurrentHashMap v0_2 = this.filters;
        com.yunke.live.interaction.filter.BarragePreFilter v1_0 = v0_2.get(v2);
        if (v1_0 == null) {
            com.yunke.live.interaction.filter.BarragePreFilter v1_1 = com.yunke.live.interaction.c.a;
            com.yunke.live.interaction.LiveContentType v3_0 = v1_1.a(p14);
            com.yunke.live.interaction.filter.BarragePreFilter v14_2 = timber.log.Timber.a.v("BarrageFilterManager");
            long v4_2 = new StringBuilder();
            v4_2.append("创建过滤器 - 直播任务ID: ");
            v4_2.append(v2);
            v4_2.append(", 内容类型: ");
            v4_2.append(v3_0);
            Object[] v5_3 = new Object[0];
            v14_2.a(v4_2.toString(), v5_3);
            com.yunke.live.interaction.filter.BarragePreFilter v14_4 = this.getFilterParamsByStrength(v1_1.b(v3_0));
            long v8_0 = v3_0;
            com.yunke.live.interaction.filter.BarragePreFilter v14_7 = new com.yunke.live.interaction.filter.BarragePreFilter(((Number) v14_4.component1()).longValue(), ((Number) v14_4.component2()).intValue(), 10, v8_0);
            this.filterStats.put(v2, new com.yunke.live.interaction.filter.a(v2, v8_0, System.currentTimeMillis(), 0, 0, 0, 0, 120, 0));
            v1_0 = v0_2.putIfAbsent(v2, v14_7);
            if (v1_0 == null) {
                v1_0 = v14_7;
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "getOrPut(...)");
        return ((com.yunke.live.interaction.filter.BarragePreFilter) v1_0);
    }

    public final com.yunke.live.interaction.filter.a getStatistics(String p1)
    {
        if (p1 != null) {
            return ((com.yunke.live.interaction.filter.a) this.filterStats.get(p1));
        } else {
            return 0;
        }
    }

    public final void updateForbiddenWords(String p3, java.util.Set p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "newWords");
        timber.log.Timber$b v2_3 = timber.log.Timber.a.v("BarrageFilterManager");
        Object[] v4_3 = p4.size();
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("更新违规词库 - 任务ID: ");
        v0_1.append(p3);
        v0_1.append(", 新词数量: ");
        v0_1.append(v4_3);
        Object[] v4_2 = new Object[0];
        v2_3.a(v0_1.toString(), v4_2);
        return;
    }
}
