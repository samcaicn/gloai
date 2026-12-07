package com.yunke.rpa.business.newinteraction.producer.old;
public final class e implements kotlinx.coroutines.flow.d {
    public final synthetic kotlinx.coroutines.flow.d a;

    public e(kotlinx.coroutines.flow.d p1)
    {
        this.a = p1;
        return;
    }

    public final Object emit(Object p9, kotlin.coroutines.c p10)
    {
        com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$listenNewTask$2$invokeSuspend$$inlined$filter$1$2$1 v0_2;
        if (!(p10 instanceof com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$listenNewTask$2$invokeSuspend$$inlined$filter$1$2$1)) {
            v0_2 = new com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$listenNewTask$2$invokeSuspend$$inlined$filter$1$2$1(this, p10);
        } else {
            v0_2 = ((com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$listenNewTask$2$invokeSuspend$$inlined$filter$1$2$1) p10);
            Object v1_2 = ((com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$listenNewTask$2$invokeSuspend$$inlined$filter$1$2$1) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$listenNewTask$2$invokeSuspend$$inlined$filter$1$2$1) p10).label = (v1_2 - -2147483648);
            }
        }
        long v10_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v10_1);
            kotlin.l v8_1 = this.a;
            if (((Number) p9).longValue() > 0) {
                v0_2.label = 1;
                if (v8_1.emit(p9, v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v8_3 = new IllegalStateException;
                v8_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v8_3;
            } else {
                kotlin.e.b(v10_1);
            }
        }
        return kotlin.l.a;
    }
}
