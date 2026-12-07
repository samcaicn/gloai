package com.yunke.rpa.business.newinteraction.consumer;
final class DigitalInteractionConsumer$replyComment$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.business.newinteraction.model.CommentData $commentData;
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.consumer.f this$0;

    public DigitalInteractionConsumer$replyComment$1(com.yunke.rpa.business.newinteraction.consumer.f p1, com.yunke.rpa.business.newinteraction.model.CommentData p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$commentData = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.newinteraction.consumer.DigitalInteractionConsumer$replyComment$1(this.this$0, this.$commentData, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.consumer.DigitalInteractionConsumer$replyComment$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        Exception v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_0 = this.label;
        try {
            if (v1_0 == 0) {
                kotlin.e.b(p13);
                String v13_6;
                String v13_10 = this.this$0;
                int v1_11 = this.$commentData.getNickname();
                v13_10.getClass();
                if (v1_11 == 0) {
                    v13_6 = "";
                } else {
                    if (v1_11.length() != 0) {
                        v13_6 = kotlin.sequences.SequencesKt___SequencesKt.u(kotlin.sequences.SequencesKt___SequencesKt.y(kotlin.sequences.SequencesKt___SequencesKt.w(kotlin.text.Regex.findAll$default(new kotlin.text.Regex("[\一-\龥]"), v1_11, 0, 2, 0), com.yunke.rpa.business.newinteraction.consumer.DigitalInteractionConsumer$extractChineseNickname$chineseChars$1.INSTANCE), 4), "", 0, 0, 0, 0, 0, 62, 0);
                    } else {
                    }
                }
                String v13_8;
                if (v13_6.length() <= 0) {
                    v13_8 = this.$commentData.getContent();
                } else {
                    int v1_5 = this.$commentData.getContent();
                    com.yunke.rpa.data.b v3_4 = new StringBuilder();
                    v3_4.append(v13_6);
                    v3_4.append("，");
                    v3_4.append(v1_5);
                    v13_8 = v3_4.toString();
                }
                int v1_6 = this.this$0;
                com.yunke.rpa.data.b v3_5 = v1_6.e;
                if (v3_5 != null) {
                    int v1_8 = v1_6.a.getHumanRoomId();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_8);
                    int v1_9 = Integer.parseInt(v1_8);
                    this.label = 1;
                    if (v3_5.c(v1_9, v13_8, this) == v0_0) {
                        return v0_0;
                    }
                }
            } else {
                if (v1_0 != 1) {
                    Object v12_2 = new IllegalStateException;
                    v12_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v12_2;
                } else {
                    kotlin.e.b(p13);
                }
            }
        } catch (Exception v0_1) {
            timber.log.Timber.a.s(v0_1);
        }
        return kotlin.l.a;
    }
}
