package com.yunke.rpa.business.newinteraction.producer.old;
public final class b implements kotlinx.coroutines.flow.d {
    public final synthetic com.yunke.rpa.business.newinteraction.producer.old.f a;

    public b(com.yunke.rpa.business.newinteraction.producer.old.f p1)
    {
        this.a = p1;
        return;
    }

    public final kotlin.l a(com.yunke.rpa.business.newinteraction.model.InteractionTask p4)
    {
        String v1_1 = new StringBuilder();
        v1_1.append("收到新任务：");
        v1_1.append(p4);
        Object[] v2_2 = new Object[0];
        timber.log.Timber.a.a(v1_1.toString(), v2_2);
        kotlin.l v3_1 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p4);
        v3_1.getClass();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "interactionTask");
        v3_1.b.offer(p4);
        return kotlin.l.a;
    }

    public final bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.a(((com.yunke.rpa.business.newinteraction.model.InteractionTask) p1));
    }
}
