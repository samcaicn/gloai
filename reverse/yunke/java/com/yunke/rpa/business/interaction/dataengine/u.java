package com.yunke.rpa.business.interaction.dataengine;
public final class u implements kotlinx.coroutines.flow.d {
    public final synthetic com.yunke.rpa.business.interaction.dataengine.w a;

    public u(com.yunke.rpa.business.interaction.dataengine.w p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(java.util.List p10, kotlin.coroutines.c p11)
    {
        com.yunke.rpa.business.interaction.dataengine.XHSInteractionDataEngine$start$2$2$emit$1 v0_2;
        if (!(p11 instanceof com.yunke.rpa.business.interaction.dataengine.XHSInteractionDataEngine$start$2$2$emit$1)) {
            v0_2 = new com.yunke.rpa.business.interaction.dataengine.XHSInteractionDataEngine$start$2$2$emit$1(this, p11);
        } else {
            v0_2 = ((com.yunke.rpa.business.interaction.dataengine.XHSInteractionDataEngine$start$2$2$emit$1) p11);
            Object v1_2 = ((com.yunke.rpa.business.interaction.dataengine.XHSInteractionDataEngine$start$2$2$emit$1) p11).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.dataengine.XHSInteractionDataEngine$start$2$2$emit$1) p11).label = (v1_2 - -2147483648);
            }
        }
        j4.l v9_2;
        com.yunke.rpa.business.interaction.dataengine.w v2_1;
        java.util.Iterator v10_1;
        Object v11_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.interaction.dataengine.w v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v11_1);
            if (p10 != null) {
                j4.l v9_3 = this.a;
                v10_1 = p10.iterator();
                v2_1 = v9_3;
                while (v10_1.hasNext()) {
                    j4.l v9_9 = ((com.yunke.api.live.model.YKDanmakuMessage) v10_1.next());
                    if (v9_9.getLivePlatform() == com.yunke.api.live.model.LivePlatform.XHS) {
                        j4.l v9_12 = kotlin.text.StringsKt__StringsKt.U0(v9_9.getText()).toString();
                        if (v9_12.length() != 0) {
                            j4.l v9_13 = com.yunke.rpa.business.scripts.xhs.b.a(v9_12);
                            if (v9_13 != null) {
                                com.yunke.rpa.business.interaction.msgparser.o v4_1 = v9_13.getFirst();
                                String v5_0 = v9_13.getSecond();
                                String v6_1 = new StringBuilder();
                                v6_1.append("解析后：");
                                v6_1.append(v4_1);
                                v6_1.append(", ");
                                v6_1.append(v5_0);
                                String v5_2 = new Object[0];
                                timber.log.Timber.a.k(v6_1.toString(), v5_2);
                                Object v11_5 = v2_1.b;
                                com.yunke.rpa.business.interaction.msgparser.o v4_6 = ((com.yunke.rpa.business.interaction.msgparser.o) v2_1.e.getValue());
                                String v5_4 = ((String) v9_13.getFirst());
                                String v6_2 = "";
                                if (v5_4 == null) {
                                    v5_4 = "";
                                }
                                j4.l v9_15 = ((String) v9_13.getSecond());
                                if (v9_15 != null) {
                                    v6_2 = v9_15;
                                }
                                v0_2.L$0 = v2_1;
                                v0_2.L$1 = v10_1;
                                v0_2.L$2 = v11_5;
                                v0_2.label = 1;
                                j4.l v9_1 = v4_6.a(v5_4, v6_2, v0_2);
                                if (v9_1 != v1_1) {
                                    v11_1 = v9_1;
                                    v9_2 = v11_5;
                                    v9_2.invoke(v11_1);
                                } else {
                                    return v1_1;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 != 1) {
                j4.l v9_4 = new IllegalStateException;
                v9_4("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_4;
            } else {
                v9_2 = ((j4.l) v0_2.L$2);
                v10_1 = ((java.util.Iterator) v0_2.L$1);
                v2_1 = ((com.yunke.rpa.business.interaction.dataengine.w) v0_2.L$0);
                kotlin.e.b(v11_1);
            }
        }
        return kotlin.l.a;
    }

    public final bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.a(((java.util.List) p1), p2);
    }
}
