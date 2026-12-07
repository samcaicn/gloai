package com.yunke.rpa.business.newinteraction.consumer;
public final class c {
    public final com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue a;
    public final boolean b;
    public final kotlin.c c;
    public final kotlin.c d;
    public boolean e;

    public c(com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "queue");
        this.a = p2;
        this.b = p3;
        this.c = kotlin.d.a(com.yunke.rpa.business.newinteraction.consumer.AudioInteractionConsumer$executor$2.INSTANCE);
        this.d = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, com.yunke.rpa.business.newinteraction.consumer.AudioInteractionConsumer$roomInfoRepository$2.INSTANCE);
        return;
    }

    public static final void c(com.yunke.rpa.business.newinteraction.consumer.c p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        long v3_2 = new Object[0];
        timber.log.Timber.a.v("AudioInteractionConsumer").a("开始消费音频任务", v3_2);
        try {
            while ((p8.e) && (!Thread.currentThread().isInterrupted())) {
                if (!com.yunke.live.YKLiveService.Companion.getInstance().isInteractionAudioPlaying()) {
                    Exception v0_8 = timber.log.Timber.a;
                    Object[] v7_0 = new Object[0];
                    v0_8.v("AudioInteractionConsumer").a("等待取出任务...", v7_0);
                    timber.log.Timber$a v5_2 = p8.a.take();
                    Exception v0_9 = v0_8.v("AudioInteractionConsumer");
                    String v6_2 = new StringBuilder();
                    v6_2.append("取出任务: ");
                    v6_2.append(v5_2);
                    Object[] v7_2 = new Object[0];
                    v0_9.a(v6_2.toString(), v7_2);
                    if (v5_2 != null) {
                        try {
                            p8.f(v5_2);
                        } catch (Exception v0_10) {
                            timber.log.Timber.a.s(v0_10);
                        }
                        Thread.sleep(2500);
                    }
                } else {
                    String v6_4 = new Object[0];
                    timber.log.Timber.a.v("AudioInteractionConsumer").a("音频正在播放，等待中...", v6_4);
                    Thread.sleep(2500);
                }
            }
        } catch (InterruptedException) {
            Exception v0_14 = new Object[0];
            timber.log.Timber.a.v("AudioInteractionConsumer").a("消费线程被中断", v0_14);
            Thread.currentThread().interrupt();
        }
        Exception v0_15 = new Object[0];
        timber.log.Timber.a.v("AudioInteractionConsumer").a("结束消费", v0_15);
        return;
    }

    public static void d(com.yunke.rpa.business.newinteraction.model.InteractionTask p3)
    {
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("AudioInteractionConsumer");
        Object[] v1_4 = new StringBuilder();
        v1_4.append("执行：");
        v1_4.append(p3);
        Object[] v1_2 = new Object[0];
        v0_1.a(v1_4.toString(), v1_2);
        return;
    }

    public final Object a(String p5, String p6, kotlin.coroutines.jvm.internal.ContinuationImpl p7)
    {
        com.yunke.rpa.business.newinteraction.consumer.AudioInteractionConsumer$updateReplyStatus$1 v0_2;
        if (!(p7 instanceof com.yunke.rpa.business.newinteraction.consumer.AudioInteractionConsumer$updateReplyStatus$1)) {
            v0_2 = new com.yunke.rpa.business.newinteraction.consumer.AudioInteractionConsumer$updateReplyStatus$1(this, p7);
        } else {
            v0_2 = ((com.yunke.rpa.business.newinteraction.consumer.AudioInteractionConsumer$updateReplyStatus$1) p7);
            Object v1_2 = ((com.yunke.rpa.business.newinteraction.consumer.AudioInteractionConsumer$updateReplyStatus$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.newinteraction.consumer.AudioInteractionConsumer$updateReplyStatus$1) p7).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.model.UpdateReplyStatusRequest v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        try {
            if (v2_0 == 0) {
                kotlin.e.b(v7_1);
                int v2_1;
                Object v4_3 = ((com.yunke.rpa.data.h) this.d.getValue());
                if (p6 != null) {
                    v2_1 = 3;
                } else {
                    v2_1 = 2;
                }
                if (p6 == null) {
                    p6 = "";
                }
                com.yunke.rpa.model.UpdateReplyStatusRequest v7_3 = new com.yunke.rpa.model.UpdateReplyStatusRequest(p5, v2_1, p6);
                v0_2.label = 1;
                if (v4_3.g(v7_3, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    Object v4_5 = new IllegalStateException;
                    v4_5("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_5;
                } else {
                    kotlin.e.b(v7_1);
                }
            }
        } catch (Object v4_6) {
            timber.log.Timber.a.s(v4_6);
        }
        return kotlin.l.a;
    }

    public final void b()
    {
        this.e = 1;
        java.util.concurrent.ExecutorService v0_2 = this.c.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "getValue(...)");
        ((java.util.concurrent.ExecutorService) v0_2).execute(new com.yunke.rpa.business.newinteraction.consumer.b(this));
        return;
    }

    public final void e(com.yunke.rpa.business.newinteraction.model.InteractionTask p10, com.yunke.rpa.business.newinteraction.model.AudioData p11)
    {
        Object[] v0_0 = timber.log.Timber.a;
        com.yunke.live.business.c v2_3 = v0_0.v("AudioInteractionConsumer");
        int v3_3 = p10.getTaskType();
        int v4_1 = p10.getTaskSubType();
        int v5_3 = new StringBuilder();
        v5_3.append("准备语音回复：type = ");
        v5_3.append(v3_3);
        v5_3.append("-");
        v5_3.append(v4_1);
        int v5_0 = new Object[0];
        v2_3.k(v5_3.toString(), v5_0);
        if (p11.getUrl().length() != 0) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter("准备语音回复", "message");
            h.a.a.setValue("准备语音回复");
            com.yunke.live.business.c v2_5 = com.yunke.live.YKLiveService.Companion;
            if (v2_5.getInstance().isInteractionAudioPlaying()) {
                v2_5.getInstance().stopInteractionAudio();
            }
            if (!this.b) {
                v2_5.getInstance().playInteractionAudio(p11.getUrl());
            } else {
                String v6_10;
                String v6_7 = v2_5.getInstance().getLivingInfo();
                if (v6_7 == null) {
                    v6_10 = 0;
                } else {
                    String v6_8 = v6_7.getTaskInfo();
                    if (v6_8 == null) {
                    } else {
                        String v6_9 = v6_8.getLiveActionLayerConfig();
                        if (v6_9 == null) {
                        } else {
                            v6_10 = v6_9.getAudioInfoList();
                        }
                    }
                }
                if ((v6_10 != null) && (!v6_10.isEmpty())) {
                    com.yunke.live.business.c.a.a(p11.getUrl(), p11.getDuration());
                }
            }
            Thread.sleep(p11.getDuration());
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "interactionTask");
            com.yunke.rpa.business.newinteraction.b.b.setValue(new com.yunke.rpa.business.newinteraction.model.TaskExecuteResult(p10, 1));
            Object[] v0_2 = new Object[0];
            v0_0.v("AudioInteractionConsumer").k("回复成功", v0_2);
            System.currentTimeMillis();
            String v10_8 = p11.getReplyID();
            if ((v10_8 != null) && (v10_8.length() != 0)) {
                kotlinx.coroutines.g.d(0, new com.yunke.rpa.business.newinteraction.consumer.AudioInteractionConsumer$replyComment$2(this, p11, 0), 1, 0);
                return;
            } else {
                if (p11.getCommentBarrageId() != null) {
                    com.yunke.rpa.business.newinteraction.a.c(p11.getCommentBarrageId(), "tts", p11.getUrl());
                }
            }
        } else {
            Object[] v0_1 = new Object[0];
            v0_0.v("AudioInteractionConsumer").r("文件为空，回复失败", v0_1);
            String v10_3 = p11.getReplyID();
            if ((v10_3 != null) && (v10_3.length() != 0)) {
                kotlinx.coroutines.g.d(0, new com.yunke.rpa.business.newinteraction.consumer.AudioInteractionConsumer$replyComment$1(this, p11, 0), 1, 0);
                return;
            }
        }
        return;
    }

    public final void f(com.yunke.rpa.business.newinteraction.model.InteractionTask p5)
    {
        com.yunke.rpa.business.newinteraction.consumer.c.d(p5);
        com.yunke.rpa.business.newinteraction.model.AudioData v0_21 = com.yunke.rpa.business.newinteraction.consumer.a.b[p5.getTaskType().ordinal()];
        if ((v0_21 == 1) || (v0_21 == 2)) {
            if ((p5.getPayload() != null) && ((p5.getPayload() instanceof com.yunke.rpa.business.newinteraction.model.AudioData))) {
                this.e(p5, ((com.yunke.rpa.business.newinteraction.model.AudioData) p5.getPayload()));
            }
        } else {
            if (v0_21 == 3) {
                com.yunke.rpa.business.newinteraction.model.AudioData v0_8 = com.yunke.rpa.business.newinteraction.consumer.a.a[p5.getTaskSubType().ordinal()];
                if (((v0_8 == 2) || (v0_8 == 3)) && ((p5.getPayload() != null) && ((p5.getPayload() instanceof com.yunke.rpa.business.newinteraction.model.AudioData)))) {
                    this.e(p5, ((com.yunke.rpa.business.newinteraction.model.AudioData) p5.getPayload()));
                    return;
                }
            } else {
                if ((v0_21 == 4) && ((com.yunke.rpa.business.newinteraction.consumer.a.a[p5.getTaskSubType().ordinal()] == 1) && ((p5.getPayload() != null) && ((p5.getPayload() instanceof com.yunke.rpa.business.newinteraction.model.AudioData))))) {
                    this.e(p5, ((com.yunke.rpa.business.newinteraction.model.AudioData) p5.getPayload()));
                    return;
                }
            }
        }
        return;
    }
}
