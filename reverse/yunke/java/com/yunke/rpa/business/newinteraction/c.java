package com.yunke.rpa.business.newinteraction;
public final class c {
    public final com.yunke.api.live.model.LiveInfo a;
    public final kotlin.c b;
    public final com.yunke.rpa.business.newinteraction.producer.i c;
    public final com.yunke.rpa.business.newinteraction.producer.old.f d;
    public final com.yunke.rpa.business.newinteraction.consumer.i e;
    public final com.yunke.rpa.business.newinteraction.consumer.f f;
    public final com.yunke.rpa.business.newinteraction.consumer.c g;
    public final com.yunke.rpa.business.datareport.d h;
    public com.yunke.rpa.business.datareport.e i;
    public final com.yunke.rpa.business.newinteraction.g j;

    public c(com.yunke.api.live.model.LiveInfo p8)
    {
        long v3_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "liveInfo");
        this.a = p8;
        kotlinx.coroutines.m0 v0_4 = kotlin.d.a(com.yunke.rpa.business.newinteraction.NewInteractionService$internalDefaultScope$2.INSTANCE);
        this.b = v0_4;
        long v3_3 = new com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue();
        com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue v5_1 = new com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue();
        com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v4_1 = new com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue();
        this.c = new com.yunke.rpa.business.newinteraction.producer.i(p8, v3_3, v4_1, v5_1, new com.yunke.rpa.business.newinteraction.NewInteractionService$interactionProducer$1(this));
        this.d = new com.yunke.rpa.business.newinteraction.producer.old.f(p8, v3_3, v4_1, v5_1, new com.yunke.rpa.business.newinteraction.NewInteractionService$oldInteractionProducer$1(this));
        this.e = new com.yunke.rpa.business.newinteraction.consumer.i(p8, v3_3);
        this.f = new com.yunke.rpa.business.newinteraction.consumer.f(p8, v5_1);
        if (!p8.getTaskInfo().isLiveAction()) {
            v3_0 = 0;
        } else {
            v3_0 = 1;
            if (p8.getInteractionAudioPlayMode() != 1) {
            }
        }
        this.g = new com.yunke.rpa.business.newinteraction.consumer.c(v4_1, v3_0);
        this.h = new com.yunke.rpa.business.datareport.d(p8, System.currentTimeMillis());
        this.j = new com.yunke.rpa.business.newinteraction.g(p8, ((kotlinx.coroutines.m0) v0_4.getValue()), new com.yunke.rpa.business.newinteraction.NewInteractionService$remoteRuleChangeManager$1(this));
        return;
    }

    public final void a()
    {
        timber.log.Timber$a v0_0 = timber.log.Timber.a;
        StringBuilder v2_7 = new Object[0];
        v0_0.a("关键词", v2_7);
        StringBuilder v2_12 = this.a.getHbxUseInteractionType();
        String v3_14 = new StringBuilder();
        v3_14.append("hbxUseInteractionType = ");
        v3_14.append(v2_12);
        String v3_2 = new Object[0];
        v0_0.a(v3_14.toString(), v3_2);
        timber.log.Timber$a v0_3 = this.a.getInteractionNewRule();
        if (v0_3 != null) {
            timber.log.Timber$a v0_4 = v0_3.getDanmuRule();
            if (v0_4 != null) {
                timber.log.Timber$a v0_5 = v0_4.getInteractions();
                if (v0_5 != null) {
                    timber.log.Timber$a v0_6 = v0_5.iterator();
                    while (v0_6.hasNext()) {
                        StringBuilder v2_3 = ((com.yunke.api.live.model.InteractionActionDetail) v0_6.next());
                        String v4_1 = v2_3.getKeyword();
                        StringBuilder v2_4 = v2_3.getReplyDetail();
                        StringBuilder v5_1 = new StringBuilder();
                        v5_1.append(v4_1);
                        v5_1.append(" : ");
                        v5_1.append(v2_4);
                        String v4_3 = new Object[0];
                        timber.log.Timber.a.a(v5_1.toString(), v4_3);
                    }
                }
            }
        }
        timber.log.Timber$a v0_8 = this.a.getInteractionNewRule();
        if (v0_8 != null) {
            timber.log.Timber$a v0_9 = v0_8.getLikeRule();
            if (v0_9 != null) {
                String v3_5 = new StringBuilder();
                v3_5.append("likeRule=");
                v3_5.append(v0_9);
                String v3_6 = new Object[0];
                timber.log.Timber.a.a(v3_5.toString(), v3_6);
            }
        }
        timber.log.Timber$a v0_12 = this.a.getInteractionNewRule();
        if (v0_12 != null) {
            timber.log.Timber$a v0_13 = v0_12.getDurationRule();
            if (v0_13 != null) {
                String v3_8 = new StringBuilder();
                v3_8.append("durationRule=");
                v3_8.append(v0_13);
                String v3_9 = new Object[0];
                timber.log.Timber.a.a(v3_8.toString(), v3_9);
            }
        }
        timber.log.Timber$a v0_16 = this.a.getInteractionNewRule();
        if (v0_16 != null) {
            timber.log.Timber$a v0_17 = v0_16.getFollowRule();
            if (v0_17 != null) {
                String v3_11 = new StringBuilder();
                v3_11.append("followRule=");
                v3_11.append(v0_17);
                String v3_13 = new Object[0];
                timber.log.Timber.a.a(v3_11.toString(), v3_13);
            }
        }
        timber.log.Timber$a v0_20 = this.a.getInteractionNewRule();
        if (v0_20 != null) {
            timber.log.Timber$a v0_21 = v0_20.getEnterRule();
            if (v0_21 != null) {
                String v3_16 = new StringBuilder();
                v3_16.append("enterRule=");
                v3_16.append(v0_21);
                String v3_17 = new Object[0];
                timber.log.Timber.a.a(v3_16.toString(), v3_17);
            }
        }
        String v6_2 = this.a.getInteractionNewRule();
        if (v6_2 != null) {
            String v6_3 = v6_2.getBeforeCloseRule();
            if (v6_3 != null) {
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("beforeCloseRule=");
                v2_1.append(v6_3);
                Object[] v1_1 = new Object[0];
                timber.log.Timber.a.a(v2_1.toString(), v1_1);
            }
        }
        return;
    }

    public final void b()
    {
        com.yunke.rpa.business.newinteraction.consumer.f v0_0 = timber.log.Timber.a;
        long v2_3 = new Object[0];
        v0_0.k("start", v2_3);
        this.a();
        com.yunke.rpa.business.newinteraction.b.a.setValue(0);
        com.yunke.rpa.business.newinteraction.b.b.setValue(0);
        com.yunke.rpa.business.newinteraction.b.c.setValue(Long.valueOf(0));
        this.h.f();
        this.e.c();
        if ((!com.yunke.api.home.e.a.p()) && (this.a.getRoomType() != com.yunke.api.live.model.RoomType.CAMERA_SCENE)) {
            this.d.h();
            com.yunke.api.live.model.LiveInfo v1_1 = new Object[0];
            v0_0.k("oldInteractionProducer", v1_1);
        } else {
            this.c.b();
            com.yunke.api.live.model.LiveInfo v1_2 = new Object[0];
            v0_0.k("interactionProducer", v1_2);
        }
        this.g.b();
        com.yunke.rpa.business.newinteraction.consumer.f v0_2 = this.j;
        if (v0_2.a.getInteractionNewRule() == null) {
            if (v0_2.a.getTaskInfo().isLocalTask()) {
                v0_2.f = kotlinx.coroutines.g.b(v0_2.b, 0, 0, new com.yunke.rpa.business.newinteraction.RemoteRuleChangeManager$subscribe$1(v0_2, 0), 3, 0);
            }
        } else {
            com.yunke.api.live.model.LiveInfo v1_6 = v0_2.a.getInteractionNewRule();
            if ((v1_6 == null) || (v1_6.isRemoteReply())) {
            }
        }
        com.yunke.rpa.business.newinteraction.consumer.f v0_4 = this.a.getHumanRoomId();
        if ((v0_4 != null) && (v0_4.length() != 0)) {
            this.f.b();
        }
        com.yunke.api.live.model.LiveInfo v1_12 = this.a;
        long v2_14 = v1_12.getTaskInfo().getTaskId();
        String v4_5 = this.a.getLiveTaskId();
        if (v4_5 == null) {
            v4_5 = "";
        }
        com.yunke.rpa.business.newinteraction.consumer.f v0_8 = new com.yunke.rpa.business.datareport.e(v1_12, v2_14, v4_5);
        v0_8.d();
        this.i = v0_8;
        return;
    }

    public final void c()
    {
        String v3_11 = timber.log.Timber.a;
        int v5_0 = new Object[0];
        v3_11.k("stop", v5_0);
        try {
            try {
                com.yunke.rpa.business.newinteraction.b.a.setValue(0);
                com.yunke.rpa.business.newinteraction.b.b.setValue(0);
                com.yunke.rpa.business.newinteraction.b.c.setValue(Long.valueOf(0));
                Object[] v9_21 = new StringBuilder();
                v9_21.append("InteractionTaskManager");
                v9_21.append(" stop");
                Object[] v10_20 = new Object[0];
                v3_11.k(v9_21.toString(), v10_20);
            } catch (String v3_10) {
                Object[] v10_22 = new StringBuilder();
                v10_22.append("stop ");
                v10_22.append("InteractionTaskManager");
                v10_22.append(" failed");
                Object[] v10_23 = new Object[0];
                timber.log.Timber.a.t(v3_10, v10_22.toString(), v10_23);
            }
            try {
                this.j.c();
                Object[] v9_26 = new StringBuilder();
                v9_26.append("remoteRuleChangeManager");
                v9_26.append(" stop");
                Object[] v10_24 = new Object[0];
                timber.log.Timber.a.k(v9_26.toString(), v10_24);
            } catch (StringBuilder v8_26) {
                Object[] v10_26 = new StringBuilder();
                v10_26.append("stop ");
                v10_26.append("remoteRuleChangeManager");
                v10_26.append(" failed");
                Object[] v10_27 = new Object[0];
                timber.log.Timber.a.t(v8_26, v10_26.toString(), v10_27);
            }
            try {
                this.c.c();
                Object[] v9_30 = new StringBuilder();
                v9_30.append("interactionProducer");
                v9_30.append(" stop");
                Object[] v10_28 = new Object[0];
                timber.log.Timber.a.k(v9_30.toString(), v10_28);
            } catch (StringBuilder v8_29) {
                Object[] v10_30 = new StringBuilder();
                v10_30.append("stop ");
                v10_30.append("interactionProducer");
                v10_30.append(" failed");
                Object[] v10_31 = new Object[0];
                timber.log.Timber.a.t(v8_29, v10_30.toString(), v10_31);
            }
            try {
                this.d.i();
                Object[] v9_34 = new StringBuilder();
                v9_34.append("oldInteractionProducer");
                v9_34.append(" stop");
                Object[] v10_32 = new Object[0];
                timber.log.Timber.a.k(v9_34.toString(), v10_32);
            } catch (StringBuilder v8_32) {
                Object[] v10_0 = new StringBuilder();
                v10_0.append("stop ");
                v10_0.append("oldInteractionProducer");
                v10_0.append(" failed");
                Object[] v10_1 = new Object[0];
                timber.log.Timber.a.t(v8_32, v10_0.toString(), v10_1);
            }
            try {
                this.e.h();
                Object[] v9_2 = new StringBuilder();
                v9_2.append("rpaInteractionConsumer");
                v9_2.append(" stop");
                Object[] v10_2 = new Object[0];
                timber.log.Timber.a.k(v9_2.toString(), v10_2);
            } catch (StringBuilder v8_3) {
                Object[] v10_4 = new StringBuilder();
                v10_4.append("stop ");
                v10_4.append("rpaInteractionConsumer");
                v10_4.append(" failed");
                Object[] v10_5 = new Object[0];
                timber.log.Timber.a.t(v8_3, v10_4.toString(), v10_5);
            }
            try {
                StringBuilder v8_4 = this.g;
                v8_4.e = 0;
                StringBuilder v8_6 = v8_4.c.getValue();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "getValue(...)");
                ((java.util.concurrent.ExecutorService) v8_6).shutdown();
                Object[] v9_8 = new StringBuilder();
                v9_8.append("audioInteractionConsumer");
                v9_8.append(" stop");
                Object[] v10_6 = new Object[0];
                timber.log.Timber.a.k(v9_8.toString(), v10_6);
            } catch (StringBuilder v8_9) {
                Object[] v10_8 = new StringBuilder();
                v10_8.append("stop ");
                v10_8.append("audioInteractionConsumer");
                v10_8.append(" failed");
                Object[] v10_9 = new Object[0];
                timber.log.Timber.a.t(v8_9, v10_8.toString(), v10_9);
            }
            try {
                this.h.g();
                Object[] v9_13 = new StringBuilder();
                v9_13.append("livingDataReportService");
                v9_13.append(" stop");
                Object[] v10_11 = new Object[0];
                timber.log.Timber.a.k(v9_13.toString(), v10_11);
            } catch (StringBuilder v8_12) {
                Object[] v10_13 = new StringBuilder();
                v10_13.append("stop ");
                v10_13.append("livingDataReportService");
                v10_13.append(" failed");
                Object[] v10_15 = new Object[0];
                timber.log.Timber.a.t(v8_12, v10_13.toString(), v10_15);
            }
            try {
                this.f.f();
                Object[] v9_17 = new StringBuilder();
                v9_17.append("digitalInteractionConsumer");
                v9_17.append(" stop");
                Object[] v10_16 = new Object[0];
                timber.log.Timber.a.k(v9_17.toString(), v10_16);
            } catch (StringBuilder v8_15) {
                Object[] v10_18 = new StringBuilder();
                v10_18.append("stop ");
                v10_18.append("digitalInteractionConsumer");
                v10_18.append(" failed");
                Object[] v10_19 = new Object[0];
                timber.log.Timber.a.t(v8_15, v10_18.toString(), v10_19);
            }
            StringBuilder v8_16 = this.i;
            if (v8_16 != null) {
                v8_16.d = 0;
                Object[] v9_22 = new Object[0];
                timber.log.Timber.a.k("stop", v9_22);
            }
            StringBuilder v8_21 = new StringBuilder();
            v8_21.append("liveBarrageDataReportingService");
            v8_21.append(" stop");
            StringBuilder v8_22 = new Object[0];
            timber.log.Timber.a.k(v8_21.toString(), v8_22);
            kotlinx.coroutines.n0.c(((kotlinx.coroutines.m0) this.b.getValue()), 0, 1, 0);
            return;
        } catch (String v0_2) {
            kotlinx.coroutines.n0.c(((kotlinx.coroutines.m0) this.b.getValue()), 0, 1, 0);
            throw v0_2;
        }
    }
}
