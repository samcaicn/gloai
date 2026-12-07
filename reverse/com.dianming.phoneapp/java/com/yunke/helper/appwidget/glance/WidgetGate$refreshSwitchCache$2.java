package com.yunke.helper.appwidget.glance;
final class WidgetGate$refreshSwitchCache$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    private synthetic Object L$0;
    int label;

    WidgetGate$refreshSwitchCache$2(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        com.yunke.helper.appwidget.glance.WidgetGate$refreshSwitchCache$2 v0_1 = new com.yunke.helper.appwidget.glance.WidgetGate$refreshSwitchCache$2(p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.glance.WidgetGate$refreshSwitchCache$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            try {
                int v4_3 = com.yunke.common.net.d.with().W0(new com.yunke.common.net.request.EmptyBody()).execute();
            } catch (int v4_12) {
                int v4_14 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_12));
                String v0_6 = kotlin.Result.exceptionOrNull-impl(v4_14);
                if (v0_6 != null) {
                    String v0_7 = v0_6.getMessage();
                    boolean v1_2 = new StringBuilder();
                    v1_2.append("refreshSwitchCache failed: ");
                    v1_2.append(v0_7);
                    com.yunke.util.j.c("GlanceWidgetGate", v1_2.toString());
                }
                return kotlin.Result.box-impl(v4_14);
            }
            if (v4_3.isSuccessful()) {
                int v4_9;
                int v4_5 = ((com.yunke.entity.YunkeDataEntity) v4_3.body());
                if (v4_5 == 0) {
                    v4_9 = 0;
                } else {
                    int v4_7 = ((com.yunke.common.net.entity.WidgetSwitchEntity) v4_5.getData());
                    if (v4_7 == 0) {
                    } else {
                        v4_9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_7.getWidgetEnabled());
                    }
                }
                if (v4_9 != 0) {
                    com.yunke.common.utils.b0.p("KEY_GLANCE_WIDGET_SWITCH", v4_9.booleanValue());
                }
                if (v4_9 == 0) {
                    com.yunke.common.utils.b0.p("KEY_GLANCE_WIDGET_SWITCH", 1);
                }
            }
            v4_14 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        }
    }
}
