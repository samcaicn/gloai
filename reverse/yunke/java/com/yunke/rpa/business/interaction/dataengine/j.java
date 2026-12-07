package com.yunke.rpa.business.interaction.dataengine;
public final class j implements kotlinx.coroutines.flow.d {
    public final synthetic com.yunke.rpa.business.interaction.dataengine.o a;

    public j(com.yunke.rpa.business.interaction.dataengine.o p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(String p6, kotlin.coroutines.c p7)
    {
        com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$2$2$emit$1 v0_2;
        if (!(p7 instanceof com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$2$2$emit$1)) {
            v0_2 = new com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$2$2$emit$1(this, p7);
        } else {
            v0_2 = ((com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$2$2$emit$1) p7);
            Object v1_2 = ((com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$2$2$emit$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$2$2$emit$1) p7).label = (v1_2 - -2147483648);
            }
        }
        kotlin.l v5_6;
        IllegalStateException v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v7_1);
            kotlin.l v5_1 = this.a;
            IllegalStateException v7_2 = v5_1.b;
            kotlin.l v5_4 = ((com.yunke.rpa.business.interaction.msgparser.m) v5_1.g.getValue());
            v0_2.L$0 = v7_2;
            v0_2.label = 1;
            kotlin.l v5_5 = v5_4.b(p6, v0_2);
            if (v5_5 != v1_1) {
                v7_1 = v5_5;
                v5_6 = v7_2;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v5_7 = new IllegalStateException;
                v5_7("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_7;
            } else {
                v5_6 = ((j4.l) v0_2.L$0);
                kotlin.e.b(v7_1);
            }
        }
        v5_6.invoke(v7_1);
        return kotlin.l.a;
    }

    public final bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.a(((String) p1), p2);
    }
}
