package com.yunke.helper.appwidget.glance.provider;
final class GlanceWidgetReceiversKt$refreshOnPlaced$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic android.content.Context $context;
    int I$0;
    int label;

    GlanceWidgetReceiversKt$refreshOnPlaced$1(android.content.Context p1, kotlin.coroutines.Continuation p2)
    {
        this.$context = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt$refreshOnPlaced$1(this.$context, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt$refreshOnPlaced$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        try {
            String v1_0;
            String v0_6;
            String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(p10);
                    this.label = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1500, this) != v0_0) {
                        com.yunke.util.j.a("GlanceWidgetPlaced", "place direct refresh start");
                        this.label = 2;
                        if (com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE.refreshAll(this) != v0_0) {
                            v1_0 = 0;
                            if (((android.os.SystemClock.elapsedRealtime() - com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.access$getLastPlaceAt$p().get()) >= 48000) || (com.yunke.helper.appwidget.glance.provider.PlaceWindow.INSTANCE.isBroken$ui_yxz_dRelease())) {
                                this.I$0 = v1_0;
                                this.label = 5;
                                if (kotlinx.coroutines.DelayKt.delay(8000, this) != v0_0) {
                                    Object v10_22 = this.$context;
                                    this.I$0 = v1_0;
                                    this.label = 6;
                                    if (com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.access$updateAllWidgets(v10_22, this) != v0_0) {
                                        this.I$0 = v1_0;
                                        this.label = 7;
                                        if (kotlinx.coroutines.DelayKt.delay(10000, this) != v0_0) {
                                            Object v10_26 = this.$context;
                                            this.I$0 = v1_0;
                                            this.label = 8;
                                            if (com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.access$updateAllWidgets(v10_26, this) != v0_0) {
                                                v0_6 = v1_0;
                                                Object v10_29 = new StringBuilder();
                                                v10_29.append("place direct refresh done attempts=");
                                                v10_29.append(v0_6);
                                                v10_29.append(" kicks=2");
                                                com.yunke.util.j.a("GlanceWidgetPlaced", v10_29.toString());
                                                com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.access$getPlaceRefreshRunning$p().set(0);
                                                return kotlin.Unit.INSTANCE;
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
                                Object v10_31 = this.$context;
                                this.I$0 = v1_0;
                                this.label = 3;
                                if (com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.access$updateAllWidgets(v10_31, this) != v0_0) {
                                    v1_0++;
                                    this.I$0 = v1_0;
                                    this.label = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(4000, this) != v0_0) {
                                    } else {
                                        return v0_0;
                                    }
                                } else {
                                    return v0_0;
                                }
                            }
                        } else {
                            return v0_0;
                        }
                    } else {
                        return v0_0;
                    }
                case 1:
                    kotlin.ResultKt.throwOnFailure(p10);
                    break;
                case 2:
                    kotlin.ResultKt.throwOnFailure(p10);
                    break;
                case 3:
                    v1_0 = this.I$0;
                    kotlin.ResultKt.throwOnFailure(p10);
                    break;
                case 4:
                    v1_0 = this.I$0;
                    kotlin.ResultKt.throwOnFailure(p10);
                    break;
                case 5:
                    v1_0 = this.I$0;
                    kotlin.ResultKt.throwOnFailure(p10);
                    break;
                case 6:
                    v1_0 = this.I$0;
                    kotlin.ResultKt.throwOnFailure(p10);
                    break;
                case 7:
                    v1_0 = this.I$0;
                    kotlin.ResultKt.throwOnFailure(p10);
                    break;
                case 8:
                    v0_6 = this.I$0;
                    kotlin.ResultKt.throwOnFailure(p10);
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (Object v10_8) {
            throw v10_8;
        } catch (Object v10_2) {
            Object v10_3 = v10_2.getMessage();
            String v0_2 = new StringBuilder();
            v0_2.append("place direct refresh failed: ");
            v0_2.append(v10_3);
            com.yunke.util.j.c("GlanceWidgetPlaced", v0_2.toString());
            com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler.INSTANCE.enqueueImmediate(this.$context);
        } catch (Object v10_9) {
        }
        com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.access$getPlaceRefreshRunning$p().set(0);
        throw v10_9;
    }
}
