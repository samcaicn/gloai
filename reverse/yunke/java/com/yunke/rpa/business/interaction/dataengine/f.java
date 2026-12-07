package com.yunke.rpa.business.interaction.dataengine;
public final class f implements kotlinx.coroutines.flow.d {
    public final synthetic com.yunke.rpa.business.interaction.dataengine.g a;

    public f(com.yunke.rpa.business.interaction.dataengine.g p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(kotlin.Pair p7, kotlin.coroutines.c p8)
    {
        com.yunke.rpa.business.interaction.dataengine.TaoBaoInteractionDataEngine$start$2$1$emit$1 v0_2;
        if (!(p8 instanceof com.yunke.rpa.business.interaction.dataengine.TaoBaoInteractionDataEngine$start$2$1$emit$1)) {
            v0_2 = new com.yunke.rpa.business.interaction.dataengine.TaoBaoInteractionDataEngine$start$2$1$emit$1(this, p8);
        } else {
            v0_2 = ((com.yunke.rpa.business.interaction.dataengine.TaoBaoInteractionDataEngine$start$2$1$emit$1) p8);
            Object v1_2 = ((com.yunke.rpa.business.interaction.dataengine.TaoBaoInteractionDataEngine$start$2$1$emit$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.dataengine.TaoBaoInteractionDataEngine$start$2$1$emit$1) p8).label = (v1_2 - -2147483648);
            }
        }
        j4.l v6_6;
        kotlin.l v8_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        String v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v8_1);
            if (p7 != null) {
                String v2_2 = new StringBuilder();
                v2_2.append("淘宝观众进入消息：");
                v2_2.append(p7);
                Object[] v4_2 = new Object[0];
                timber.log.Timber.a.a(v2_2.toString(), v4_2);
                j4.l v6_1 = this.a;
                kotlin.l v8_3 = v6_1.b;
                j4.l v6_4 = ((com.yunke.rpa.business.interaction.msgparser.k) v6_1.f.getValue());
                String v2_5 = ((String) p7.getFirst());
                String v7_2 = ((String) p7.getSecond());
                v0_2.L$0 = v8_3;
                v0_2.label = 1;
                j4.l v6_5 = v6_4.b(v2_5, v7_2, v0_2);
                if (v6_5 != v1_1) {
                    v8_1 = v6_5;
                    v6_6 = v8_3;
                } else {
                    return v1_1;
                }
            } else {
                return kotlin.l.a;
            }
        } else {
            if (v2_0 != 1) {
                j4.l v6_8 = new IllegalStateException;
                v6_8("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_8;
            } else {
                v6_6 = ((j4.l) v0_2.L$0);
                kotlin.e.b(v8_1);
            }
        }
        v6_6.invoke(v8_1);
        return kotlin.l.a;
    }

    public final bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.a(((kotlin.Pair) p1), p2);
    }
}
