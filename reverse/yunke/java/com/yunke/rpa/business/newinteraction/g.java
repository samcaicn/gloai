package com.yunke.rpa.business.newinteraction;
public final class g {
    public final com.yunke.api.live.model.LiveInfo a;
    public final kotlinx.coroutines.m0 b;
    public final j4.a c;
    public final kotlin.c d;
    public final long e;
    public kotlinx.coroutines.u1 f;

    public g(com.yunke.api.live.model.LiveInfo p2, kotlinx.coroutines.m0 p3, j4.a p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "scope");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onRuleChange");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = kotlin.d.a(com.yunke.rpa.business.newinteraction.RemoteRuleChangeManager$liveApi$2.INSTANCE);
        this.e = System.currentTimeMillis();
        return;
    }

    public static com.yunke.api.rpa.model.ReplyDetail a(com.yunke.api.live.model.InteractionNewResponse p4)
    {
        com.yunke.api.rpa.model.ReplyDetail v0_1 = new com.yunke.api.rpa.model.ReplyDetail(new java.util.ArrayList(), new java.util.ArrayList());
        java.util.Iterator v4_2 = p4.getInteractions();
        if (v4_2 != null) {
            java.util.Iterator v4_1 = v4_2.iterator();
            while (v4_1.hasNext()) {
                java.util.List v1_3 = ((com.yunke.api.live.model.InteractionAction) v4_1.next());
                java.util.List v2_0 = v1_3.getTextDetails();
                java.util.List v1_5 = v1_3.getVoiceDetails();
                if ((v2_0 != null) && (!v2_0.isEmpty())) {
                    if (v0_1.getTextList() == null) {
                        v0_1.setTextList(new java.util.ArrayList());
                    }
                    java.util.List v3_4 = v0_1.getTextList();
                    if (v3_4 != null) {
                        v3_4.addAll(v2_0);
                    }
                }
                if ((v1_5 != null) && (!v1_5.isEmpty())) {
                    if (v0_1.getVoiceList() == null) {
                        v0_1.setVoiceList(new java.util.ArrayList());
                    }
                    java.util.List v2_7 = v0_1.getVoiceList();
                    if (v2_7 != null) {
                        v2_7.addAll(v1_5);
                    }
                }
            }
        }
        return v0_1;
    }

    public final void b()
    {
        timber.log.Timber$a v0 = timber.log.Timber.a;
        StringBuilder v2_2 = new Object[0];
        v0.a("关键词", v2_2);
        StringBuilder v2_16 = this.a.getInteractionNewRule();
        if (v2_16 != null) {
            StringBuilder v2_0 = v2_16.getLikeRule();
            if (v2_0 != null) {
                String v3_1 = new StringBuilder();
                v3_1.append("likeRule=");
                v3_1.append(v2_0);
                String v3_2 = new Object[0];
                v0.a(v3_1.toString(), v3_2);
            }
        }
        StringBuilder v2_4 = this.a.getInteractionNewRule();
        if (v2_4 != null) {
            StringBuilder v2_5 = v2_4.getDurationRule();
            if (v2_5 != null) {
                String v3_4 = new StringBuilder();
                v3_4.append("durationRule=");
                v3_4.append(v2_5);
                String v3_6 = new Object[0];
                v0.a(v3_4.toString(), v3_6);
            }
        }
        StringBuilder v2_8 = this.a.getInteractionNewRule();
        if (v2_8 != null) {
            StringBuilder v2_9 = v2_8.getFollowRule();
            if (v2_9 != null) {
                String v3_8 = new StringBuilder();
                v3_8.append("followRule=");
                v3_8.append(v2_9);
                String v3_9 = new Object[0];
                v0.a(v3_8.toString(), v3_9);
            }
        }
        StringBuilder v2_13 = this.a.getInteractionNewRule();
        if (v2_13 != null) {
            StringBuilder v2_14 = v2_13.getEnterRule();
            if (v2_14 != null) {
                String v3_11 = new StringBuilder();
                v3_11.append("enterRule=");
                v3_11.append(v2_14);
                String v3_12 = new Object[0];
                v0.a(v3_11.toString(), v3_12);
            }
        }
        String v5_2 = this.a.getInteractionNewRule();
        if (v5_2 != null) {
            String v5_3 = v5_2.getBeforeCloseRule();
            if (v5_3 != null) {
                StringBuilder v2_18 = new StringBuilder();
                v2_18.append("beforeCloseRule=");
                v2_18.append(v5_3);
                Object[] v1_1 = new Object[0];
                v0.a(v2_18.toString(), v1_1);
            }
        }
        return;
    }

    public final void c()
    {
        int v1_1 = new Object[0];
        timber.log.Timber.a.k("Unsubscribing from remote rule changes", v1_1);
        kotlinx.coroutines.u1 v0_1 = this.f;
        if (v0_1 != null) {
            kotlinx.coroutines.u1$a.b(v0_1, 0, 1, 0);
        }
        this.f = 0;
        return;
    }
}
