package com.yunke.helper.appwidget.glance.worker;
public final class WidgetRefreshWorker extends androidx.work.CoroutineWorker {
    public static final int $stable = 0;
    public static final com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker$Companion Companion = None;
    private static final androidx.work.Constraints NETWORK_CONSTRAINT = None;
    public static final String ONETIME_WORK_NAME = "glance_widget_onetime_refresh";
    public static final String PERIODIC_WORK_NAME = "glance_widget_periodic_refresh";
    public static final long PERIOD_MINUTES = 15;
    private static final String TAG = "GlanceWidgetWorker";

    static WidgetRefreshWorker()
    {
        com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker.Companion = new com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker$Companion(0);
        androidx.work.Constraints v0_1 = new androidx.work.Constraints$Builder().setRequiredNetworkType(androidx.work.NetworkType.CONNECTED).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "Builder().setRequiredNet…rkType.CONNECTED).build()");
        com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker.NETWORK_CONSTRAINT = v0_1;
        return;
    }

    public WidgetRefreshWorker(android.content.Context p2, androidx.work.WorkerParameters p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "workerParams");
        super(p2, p3);
        return;
    }

    public static final synthetic androidx.work.Constraints access$getNETWORK_CONSTRAINT$cp()
    {
        return com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker.NETWORK_CONSTRAINT;
    }

    public static final synthetic Object access$updateAllWidgets(com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker p0, kotlin.coroutines.Continuation p1)
    {
        return p0.updateAllWidgets(p1);
    }

    private final Object updateAllWidgets(kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker$updateAllWidgets$1)) {
            v0_2 = new com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker$updateAllWidgets$1(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker$updateAllWidgets$1) p10);
            Object v1_2 = ((com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker$updateAllWidgets$1) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker$updateAllWidgets$1) p10).label = (v1_2 - -2147483648);
            }
        }
        android.content.Context v2_2;
        kotlin.Unit v10_2 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        android.content.Context v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_2);
            android.content.Context v2_1 = this.getApplicationContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "applicationContext");
            v0_2.L$0 = this;
            v0_2.label = 1;
            if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.INSTANCE, v2_1, v0_2) != v1_1) {
                v2_2 = this;
                android.content.Context v7_1 = v2_2.getApplicationContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "applicationContext");
                v0_2.L$0 = v2_2;
                v0_2.label = 2;
                if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.INSTANCE, v7_1, v0_2) != v1_1) {
                    android.content.Context v6_1 = v2_2.getApplicationContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "applicationContext");
                    v0_2.L$0 = v2_2;
                    v0_2.label = 3;
                    if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.INSTANCE, v6_1, v0_2) != v1_1) {
                        android.content.Context v5_1 = v2_2.getApplicationContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "applicationContext");
                        v0_2.L$0 = v2_2;
                        v0_2.label = 4;
                        if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.QuickToolsWidget.INSTANCE, v5_1, v0_2) != v1_1) {
                            if (com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE.getHostingBusy()) {
                                return kotlin.Unit.INSTANCE;
                            } else {
                                android.content.Context v2_8 = v2_2.getApplicationContext();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_8, "applicationContext");
                                v0_2.L$0 = 0;
                                v0_2.label = 5;
                                if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.AiHostingWidget.INSTANCE, v2_8, v0_2) == v1_1) {
                                    return v1_1;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_2 = ((com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v10_2);
            } else {
                if (v2_0 == 2) {
                    v2_2 = ((com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker) v0_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v10_2);
                } else {
                    if (v2_0 == 3) {
                        v2_2 = ((com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker) v0_2.L$0);
                        kotlin.ResultKt.throwOnFailure(v10_2);
                    } else {
                        if (v2_0 == 4) {
                            v2_2 = ((com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker) v0_2.L$0);
                            kotlin.ResultKt.throwOnFailure(v10_2);
                        } else {
                            if (v2_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v10_2);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public Object doWork(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker$doWork$1)) {
            v0_2 = new com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker$doWork$1(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker$doWork$1) p8);
            String v1_2 = ((com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker$doWork$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker$doWork$1) p8).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker v2_2;
        androidx.work.ListenableWorker$Result v8_1 = v0_2.result;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v8_1);
                com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker v2_1 = this.getApplicationContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "applicationContext");
                com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher.INSTANCE.ensureStarted(v2_1);
                if (com.yunke.helper.appwidget.glance.WidgetGate.INSTANCE.isWidgetEnabled()) {
                    v0_2.L$0 = this;
                    v0_2.label = 1;
                    if (com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE.refreshAll(v0_2) != v1_1) {
                        v2_2 = this;
                        v0_2.L$0 = 0;
                        v0_2.label = 2;
                        if (v2_2.updateAllWidgets(v0_2) == v1_1) {
                            return v1_1;
                        }
                    } else {
                        return v1_1;
                    }
                } else {
                    com.yunke.util.j.a("GlanceWidgetWorker", "widget disabled by gate, skip");
                    androidx.work.ListenableWorker$Result v8_8 = androidx.work.ListenableWorker$Result.success();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_8, "success()");
                    return v8_8;
                }
            } else {
                if (v2_0 == 1) {
                    v2_2 = ((com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker) v0_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v8_1);
                } else {
                    if (v2_0 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v8_1);
                    }
                }
            }
        } catch (androidx.work.ListenableWorker$Result v8_17) {
            throw v8_17;
        } catch (androidx.work.ListenableWorker$Result v8_13) {
            androidx.work.ListenableWorker$Result v8_14 = v8_13.getMessage();
            String v0_6 = new StringBuilder();
            v0_6.append("refresh error: ");
            v0_6.append(v8_14);
            com.yunke.util.j.c("GlanceWidgetWorker", v0_6.toString());
            androidx.work.ListenableWorker$Result v8_16 = androidx.work.ListenableWorker$Result.success();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_16, "{\n            XLogHelper…esult.success()\n        }");
            return v8_16;
        }
        androidx.work.ListenableWorker$Result v8_18 = androidx.work.ListenableWorker$Result.success();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_18, "{\n            WidgetAggr…esult.success()\n        }");
        return v8_18;
    }
}
