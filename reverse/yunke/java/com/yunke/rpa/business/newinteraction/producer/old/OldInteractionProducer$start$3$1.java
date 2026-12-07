package com.yunke.rpa.business.newinteraction.producer.old;
final class OldInteractionProducer$start$3$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.rpa.business.newinteraction.producer.old.f this$0;

    public OldInteractionProducer$start$3$1(com.yunke.rpa.business.newinteraction.producer.old.f p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.l.a;
    }

    public final void invoke(java.util.List p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "msgList");
        if (!p10.isEmpty()) {
            int v1_2;
            com.yunke.rpa.business.newinteraction.producer.old.f v0_2 = this.this$0;
            int v1_4 = v0_2.a.getHumanRoomId();
            if ((v1_4 != 0) && (v1_4.length() != 0)) {
                v1_2 = v0_2.a.getHbxUseInteractionType();
            } else {
                v1_2 = 0;
            }
            kotlinx.coroutines.g.b(((kotlinx.coroutines.m0) v0_2.f.getValue()), 0, 0, new com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$processNewMessage$1(v0_2, p10, v1_2, 0), 3, 0);
            this.this$0.e.invoke(p10);
            return;
        } else {
            return;
        }
    }
}
