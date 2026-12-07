package com.yunke.rpa.business.newinteraction.consumer;
public final class f {
    public final com.yunke.api.live.model.LiveInfo a;
    public final com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue b;
    public final kotlin.c c;
    public final kotlin.c d;
    public com.yunke.rpa.data.b e;
    public boolean f;
    public long g;

    public f(com.yunke.api.live.model.LiveInfo p2, com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "queue");
        this.a = p2;
        this.b = p3;
        this.c = kotlin.d.a(com.yunke.rpa.business.newinteraction.consumer.DigitalInteractionConsumer$executor$2.INSTANCE);
        this.d = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, com.yunke.rpa.business.newinteraction.consumer.DigitalInteractionConsumer$roomInfoRepository$2.INSTANCE);
        return;
    }

    public static final Object a(com.yunke.rpa.business.newinteraction.consumer.f p4, String p5, String p6, kotlin.coroutines.jvm.internal.ContinuationImpl p7)
    {
        com.yunke.rpa.business.newinteraction.consumer.DigitalInteractionConsumer$updateReplyStatus$1 v0_1;
        p4.getClass();
        if (!(p7 instanceof com.yunke.rpa.business.newinteraction.consumer.DigitalInteractionConsumer$updateReplyStatus$1)) {
            v0_1 = new com.yunke.rpa.business.newinteraction.consumer.DigitalInteractionConsumer$updateReplyStatus$1(p4, p7);
        } else {
            v0_1 = ((com.yunke.rpa.business.newinteraction.consumer.DigitalInteractionConsumer$updateReplyStatus$1) p7);
            Object v1_2 = ((com.yunke.rpa.business.newinteraction.consumer.DigitalInteractionConsumer$updateReplyStatus$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.newinteraction.consumer.DigitalInteractionConsumer$updateReplyStatus$1) p7).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.model.UpdateReplyStatusRequest v7_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_1.label;
        try {
            if (v2_0 == 0) {
                kotlin.e.b(v7_1);
                int v2_1;
                Object v4_3 = ((com.yunke.rpa.data.h) p4.d.getValue());
                if (p6 != null) {
                    v2_1 = 3;
                } else {
                    v2_1 = 2;
                }
                if (p6 == null) {
                    p6 = "";
                }
                com.yunke.rpa.model.UpdateReplyStatusRequest v7_3 = new com.yunke.rpa.model.UpdateReplyStatusRequest(p5, v2_1, p6);
                v0_1.label = 1;
                if (v4_3.g(v7_3, v0_1) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.e.b(v7_1);
                }
            }
        } catch (Object v4_7) {
            timber.log.Timber.a.s(v4_7);
        }
        return kotlin.l.a;
    }

    public static final void c(com.yunke.rpa.business.newinteraction.consumer.f p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        while ((p2.f) && (!Thread.currentThread().isInterrupted())) {
            long v0_4 = p2.b.take();
            if (v0_4 != 0) {
                try {
                    p2.d(v0_4);
                } catch (long v0_6) {
                    timber.log.Timber.a.s(v0_6);
                }
                Thread.sleep(11000);
            }
        }
        long v0_2 = new Object[0];
        timber.log.Timber.a.a("结束消费", v0_2);
        return;
    }

    public final void b()
    {
        java.util.concurrent.ExecutorService v0_7;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.a.getHumanType(), "baidu")) {
            v0_7 = 0;
        } else {
            v0_7 = new com.yunke.rpa.data.b();
        }
        this.e = v0_7;
        this.f = 1;
        java.util.concurrent.ExecutorService v0_3 = this.c.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "getValue(...)");
        ((java.util.concurrent.ExecutorService) v0_3).execute(new com.yunke.rpa.business.newinteraction.consumer.e(this));
        return;
    }

    public final void d(com.yunke.rpa.business.newinteraction.model.InteractionTask p4)
    {
        com.yunke.rpa.business.newinteraction.model.CommentData v0_7 = timber.log.Timber.a.v("DigitalInteractionConsumer");
        int v1_5 = new StringBuilder();
        v1_5.append("执行：");
        v1_5.append(p4);
        int[] v2_1 = new Object[0];
        v0_7.a(v1_5.toString(), v2_1);
        com.yunke.rpa.business.newinteraction.model.CommentData v0_3 = com.yunke.rpa.business.newinteraction.consumer.d.b[p4.getTaskType().ordinal()];
        if ((v0_3 == 1) || (v0_3 == 2)) {
            if ((p4.getPayload() != null) && ((p4.getPayload() instanceof com.yunke.rpa.business.newinteraction.model.CommentData))) {
                this.e(p4, ((com.yunke.rpa.business.newinteraction.model.CommentData) p4.getPayload()));
            }
        } else {
            if ((v0_3 == 3) && ((com.yunke.rpa.business.newinteraction.consumer.d.a[p4.getTaskSubType().ordinal()] == 1) && ((p4.getPayload() != null) && ((p4.getPayload() instanceof com.yunke.rpa.business.newinteraction.model.CommentData))))) {
                this.e(p4, ((com.yunke.rpa.business.newinteraction.model.CommentData) p4.getPayload()));
                return;
            }
        }
        return;
    }

    public final void e(com.yunke.rpa.business.newinteraction.model.InteractionTask p19, com.yunke.rpa.business.newinteraction.model.CommentData p20)
    {
        timber.log.Timber$a v3 = timber.log.Timber.a;
        kotlin.jvm.internal.Ref$BooleanRef v5_6 = v3.v("DigitalInteractionConsumer");
        timber.log.Timber$b v6_12 = p19.getTaskType();
        int v7_0 = p19.getTaskSubType();
        int v8_2 = new StringBuilder();
        v8_2.append("准备回复：type = ");
        v8_2.append(v6_12);
        v8_2.append("-");
        v8_2.append(v7_0);
        int v8_3 = new Object[0];
        v5_6.k(v8_2.toString(), v8_3);
        if (p20.getContent().length() != 0) {
            kotlin.jvm.internal.Ref$BooleanRef v5_2 = p20.getNickname();
            if ((v5_2 != null) && (v5_2.length() != 0)) {
                kotlin.jvm.internal.Ref$BooleanRef v5_4 = v3.v("DigitalInteractionConsumer");
                int v8_4 = p20.getNickname();
                int v9_2 = p20.getContent();
                long v10_9 = new StringBuilder();
                v10_9.append("开始回复评论：@");
                v10_9.append(v8_4);
                v10_9.append(" ");
                v10_9.append(v9_2);
                long v10_10 = new Object[0];
                v5_4.k(v10_9.toString(), v10_10);
                kotlin.jvm.internal.Ref$BooleanRef v5_5 = p20.getNickname();
                int v9_4 = p20.getContent();
                long v10_12 = new StringBuilder();
                v10_12.append("开始回复评论：@");
                v10_12.append(v5_5);
                v10_12.append(" ");
                v10_12.append(v9_4);
                kotlin.jvm.internal.Ref$BooleanRef v5_7 = v10_12.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_7, "message");
                h.a.a.setValue(v5_7);
            } else {
                kotlin.jvm.internal.Ref$BooleanRef v5_8 = v3.v("DigitalInteractionConsumer");
                int v8_6 = p20.getContent();
                int v9_6 = new StringBuilder();
                v9_6.append("开始回复评论：");
                v9_6.append(v8_6);
                int v9_7 = new Object[0];
                v5_8.k(v9_6.toString(), v9_7);
                kotlin.jvm.internal.Ref$BooleanRef v5_9 = p20.getContent();
                int v8_9 = new StringBuilder();
                v8_9.append("回复评论：");
                v8_9.append(v5_9);
                kotlin.jvm.internal.Ref$BooleanRef v5_10 = v8_9.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_10, "message");
                h.a.a.setValue(v5_10);
            }
            kotlin.jvm.internal.Ref$BooleanRef v5_12 = new kotlin.jvm.internal.Ref$BooleanRef();
            if (p20.getAllowPushToDigitalPerson()) {
                timber.log.Timber$b v6_1 = this.a.getHumanRoomId();
                if ((v6_1 != null) && ((v6_1.length() != 0) && ((p19.getTaskSubType() != com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_AI_WARM_UP) && (p19.getTaskSubType() != com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_USER_SET)))) {
                    if ((System.currentTimeMillis() - this.g) >= 10000) {
                        this.g = System.currentTimeMillis();
                        v5_12.element = 1;
                        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.newinteraction.consumer.DigitalInteractionConsumer$replyComment$1(this, p20, 0), 3, 0);
                    } else {
                        long v10_5 = new Object[0];
                        v3.v("DigitalInteractionConsumer").k("距离上次发送弹幕时间过短，跳过发送", v10_5);
                    }
                }
            }
            timber.log.Timber$b v6_7 = v5_12.element;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "interactionTask");
            com.yunke.rpa.business.newinteraction.b.b.setValue(new com.yunke.rpa.business.newinteraction.model.TaskExecuteResult(p19, v6_7));
            Object[] v1_1 = p20.getReplyID();
            if ((v1_1 != null) && (v1_1.length() != 0)) {
                kotlinx.coroutines.g.d(0, new com.yunke.rpa.business.newinteraction.consumer.DigitalInteractionConsumer$replyComment$2(this, p20, v5_12, 0), 1, 0);
            } else {
                if (v5_12.element) {
                    if (p20.getCommentBarrageId() == null) {
                        com.yunke.rpa.business.newinteraction.a.b(this.a, p20.getContent());
                    } else {
                        com.yunke.rpa.business.newinteraction.a.c(p20.getCommentBarrageId(), "tts", p20.getContent());
                    }
                }
            }
            if (!v5_12.element) {
                Object[] v1_9 = new Object[0];
                v3.v("DigitalInteractionConsumer").k("回复失败", v1_9);
                return;
            } else {
                Object[] v1_10 = new Object[0];
                v3.v("DigitalInteractionConsumer").k("回复成功", v1_10);
                System.currentTimeMillis();
                return;
            }
        } else {
            return;
        }
    }

    public final void f()
    {
        Object[] v2 = new Object[0];
        timber.log.Timber.a.v("DigitalInteractionConsumer").a("stop", v2);
        this.f = 0;
        java.util.concurrent.ExecutorService v4_1 = this.c.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getValue(...)");
        ((java.util.concurrent.ExecutorService) v4_1).shutdown();
        return;
    }
}
