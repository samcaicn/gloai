package com.yunke.helper.appwidget.glance.provider;
public final class GlanceWidgetReceiversKt {
    private static final long FINAL_KICK_DELAY_MS = 8000;
    private static final long FINAL_KICK_SECOND_DELAY_MS = 10000;
    private static final long FIRST_FRAME_SETTLE_MS = 1500;
    private static final long PLACE_COVER_WINDOW_MS = 48000;
    private static final String TAG = "GlanceWidgetPlaced";
    private static final long UPDATE_RETRY_INTERVAL_MS = 4000;
    private static final java.util.concurrent.atomic.AtomicLong lastPlaceAt;
    private static final java.util.concurrent.atomic.AtomicBoolean placeRefreshRunning;
    private static final kotlinx.coroutines.CoroutineScope placeRefreshScope;

    static GlanceWidgetReceiversKt()
    {
        com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.placeRefreshScope = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getIO()));
        com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.placeRefreshRunning = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.lastPlaceAt = new java.util.concurrent.atomic.AtomicLong(0);
        return;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicLong access$getLastPlaceAt$p()
    {
        return com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.lastPlaceAt;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicBoolean access$getPlaceRefreshRunning$p()
    {
        return com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.placeRefreshRunning;
    }

    public static final synthetic void access$refreshOnPlaced(android.content.Context p0)
    {
        com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.refreshOnPlaced(p0);
        return;
    }

    public static final synthetic Object access$updateAllWidgets(android.content.Context p0, kotlin.coroutines.Continuation p1)
    {
        return com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.updateAllWidgets(p0, p1);
    }

    private static final void refreshOnPlaced(android.content.Context p7)
    {
        com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.lastPlaceAt.set(android.os.SystemClock.elapsedRealtime());
        com.yunke.helper.appwidget.glance.provider.PlaceWindow.INSTANCE.reset$ui_yxz_dRelease();
        if (com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.placeRefreshRunning.compareAndSet(0, 1)) {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.placeRefreshScope, 0, 0, new com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt$refreshOnPlaced$1(p7, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    private static final Object updateAllWidgets(android.content.Context p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt$updateAllWidgets$1 v0_2;
        if (!(p9 instanceof com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt$updateAllWidgets$1)) {
            v0_2 = new com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt$updateAllWidgets$1(p9);
        } else {
            v0_2 = ((com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt$updateAllWidgets$1) p9);
            Object v1_2 = ((com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt$updateAllWidgets$1) p9).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt$updateAllWidgets$1) p9).label = (v1_2 - -2147483648);
            }
        }
        String v9_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            v0_2.L$0 = p8;
            v0_2.label = 1;
            if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.INSTANCE, p8, v0_2) != v1_1) {
                v0_2.L$0 = p8;
                v0_2.label = 2;
                if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.INSTANCE, p8, v0_2) != v1_1) {
                    v0_2.L$0 = p8;
                    v0_2.label = 3;
                    if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.INSTANCE, p8, v0_2) != v1_1) {
                        v0_2.L$0 = p8;
                        v0_2.label = 4;
                        if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.QuickToolsWidget.INSTANCE, p8, v0_2) != v1_1) {
                            v0_2.L$0 = 0;
                            v0_2.label = 5;
                            if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.AiHostingWidget.INSTANCE, p8, v0_2) == v1_1) {
                                return v1_1;
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p8 = ((android.content.Context) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 == 2) {
                    p8 = ((android.content.Context) v0_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v2_0 == 3) {
                        p8 = ((android.content.Context) v0_2.L$0);
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    } else {
                        if (v2_0 == 4) {
                            p8 = ((android.content.Context) v0_2.L$0);
                            kotlin.ResultKt.throwOnFailure(v9_1);
                        } else {
                            if (v2_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v9_1);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
