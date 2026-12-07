package com.yunke.rpa.business.interaction.dataengine;
public final class p0 implements kotlinx.coroutines.flow.d {
    public final synthetic com.yunke.rpa.business.interaction.dataengine.r0 a;

    public p0(com.yunke.rpa.business.interaction.dataengine.r0 p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(java.util.List p7, kotlin.coroutines.c p8)
    {
        com.yunke.rpa.business.interaction.dataengine.LazadaRPAInteractionDataEngine$start$1$2$emit$1 v0_2;
        if (!(p8 instanceof com.yunke.rpa.business.interaction.dataengine.LazadaRPAInteractionDataEngine$start$1$2$emit$1)) {
            v0_2 = new com.yunke.rpa.business.interaction.dataengine.LazadaRPAInteractionDataEngine$start$1$2$emit$1(this, p8);
        } else {
            v0_2 = ((com.yunke.rpa.business.interaction.dataengine.LazadaRPAInteractionDataEngine$start$1$2$emit$1) p8);
            Object v1_2 = ((com.yunke.rpa.business.interaction.dataengine.LazadaRPAInteractionDataEngine$start$1$2$emit$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.dataengine.LazadaRPAInteractionDataEngine$start$1$2$emit$1) p8).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.business.interaction.dataengine.r0 v2_1;
        j4.l v6_4;
        java.util.Iterator v7_1;
        Object v8_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.interaction.dataengine.r0 v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v8_1);
            if (p7 != null) {
                j4.l v6_1 = this.a;
                v7_1 = p7.iterator();
                v2_1 = v6_1;
                while (v7_1.hasNext()) {
                    j4.l v6_8 = ((com.yunke.api.live.model.YKDanmakuMessage) v7_1.next());
                    if (v6_8.getLivePlatform() == com.yunke.api.live.model.LivePlatform.DY) {
                        Object v8_3 = v2_1.b;
                        com.yunke.rpa.business.interaction.msgparser.g v4_3 = ((com.yunke.rpa.business.interaction.msgparser.g) v2_1.e.getValue());
                        j4.l v6_9 = v6_8.getText();
                        v0_2.L$0 = v2_1;
                        v0_2.L$1 = v7_1;
                        v0_2.L$2 = v8_3;
                        v0_2.label = 1;
                        j4.l v6_10 = v4_3.b(v6_9, v0_2);
                        if (v6_10 != v1_1) {
                            v8_1 = v6_10;
                            v6_4 = v8_3;
                            v6_4.invoke(v8_1);
                        } else {
                            return v1_1;
                        }
                    }
                }
            }
        } else {
            if (v2_0 != 1) {
                j4.l v6_2 = new IllegalStateException;
                v6_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_2;
            } else {
                v6_4 = ((j4.l) v0_2.L$2);
                v7_1 = ((java.util.Iterator) v0_2.L$1);
                v2_1 = ((com.yunke.rpa.business.interaction.dataengine.r0) v0_2.L$0);
                kotlin.e.b(v8_1);
            }
        }
        return kotlin.l.a;
    }

    public final bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.a(((java.util.List) p1), p2);
    }
}
