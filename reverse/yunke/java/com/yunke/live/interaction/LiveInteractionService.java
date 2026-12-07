package com.yunke.live.interaction;
public final class LiveInteractionService {
    public static final com.yunke.live.interaction.LiveInteractionService$Companion Companion;
    public final com.yunke.api.live.model.LiveInfo a;
    public final j4.l b;
    public final j4.l c;
    public final j4.a d;
    public final kotlinx.coroutines.m0 e;
    public final com.yunke.live.interaction.LiveMetricsTracker f;
    public com.yunke.rpa.business.newinteraction.producer.b g;
    public com.yunke.rpa.business.newinteraction.producer.d h;
    public final com.yunke.live.interaction.frequency.BarrageFrequencyController i;
    public final com.yunke.live.interaction.filter.BarrageFilterManager j;
    public final com.yunke.live.interaction.filter.ReplyPostFilter k;
    public final com.yunke.live.interaction.BarrageKeywordReplyHandler l;
    public final com.yunke.live.interaction.BarrageLLMReplyHandler m;
    public final com.yunke.live.interaction.EnhancedUserActionReplyHandler n;

    static LiveInteractionService()
    {
        com.yunke.live.interaction.LiveInteractionService.Companion = new com.yunke.live.interaction.LiveInteractionService$Companion(0);
        return;
    }

    public LiveInteractionService(com.yunke.api.live.model.LiveInfo p22, j4.l p23, j4.l p24, j4.a p25, kotlinx.coroutines.m0 p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "onAddRpaTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "onAddAudioTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "getRpaQueueSize");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "scope");
        com.yunke.live.interaction.LiveInteractionService v0_1 = ;
v0_1.a = p22;
        v0_1.b = p23;
        v0_1.c = p24;
        v0_1.d = p25;
        v0_1.e = p26;
        com.yunke.api.live.model.LivePlatform v4_5 = p22.getLiveTaskId();
        if (v4_5 == null) {
            v4_5 = "-";
        }
        kotlinx.coroutines.m0 v11;
        com.yunke.live.interaction.LiveMetricsTracker v12;
        int v3_1;
        com.yunke.live.interaction.LiveMetricsTracker v6_2 = new com.yunke.live.interaction.LiveMetricsTracker(v4_5, p26);
        v0_1.f = v6_2;
        com.yunke.api.live.model.LivePlatform v4_6 = p22.getInteractionNewRule();
        com.yunke.rpa.business.newinteraction.producer.c v9_0 = 0;
        if ((v4_6 == null) || (v4_6.isAIWarmupOpen() != 1)) {
            v12 = v6_2;
            v11 = p26;
            v3_1 = 0;
        } else {
            com.yunke.api.live.model.LivePlatform v4_9 = p22.getTaskInfo().getLivePlatform();
            com.yunke.rpa.business.newinteraction.producer.d v7_1 = v6_2;
            com.yunke.live.interaction.LiveMetricsTracker v6_3 = p22.getInteractionNewRule();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_3);
            v3_1 = new com.yunke.rpa.business.newinteraction.producer.b(v4_9, p23, v6_3, v7_1, p26);
            v12 = v7_1;
            v11 = p26;
        }
        v0_1.g = v3_1;
        int v3_3 = p22.getHumanRoomId();
        if ((v3_3 != 0) && ((v3_3.length() != 0) && (p22.isBaiduDigitalType()))) {
            int v3_6 = p22.getHumanRoomId();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_6);
            v9_0 = new com.yunke.rpa.business.newinteraction.producer.c(Integer.parseInt(v3_6), p22.getTaskInfo().getLivePlatform(), v11);
        }
        v0_1.h = v9_0;
        v0_1.i = new com.yunke.live.interaction.frequency.BarrageFrequencyController(0, 0, 0, 7, 0);
        v0_1.j = new com.yunke.live.interaction.filter.BarrageFilterManager(v11);
        com.yunke.live.interaction.filter.ReplyPostFilter v13_3 = new com.yunke.live.interaction.filter.ReplyPostFilter();
        v0_1.k = v13_3;
        v0_1.l = new com.yunke.live.interaction.BarrageKeywordReplyHandler(p22, p23, p24, 0, v0_1.h, 8, 0);
        v0_1.m = new com.yunke.live.interaction.BarrageLLMReplyHandler(p22, p23, v13_3, 0, v0_1.h, 8, 0);
        v0_1.n = new com.yunke.live.interaction.EnhancedUserActionReplyHandler(p22, p23, p24, p25, v12, v0_1.h, v11);
        return;
    }

    public static final synthetic com.yunke.rpa.business.newinteraction.producer.d a(com.yunke.live.interaction.LiveInteractionService p0)
    {
        return p0.h;
    }

    public static final synthetic com.yunke.live.interaction.filter.BarrageFilterManager b(com.yunke.live.interaction.LiveInteractionService p0)
    {
        return p0.j;
    }

    public static final synthetic com.yunke.live.interaction.frequency.BarrageFrequencyController c(com.yunke.live.interaction.LiveInteractionService p0)
    {
        return p0.i;
    }

    public static final synthetic com.yunke.live.interaction.BarrageKeywordReplyHandler d(com.yunke.live.interaction.LiveInteractionService p0)
    {
        return p0.l;
    }

    public static final synthetic com.yunke.api.live.model.LiveInfo e(com.yunke.live.interaction.LiveInteractionService p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.live.interaction.BarrageLLMReplyHandler f(com.yunke.live.interaction.LiveInteractionService p0)
    {
        return p0.m;
    }

    public static final synthetic com.yunke.live.interaction.EnhancedUserActionReplyHandler g(com.yunke.live.interaction.LiveInteractionService p0)
    {
        return p0.n;
    }

    public final void h(com.yunke.rpa.model.db.AudienceEntity p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "entity");
        if (this.a.getInteractionNewRule() != null) {
            com.yunke.live.interaction.LiveMetricsTracker.f(this.f, 0, 1, 0);
            kotlinx.coroutines.g.b(this.e, 0, 0, new com.yunke.live.interaction.LiveInteractionService$onAudienceEnter$1(this, p11, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void i(com.yunke.rpa.model.db.BarrageEntity p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "barrage");
        if (this.a.getInteractionNewRule() != null) {
            com.yunke.live.interaction.LiveMetricsTracker v0_11 = p13.getMsgType();
            if ((v0_11 == null) || (v0_11.intValue() != 1)) {
                com.yunke.live.interaction.LiveMetricsTracker v0_2 = com.yunke.api.home.e.a;
                if (!v0_2.G(p13.getNickname())) {
                    if (!v0_2.F(p13.getMsg())) {
                        com.yunke.live.interaction.LiveMetricsTracker v0_5 = this.g;
                        if (v0_5 != null) {
                            kotlinx.coroutines.u1 v3_1 = v0_5.f;
                            if (v3_1 != null) {
                                kotlinx.coroutines.u1$a.b(v3_1, 0, 1, 0);
                            }
                            v0_5.f = 0;
                            v0_5.c();
                        }
                        com.yunke.live.interaction.LiveMetricsTracker.h(this.f, 0, 1, 0);
                        kotlinx.coroutines.g.b(this.e, 0, 0, new com.yunke.live.interaction.LiveInteractionService$onBarrageReceived$1(p13, this, 0), 3, 0);
                        return;
                    } else {
                        timber.log.Timber$b v12_2 = timber.log.Timber.a.v("LiveInteractionService");
                        com.yunke.live.interaction.LiveMetricsTracker v0_8 = p13.getNickname();
                        String v13_1 = p13.getMsg();
                        StringBuilder v1_1 = new StringBuilder();
                        v1_1.append("屏蔽词拦截: ");
                        v1_1.append(v0_8);
                        v1_1.append(" ");
                        v1_1.append(v13_1);
                        com.yunke.live.interaction.LiveMetricsTracker v0_9 = new Object[0];
                        v12_2.a(v1_1.toString(), v0_9);
                        return;
                    }
                } else {
                    timber.log.Timber$b v12_4 = timber.log.Timber.a.v("LiveInteractionService");
                    com.yunke.live.interaction.LiveMetricsTracker v0_10 = p13.getNickname();
                    String v13_3 = p13.getMsg();
                    StringBuilder v1_3 = new StringBuilder();
                    v1_3.append("忽略名单拦截: ");
                    v1_3.append(v0_10);
                    v1_3.append(" ");
                    v1_3.append(v13_3);
                    com.yunke.live.interaction.LiveMetricsTracker v0_12 = new Object[0];
                    v12_4.a(v1_3.toString(), v0_12);
                    return;
                }
            }
        }
        return;
    }

    public final void j(com.yunke.rpa.model.db.FollowEntity p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "entity");
        if (this.a.getInteractionNewRule() != null) {
            com.yunke.live.interaction.LiveMetricsTracker.k(this.f, 0, 1, 0);
            kotlinx.coroutines.g.b(this.e, 0, 0, new com.yunke.live.interaction.LiveInteractionService$onFollow$1(this, p11, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void k(com.yunke.rpa.model.db.LikeEntity p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "entity");
        if (this.a.getInteractionNewRule() != null) {
            this.f.l(((int) p9.getCount()));
            kotlinx.coroutines.g.b(this.e, 0, 0, new com.yunke.live.interaction.LiveInteractionService$onLike$1(this, p9, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void l()
    {
        com.yunke.live.interaction.LiveMetricsTracker v0_0 = this.g;
        if (v0_0 != null) {
            v0_0.c();
        }
        com.yunke.live.interaction.LiveMetricsTracker v0_1 = this.h;
        if (v0_1 != null) {
            v0_1.b();
        }
        this.f.n();
        this.n.R();
        return;
    }

    public final void m()
    {
        com.yunke.live.interaction.LiveMetricsTracker v0_0 = this.g;
        if (v0_0 != null) {
            kotlinx.coroutines.u1 v3_2 = v0_0.f;
            if (v3_2 != null) {
                kotlinx.coroutines.u1$a.b(v3_2, 0, 1, 0);
            }
            v0_0.f = 0;
        }
        this.g = 0;
        com.yunke.live.interaction.LiveMetricsTracker v0_5 = this.h;
        if (v0_5 != null) {
            com.yunke.live.interaction.LiveMetricsTracker v0_1 = ((com.yunke.rpa.business.newinteraction.producer.c) v0_5);
            v0_1.a = 0;
            kotlinx.coroutines.u1 v3_1 = v0_1.f;
            if (v3_1 != null) {
                kotlinx.coroutines.u1$a.b(v3_1, 0, 1, 0);
            }
            v0_1.f = 0;
        }
        this.h = 0;
        this.i.b();
        this.j.cleanupAfterLive(this.a);
        this.f.o();
        this.n.V();
        return;
    }
}
