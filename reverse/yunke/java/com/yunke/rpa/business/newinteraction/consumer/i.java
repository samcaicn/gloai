package com.yunke.rpa.business.newinteraction.consumer;
public final class i {
    public final com.yunke.api.live.model.LiveInfo a;
    public final com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue b;
    public final kotlin.c c;
    public final kotlin.c d;
    public final kotlin.c e;
    public boolean f;
    public String g;

    public i(com.yunke.api.live.model.LiveInfo p2, com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "queue");
        this.a = p2;
        this.b = p3;
        this.c = kotlin.d.a(com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$executor$2.INSTANCE);
        kotlin.c v2_1 = kotlin.LazyThreadSafetyMode.NONE;
        this.d = kotlin.d.b(v2_1, com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$roomInfoRepository$2.INSTANCE);
        this.e = kotlin.d.b(v2_1, com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$newAiRepository$2.INSTANCE);
        return;
    }

    public static final Object a(com.yunke.rpa.business.newinteraction.consumer.i p4, String p5, String p6, kotlin.coroutines.jvm.internal.ContinuationImpl p7)
    {
        com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$updateReplyStatus$1 v0_1;
        p4.getClass();
        if (!(p7 instanceof com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$updateReplyStatus$1)) {
            v0_1 = new com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$updateReplyStatus$1(p4, p7);
        } else {
            v0_1 = ((com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$updateReplyStatus$1) p7);
            Object v1_2 = ((com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$updateReplyStatus$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$updateReplyStatus$1) p7).label = (v1_2 - -2147483648);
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

    public static final void d(com.yunke.rpa.business.newinteraction.consumer.i p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        while ((p2.f) && (!Thread.currentThread().isInterrupted())) {
            Exception v0_1 = p2.b.take();
            if ((!com.yunke.live.YKLiveService.Companion.getInstance().isLiving()) || (!p2.f)) {
                break;
            }
            if (v0_1 != null) {
                try {
                    p2.e(v0_1);
                } catch (Exception v0_3) {
                    timber.log.Timber.a.s(v0_3);
                }
            }
            Thread.sleep(2000);
        }
        Exception v0_6 = new Object[0];
        timber.log.Timber.a.a("结束消费", v0_6);
        return;
    }

    public final String b(int p3)
    {
        String v2_8;
        String v2_4 = this.a.getInteractionNewRule();
        if (v2_4 == null) {
            v2_8 = "中文";
        } else {
            v2_8 = v2_4.getAiLanguage();
            if (v2_8 == null) {
            }
        }
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("请用纯");
        v0_3.append(v2_8);
        v0_3.append("回复。");
        String v2_3 = v0_3.toString();
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append(v2_3);
        v0_1.append("\n请自行判断是否需要回复用户。\n## 回复优先级，仅回复1个问题：\n1. 商品/服务信息：例如：商品怎么买、多少钱、好不好用等\n2. 发货时间、尺码、颜色、售后\n3. 互动问题（真的假的、好用吗）\n4. 欢迎、感谢、引导关注\n\n忽略纯表情、无意义文字、恶意弹幕、导流信息、广告信息\n不需要称呼用户昵称，直接回复内容即可\n最终只输出纯文本，不要 markdown、不要表情、不要序号、不要括号备注，简洁口语化\n回复内容不超过");
        v0_1.append(p3);
        v0_1.append("个字\n## 用户弹幕\n");
        return v0_1.toString();
    }

    public final void c()
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.a.getHumanType(), "baidu")) {
            new com.yunke.rpa.data.b();
        }
        this.f = 1;
        java.util.concurrent.ExecutorService v0_2 = this.c.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "getValue(...)");
        ((java.util.concurrent.ExecutorService) v0_2).execute(new com.yunke.rpa.business.newinteraction.consumer.h(this));
        return;
    }

    public final void e(com.yunke.rpa.business.newinteraction.model.InteractionTask p25)
    {
        com.yunke.rpa.business.newinteraction.model.CommentData v2_28 = timber.log.Timber.a.v("RpaInteractionConsumer");
        boolean v3_6 = new StringBuilder();
        v3_6.append("执行：");
        v3_6.append(p25);
        int[] v4_1 = new Object[0];
        v2_28.a(v3_6.toString(), v4_1);
        com.yunke.rpa.business.newinteraction.model.CommentData v2_19 = com.yunke.rpa.business.newinteraction.consumer.g.b[p25.getTaskType().ordinal()];
        if ((v2_19 == 1) || (v2_19 == 2)) {
            if ((p25.getPayload() != null) && ((p25.getPayload() instanceof com.yunke.rpa.business.newinteraction.model.CommentData))) {
                this.g(p25, ((com.yunke.rpa.business.newinteraction.model.CommentData) p25.getPayload()));
            }
        } else {
            if (v2_19 == 3) {
                com.yunke.rpa.business.newinteraction.model.CommentData v2_27 = com.yunke.rpa.business.newinteraction.consumer.g.a[p25.getTaskSubType().ordinal()];
                if ((v2_27 == 3) || (v2_27 == 4)) {
                    if ((p25.getPayload() != null) && ((p25.getPayload() instanceof com.yunke.rpa.business.newinteraction.model.CommentData))) {
                        this.g(p25, ((com.yunke.rpa.business.newinteraction.model.CommentData) p25.getPayload()));
                        return;
                    }
                } else {
                    if (v2_27 == 5) {
                        if ((p25.getPayload() == null) || (!(p25.getPayload() instanceof com.yunke.rpa.business.newinteraction.model.CommentData))) {
                            kotlinx.coroutines.g.d(0, new com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$processAIWarmup$1(this, p25, 0), 1, 0);
                            return;
                        } else {
                            this.g(p25, new com.yunke.rpa.business.newinteraction.model.CommentData(((com.yunke.rpa.business.newinteraction.model.CommentData) p25.getPayload()).getContent(), 0, 0, 0, 0, ((com.yunke.rpa.business.newinteraction.model.CommentData) p25.getPayload()).getAllowPushToDigitalPerson(), 28, 0));
                            return;
                        }
                    }
                }
            } else {
                if (v2_19 == 4) {
                    com.yunke.rpa.business.newinteraction.model.CommentData v2_0 = com.yunke.rpa.business.newinteraction.consumer.g.a[p25.getTaskSubType().ordinal()];
                    if (v2_0 == 1) {
                        if ((p25.getPayload() != null) && ((p25.getPayload() instanceof com.yunke.rpa.business.newinteraction.model.CommentData))) {
                            this.g(p25, ((com.yunke.rpa.business.newinteraction.model.CommentData) p25.getPayload()));
                            return;
                        }
                    } else {
                        if ((v2_0 == 2) && ((p25.getPayload() != null) && ((p25.getPayload() instanceof com.yunke.rpa.business.newinteraction.model.CommentData)))) {
                            com.yunke.rpa.business.newinteraction.model.CommentData v2_10 = ((com.yunke.rpa.business.newinteraction.model.CommentData) p25.getPayload());
                            if (!v2_10.isNeedGetContent()) {
                                this.g(p25, new com.yunke.rpa.business.newinteraction.model.CommentData(v2_10.getContent(), v2_10.getNickname(), 0, v2_10.getCommentBarrageId(), 0, 0, 52, 0));
                                return;
                            } else {
                                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$processCommentNotMatch$1(v2_10, this, p25, 0), 3, 0);
                                return;
                            }
                        }
                    }
                } else {
                    if ((v2_19 == 5) && ((p25.getPayload() != null) && ((p25.getPayload() instanceof com.yunke.rpa.business.newinteraction.model.ChangeGoods)))) {
                        this.f(p25, ((com.yunke.rpa.business.newinteraction.model.ChangeGoods) p25.getPayload()));
                        Thread.sleep(2000);
                        return;
                    }
                }
            }
        }
        return;
    }

    public final void f(com.yunke.rpa.business.newinteraction.model.InteractionTask p5, com.yunke.rpa.business.newinteraction.model.ChangeGoods p6)
    {
        com.yunke.rpa.business.d.a();
        int v4_15 = com.yunke.rpa.business.newinteraction.consumer.g.c[this.a.getTaskInfo().getLivePlatform().ordinal()];
        boolean v1 = 1;
        if (v4_15 == 6) {
            int v4_2 = p6.getType();
            int v0_1 = p6.getIndex();
            if (v4_2 == 0) {
                v1 = com.yunke.rpa.business.scripts.kuaishou.e.a(v0_1, 0, 0);
            }
        } else {
            if (v4_15 == 10) {
                int vtmp6 = p6.getType();
                v1 = com.yunke.rpa.business.scripts.taobao.f.g(p6.getIndex(), p6.getTitle(), 0, 0);
            } else {
                if (v4_15 == 1) {
                    v1 = com.yunke.rpa.business.scripts.douyin.m.i(p6.getType(), p6.getIndex(), 0, 0);
                } else {
                    if (v4_15 == 2) {
                        v1 = com.yunke.rpa.business.scripts.tiktok.b.f(p6.getType(), p6.getIndex(), 0, 0);
                    } else {
                        if (v4_15 == 3) {
                            v1 = com.yunke.rpa.business.scripts.mt.b.d(p6.getType(), p6.getIndex(), 0, 0);
                        } else {
                            if (v4_15 == 4) {
                                v1 = com.yunke.rpa.business.scripts.xhs.f.e(p6.getType(), p6.getIndex());
                            } else {
                                v1 = 0;
                            }
                        }
                    }
                }
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "interactionTask");
        com.yunke.rpa.business.newinteraction.b.b.setValue(new com.yunke.rpa.business.newinteraction.model.TaskExecuteResult(p5, v1));
        if (!v1) {
            int v4_13 = timber.log.Timber.a.v("RpaInteractionConsumer");
            String v5_3 = p6.getIndex();
            Object[] v6_3 = new StringBuilder();
            v6_3.append("切换失败：index = ");
            v6_3.append(v5_3);
            Object[] v6_4 = new Object[0];
            v4_13.k(v6_3.toString(), v6_4);
        } else {
            int v4_16 = timber.log.Timber.a.v("RpaInteractionConsumer");
            String v5_6 = p6.getIndex();
            Object[] v6_6 = new StringBuilder();
            v6_6.append("切换成功：index = ");
            v6_6.append(v5_6);
            Object[] v6_1 = new Object[0];
            v4_16.k(v6_6.toString(), v6_1);
        }
        com.yunke.rpa.business.d.h();
        return;
    }

    public final void g(com.yunke.rpa.business.newinteraction.model.InteractionTask p12, com.yunke.rpa.business.newinteraction.model.CommentData p13)
    {
        if (com.yunke.live.YKLiveService.Companion.getInstance().isLiving()) {
            timber.log.Timber$a v0_3 = timber.log.Timber.a;
            int v2_34 = v0_3.v("RpaInteractionConsumer");
            int v3_1 = p12.getTaskType();
            int v4_0 = p12.getTaskSubType();
            com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$replyComment$1 v5_1 = new StringBuilder();
            v5_1.append("准备回复：type = ");
            v5_1.append(v3_1);
            v5_1.append("-");
            v5_1.append(v4_0);
            com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$replyComment$1 v5_6 = new Object[0];
            v2_34.k(v5_1.toString(), v5_6);
            if (this.a.getTaskInfo().getRemainStopTime() >= 20000) {
                if (p13.getContent().length() != 0) {
                    int v2_28 = p13.getNickname();
                    if ((v2_28 != 0) && (v2_28.length() != 0)) {
                        int v2_30 = v0_3.v("RpaInteractionConsumer");
                        com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$replyComment$1 v5_8 = p13.getNickname();
                        String v6_4 = p13.getContent();
                        Object[] v7_2 = new StringBuilder();
                        v7_2.append("开始回复评论：@");
                        v7_2.append(v5_8);
                        v7_2.append(" ");
                        v7_2.append(v6_4);
                        Object[] v7_3 = new Object[0];
                        v2_30.k(v7_2.toString(), v7_3);
                        int v2_31 = p13.getNickname();
                        String v6_6 = p13.getContent();
                        Object[] v7_5 = new StringBuilder();
                        v7_5.append("开始回复评论：@");
                        v7_5.append(v2_31);
                        v7_5.append(" ");
                        v7_5.append(v6_6);
                        int v2_32 = v7_5.toString();
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_32, "message");
                        h.a.a.setValue(v2_32);
                    } else {
                        int v2_33 = v0_3.v("RpaInteractionConsumer");
                        com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$replyComment$1 v5_10 = p13.getContent();
                        String v6_8 = new StringBuilder();
                        v6_8.append("开始回复评论：");
                        v6_8.append(v5_10);
                        String v6_9 = new Object[0];
                        v2_33.k(v6_8.toString(), v6_9);
                        int v2_35 = p13.getContent();
                        com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$replyComment$1 v5_13 = new StringBuilder();
                        v5_13.append("回复评论：");
                        v5_13.append(v2_35);
                        int v2_0 = v5_13.toString();
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_0, "message");
                        h.a.a.setValue(v2_0);
                    }
                    kotlin.jvm.internal.Ref$BooleanRef v8_1 = new kotlin.jvm.internal.Ref$BooleanRef();
                    kotlin.jvm.internal.Ref$BooleanRef v9_1 = new kotlin.jvm.internal.Ref$BooleanRef();
                    if (!v8_1.element) {
                        int v2_8;
                        switch (com.yunke.rpa.business.newinteraction.consumer.g.c[this.a.getTaskInfo().getLivePlatform().ordinal()]) {
                            case 1:
                                v2_8 = com.yunke.rpa.business.scripts.douyin.m.l(p13.getContent(), p13.getNickname());
                                break;
                            case 2:
                                v2_8 = com.yunke.rpa.business.scripts.tiktok.b.h(p13.getContent(), p13.getNickname());
                                break;
                            case 3:
                                v2_8 = com.yunke.rpa.business.scripts.mt.b.f(p13.getContent(), p13.getNickname());
                                break;
                            case 4:
                                v2_8 = com.yunke.rpa.business.scripts.xhs.f.g(p13.getContent(), p13.getNickname());
                                break;
                            case 5:
                                if (!com.yunke.api.home.h.a.a()) {
                                    v2_8 = 0;
                                } else {
                                    v2_8 = com.yunke.rpa.business.scripts.wechatvideo.g.d(p13.getContent(), p13.getNickname());
                                }
                                break;
                            case 6:
                                v2_8 = com.yunke.rpa.business.scripts.kuaishou.d.f(p13.getContent(), p13.getNickname());
                                break;
                            case 7:
                                v2_8 = com.yunke.rpa.business.scripts.shopee.f.e(p13.getContent(), p13.getNickname());
                                break;
                            case 8:
                                v2_8 = com.yunke.rpa.business.scripts.lazada.e.e(p13.getContent(), p13.getNickname());
                                break;
                            case 9:
                                v2_8 = com.yunke.rpa.business.scripts.facebook.e.e(p13.getContent(), p13.getNickname());
                                break;
                            default:
                        }
                        v9_1.element = v2_8;
                    }
                    int v2_21;
                    int v3_13 = 1;
                    if ((!v8_1.element) && (!v9_1.element)) {
                        v2_21 = 0;
                    } else {
                        v2_21 = 1;
                    }
                    Object[] v7_0;
                    String v6_3;
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "interactionTask");
                    com.yunke.rpa.business.newinteraction.b.b.setValue(new com.yunke.rpa.business.newinteraction.model.TaskExecuteResult(p12, v2_21));
                    String v12_1 = p13.getReplyID();
                    if ((v12_1 != null) && (v12_1.length() != 0)) {
                        v6_3 = this;
                        v7_0 = p13;
                        kotlinx.coroutines.g.d(0, new com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$replyComment$1(this, p13, v8_1, v9_1, 0), 1, 0);
                    } else {
                        v6_3 = this;
                        v7_0 = p13;
                    }
                    if ((!v8_1.element) && (!v9_1.element)) {
                        v3_13 = 0;
                    }
                    if (v3_13 != 0) {
                        if (v7_0.getCommentBarrageId() == null) {
                            com.yunke.api.live.model.LiveInfo v11_5 = v7_0.getReplyID();
                            if ((v11_5 == null) || (v11_5.length() == 0)) {
                                com.yunke.rpa.business.newinteraction.a.b(v6_3.a, v7_0.getContent());
                            }
                        } else {
                            com.yunke.rpa.business.newinteraction.a.c(v7_0.getCommentBarrageId(), "text", v7_0.getContent());
                        }
                    }
                    if (v3_13 == 0) {
                        String v12_5 = new Object[0];
                        v0_3.v("RpaInteractionConsumer").k("回复失败", v12_5);
                        return;
                    } else {
                        String v12_6 = new Object[0];
                        v0_3.v("RpaInteractionConsumer").k("回复成功", v12_6);
                        System.currentTimeMillis();
                        return;
                    }
                }
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter("任务快结束了，不回复", "message");
                h.a.a.setValue("任务快结束了，不回复");
                String v13_4 = new Object[0];
                v0_3.v("RpaInteractionConsumer").k("任务快结束了，不回复", v13_4);
                return;
            }
        }
        return;
    }

    public final void h()
    {
        Object[] v2 = new Object[0];
        timber.log.Timber.a.v("RpaInteractionConsumer").a("stop", v2);
        this.f = 0;
        java.util.concurrent.ExecutorService v4_1 = this.c.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getValue(...)");
        ((java.util.concurrent.ExecutorService) v4_1).shutdown();
        return;
    }
}
