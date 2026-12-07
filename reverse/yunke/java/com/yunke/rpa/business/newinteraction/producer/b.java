package com.yunke.rpa.business.newinteraction.producer;
public final class b {
    public final com.yunke.api.live.model.LivePlatform a;
    public final j4.l b;
    public final com.yunke.api.rpa.model.InteractionNewRule c;
    public final com.yunke.live.interaction.LiveMetricsTracker d;
    public final kotlinx.coroutines.m0 e;
    public kotlinx.coroutines.u1 f;
    public String g;
    public final kotlin.c h;
    public final kotlin.c i;

    public b(com.yunke.api.live.model.LivePlatform p2, j4.l p3, com.yunke.api.rpa.model.InteractionNewRule p4, com.yunke.live.interaction.LiveMetricsTracker p5, kotlinx.coroutines.m0 p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onAddRpaTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "interactionNewRule");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "scope");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        kotlin.c v2_1 = kotlin.LazyThreadSafetyMode.NONE;
        this.h = kotlin.d.b(v2_1, com.yunke.rpa.business.newinteraction.producer.AIInteractionProducer$newAiRepository$2.INSTANCE);
        this.i = kotlin.d.b(v2_1, com.yunke.rpa.business.newinteraction.producer.AIInteractionProducer$roomInfoRepository$2.INSTANCE);
        return;
    }

    public final String a()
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

    public final String b(int p4)
    {
        String v0_3 = this.c.getAiLanguage();
        StringBuilder v1_3 = new StringBuilder();
        v1_3.append("请用纯");
        v1_3.append(v0_3);
        v1_3.append("回复。");
        String v0_1 = v1_3.toString();
        String v3_1 = this.a();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_1);
        v1_1.append("\n现在需要直播暖场。\n");
        v1_1.append(v3_1);
        v1_1.append("忽略纯表情、无意义文字、恶意弹幕、导流信息、广告信息\n最终只输出纯文本，不要 markdown、不要表情、不要序号、不要括号备注，简洁口语化\n不超过");
        v1_1.append(p4);
        v1_1.append("个字\n");
        return v1_1.toString();
    }

    public final void c()
    {
        if (this.c.isAIWarmupOpen()) {
            kotlinx.coroutines.u1 v0_3 = this.f;
            if (v0_3 != null) {
                kotlinx.coroutines.u1$a.b(v0_3, 0, 1, 0);
            }
            this.f = 0;
            this.f = kotlinx.coroutines.g.b(this.e, 0, 0, new com.yunke.rpa.business.newinteraction.producer.AIInteractionProducer$startTimerToWarmup$1(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }
}
