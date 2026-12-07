package com.yunke.rpa.business.interaction.dataengine;
public final class n implements kotlinx.coroutines.flow.d {
    public final synthetic com.yunke.rpa.business.interaction.dataengine.o a;

    public n(com.yunke.rpa.business.interaction.dataengine.o p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(java.util.List p8, kotlin.coroutines.c p9)
    {
        com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$4$1$emit$1 v0_2;
        if (!(p9 instanceof com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$4$1$emit$1)) {
            v0_2 = new com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$4$1$emit$1(this, p9);
        } else {
            v0_2 = ((com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$4$1$emit$1) p9);
            Object v1_2 = ((com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$4$1$emit$1) p9).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$4$1$emit$1) p9).label = (v1_2 - -2147483648);
            }
        }
        java.util.ArrayList v9_4;
        java.util.ArrayList v9_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.h0 v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v9_1);
            if ((p8 != null) && (!p8.isEmpty())) {
                v9_4 = new java.util.ArrayList();
                kotlinx.coroutines.h0 v2_1 = kotlinx.coroutines.x0.b();
                com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$4$1$1 v4_1 = new com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$4$1$1(p8, this.a, v9_4, 0);
                v0_2.L$0 = this;
                v0_2.L$1 = v9_4;
                v0_2.label = 1;
                if (kotlinx.coroutines.g.e(v2_1, v4_1, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                return kotlin.l.a;
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v7_2 = new IllegalStateException;
                v7_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v7_2;
            } else {
                kotlin.l v7_4 = ((java.util.List) v0_2.L$1);
                Object v8_4 = ((com.yunke.rpa.business.interaction.dataengine.n) v0_2.L$0);
                kotlin.e.b(v9_1);
                v9_4 = v7_4;
                this = v8_4;
            }
        }
        this.a.b.invoke(v9_4);
        return kotlin.l.a;
    }

    public final bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.a(((java.util.List) p1), p2);
    }
}
