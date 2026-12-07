package com.yunke.rpa.business.interaction.dataengine;
public final class s implements kotlinx.coroutines.flow.d {
    public final synthetic com.yunke.rpa.business.interaction.dataengine.w a;

    public s(com.yunke.rpa.business.interaction.dataengine.w p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(kotlin.Pair p6, kotlin.coroutines.c p7)
    {
        com.yunke.rpa.business.interaction.dataengine.XHSInteractionDataEngine$start$1$2$emit$1 v0_2;
        if (!(p7 instanceof com.yunke.rpa.business.interaction.dataengine.XHSInteractionDataEngine$start$1$2$emit$1)) {
            v0_2 = new com.yunke.rpa.business.interaction.dataengine.XHSInteractionDataEngine$start$1$2$emit$1(this, p7);
        } else {
            v0_2 = ((com.yunke.rpa.business.interaction.dataengine.XHSInteractionDataEngine$start$1$2$emit$1) p7);
            Object v1_2 = ((com.yunke.rpa.business.interaction.dataengine.XHSInteractionDataEngine$start$1$2$emit$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.dataengine.XHSInteractionDataEngine$start$1$2$emit$1) p7).label = (v1_2 - -2147483648);
            }
        }
        j4.l v5_6;
        kotlin.l v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        String v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v7_1);
            if (p6 != null) {
                j4.l v5_1 = this.a;
                kotlin.l v7_2 = v5_1.b;
                j4.l v5_4 = ((com.yunke.rpa.business.interaction.msgparser.o) v5_1.e.getValue());
                String v2_2 = ((String) p6.getFirst());
                String v6_2 = ((String) p6.getSecond());
                v0_2.L$0 = v7_2;
                v0_2.label = 1;
                j4.l v5_5 = v5_4.a(v2_2, v6_2, v0_2);
                if (v5_5 != v1_1) {
                    v7_1 = v5_5;
                    v5_6 = v7_2;
                    v5_6.invoke(v7_1);
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                j4.l v5_7 = new IllegalStateException;
                v5_7("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_7;
            } else {
                v5_6 = ((j4.l) v0_2.L$0);
                kotlin.e.b(v7_1);
            }
        }
        return kotlin.l.a;
    }

    public final bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.a(((kotlin.Pair) p1), p2);
    }
}
