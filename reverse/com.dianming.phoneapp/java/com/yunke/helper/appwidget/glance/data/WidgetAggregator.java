package com.yunke.helper.appwidget.glance.data;
public final class WidgetAggregator {
    public static final int $stable = 0;
    public static final com.yunke.helper.appwidget.glance.data.WidgetAggregator INSTANCE = None;
    private static final int MATERIAL_MAX_COUNT = 3;
    private static final int QUICK_TOOL_COUNT = 6;
    private static final String SESSION_WORKER_TAG = "androidx.glance.session.SessionWorker";
    private static final String TAG = "GlanceWidgetAggregator";
    private static final int TODO_MAX_COUNT = 3;
    private static final int TODO_PAGE_SIZE = 10;
    private static volatile boolean hostingBusy;

    static WidgetAggregator()
    {
        com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE = new com.yunke.helper.appwidget.glance.data.WidgetAggregator();
        com.yunke.helper.appwidget.glance.data.WidgetAggregator.$stable = 8;
        return;
    }

    private WidgetAggregator()
    {
        return;
    }

    public static final synthetic Object access$fetchMaterialChanges(com.yunke.helper.appwidget.glance.data.WidgetAggregator p0, kotlin.coroutines.Continuation p1)
    {
        return p0.fetchMaterialChanges(p1);
    }

    private final String deadlineText(com.yunke.common.net.entity.TaskStatItemEntity p2)
    {
        String v2_1 = p2.getEndTime();
        if (v2_1 == null) {
            v2_1 = "";
        }
        if (v2_1.length() == 0) {
            v2_1 = com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE.todayAt(18);
        }
        String v2_2 = this.formatTaskTime(v2_1);
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append(v2_2);
        v0_1.append(" 截止");
        return v0_1.toString();
    }

    private final Object fetchMaterialChanges(kotlin.coroutines.Continuation p15)
    {
        java.util.ArrayList v0_2;
        if (!(p15 instanceof com.yunke.helper.appwidget.glance.data.WidgetAggregator$fetchMaterialChanges$1)) {
            v0_2 = new com.yunke.helper.appwidget.glance.data.WidgetAggregator$fetchMaterialChanges$1(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$fetchMaterialChanges$1) p15);
            com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot v1_2 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$fetchMaterialChanges$1) p15).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$fetchMaterialChanges$1) p15).label = (v1_2 - -2147483648);
            }
        }
        int v15_1 = v0_2.result;
        com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.appwidget.glance.data.WidgetMaterialTag v2_0 = v0_2.label;
        com.yunke.helper.appwidget.glance.data.WidgetMaterialItem v3_0 = 0;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            int v15_2 = com.yunke.common.net.d.witchNewWxz();
            String v5_1 = new com.yunke.common.net.request.phrasery.ListBody(0, 0, 0, 0, 0, 0, 63, 0);
            v5_1.setPageNum(1);
            v5_1.setPageSize(3);
            v5_1.setPage(1);
            v5_1.setGroupId(0);
            int v15_3 = v15_2.R0(v5_1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_3, "witchNewWxz()\n          …     },\n                )");
            v0_2.label = 1;
            v15_1 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v15_3, v0_2);
            if (v15_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v15_1);
            }
        }
        int v15_8 = ((com.yunke.entity.YunkePageListCountEntity) ((com.yunke.entity.YunkeDataEntity) v15_1).getData());
        if (v15_8 != 0) {
            v3_0 = v15_8.getPageList();
        }
        if (v3_0 == null) {
            v3_0 = kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.ArrayList v0_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v3_0, 10));
        com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot v1_5 = v3_0.iterator();
        while (v1_5.hasNext()) {
            com.yunke.helper.appwidget.glance.data.WidgetMaterialTag v2_8;
            com.yunke.helper.appwidget.glance.data.WidgetMaterialTag v2_6 = ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) v1_5.next());
            String v5_2 = v2_6.getMaterialTitle();
            com.yunke.helper.appwidget.glance.data.WidgetMaterialTag v2_7 = v2_6.isUpdated();
            if ((v2_7 == null) || (v2_7.intValue() != 1)) {
                if ((v2_7 == null) || (v2_7.intValue() != 0)) {
                    v2_8 = com.yunke.helper.appwidget.glance.data.WidgetMaterialTag.NONE;
                } else {
                    v2_8 = com.yunke.helper.appwidget.glance.data.WidgetMaterialTag.NEW;
                }
            } else {
                v2_8 = com.yunke.helper.appwidget.glance.data.WidgetMaterialTag.UPDATED;
            }
            v0_5.add(new com.yunke.helper.appwidget.glance.data.WidgetMaterialItem(v5_2, v2_8));
        }
        int v15_9;
        if (v15_8 == 0) {
            v15_9 = 0;
        } else {
            v15_9 = v15_8.getCount();
        }
        return new com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot(v0_5, v15_9);
    }

    private final String formatTaskTime(String p6)
    {
        String v2_0 = "";
        if (p6.length() >= 16) {
            boolean v0_3;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(kotlin.text.StringsKt.substringBefore$default(p6, 84, 0, 2, 0), java.time.LocalDate.now().toString())) {
                v0_3 = "M月d日HH:mm";
                Object v6_1 = new java.text.SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss", java.util.Locale.getDefault()).parse(p6);
                if (v6_1 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "SimpleDateFormat(\"yyyy-M….parse(time) ?: return \"\"");
                    Object v6_3 = kotlin.Result.constructor-impl(new java.text.SimpleDateFormat(v0_3, java.util.Locale.getDefault()).format(v6_1));
                } else {
                    return "";
                }
            } else {
                v0_3 = "今天HH:mm";
            }
            if (!kotlin.Result.isFailure-impl(v6_3)) {
                v2_0 = v6_3;
            }
            return ((String) v2_0);
        } else {
            return "";
        }
    }

    private final java.util.List mergeInterleaved(java.util.List p10, java.util.List p11)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList(3);
        if (!p10.isEmpty()) {
            v0_1.add(kotlin.TuplesKt.to(p10.get(0), Boolean.TRUE));
        }
        if (!p11.isEmpty()) {
            v0_1.add(kotlin.TuplesKt.to(p11.get(0), Boolean.FALSE));
        }
        int v4_1 = 1;
        int v5 = 1;
        int v6 = 1;
        while (v0_1.size() < 3) {
            if ((v4_1 == 0) || (v5 >= p10.size())) {
                if ((v4_1 != 0) || (v6 >= p11.size())) {
                    if (v5 >= p10.size()) {
                        if (v6 >= p11.size()) {
                            int v7_5 = 0;
                            if (v7_5 == 0) {
                                break;
                            }
                            v4_1 ^= 1;
                        } else {
                            v0_1.add(kotlin.TuplesKt.to(p11.get(v6), Boolean.FALSE));
                        }
                    } else {
                        v0_1.add(kotlin.TuplesKt.to(p10.get(v5), Boolean.TRUE));
                        v5++;
                        v7_5 = 1;
                    }
                } else {
                    v0_1.add(kotlin.TuplesKt.to(p11.get(v6), Boolean.FALSE));
                }
                v6++;
            } else {
                v0_1.add(kotlin.TuplesKt.to(p10.get(v5), Boolean.TRUE));
            }
        }
        return v0_1;
    }

    public static synthetic Object refreshHostingStandalone$default(com.yunke.helper.appwidget.glance.data.WidgetAggregator p0, android.content.Context p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.refreshHostingStandalone(p1, p2, p3);
    }

    private final String todayAt(int p4)
    {
        String v4_4 = new java.text.SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss", java.util.Locale.getDefault()).format(java.util.Date.from(java.time.LocalDate.now().atTime(java.time.LocalTime.of(p4, 0)).atZone(java.time.ZoneId.systemDefault()).toInstant()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "SimpleDateFormat(\"yyyy-M…mDefault()).toInstant()))");
        return v4_4;
    }

    public final boolean getHostingBusy()
    {
        return com.yunke.helper.appwidget.glance.data.WidgetAggregator.hostingBusy;
    }

    public final Object refreshAll(kotlin.coroutines.Continuation p8)
    {
        long v0_2;
        if (!(p8 instanceof com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshAll$1)) {
            v0_2 = new com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshAll$1(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshAll$1) p8);
            Object v1_2 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshAll$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshAll$1) p8).label = (v1_2 - -2147483648);
            }
        }
        long v0_3;
        Object v8_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            if (com.yunke.helper.appwidget.glance.WidgetGate.INSTANCE.isWidgetEnabled()) {
                if (com.yunke.login.m1.b() != null) {
                    long v5 = com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE.nextGeneration();
                    Object v8_7 = new StringBuilder();
                    v8_7.append("refreshAll start gen=");
                    v8_7.append(v5);
                    com.yunke.util.j.a("GlanceWidgetAggregator", v8_7.toString());
                    Object v8_10 = new com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshAll$2(v5, 0);
                    v0_2.J$0 = v5;
                    v0_2.label = 1;
                    if (kotlinx.coroutines.CoroutineScopeKt.coroutineScope(v8_10, v0_2) != v1_1) {
                        v0_3 = v5;
                    } else {
                        return v1_1;
                    }
                } else {
                    com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE.clearAll();
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_3 = v0_2.J$0;
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        Object v8_18 = new StringBuilder();
        v8_18.append("refreshAll done gen=");
        v8_18.append(v0_3);
        com.yunke.util.j.a("GlanceWidgetAggregator", v8_18.toString());
        return kotlin.Unit.INSTANCE;
    }

    public final Object refreshHost(long p19, kotlin.coroutines.Continuation p21)
    {
        String v2_1;
        if (!(p21 instanceof com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshHost$1)) {
            v2_1 = new com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshHost$1(this, p21);
        } else {
            v2_1 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshHost$1) p21);
            String v3_3 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshHost$1) p21).label;
            if ((v3_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshHost$1) p21).label = (v3_3 - -2147483648);
            }
        }
        String v3_4;
        kotlin.jvm.internal.Ref$IntRef v11_1;
        kotlin.jvm.internal.Ref$ObjectRef v10_0;
        kotlin.jvm.internal.Ref$ObjectRef v8_0;
        Object v9_3;
        String v2_9;
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v4_2;
        kotlin.jvm.internal.Ref$IntRef v7_0;
        String v0_9 = v2_1.result;
        String v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v4_0 = v2_1.label;
        int v5_0 = 1;
        try {
            if (v4_0 == null) {
                kotlin.ResultKt.throwOnFailure(v0_9);
                v4_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository();
                v2_1.L$0 = this;
                v2_1.L$1 = v4_2;
                v7_0 = p19;
                v2_1.J$0 = p19;
                v2_1.label = 1;
                v0_9 = v4_2.v(v2_1);
                if (v0_9 != v3_2) {
                    v9_3 = ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) v0_9);
                    v10_0 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v10_0.element = "";
                    v11_1 = new kotlin.jvm.internal.Ref$IntRef();
                    if (v9_3.getRobotId().length() > 0) {
                        int v12_4;
                        String v0_15 = v9_3.getRobotId();
                        int v12_3 = kotlin.text.StringsKt.toIntOrNull(v9_3.getRobotType());
                        if (v12_3 == 0) {
                            v12_4 = 2;
                        } else {
                            v12_4 = v12_3.intValue();
                        }
                        v2_1.L$0 = v9_3;
                        v2_1.L$1 = v10_0;
                        v2_1.L$2 = v11_1;
                        v2_1.J$0 = v7_0;
                        v2_1.label = 2;
                        v0_9 = v4_2.u(v0_15, v12_4, v2_1);
                        if (v0_9 != v3_2) {
                            v3_4 = v7_0;
                            v2_9 = v9_3;
                            v8_0 = v10_0;
                            v7_0 = v11_1;
                            String v0_1;
                            String v0_18 = ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) v0_9);
                            Object v9_6 = v0_18.getWorkStart();
                            kotlin.jvm.internal.Ref$ObjectRef v10_2 = v0_18.getWorkEnd();
                            kotlin.jvm.internal.Ref$IntRef v11_0 = new StringBuilder();
                            v11_0.append(v9_6);
                            v11_0.append("-");
                            v11_0.append(v10_2);
                            v8_0.element = v11_0.toString();
                            if (v0_18.getIdleTime() <= 0) {
                                v0_1 = 5;
                            } else {
                                v0_1 = v0_18.getIdleTime();
                            }
                            v7_0.element = v0_1;
                            String v0_3 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            v9_3 = v2_9;
                            v11_1 = v7_0;
                            v10_0 = v8_0;
                            v7_0 = v3_4;
                            String v0_6 = kotlin.Result.exceptionOrNull-impl(v0_3);
                            if (v0_6 != null) {
                                String v0_7 = v0_6.getMessage();
                                String v2_3 = new StringBuilder();
                                v2_3.append("host getConfig 失败：");
                                v2_3.append(v0_7);
                                com.yunke.util.j.c("GlanceWidgetAggregator", v2_3.toString());
                            }
                        } else {
                            return v3_2;
                        }
                    }
                }
            } else {
                if (v4_0 == 1) {
                    v7_0 = v2_1.J$0;
                    v4_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository) v2_1.L$1);
                    kotlin.ResultKt.throwOnFailure(v0_9);
                } else {
                    if (v4_0 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v3_4 = v2_1.J$0;
                        v7_0 = ((kotlin.jvm.internal.Ref$IntRef) v2_1.L$2);
                        v8_0 = ((kotlin.jvm.internal.Ref$ObjectRef) v2_1.L$1);
                        v2_9 = ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) v2_1.L$0);
                        kotlin.ResultKt.throwOnFailure(v0_9);
                    }
                }
            }
        } catch (String v0_4) {
            v0_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_4));
        }
        String v0_10 = com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE;
        if (v9_3.getStatus() == 2) {
            v5_0 = 0;
        }
        v0_10.saveHosting(new com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_0), ((String) v10_0.element), v11_1.element, v9_3.getRobotName(), v0_10.nowTimeText()), v7_0);
        return kotlin.Unit.INSTANCE;
    }

    public final Object refreshHostingStandalone(android.content.Context p17, boolean p18, kotlin.coroutines.Continuation p19)
    {
        StringBuilder v2_1;
        if (!(p19 instanceof com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshHostingStandalone$1)) {
            v2_1 = new com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshHostingStandalone$1(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshHostingStandalone$1) p19);
            String v3_4 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshHostingStandalone$1) p19).label;
            if ((v3_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshHostingStandalone$1) p19).label = (v3_4 - -2147483648);
            }
        }
        try {
            StringBuilder v2_3;
            StringBuilder v11_5;
            android.content.Context v4_2;
            long v6_1;
            long v13_0;
            StringBuilder v11_3;
            Object v0_12 = v2_1.result;
            String v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (v2_1.label) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v0_12);
                    if (com.yunke.helper.appwidget.glance.WidgetGate.INSTANCE.isWidgetEnabled()) {
                        if ((!com.yunke.helper.appwidget.glance.data.WidgetAggregator.hostingBusy) || (p18)) {
                            com.yunke.helper.appwidget.glance.provider.PlaceWindow.INSTANCE.breakIfActive();
                            StringBuilder v11_6 = com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE.nextGeneration();
                            try {
                                v2_1.L$0 = this;
                                v4_2 = p17;
                                try {
                                    v2_1.L$1 = p17;
                                    v2_1.label = 1;
                                } catch (Object v0_2) {
                                    v11_5 = this;
                                    Object v0_1 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_2));
                                    v13_0 = v11_5;
                                    Object v0_4 = kotlin.Result.exceptionOrNull-impl(v0_1);
                                    if (v0_4 != null) {
                                        if ((v0_4 instanceof java.util.concurrent.CancellationException)) {
                                            throw v0_4;
                                        } else {
                                            Object v0_5 = v0_4.getMessage();
                                            StringBuilder v11_2 = new StringBuilder();
                                            v11_2.append("hosting standalone refresh failed: ");
                                            v11_2.append(v0_5);
                                            com.yunke.util.j.c("GlanceWidgetAggregator", v11_2.toString());
                                        }
                                    }
                                    v11_3 = System.currentTimeMillis();
                                    v2_1.L$0 = v13_0;
                                    v2_1.L$1 = v4_2;
                                    v2_1.J$0 = v11_3;
                                    v2_1.label = 2;
                                    if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.AiHostingWidget.INSTANCE, v4_2, v2_1) != v3_1) {
                                        Object v0_10 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                        Object v0_14 = kotlin.Result.exceptionOrNull-impl(v0_10);
                                        if (v0_14 == null) {
                                            v2_1.L$0 = v13_0;
                                            v2_1.L$1 = v4_2;
                                            v2_1.J$0 = v11_3;
                                            v2_1.label = 3;
                                            if (kotlinx.coroutines.DelayKt.delay(1200, v2_1) != v3_1) {
                                                if (com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE.lastRenderedAt() < v11_3) {
                                                    com.yunke.util.j.a("GlanceWidgetAggregator", "render not confirmed in 1.2s → kill session worker (zombie)");
                                                    androidx.work.WorkManager.getInstance(v4_2).cancelAllWorkByTag("androidx.glance.session.SessionWorker");
                                                    v2_1.L$0 = v13_0;
                                                    v2_1.L$1 = v4_2;
                                                    v2_1.J$0 = v11_3;
                                                    v2_1.label = 4;
                                                    if (kotlinx.coroutines.DelayKt.delay(500, v2_1) != v3_1) {
                                                        v2_1.L$0 = v13_0;
                                                        v2_1.L$1 = v4_2;
                                                        v2_1.J$0 = v11_3;
                                                        v2_1.label = 5;
                                                        if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.AiHostingWidget.INSTANCE, v4_2, v2_1) != v3_1) {
                                                            Object v0_26 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                            Object v0_29 = kotlin.Result.exceptionOrNull-impl(v0_26);
                                                            if (v0_29 != null) {
                                                                Object v0_30 = v0_29.getMessage();
                                                                int v14_7 = new StringBuilder();
                                                                v14_7.append("kill session worker failed: ");
                                                                v14_7.append(v0_30);
                                                                com.yunke.util.j.c("GlanceWidgetAggregator", v14_7.toString());
                                                            }
                                                            v2_1.L$0 = v13_0;
                                                            v2_1.L$1 = v4_2;
                                                            v2_1.J$0 = v11_3;
                                                            v2_1.label = 6;
                                                            if (kotlinx.coroutines.DelayKt.delay(1300, v2_1) != v3_1) {
                                                                if (com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE.lastRenderedAt() < v11_3) {
                                                                    com.yunke.util.j.a("GlanceWidgetAggregator", "still not rendered → deep rescue (reload host view + starve)");
                                                                    Object v0_37 = android.appwidget.AppWidgetManager.getInstance(v4_2);
                                                                    long v13_4 = new android.content.ComponentName(v4_2, com.yunke.helper.appwidget.glance.provider.AiHostingWidgetReceiver);
                                                                    int v14_10 = new android.widget.RemoteViews(v4_2.getPackageName(), 2131559280);
                                                                    int v8_1 = v0_37.getAppWidgetIds(v13_4);
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "manager.getAppWidgetIds(provider)");
                                                                    long v13_6 = v8_1.length;
                                                                    int v15_2 = 0;
                                                                    while (v15_2 < v13_6) {
                                                                        v0_37.updateAppWidget(v8_1[v15_2], v14_10);
                                                                        v15_2++;
                                                                    }
                                                                    v2_1.L$0 = v4_2;
                                                                    v2_1.L$1 = 0;
                                                                    v2_1.J$0 = v11_3;
                                                                    v2_1.label = 7;
                                                                    if (kotlinx.coroutines.DelayKt.delay(6000, v2_1) != v3_1) {
                                                                        v2_1.L$0 = v4_2;
                                                                        v2_1.J$0 = v11_3;
                                                                        v2_1.label = 8;
                                                                        if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.AiHostingWidget.INSTANCE, v4_2, v2_1) != v3_1) {
                                                                            if (com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE.lastRenderedAt() < v11_3) {
                                                                                v2_1.L$0 = v4_2;
                                                                                v2_1.J$0 = v11_3;
                                                                                v2_1.label = 9;
                                                                                if (kotlinx.coroutines.DelayKt.delay(6000, v2_1) != v3_1) {
                                                                                    v6_1 = v11_3;
                                                                                    v2_1.L$0 = 0;
                                                                                    v2_1.J$0 = v6_1;
                                                                                    v2_1.label = 10;
                                                                                    if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.AiHostingWidget.INSTANCE, v4_2, v2_1) != v3_1) {
                                                                                        v2_3 = v6_1;
                                                                                        int v8_4;
                                                                                        if (com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE.lastRenderedAt() < v2_3) {
                                                                                            v8_4 = 0;
                                                                                        } else {
                                                                                            v8_4 = 1;
                                                                                        }
                                                                                        Object v0_51 = new StringBuilder();
                                                                                        v0_51.append("deep rescue kick2 sent, rendered=");
                                                                                        v0_51.append(v8_4);
                                                                                        com.yunke.util.j.a("GlanceWidgetAggregator", v0_51.toString());
                                                                                        Object v0_54 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                                    } else {
                                                                                        return v3_1;
                                                                                    }
                                                                                } else {
                                                                                    return v3_1;
                                                                                }
                                                                            } else {
                                                                                com.yunke.util.j.a("GlanceWidgetAggregator", "render confirmed by deep rescue kick1");
                                                                                return kotlin.Unit.INSTANCE;
                                                                            }
                                                                        } else {
                                                                            return v3_1;
                                                                        }
                                                                    } else {
                                                                        return v3_1;
                                                                    }
                                                                } else {
                                                                    com.yunke.util.j.a("GlanceWidgetAggregator", "render confirmed after worker kill");
                                                                    return kotlin.Unit.INSTANCE;
                                                                }
                                                            } else {
                                                                return v3_1;
                                                            }
                                                        } else {
                                                            return v3_1;
                                                        }
                                                    } else {
                                                        return v3_1;
                                                    }
                                                } else {
                                                    com.yunke.util.j.a("GlanceWidgetAggregator", "render confirmed on first shot");
                                                    return kotlin.Unit.INSTANCE;
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        } else {
                                            Object v0_61 = v0_14.getMessage();
                                            StringBuilder v2_6 = new StringBuilder();
                                            v2_6.append("hosting standalone updateAll failed: ");
                                            v2_6.append(v0_61);
                                            com.yunke.util.j.c("GlanceWidgetAggregator", v2_6.toString());
                                            return kotlin.Unit.INSTANCE;
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                }
                                if (this.refreshHost(v11_6, v2_1) != v3_1) {
                                    v11_5 = this;
                                    v0_1 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                } else {
                                    return v3_1;
                                }
                            } catch (Object v0_2) {
                                v4_2 = p17;
                            }
                        } else {
                            com.yunke.util.j.a("GlanceWidgetAggregator", "hosting standalone skip: manual toggle in progress");
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                case 1:
                    v4_2 = ((android.content.Context) v2_1.L$1);
                    v11_5 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator) v2_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_12);
                    break;
                case 2:
                    v11_3 = v2_1.J$0;
                    v4_2 = ((android.content.Context) v2_1.L$1);
                    v13_0 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator) v2_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_12);
                    break;
                case 3:
                    v11_3 = v2_1.J$0;
                    v4_2 = ((android.content.Context) v2_1.L$1);
                    v13_0 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator) v2_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_12);
                    break;
                case 4:
                    v11_3 = v2_1.J$0;
                    v4_2 = ((android.content.Context) v2_1.L$1);
                    v13_0 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator) v2_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_12);
                    break;
                case 5:
                    v11_3 = v2_1.J$0;
                    v4_2 = ((android.content.Context) v2_1.L$1);
                    v13_0 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator) v2_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_12);
                    break;
                case 6:
                    v11_3 = v2_1.J$0;
                    v4_2 = ((android.content.Context) v2_1.L$1);
                    kotlin.ResultKt.throwOnFailure(v0_12);
                    break;
                case 7:
                    v11_3 = v2_1.J$0;
                    v4_2 = ((android.content.Context) v2_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_12);
                    break;
                case 8:
                    v11_3 = v2_1.J$0;
                    v4_2 = ((android.content.Context) v2_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_12);
                    break;
                case 9:
                    v6_1 = v2_1.J$0;
                    v4_2 = ((android.content.Context) v2_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_12);
                    break;
                case 10:
                    v2_3 = v2_1.J$0;
                    kotlin.ResultKt.throwOnFailure(v0_12);
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (Object v0_2) {
        } catch (Object v0_11) {
            v0_10 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_11));
        } catch (Object v0_27) {
            v0_26 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_27));
        } catch (Object v0_64) {
            v0_54 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_64));
        }
        Object v0_66 = kotlin.Result.exceptionOrNull-impl(v0_54);
        if (v0_66 != null) {
            Object v0_67 = v0_66.getMessage();
            StringBuilder v2_8 = new StringBuilder();
            v2_8.append("deep rescue failed: ");
            v2_8.append(v0_67);
            com.yunke.util.j.c("GlanceWidgetAggregator", v2_8.toString());
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object refreshMaterial(long p6, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore v0_4;
        if (!(p8 instanceof com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshMaterial$1)) {
            v0_4 = new com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshMaterial$1(this, p8);
        } else {
            v0_4 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshMaterial$1) p8);
            Object v1_2 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshMaterial$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshMaterial$1) p8).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore v0_3;
        com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot v8_1 = v0_4.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_4.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot v8_2 = com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE;
            v0_4.L$0 = v8_2;
            v0_4.J$0 = p6;
            v0_4.label = 1;
            com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore v0_2 = this.fetchMaterialChanges(v0_4);
            if (v0_2 != v1_1) {
                v0_3 = v8_2;
                v8_1 = v0_2;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p6 = v0_4.J$0;
                v0_3 = ((com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore) v0_4.L$0);
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        v0_3.saveMaterial(((com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot) v8_1), p6);
        return kotlin.Unit.INSTANCE;
    }

    public final Object refreshOverview(long p13, kotlin.coroutines.Continuation p15)
    {
        com.yunke.common.net.entity.TodayTaskSummaryEntity v0_2;
        if (!(p15 instanceof com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshOverview$1)) {
            v0_2 = new com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshOverview$1(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshOverview$1) p15);
            com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore v1_2 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshOverview$1) p15).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshOverview$1) p15).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.common.net.entity.TodayTaskSummaryEntity v0_4;
        com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot v2_2;
        int v15_1 = v0_2.result;
        com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            v2_2 = new com.yunke.helper.ui.newMain.repository.HomeSummaryRepository();
            v0_2.L$0 = v2_2;
            v0_2.J$0 = p13;
            v0_2.label = 1;
            v15_1 = v2_2.c(v0_2);
            if (v15_1 != v1_1) {
                int v15_2 = ((com.yunke.common.net.entity.TodayTaskSummaryEntity) v15_1);
                v0_2.L$0 = v15_2;
                v0_2.J$0 = p13;
                v0_2.label = 2;
                com.yunke.common.net.entity.TodayTaskSummaryEntity v0_3 = v2_2.b(v0_2);
                if (v0_3 != v1_1) {
                    v0_4 = v15_2;
                    v15_1 = v0_3;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                p13 = v0_2.J$0;
                v2_2 = ((com.yunke.helper.ui.newMain.repository.HomeSummaryRepository) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v15_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    p13 = v0_2.J$0;
                    v0_4 = ((com.yunke.common.net.entity.TodayTaskSummaryEntity) v0_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v15_1);
                }
            }
        }
        com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE.saveOverview(new com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot(((long) v0_4.getTodayPendingTaskCount()), ((long) v0_4.getPendingWakeupFriendCount()), ((com.yunke.helper.ui.newMain.repository.TodayReachSummary) v15_1).h(), ((long) v0_4.getTodayDeadlineTaskCount())), p13);
        return kotlin.Unit.INSTANCE;
    }

    public final Object refreshQuickTools(long p8, kotlin.coroutines.Continuation p10)
    {
        java.util.ArrayList v0_2;
        if (!(p10 instanceof com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshQuickTools$1)) {
            v0_2 = new com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshQuickTools$1(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshQuickTools$1) p10);
            com.yunke.helper.appwidget.glance.data.WidgetQuickToolsSnapshot v1_2 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshQuickTools$1) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshQuickTools$1) p10).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore v10_1 = v0_2.result;
        com.yunke.helper.appwidget.glance.data.WidgetQuickToolsSnapshot v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.appwidget.glance.data.WidgetQuickTool v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore v10_3 = new com.yunke.helper.ui.newMain.repository.FunctionSettingRepository();
            v0_2.J$0 = p8;
            v0_2.label = 1;
            if (v10_3.o(v0_2) != v1_1) {
                com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore v10_6 = new com.yunke.helper.ui.newMain.repository.FunctionSettingRepository();
                v0_2.J$0 = p8;
                v0_2.label = 2;
                v10_1 = v10_6.i(v0_2);
                if (v10_1 == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                p8 = v0_2.J$0;
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    p8 = v0_2.J$0;
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        }
        com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore v10_8 = com.yunke.helper.ui.newMain.model.HomeCommonFunctionModelsKt.assembleCommonFunctions(((java.util.Set) v10_1), 6);
        java.util.ArrayList v0_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v10_8, 10));
        com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore v10_9 = v10_8.iterator();
        while (v10_9.hasNext()) {
            com.yunke.helper.appwidget.glance.data.WidgetQuickToolsSnapshot v1_9 = ((com.yunke.helper.ui.newMain.model.CommonFunctionItem) v10_9.next());
            String v3_2 = v1_9.j();
            int v4_1 = v1_9.i();
            String v5_1 = v1_9.h().getName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "it.aClass.name");
            v0_5.add(new com.yunke.helper.appwidget.glance.data.WidgetQuickTool(v3_2, v4_1, v5_1, v1_9.l()));
        }
        com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE.saveQuickTools(new com.yunke.helper.appwidget.glance.data.WidgetQuickToolsSnapshot(v0_5), p8);
        return kotlin.Unit.INSTANCE;
    }

    public final Object refreshTodo(long p11, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.appwidget.glance.data.WidgetAggregator v0_2;
        if (!(p13 instanceof com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshTodo$1)) {
            v0_2 = new com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshTodo$1(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshTodo$1) p13);
            String v1_3 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshTodo$1) p13).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshTodo$1) p13).label = (v1_3 - -2147483648);
            }
        }
        java.util.ArrayList v2_2;
        String v1_4;
        com.yunke.helper.appwidget.glance.data.WidgetAggregator v0_4;
        String v7_1;
        int v13_1 = v0_2.result;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.ArrayList v2_0 = v0_2.label;
        com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot v3_2 = 0;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            v2_2 = new com.yunke.helper.ui.newMain.repository.TaskStatRepository();
            v0_2.L$0 = this;
            v0_2.L$1 = v2_2;
            v0_2.J$0 = p11;
            v0_2.label = 1;
            v13_1 = v2_2.c(2, 1, 10, v0_2);
            if (v13_1 != v1_2) {
                v7_1 = this;
                int v13_4;
                int v13_3 = ((com.yunke.common.net.entity.TaskStatListEntity) v13_1).getPendingHandleList();
                if (v13_3 == 0) {
                    v13_4 = 0;
                } else {
                    v13_4 = v13_3.getList();
                }
                if (v13_4 == 0) {
                    v13_4 = kotlin.collections.CollectionsKt.emptyList();
                }
                v0_2.L$0 = v7_1;
                v0_2.L$1 = v13_4;
                v0_2.J$0 = p11;
                v0_2.label = 2;
                com.yunke.helper.appwidget.glance.data.WidgetAggregator v0_3 = v2_2.c(3, 1, 10, v0_2);
                if (v0_3 != v1_2) {
                    v1_4 = v13_4;
                    v13_1 = v0_3;
                    v0_4 = v7_1;
                } else {
                    return v1_2;
                }
            }
        } else {
            if (v2_0 == 1) {
                p11 = v0_2.J$0;
                v2_2 = ((com.yunke.helper.ui.newMain.repository.TaskStatRepository) v0_2.L$1);
                v7_1 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v13_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    p11 = v0_2.J$0;
                    v1_4 = ((java.util.List) v0_2.L$1);
                    v0_4 = ((com.yunke.helper.appwidget.glance.data.WidgetAggregator) v0_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                }
            }
        }
        int v13_6 = ((com.yunke.common.net.entity.TaskStatListEntity) v13_1).getTodayTodoList();
        if (v13_6 != 0) {
            v3_2 = v13_6.getList();
        }
        if (v3_2 == null) {
            v3_2 = kotlin.collections.CollectionsKt.emptyList();
        }
        int v13_7 = v0_4.mergeInterleaved(v1_4, v3_2);
        java.util.ArrayList v2_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v13_7, 10));
        int v13_8 = v13_7.iterator();
        while (v13_8.hasNext()) {
            boolean v4_1 = ((kotlin.Pair) v13_8.next());
            String v5_1 = ((com.yunke.common.net.entity.TaskStatItemEntity) v4_1.component1());
            v2_6.add(new com.yunke.helper.appwidget.glance.data.WidgetTodoItem(v5_1.getTaskKey(), v5_1.getTaskName(), com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE.deadlineText(v5_1), ((Boolean) v4_1.component2()).booleanValue()));
        }
        com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE.saveTodo(new com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot(v2_6, (v1_4.size() + v3_2.size()), com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE.nowTimeText()), p11);
        return kotlin.Unit.INSTANCE;
    }

    public final void setHostingBusy(boolean p1)
    {
        com.yunke.helper.appwidget.glance.data.WidgetAggregator.hostingBusy = p1;
        return;
    }
}
