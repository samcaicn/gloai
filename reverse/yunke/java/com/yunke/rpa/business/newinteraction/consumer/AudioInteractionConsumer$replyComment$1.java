package com.yunke.rpa.business.newinteraction.consumer;
final class AudioInteractionConsumer$replyComment$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.business.newinteraction.model.AudioData $commentData;
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.consumer.c this$0;

    public AudioInteractionConsumer$replyComment$1(com.yunke.rpa.business.newinteraction.consumer.c p1, com.yunke.rpa.business.newinteraction.model.AudioData p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$commentData = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.newinteraction.consumer.AudioInteractionConsumer$replyComment$1(this.this$0, this.$commentData, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.consumer.AudioInteractionConsumer$replyComment$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p4);
            String v4_2 = this.this$0;
            String v1_2 = this.$commentData.getReplyID();
            this.label = 1;
            if (v4_2.a(v1_2, "文件为空，回复失败", this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v3_2 = new IllegalStateException;
                v3_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_2;
            } else {
                kotlin.e.b(p4);
            }
        }
        return kotlin.l.a;
    }
}
