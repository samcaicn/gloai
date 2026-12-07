package com.yunke.rpa.business.newinteraction.producer.old;
public final class h {
    public final com.yunke.rpa.business.newinteraction.producer.old.f a;
    public final com.yunke.api.live.model.LiveInfo b;
    public final com.yunke.api.rpa.model.InteractionNewRule c;
    public kotlinx.coroutines.u1 d;
    public kotlinx.coroutines.u1 e;

    public h(com.yunke.rpa.business.newinteraction.producer.old.f p2, com.yunke.api.live.model.LiveInfo p3, com.yunke.api.rpa.model.InteractionNewRule p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "interactionProducer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "interactionNewRule");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public final void a(com.yunke.api.rpa.model.CommonInteractionRule p14)
    {
        this.e = kotlinx.coroutines.g.b(((kotlinx.coroutines.m0) this.a.f.getValue()), 0, 0, new com.yunke.rpa.business.newinteraction.producer.old.OldTimedInteractionProducer$startBeforeCloseTimer$1((this.b.getTaskInfo().getRemainStopTime() - ((long) (p14.getTriggerNum() * 1000))), p14, this, 0), 3, 0);
        return;
    }

    public final void b(com.yunke.api.rpa.model.CommonInteractionRule p14)
    {
        this.d = kotlinx.coroutines.g.b(((kotlinx.coroutines.m0) this.a.f.getValue()), 0, 0, new com.yunke.rpa.business.newinteraction.producer.old.OldTimedInteractionProducer$startDurationTimer$1(kotlin.ranges.a.e((((long) p14.getTriggerNum()) * 1000), 10000), this, p14, 0), 3, 0);
        return;
    }
}
