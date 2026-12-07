package com.yunke.rpa.business.newinteraction.producer.old;
public final class a {
    public static final java.util.List k;
    public final com.yunke.api.live.model.LiveInfo a;
    public final com.yunke.rpa.business.newinteraction.producer.old.f b;
    public final com.yunke.api.rpa.model.InteractionNewRule c;
    public final com.yunke.live.interaction.LiveMetricsTracker d;
    public final kotlinx.coroutines.m0 e;
    public kotlinx.coroutines.u1 f;
    public long g;
    public String h;
    public final kotlin.c i;
    public final kotlin.c j;

    static a()
    {
        String v2 = "2";
        String v4 = "4";
        com.yunke.rpa.business.newinteraction.producer.old.a.k = kotlin.collections.o.m(new String[] {"来了", "。"}));
        return;
    }

    public a(com.yunke.api.live.model.LiveInfo p2, com.yunke.rpa.business.newinteraction.producer.old.f p3, com.yunke.api.rpa.model.InteractionNewRule p4, com.yunke.live.interaction.LiveMetricsTracker p5, kotlinx.coroutines.m0 p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "interactionProducer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "interactionNewRule");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "scope");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        kotlin.c v2_1 = kotlin.LazyThreadSafetyMode.NONE;
        this.i = kotlin.d.b(v2_1, com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$roomInfoRepository$2.INSTANCE);
        this.j = kotlin.d.b(v2_1, com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$newAiRepository$2.INSTANCE);
        return;
    }

    public static final Object a(com.yunke.rpa.business.newinteraction.producer.old.a p24, kotlin.coroutines.jvm.internal.ContinuationImpl p25)
    {
        String v2_2;
        com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue v0_0 = p24;
        p24.getClass();
        if (!(p25 instanceof com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$createWarmupTask$1)) {
            v2_2 = new com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$createWarmupTask$1(p24, p25);
        } else {
            v2_2 = ((com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$createWarmupTask$1) p25);
            Object[] v3_2 = ((com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$createWarmupTask$1) p25).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$createWarmupTask$1) p25).label = (v3_2 - -2147483648);
            }
        }
        String v1_4 = v2_2.result;
        Object[] v3_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$getWarmupReplyByAgent$2 v4_0 = v2_2.label;
        try {
            if (v4_0 == null) {
                kotlin.e.b(v1_4);
                if ((p24.a.getTaskInfo().getLivePlatform() != com.yunke.api.live.model.LivePlatform.WX_VIDEO) || (com.yunke.api.home.h.a.a())) {
                    v2_2.L$0 = p24;
                    v2_2.label = 1;
                    v1_4 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$getWarmupReplyByAgent$2(p24, 0), v2_2);
                    if (v1_4 != v3_1) {
                        String v10_1 = ((String) v1_4);
                        if (v10_1 != null) {
                            if (v10_1.length() != 0) {
                                com.yunke.rpa.business.newinteraction.model.CommentData v21 = new com.yunke.rpa.business.newinteraction.model.CommentData;
                                v21(v10_1, 0, 0, 0, 0, 0, 12, 0);
                                com.yunke.rpa.business.newinteraction.model.InteractionTask v11_2 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.TIMED_INTERACT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_AI_WARM_UP, 0, (System.currentTimeMillis() + ((long) 60000)), 0, 0, v21, 73, 0);
                                Object[] v3_4 = new Object[0];
                                timber.log.Timber.a.k("生成ai暖场", v3_4);
                                com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue v0_10 = v0_0.b;
                                v0_10.getClass();
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v11_2, "interactionTask");
                                v0_10.b.offer(v11_2);
                            } else {
                            }
                        }
                        String v1_3 = new Object[0];
                        timber.log.Timber.a.v("OldAIInteractionProducer").r("生成AI暖场失败", v1_3);
                        return kotlin.l.a;
                    } else {
                        return v3_1;
                    }
                } else {
                    return kotlin.l.a;
                }
            } else {
                if (v4_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_0 = ((com.yunke.rpa.business.newinteraction.producer.old.a) v2_2.L$0);
                    kotlin.e.b(v1_4);
                }
            }
        } catch (com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue v0_1) {
            String v2_0 = new Object[0];
            timber.log.Timber.a.v("OldAIInteractionProducer").t(v0_1, "生成AI暖场失败", v2_0);
        }
        return kotlin.l.a;
    }

    public final String b()
    {
        String v15_1 = this.d;
        if (v15_1 != null) {
            long v0_2 = v15_1.b();
            String v1_4 = v15_1.c(3);
            String v15_15 = v15_1.d();
            StringBuilder v2_0 = new StringBuilder();
            com.yunke.rpa.business.newinteraction.producer.a.a(v2_0, "以下是当前直播间的实时数据，请根据数据感知直播间氛围，生成合适的暖场评论：", "append(...)", 10, "append(...)");
            long v6_4 = v0_2.a();
            long v8_3 = v0_2.b();
            long v10_2 = v0_2.d();
            long v12 = v0_2.c();
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append("【当前这一分钟】进场");
            v3_2.append(v6_4);
            v3_2.append("人，弹幕");
            v3_2.append(v8_3);
            v3_2.append("条，点赞");
            v3_2.append(v10_2);
            v3_2.append("次，关注");
            v3_2.append(v12);
            v3_2.append("人");
            com.yunke.rpa.business.newinteraction.producer.a.a(v2_0, v3_2.toString(), "append(...)", 10, "append(...)");
            if (v1_4.size() >= 2) {
                String v1_5;
                String v1_3 = ((com.yunke.live.interaction.MinuteMetrics) kotlin.collections.CollectionsKt___CollectionsKt.m0(v1_4)).b() cmp ((com.yunke.live.interaction.MinuteMetrics) v1_4.get((v1_4.size() - 2))).b();
                if (v1_3 <= null) {
                    if (v1_3 >= null) {
                        v1_5 = "互动平稳";
                    } else {
                        v1_5 = "互动在降温";
                    }
                } else {
                    v1_5 = "互动在升温";
                }
                StringBuilder v3_10 = new StringBuilder();
                v3_10.append("【趋势】");
                v3_10.append(v1_5);
                com.yunke.rpa.business.newinteraction.producer.a.a(v2_0, v3_10.toString(), "append(...)", 10, "append(...)");
            }
            if (v15_15.c() > 0) {
                String v1_8 = v15_15.c();
                long v6_11 = v15_15.b();
                long v8_4 = v15_15.a();
                String v15_16 = new StringBuilder;
                v15_16();
                v15_16.append("【整体】已开播");
                v15_16.append(v1_8);
                v15_16.append("分钟，累计进场");
                v15_16.append(v6_11);
                v15_16.append("人，平均每分钟弹幕");
                v15_16.append(v8_4);
                v15_16.append("条");
                com.yunke.rpa.business.newinteraction.producer.a.a(v2_0, v15_16.toString(), "append(...)", 10, "append(...)");
            }
            com.yunke.rpa.business.newinteraction.producer.a.a(v2_0, "【策略】", "append(...)", 10, "append(...)");
            if ((v0_2.a() < 5) || (v0_2.b() > 1)) {
                if (v0_2.b() < 5) {
                    if ((v0_2.a() > 1) || (v0_2.b() != 0)) {
                        if (v0_2.d() < 10) {
                            com.yunke.rpa.business.newinteraction.producer.a.a(v2_0, "- 氛围一般，自然聊天暖场即可", "append(...)", 10, "append(...)");
                        } else {
                            com.yunke.rpa.business.newinteraction.producer.a.a(v2_0, "- 点赞很多，可以感谢大家的热情，顺势引导更多互动", "append(...)", 10, "append(...)");
                        }
                    } else {
                        com.yunke.rpa.business.newinteraction.producer.a.a(v2_0, "- 直播间比较冷清，用轻松话题暖场，比如聊聊日常、分享小趣事、引导点点关注", "append(...)", 10, "append(...)");
                    }
                } else {
                    com.yunke.rpa.business.newinteraction.producer.a.a(v2_0, "- 弹幕活跃，可以顺着氛围说点热闹的话，带动气氛", "append(...)", 10, "append(...)");
                }
            } else {
                com.yunke.rpa.business.newinteraction.producer.a.a(v2_0, "- 有新观众进来但没人说话，可以主动打招呼、引导互动，比如欢迎新朋友、引导扣1", "append(...)", 10, "append(...)");
            }
            String v15_13 = v2_0.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_13, "toString(...)");
            return v15_13;
        } else {
            return "";
        }
    }

    public final String c(int p4)
    {
        String v0_3 = this.c.getAiLanguage();
        StringBuilder v1_3 = new StringBuilder();
        v1_3.append("请用纯");
        v1_3.append(v0_3);
        v1_3.append("回复。");
        String v0_1 = v1_3.toString();
        String v3_1 = this.b();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_1);
        v1_1.append("\n现在需要直播暖场。\n");
        v1_1.append(v3_1);
        v1_1.append("忽略纯表情、无意义文字、恶意弹幕、导流信息、广告信息\n最终只输出纯文本，不要 markdown、不要表情、不要序号、不要括号备注，简洁口语化\n不超过");
        v1_1.append(p4);
        v1_1.append("个字\n");
        return v1_1.toString();
    }

    public final void d(com.yunke.rpa.model.db.BarrageEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "barrageEntity");
        if ((this.c.isAIReplyOpen()) && ((this.a.getTaskInfo().getLivePlatform() != com.yunke.api.live.model.LivePlatform.WX_VIDEO) || (com.yunke.api.home.h.a.a()))) {
            String v0_8 = this.b.b.getQueue().size();
            if (v0_8 > 2) {
                if ((System.currentTimeMillis() - this.g) >= ((long) (this.c.getAiNumberPersonCommentTime() * 1000))) {
                    if ((v0_8 > 4) && (com.yunke.rpa.business.newinteraction.producer.old.a.k.contains(p8.getMsg()))) {
                        Object[] v8_1 = new Object[0];
                        timber.log.Timber.a.r("该评论过于简单忽略", v8_1);
                        return;
                    }
                } else {
                    Object[] v8_2 = new Object[0];
                    timber.log.Timber.a.r("ai回复间隔内", v8_2);
                    return;
                }
            }
            kotlinx.coroutines.g.b(this.e, 0, 0, new com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$onNewNotMatchComment$1(this, p8, 0), 3, 0);
        }
        return;
    }

    public final String e(int p3)
    {
        String v2_5 = this.c.getAiLanguage();
        if (v2_5 == null) {
            v2_5 = "中文";
        }
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("请用纯");
        v0_3.append(v2_5);
        v0_3.append("回复。");
        String v2_3 = v0_3.toString();
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append(v2_3);
        v0_1.append("\n请自行判断是否需要回复用户。\n## 回复优先级，仅回复1个问题：\n1. 商品/服务信息：例如：商品怎么买、多少钱、好不好用等\n2. 发货时间、尺码、颜色、售后\n3. 互动问题（真的假的、好用吗）\n4. 欢迎、感谢、引导关注\n\n忽略纯表情、无意义文字、恶意弹幕、导流信息、广告信息\n不需要称呼用户昵称，直接回复内容即可\n最终只输出纯文本，不要 markdown、不要表情、不要序号、不要括号备注，简洁口语化\n回复内容不超过");
        v0_1.append(p3);
        v0_1.append("个字\n## 用户弹幕\n");
        return v0_1.toString();
    }

    public final String f(int p3)
    {
        String v2_6 = this.c.getAiLanguage();
        if (v2_6 == null) {
            v2_6 = "中文";
        }
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("\n你正在扮演直播间里的数智员工，根据用户弹幕生成一段会被 TTS 朗读出来的口播回复。请用纯");
        v0_1.append(v2_6);
        v0_1.append("回复。\n\n【是否回复】\n- 仅当弹幕值得回复时才输出内容；若为纯表情、无意义、恶意、导流、广告或与直播无关，请不输出任何内容。\n- 每次只针对 1～2 个问题回复，不要罗列过多。\n- 严禁输出政治敏感、违法违规、低俗擦边、人身攻击、虚假宣传、导流隐私、极限承诺及平台违禁内容、不说违禁词、不说不合规、不夸大宣传、不抬扛、不吵架、不承诺医疗效果、不引导私下交易\n\n【口播格式要求】\n- 开头需自然念出用户昵称（例如：某某朋友 / 这位宝宝），再接回复内容。\n- 只输出将要被朗读的纯文字：不要 Markdown、不要表情、不要序号、不要括号或备注。\n- 适合 TTS：用短句、口语化，避免复杂数字，方便一口气读完。\n- 回复长度严格不超过 ");
        v0_1.append(p3);
        v0_1.append(" 字。\n\n【用户弹幕】\n");
        return kotlin.text.StringsKt__IndentKt.f(v0_1.toString());
    }
}
