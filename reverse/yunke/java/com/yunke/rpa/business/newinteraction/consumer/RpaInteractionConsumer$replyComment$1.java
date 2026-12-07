package com.yunke.rpa.business.newinteraction.consumer;
final class RpaInteractionConsumer$replyComment$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.business.newinteraction.model.CommentData $commentData;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef $isReplySuccess;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef $isRpaReplySuccess;
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.consumer.i this$0;

    public RpaInteractionConsumer$replyComment$1(com.yunke.rpa.business.newinteraction.consumer.i p1, com.yunke.rpa.business.newinteraction.model.CommentData p2, kotlin.jvm.internal.Ref$BooleanRef p3, kotlin.jvm.internal.Ref$BooleanRef p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$commentData = p2;
        this.$isReplySuccess = p3;
        this.$isRpaReplySuccess = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$replyComment$1(this.this$0, this.$commentData, this.$isReplySuccess, this.$isRpaReplySuccess, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$replyComment$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            String v3_4;
            kotlin.e.b(p5);
            String v5_2 = this.this$0;
            String v1_2 = this.$commentData.getReplyID();
            if ((!this.$isReplySuccess.element) && (!this.$isRpaReplySuccess.element)) {
                v3_4 = "回复失败";
            } else {
                v3_4 = 0;
            }
            this.label = 1;
            if (com.yunke.rpa.business.newinteraction.consumer.i.a(v5_2, v1_2, v3_4, this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                Object v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(p5);
            }
        }
        return kotlin.l.a;
    }
}
