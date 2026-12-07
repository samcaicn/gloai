package com.yunke.helper.appwidget.glance.ui;
final class WidgetRefreshAction$onAction$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic android.content.Context $appContext;
    final synthetic long $startAt;
    int label;

    WidgetRefreshAction$onAction$3(android.content.Context p1, long p2, kotlin.coroutines.Continuation p4)
    {
        this.$appContext = p1;
        this.$startAt = p2;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.appwidget.glance.ui.WidgetRefreshAction$onAction$3(this.$appContext, this.$startAt, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.glance.ui.WidgetRefreshAction$onAction$3) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        try {
            String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(p6);
                    this.label = 1;
                    if (com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE.refreshAll(this) != v0_0) {
                        android.content.Context v1_1 = this.$appContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "appContext");
                        this.label = 2;
                        if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.INSTANCE, v1_1, this) != v0_0) {
                            android.content.Context v1_3 = this.$appContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "appContext");
                            this.label = 3;
                            if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.INSTANCE, v1_3, this) != v0_0) {
                                android.content.Context v1_4 = this.$appContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "appContext");
                                this.label = 4;
                                if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.INSTANCE, v1_4, this) != v0_0) {
                                    android.content.Context v1_5 = this.$appContext;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "appContext");
                                    this.label = 5;
                                    if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.QuickToolsWidget.INSTANCE, v1_5, this) != v0_0) {
                                        android.content.Context v1_6 = this.$appContext;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "appContext");
                                        this.label = 6;
                                        if (androidx.glance.appwidget.GlanceAppWidgetKt.updateAll(com.yunke.helper.appwidget.glance.ui.AiHostingWidget.INSTANCE, v1_6, this) != v0_0) {
                                            String v0_2 = (android.os.SystemClock.elapsedRealtime() - this.$startAt);
                                            StringBuilder v3_7 = new StringBuilder();
                                            v3_7.append("manual refresh done in ");
                                            v3_7.append(v0_2);
                                            v3_7.append("ms");
                                            com.yunke.util.j.a("widgetRefresh", v3_7.toString());
                                        } else {
                                            return v0_0;
                                        }
                                    } else {
                                        return v0_0;
                                    }
                                } else {
                                    return v0_0;
                                }
                            } else {
                                return v0_0;
                            }
                        } else {
                            return v0_0;
                        }
                    } else {
                        return v0_0;
                    }
                case 1:
                    kotlin.ResultKt.throwOnFailure(p6);
                    break;
                case 2:
                    kotlin.ResultKt.throwOnFailure(p6);
                    break;
                case 3:
                    kotlin.ResultKt.throwOnFailure(p6);
                    break;
                case 4:
                    kotlin.ResultKt.throwOnFailure(p6);
                    break;
                case 5:
                    kotlin.ResultKt.throwOnFailure(p6);
                    break;
                case 6:
                    kotlin.ResultKt.throwOnFailure(p6);
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (java.util.concurrent.CancellationException) {
        } catch (java.util.concurrent.CancellationException) {
            String v0_5 = this.$appContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "appContext");
            com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler.INSTANCE.enqueueImmediate(v0_5);
        }
        return kotlin.Unit.INSTANCE;
    }
}
