package com.yunke.rpa.business.newinteraction.producer;
public final class c extends com.yunke.rpa.business.newinteraction.producer.d {
    public final int b;
    public final com.yunke.api.live.model.LivePlatform c;
    public final kotlinx.coroutines.m0 d;
    public final kotlin.c e;
    public kotlinx.coroutines.u1 f;
    public final java.util.List g;

    public c(int p11, com.yunke.api.live.model.LivePlatform p12, kotlinx.coroutines.m0 p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "scope");
        this.b = p11;
        this.c = p12;
        this.d = p13;
        this.e = kotlin.d.a(com.yunke.rpa.business.newinteraction.producer.BaiduAiInteractionProducer$hbxDataRepository$2.INSTANCE);
        String v2 = "2";
        String v4 = "4";
        String v6 = "6";
        this.g = kotlin.collections.o.m(new String[] {"来了", "。"}));
        return;
    }

    public final Object a(String p6, kotlin.coroutines.jvm.internal.ContinuationImpl p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.rpa.business.newinteraction.producer.BaiduAiInteractionProducer$onPushContent$1)) {
            v0_2 = new com.yunke.rpa.business.newinteraction.producer.BaiduAiInteractionProducer$onPushContent$1(this, p7);
        } else {
            v0_2 = ((com.yunke.rpa.business.newinteraction.producer.BaiduAiInteractionProducer$onPushContent$1) p7);
            Object v1_2 = ((com.yunke.rpa.business.newinteraction.producer.BaiduAiInteractionProducer$onPushContent$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.newinteraction.producer.BaiduAiInteractionProducer$onPushContent$1) p7).label = (v1_2 - -2147483648);
            }
        }
        Object[] v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        try {
            if (v2_0 == 0) {
                kotlin.e.b(v7_1);
                Object[] v7_4 = ((com.yunke.rpa.data.b) this.e.getValue());
                Boolean v5_1 = this.b;
                v0_2.L$0 = p6;
                v0_2.label = 1;
                if (v7_4.c(v5_1, p6, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    Boolean v5_3 = new IllegalStateException;
                    v5_3("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_3;
                } else {
                    p6 = ((String) v0_2.L$0);
                    kotlin.e.b(v7_1);
                }
            }
        } catch (Boolean v5_5) {
            Object[] v7_5 = new Object[0];
            timber.log.Timber.a.t(v5_5, "onPushContent", v7_5);
            return d4.a.a(0);
        }
        Object[] v7_7 = new StringBuilder();
        v7_7.append("onPushContent：");
        v7_7.append(p6);
        Object[] v7_8 = new Object[0];
        timber.log.Timber.a.a(v7_7.toString(), v7_8);
        return d4.a.a(1);
    }

    public final void b()
    {
        this.a = 1;
        if ((this.c == com.yunke.api.live.model.LivePlatform.WX_VIDEO) && (com.yunke.api.home.e.a.s())) {
            this.f = kotlinx.coroutines.g.b(this.d, 0, 0, new com.yunke.rpa.business.newinteraction.producer.BaiduAiInteractionProducer$start$1(this, 0), 3, 0);
        }
        return;
    }

    public final void c(com.yunke.rpa.model.db.AudienceEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "entity");
        kotlinx.coroutines.g.b(this.d, 0, 0, new com.yunke.rpa.business.newinteraction.producer.BaiduAiInteractionProducer$onNewEnter$1(this, p8, 0), 3, 0);
        return;
    }

    public final void d(com.yunke.rpa.model.db.BarrageEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "barrageEntity");
        int v0_5 = p8.getMsgType();
        if ((v0_5 == 0) || (v0_5.intValue() != 1)) {
            if (!this.g.contains(p8.getMsg())) {
                kotlinx.coroutines.g.b(this.d, 0, 0, new com.yunke.rpa.business.newinteraction.producer.BaiduAiInteractionProducer$onNewComment$1(this, p8, 0), 3, 0);
                return;
            } else {
                String v8_1 = p8.getMsg();
                int v0_6 = new StringBuilder();
                v0_6.append("onNewComment 过滤过于简单的数字：");
                v0_6.append(v8_1);
                int v0_8 = new Object[0];
                timber.log.Timber.a.a(v0_6.toString(), v0_8);
                return;
            }
        } else {
            return;
        }
    }

    public final void e(com.yunke.rpa.model.db.FollowEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "entity");
        kotlinx.coroutines.g.b(this.d, 0, 0, new com.yunke.rpa.business.newinteraction.producer.BaiduAiInteractionProducer$onNewFollow$1(this, p8, 0), 3, 0);
        return;
    }

    public final void f(com.yunke.rpa.model.db.LikeEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "entity");
        kotlinx.coroutines.g.b(this.d, 0, 0, new com.yunke.rpa.business.newinteraction.producer.BaiduAiInteractionProducer$onNewLike$1(this, p8, 0), 3, 0);
        return;
    }
}
