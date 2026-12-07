package com.yunke.rpa.business.newinteraction.producer;
public final class i {
    public final com.yunke.api.live.model.LiveInfo a;
    public final com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue b;
    public final com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue c;
    public final com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue d;
    public final j4.l e;
    public final kotlin.c f;
    public java.util.ArrayList g;
    public com.yunke.rpa.business.interaction.a h;
    public com.yunke.rpa.business.newinteraction.producer.k i;
    public com.yunke.rpa.business.newinteraction.producer.j j;
    public com.yunke.live.interaction.LiveInteractionService k;

    public i(com.yunke.api.live.model.LiveInfo p2, com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue p3, com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue p4, com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue p5, j4.l p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "rpaTaskQueue");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "audioTaskQueue");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "digitalTaskQueue");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "onLivingDataChanged");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = kotlin.d.a(com.yunke.rpa.business.newinteraction.producer.InteractionProducer$internalDefaultScope$2.INSTANCE);
        return;
    }

    public final boolean a()
    {
        return (this.a.getTaskInfo().isLocalTask() ^ 1);
    }

    public final void b()
    {
        if (this.a.getInteractionNewRule() != null) {
            if (!this.a()) {
                com.yunke.api.live.model.LiveInfo v1_10 = this.a;
                com.yunke.rpa.data.e v2_0 = v1_10.getInteractionNewRule();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
                Object v0_1 = new com.yunke.rpa.business.newinteraction.producer.k(this, v1_10, v2_0);
                com.yunke.api.live.model.LiveInfo v1_0 = v2_0.getDurationRule();
                if (v1_0 != null) {
                    v0_1.b(v1_0);
                }
                com.yunke.api.live.model.LiveInfo v1_1 = v2_0.getBeforeCloseRule();
                if (v1_1 != null) {
                    v0_1.a(v1_1);
                }
                this.i = v0_1;
                this.h = new com.yunke.rpa.business.interaction.a(this.a, new com.yunke.rpa.data.e());
                com.yunke.live.interaction.LiveInteractionService v3_1 = new com.yunke.live.interaction.LiveInteractionService(this.a, new com.yunke.rpa.business.newinteraction.producer.InteractionProducer$start$2(this), new com.yunke.rpa.business.newinteraction.producer.InteractionProducer$start$3(this), new com.yunke.rpa.business.newinteraction.producer.InteractionProducer$start$4(this), ((kotlinx.coroutines.m0) this.f.getValue()));
                v3_1.l();
                this.k = v3_1;
            } else {
                if (this.a()) {
                    this.j = new com.yunke.rpa.business.newinteraction.producer.j(this, this.a);
                }
            }
            kotlinx.coroutines.g.b(((kotlinx.coroutines.m0) this.f.getValue()), 0, 0, new com.yunke.rpa.business.newinteraction.producer.InteractionProducer$start$6(this, 0), 3, 0);
            kotlinx.coroutines.g.b(((kotlinx.coroutines.m0) this.f.getValue()), 0, 0, new com.yunke.rpa.business.newinteraction.producer.InteractionProducer$listenNewTask$1(this, 0), 3, 0);
            kotlinx.coroutines.g.b(((kotlinx.coroutines.m0) this.f.getValue()), 0, 0, new com.yunke.rpa.business.newinteraction.producer.InteractionProducer$listenNewTask$2(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void c()
    {
        int v1_2 = 0;
        java.util.ArrayList v2_2 = new Object[0];
        timber.log.Timber.a.v("InteractionProducer").a("stop", v2_2);
        int v0_3 = this.k;
        if (v0_3 != 0) {
            v0_3.m();
        }
        this.k = 0;
        java.util.ArrayList v2_0 = this.i;
        if (v2_0 != null) {
            int v4_0 = v2_0.d;
            if (v4_0 != 0) {
                kotlinx.coroutines.u1$a.b(v4_0, 0, 1, 0);
            }
            v2_0.d = 0;
            int v4_1 = v2_0.e;
            if (v4_1 != 0) {
                kotlinx.coroutines.u1$a.b(v4_1, 0, 1, 0);
            }
            v2_0.e = 0;
        }
        this.i = 0;
        java.util.ArrayList v2_1 = this.g;
        if (v2_1 != null) {
            int v4_2 = v2_1.size();
            while (v1_2 < v4_2) {
                com.yunke.rpa.business.interaction.dataengine.x v5_0 = v2_1.get(v1_2);
                v1_2++;
                ((com.yunke.rpa.business.interaction.dataengine.x) v5_0).b();
            }
        }
        int v1_1 = this.g;
        if (v1_1 != 0) {
            v1_1.clear();
        }
        kotlinx.coroutines.n0.c(((kotlinx.coroutines.m0) this.f.getValue()), 0, 1, 0);
        return;
    }
}
