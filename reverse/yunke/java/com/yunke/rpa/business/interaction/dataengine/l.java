package com.yunke.rpa.business.interaction.dataengine;
public final class l implements kotlinx.coroutines.flow.d {
    public final synthetic com.yunke.rpa.business.interaction.dataengine.o a;

    public l(com.yunke.rpa.business.interaction.dataengine.o p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(java.util.List p7, kotlin.coroutines.c p8)
    {
        com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$3$2$emit$1 v0_2;
        if (!(p8 instanceof com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$3$2$emit$1)) {
            v0_2 = new com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$3$2$emit$1(this, p8);
        } else {
            v0_2 = ((com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$3$2$emit$1) p8);
            Object v1_2 = ((com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$3$2$emit$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$3$2$emit$1) p8).label = (v1_2 - -2147483648);
            }
        }
        kotlin.l v6_2;
        com.yunke.rpa.business.interaction.dataengine.o v7_2;
        Object v8_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.interaction.msgparser.l v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v8_1);
            if (p7 != null) {
                v7_2 = this.a;
                v6_2 = p7.iterator();
                while (v6_2.hasNext()) {
                    Object v8_5 = ((com.yunke.api.live.model.YKDanmakuMessage) v6_2.next());
                    if (v8_5.getLivePlatform() == com.yunke.api.live.model.LivePlatform.TIKTOK) {
                        com.yunke.rpa.business.interaction.msgparser.l v2_7 = ((com.yunke.rpa.business.interaction.msgparser.l) v7_2.h.getValue());
                        v0_2.L$0 = v7_2;
                        v0_2.L$1 = v6_2;
                        v0_2.label = 1;
                        v8_1 = v2_7.b(v8_5, v0_2);
                        if (v8_1 == v1_1) {
                            return v1_1;
                        } else {
                            Object v8_2 = ((java.util.List) v8_1);
                            if (v8_2.isEmpty()) {
                            } else {
                                v7_2.b.invoke(v8_2);
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v6_3 = new IllegalStateException;
                v6_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_3;
            } else {
                v6_2 = ((java.util.Iterator) v0_2.L$1);
                v7_2 = ((com.yunke.rpa.business.interaction.dataengine.o) v0_2.L$0);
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
