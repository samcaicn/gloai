package com.yunke.rpa.business.interaction.dataengine;
public final class h implements kotlinx.coroutines.flow.d {
    public final synthetic com.yunke.rpa.business.interaction.dataengine.o a;

    public h(com.yunke.rpa.business.interaction.dataengine.o p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(com.yunke.rpa.model.TikTokBarrageInfo p5, kotlin.coroutines.c p6)
    {
        com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$1$2$emit$1 v0_2;
        if (!(p6 instanceof com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$1$2$emit$1)) {
            v0_2 = new com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$1$2$emit$1(this, p6);
        } else {
            v0_2 = ((com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$1$2$emit$1) p6);
            Object v1_2 = ((com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$1$2$emit$1) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$1$2$emit$1) p6).label = (v1_2 - -2147483648);
            }
        }
        j4.l v4_3;
        Object v6_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        j4.l v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v6_1);
            Object v6_2 = this.a;
            j4.l v2_1 = v6_2.b;
            Object v6_5 = ((com.yunke.rpa.business.interaction.msgparser.m) v6_2.g.getValue());
            kotlin.jvm.internal.Intrinsics.checkNotNull(p5);
            j4.l v4_2 = this.a.c();
            if (v4_2 == null) {
                v4_2 = "";
            }
            v0_2.L$0 = v2_1;
            v0_2.label = 1;
            v6_1 = v6_5.a(p5, v4_2, v0_2);
            if (v6_1 != v1_1) {
                v4_3 = v2_1;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                j4.l v4_4 = new IllegalStateException;
                v4_4("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_4;
            } else {
                v4_3 = ((j4.l) v0_2.L$0);
                kotlin.e.b(v6_1);
            }
        }
        v4_3.invoke(v6_1);
        return kotlin.l.a;
    }

    public final bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.a(((com.yunke.rpa.model.TikTokBarrageInfo) p1), p2);
    }
}
