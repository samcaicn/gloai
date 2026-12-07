package com.yunke.rpa.business.newinteraction;
public final class e implements kotlinx.coroutines.flow.d {
    public final synthetic kotlinx.coroutines.flow.d a;
    public final synthetic com.yunke.rpa.business.newinteraction.g b;

    public e(kotlinx.coroutines.flow.d p1, com.yunke.rpa.business.newinteraction.g p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final Object emit(Object p9, kotlin.coroutines.c p10)
    {
        com.yunke.rpa.business.newinteraction.RemoteRuleChangeManager$subscribe$1$invokeSuspend$$inlined$filter$1$2$1 v0_2;
        if (!(p10 instanceof com.yunke.rpa.business.newinteraction.RemoteRuleChangeManager$subscribe$1$invokeSuspend$$inlined$filter$1$2$1)) {
            v0_2 = new com.yunke.rpa.business.newinteraction.RemoteRuleChangeManager$subscribe$1$invokeSuspend$$inlined$filter$1$2$1(this, p10);
        } else {
            v0_2 = ((com.yunke.rpa.business.newinteraction.RemoteRuleChangeManager$subscribe$1$invokeSuspend$$inlined$filter$1$2$1) p10);
            Object v1_2 = ((com.yunke.rpa.business.newinteraction.RemoteRuleChangeManager$subscribe$1$invokeSuspend$$inlined$filter$1$2$1) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.newinteraction.RemoteRuleChangeManager$subscribe$1$invokeSuspend$$inlined$filter$1$2$1) p10).label = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.flow.d v10_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.mqtt.l v2_0 = v0_2.label;
        if (v2_0 == null) {
            long v4_0;
            kotlin.e.b(v10_1);
            kotlinx.coroutines.flow.d v10_2 = this.a;
            if (((com.yunke.mqtt.l) p9) == null) {
                v4_0 = 0;
            } else {
                v4_0 = ((com.yunke.mqtt.l) p9).a;
            }
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v4_0, "refresh_task_info")) && (((com.yunke.mqtt.l) p9).c >= this.b.e)) {
                v0_2.label = 1;
                if (v10_2.emit(p9, v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                Object v8_4 = new IllegalStateException;
                v8_4("call to \'resume\' before \'invoke\' with coroutine");
                throw v8_4;
            } else {
                kotlin.e.b(v10_1);
            }
        }
        return kotlin.l.a;
    }
}
