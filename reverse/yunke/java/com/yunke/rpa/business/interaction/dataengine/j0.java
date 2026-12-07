package com.yunke.rpa.business.interaction.dataengine;
public final class j0 implements kotlinx.coroutines.flow.d {
    public final synthetic com.yunke.rpa.business.interaction.dataengine.o0 a;

    public j0(com.yunke.rpa.business.interaction.dataengine.o0 p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(okio.ByteString p5, kotlin.coroutines.c p6)
    {
        com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$listenMessage$1$2$emit$1 v0_2;
        if (!(p6 instanceof com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$listenMessage$1$2$emit$1)) {
            v0_2 = new com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$listenMessage$1$2$emit$1(this, p6);
        } else {
            v0_2 = ((com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$listenMessage$1$2$emit$1) p6);
            Object v1_2 = ((com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$listenMessage$1$2$emit$1) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$listenMessage$1$2$emit$1) p6).label = (v1_2 - -2147483648);
            }
        }
        Object v6_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        boolean v2_0 = v0_2.label;
        if (!v2_0) {
            kotlin.e.b(v6_1);
            if (p5) {
                Object v6_2 = this.a;
                if (v6_2.g) {
                    Object v6_5 = ((com.yunke.rpa.business.interaction.msgparser.f) v6_2.j.getValue());
                    v0_2.L$0 = this;
                    v0_2.label = 1;
                    v6_1 = v6_5.a(p5, v0_2);
                    if (v6_1 == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.l.a;
                }
            } else {
                return kotlin.l.a;
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v4_3 = new IllegalStateException;
                v4_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_3;
            } else {
                this = ((com.yunke.rpa.business.interaction.dataengine.j0) v0_2.L$0);
                kotlin.e.b(v6_1);
            }
        }
        Object v6_6 = ((java.util.List) v6_1);
        if (!v6_6.isEmpty()) {
            this.a.b.invoke(v6_6);
            return kotlin.l.a;
        } else {
            return kotlin.l.a;
        }
    }

    public final bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.a(((okio.ByteString) p1), p2);
    }
}
