package com.yunke.rpa.business.interaction.dataengine;
public final class s0 implements kotlinx.coroutines.flow.d {
    public final synthetic com.yunke.rpa.business.interaction.dataengine.u0 a;

    public s0(com.yunke.rpa.business.interaction.dataengine.u0 p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(kotlin.Triple p7, kotlin.coroutines.c p8)
    {
        com.yunke.rpa.business.interaction.dataengine.MtInteractionDataEngine$start$1$2$emit$1 v0_2;
        if (!(p8 instanceof com.yunke.rpa.business.interaction.dataengine.MtInteractionDataEngine$start$1$2$emit$1)) {
            v0_2 = new com.yunke.rpa.business.interaction.dataengine.MtInteractionDataEngine$start$1$2$emit$1(this, p8);
        } else {
            v0_2 = ((com.yunke.rpa.business.interaction.dataengine.MtInteractionDataEngine$start$1$2$emit$1) p8);
            Object v1_2 = ((com.yunke.rpa.business.interaction.dataengine.MtInteractionDataEngine$start$1$2$emit$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.dataengine.MtInteractionDataEngine$start$1$2$emit$1) p8).label = (v1_2 - -2147483648);
            }
        }
        j4.l v6_6;
        kotlin.l v8_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        String v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v8_1);
            if (p7 != null) {
                j4.l v6_1 = this.a;
                kotlin.l v8_2 = v6_1.b;
                j4.l v6_4 = ((com.yunke.rpa.business.interaction.msgparser.h) v6_1.e.getValue());
                String v2_2 = ((String) p7.getFirst());
                String v4_1 = ((String) p7.getSecond());
                String v7_2 = ((String) p7.getThird());
                v0_2.L$0 = v8_2;
                v0_2.label = 1;
                j4.l v6_5 = v6_4.a(v2_2, v4_1, v7_2, v0_2);
                if (v6_5 != v1_1) {
                    v8_1 = v6_5;
                    v6_6 = v8_2;
                    v6_6.invoke(v8_1);
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                j4.l v6_7 = new IllegalStateException;
                v6_7("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_7;
            } else {
                v6_6 = ((j4.l) v0_2.L$0);
                kotlin.e.b(v8_1);
            }
        }
        return kotlin.l.a;
    }

    public final bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.a(((kotlin.Triple) p1), p2);
    }
}
