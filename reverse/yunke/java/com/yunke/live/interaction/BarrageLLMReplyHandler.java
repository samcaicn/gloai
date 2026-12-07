package com.yunke.live.interaction;
public final class BarrageLLMReplyHandler {
    public static final com.yunke.live.interaction.BarrageLLMReplyHandler$Companion Companion;
    public final com.yunke.api.live.model.LiveInfo a;
    public final j4.l b;
    public final com.yunke.live.interaction.filter.ReplyPostFilter c;
    public final long d;
    public com.yunke.rpa.business.newinteraction.producer.d e;
    public long f;
    public final kotlin.c g;
    public final kotlin.c h;
    public String i;

    static BarrageLLMReplyHandler()
    {
        com.yunke.live.interaction.BarrageLLMReplyHandler.Companion = new com.yunke.live.interaction.BarrageLLMReplyHandler$Companion(0);
        return;
    }

    public BarrageLLMReplyHandler(com.yunke.api.live.model.LiveInfo p2, j4.l p3, com.yunke.live.interaction.filter.ReplyPostFilter p4, long p5, com.yunke.rpa.business.newinteraction.producer.d p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onAddRpaTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "postFilter");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p7;
        kotlin.c v2_1 = kotlin.LazyThreadSafetyMode.NONE;
        this.g = kotlin.d.b(v2_1, com.yunke.live.interaction.BarrageLLMReplyHandler$newAiRepository$2.INSTANCE);
        this.h = kotlin.d.b(v2_1, com.yunke.live.interaction.BarrageLLMReplyHandler$roomInfoRepository$2.INSTANCE);
        return;
    }

    public synthetic BarrageLLMReplyHandler(com.yunke.api.live.model.LiveInfo p8, j4.l p9, com.yunke.live.interaction.filter.ReplyPostFilter p10, long p11, com.yunke.rpa.business.newinteraction.producer.d p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 8) != 0) {
            p11 = 120000;
        }
        if ((p14 & 16) != 0) {
            p13 = 0;
        }
        this(p8, p9, p10, p11, p13);
        return;
    }

    public static final synthetic String a(com.yunke.live.interaction.BarrageLLMReplyHandler p0)
    {
        return p0.i;
    }

    public static final synthetic com.yunke.rpa.data.g b(com.yunke.live.interaction.BarrageLLMReplyHandler p0)
    {
        return p0.h();
    }

    public static final synthetic com.yunke.rpa.data.h c(com.yunke.live.interaction.BarrageLLMReplyHandler p0)
    {
        return p0.j();
    }

    public static final synthetic String d(com.yunke.live.interaction.BarrageLLMReplyHandler p0, String p1)
    {
        return p0.k(p1);
    }

    public static final synthetic void e(com.yunke.live.interaction.BarrageLLMReplyHandler p0, String p1)
    {
        p0.i = p1;
        return;
    }

    public final String f(int p3)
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

    public final String g(int p3)
    {
        String v2_7;
        String v2_5 = this.a.getInteractionNewRule();
        if (v2_5 == null) {
            v2_7 = "中文";
        } else {
            v2_7 = v2_5.getAiLanguage();
            if (v2_7 == null) {
            }
        }
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("\n你正在扮演直播间里的数智员工，根据用户弹幕生成一段会被 TTS 朗读出来的口播回复。请用纯");
        v0_1.append(v2_7);
        v0_1.append("回复。\n\n【是否回复】\n- 仅当弹幕值得回复时才输出内容；若为纯表情、无意义、恶意、导流、广告或与直播无关，请不输出任何内容。\n- 每次只针对 1～2 个问题回复，不要罗列过多。\n- 严禁输出政治敏感、违法违规、低俗擦边、人身攻击、虚假宣传、导流隐私、极限承诺及平台违禁内容、不说违禁词、不说不合规、不夸大宣传、不抬扛、不吵架、不承诺医疗效果、不引导私下交易\n\n【口播格式要求】\n- 开头需自然念出用户昵称（例如：某某朋友 / 这位宝宝），再接回复内容。\n- 只输出将要被朗读的纯文字：不要 Markdown、不要表情、不要序号、不要括号或备注。\n- 适合 TTS：用短句、口语化，避免复杂数字，方便一口气读完。\n- 回复长度严格不超过 ");
        v0_1.append(p3);
        v0_1.append(" 字。\n\n【用户弹幕】\n");
        return kotlin.text.StringsKt__IndentKt.f(v0_1.toString());
    }

    public final com.yunke.rpa.data.g h()
    {
        return ((com.yunke.rpa.data.g) this.g.getValue());
    }

    public final Object i(com.yunke.rpa.model.db.BarrageEntity p4, String p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.live.interaction.BarrageLLMReplyHandler$getReplyByAgent$2(this, p4, p5, 0), p6);
    }

    public final com.yunke.rpa.data.h j()
    {
        return ((com.yunke.rpa.data.h) this.h.getValue());
    }

    public final String k(String p8)
    {
        String v7_0 = new kotlin.text.Regex;
        v7_0("[<>(){}\\[\\]~^]");
        return kotlin.text.StringsKt__StringsKt.T0(new kotlin.text.Regex("[\\r\\n]{3,}").replace(new kotlin.text.Regex("(\\d+)").replace(new kotlin.text.Regex("([。！？，；：])([^\\s])").replace(new kotlin.text.Regex("[ ]+").replace(new kotlin.text.Regex("[…]+").replace(kotlin.text.t.B(v7_0.replace(p8, ""), "——", "，", 0, 4, 0), "，"), " "), "$1 $2"), com.yunke.live.interaction.BarrageLLMReplyHandler$optimizeForTTS$1.INSTANCE), "\n\n")).toString();
    }

    public final Object l(com.yunke.rpa.model.db.BarrageEntity p34, kotlin.coroutines.c p35)
    {
        Boolean v3_1;
        Boolean v0_0 = this;
        String v1_0 = p34;
        if (!(p35 instanceof com.yunke.live.interaction.BarrageLLMReplyHandler$tryReply$1)) {
            v3_1 = new com.yunke.live.interaction.BarrageLLMReplyHandler$tryReply$1(this, p35);
        } else {
            v3_1 = ((com.yunke.live.interaction.BarrageLLMReplyHandler$tryReply$1) p35);
            int v4_14 = ((com.yunke.live.interaction.BarrageLLMReplyHandler$tryReply$1) p35).label;
            if ((v4_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.interaction.BarrageLLMReplyHandler$tryReply$1) p35).label = (v4_14 - -2147483648);
            }
        }
        int v5_5;
        String v1_4;
        long v8_3;
        String v10_1;
        long v8_2;
        Boolean v3_4;
        int v5_10;
        int v9_2;
        Boolean v0_5;
        int v4_2;
        int v5_8;
        Object[] v2_1 = v3_1.result;
        int v4_1 = kotlin.coroutines.intrinsics.a.e();
        int v5_9 = v3_1.label;
        if (v5_9 == 0) {
            kotlin.e.b(v2_1);
            Object[] v2_9 = this.a.getInteractionNewRule();
            if ((v2_9 == null) || (v2_9.isAIReplyOpen() != 1)) {
                String v1_12 = new Object[0];
                timber.log.Timber.a.v("BarrageLLMReply").p("AI 回复未开启，跳过", v1_12);
                return d4.a.a(0);
            } else {
                Object[] v2_20;
                Object[] v2_19 = this.a.getInteractionNewRule();
                if (v2_19 == null) {
                    v2_20 = 15;
                } else {
                    v2_20 = v2_19.getAiNumberPersonCommentTime();
                }
                if ((System.currentTimeMillis() - this.f) >= (((long) v2_20) * 1000)) {
                    if ((com.yunke.rpa.business.d.h == null) && (this.e == null)) {
                        v8_2 = com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.SCREEN;
                    } else {
                        v8_2 = com.yunke.live.interaction.InteractionReplyDecider.a.a(this.a.getInteractionReplyVoiceRatio());
                    }
                    if ((v8_2 != com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.VOICE) && (v8_2 != com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH)) {
                        v9_2 = 0;
                    } else {
                        v9_2 = 1;
                    }
                    int v11_0;
                    v10_1 = kotlin.text.StringsKt__StringsKt.m0(p34.getNickname(), "* ");
                    if (v9_2 == 0) {
                        int v11_14;
                        if (v10_1.length() <= 0) {
                            v11_14 = 0;
                        } else {
                            v11_14 = (v10_1.length() + 2);
                        }
                        int v5_0;
                        Object[] v2_23 = this.a.getTaskInfo().getLivePlatform();
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_23, "livePlatform");
                        Object[] v2_25 = i.a.a[v2_23.ordinal()];
                        if ((v2_25 == 1) || (v2_25 == 2)) {
                            v5_0 = 49;
                        } else {
                            if ((v2_25 == 3) || (v2_25 == 5)) {
                                v5_0 = 39;
                            } else {
                                v5_0 = 149;
                            }
                        }
                        v11_0 = kotlin.ranges.a.d((v5_0 - v11_14), 0);
                    } else {
                        v11_0 = 180;
                    }
                    int v5_4;
                    if (v9_2 == 0) {
                        v5_4 = this.f(v11_0);
                    } else {
                        v5_4 = this.g(v11_0);
                    }
                    v3_1.L$0 = this;
                    v3_1.L$1 = p34;
                    v3_1.L$2 = v8_2;
                    v3_1.L$3 = v10_1;
                    v3_1.I$0 = v9_2;
                    v3_1.label = 1;
                    v5_5 = this.i(p34, v5_4, v3_1);
                    if (v5_5 != v4_1) {
                        v5_8 = ((String) v5_5);
                        if ((v5_8 != 0) && ((v5_8.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v5_8, "null")))) {
                            if (v0_0.c.a(v5_8)) {
                                int v11_6 = v0_0.e;
                                if ((v9_2 != 0) && (v11_6 != 0)) {
                                    v3_1.L$0 = v0_0;
                                    v3_1.L$1 = v1_0;
                                    v3_1.L$2 = v8_2;
                                    v3_1.L$3 = v10_1;
                                    v3_1.L$4 = v5_8;
                                    v3_1.I$0 = v9_2;
                                    v3_1.label = 2;
                                    if (v11_6.a(v5_8, v3_1) != v4_1) {
                                        v8_3 = v1_0;
                                        v1_4 = v5_8;
                                        v5_10 = v8_2;
                                        v3_4 = v0_0;
                                        v0_5 = v9_2;
                                        v4_2 = v10_1;
                                        com.yunke.rpa.business.newinteraction.a.c(d4.a.d(v8_3.getId()), "tts", v1_4);
                                        int v9_6 = timber.log.Timber.a.v("BarrageLLMReply");
                                        String v10_3 = new StringBuilder();
                                        v10_3.append("大模型回复， 数字人口播：");
                                        v10_3.append(v1_4);
                                        int v11_8 = new Object[0];
                                        v9_6.a(v10_3.toString(), v11_8);
                                        if (v5_10 == com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH) {
                                            v5_8 = v1_4;
                                            v1_0 = v8_3;
                                            v8_2 = v5_10;
                                            v9_2 = v0_5;
                                            v0_0 = v3_4;
                                            v10_1 = v4_2;
                                        } else {
                                            return d4.a.a(1);
                                        }
                                    } else {
                                        return v4_1;
                                    }
                                }
                            } else {
                                Boolean v0_7 = timber.log.Timber.a.v("BarrageLLMReply");
                                String v1_6 = new StringBuilder();
                                v1_6.append("后置过滤拦截，不回复: ");
                                v1_6.append(v5_8);
                                Object[] v2_3 = new Object[0];
                                v0_7.k(v1_6.toString(), v2_3);
                                return d4.a.a(0);
                            }
                        } else {
                            Boolean v0_10 = timber.log.Timber.a.v("BarrageLLMReply");
                            Object[] v2_5 = v1_0.getNickname();
                            String v1_8 = v1_0.getMsg();
                            Boolean v3_6 = new StringBuilder();
                            v3_6.append("大模型无有效回复: ");
                            v3_6.append(v2_5);
                            v3_6.append(" msg=");
                            v3_6.append(v1_8);
                            Object[] v2_7 = new Object[0];
                            v0_10.p(v3_6.toString(), v2_7);
                            return d4.a.a(0);
                        }
                    }
                } else {
                    String v1_1 = new Object[0];
                    timber.log.Timber.a.v("BarrageLLMReply").p("AI 回复间隔内，跳过", v1_1);
                    return d4.a.a(0);
                }
            }
        } else {
            if (v5_9 == 1) {
                Boolean v0_4 = v3_1.I$0;
                String v1_3 = ((String) v3_1.L$3);
                int v5_7 = ((com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel) v3_1.L$2);
                long v8_1 = ((com.yunke.rpa.model.db.BarrageEntity) v3_1.L$1);
                int v9_1 = ((com.yunke.live.interaction.BarrageLLMReplyHandler) v3_1.L$0);
                kotlin.e.b(v2_1);
                v9_2 = v0_4;
                v0_0 = v9_1;
                v10_1 = v1_3;
                v1_0 = v8_1;
                v8_2 = v5_7;
                v5_5 = v2_1;
            } else {
                if (v5_9 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_5 = v3_1.I$0;
                    v1_4 = ((String) v3_1.L$4);
                    v4_2 = ((String) v3_1.L$3);
                    v5_10 = ((com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel) v3_1.L$2);
                    v8_3 = ((com.yunke.rpa.model.db.BarrageEntity) v3_1.L$1);
                    v3_4 = ((com.yunke.live.interaction.BarrageLLMReplyHandler) v3_1.L$0);
                    kotlin.e.b(v2_1);
                }
            }
        }
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType v6_1;
        if (v9_2 == 0) {
            v6_1 = v8_2;
        } else {
            int v4_5 = com.yunke.rpa.business.d.h;
            if ((v4_5 == 0) || (v4_5.d() != 1)) {
            } else {
                int v4_7 = com.yunke.rpa.business.d.h;
                if (v4_7 != 0) {
                    v4_7.g(v5_8, v10_1);
                }
                com.yunke.rpa.business.newinteraction.a.c(d4.a.d(v1_0.getId()), "tts", v5_8);
                v6_1 = v8_2;
                v0_0.f = System.currentTimeMillis();
                com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType v7_3 = timber.log.Timber.a.v("BarrageLLMReply");
                long v8_5 = v1_0.getNickname();
                int v9_10 = new StringBuilder();
                v9_10.append("大模型回复已口播: ");
                v9_10.append(v8_5);
                v9_10.append(" -> ");
                v9_10.append(v5_8);
                int v9_11 = new Object[0];
                v7_3.a(v9_10.toString(), v9_11);
                if (v6_1 != com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH) {
                    return d4.a.a(1);
                }
            }
        }
        if (v6_1 != com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.VOICE) {
            com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType v7_8;
            com.yunke.rpa.business.newinteraction.model.RPAInteractionType v6_4 = v0_0.a.getTaskInfo().getLivePlatform();
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_8, "content");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v6_4, "livePlatform");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v6_4, "livePlatform");
            com.yunke.rpa.business.newinteraction.model.RPAInteractionType v6_6 = i.a.a[v6_4.ordinal()];
            if ((v6_6 == 1) || (v6_6 == 2)) {
                v7_8 = 49;
            } else {
                if ((v6_6 == 3) || (v6_6 == 5)) {
                    v7_8 = 39;
                } else {
                    v7_8 = 149;
                }
            }
            Object[] v2_12;
            if (v10_1 == null) {
                v2_12 = 0;
            } else {
                v2_12 = v10_1.length();
            }
            if (v2_12 > null) {
                v2_12 += 2;
            }
            com.yunke.rpa.business.newinteraction.model.RPAInteractionType v6_8 = kotlin.ranges.a.d((v7_8 - v2_12), 0);
            if ((v5_8.length() + v2_12) > v7_8) {
                v5_8 = kotlin.text.v.d1(v5_8, v6_8);
            }
            String v19 = v5_8;
            Object[] v2_13 = v0_0.b;
            int v5_13 = new com.yunke.rpa.business.newinteraction.model.InteractionTask;
            long v8_10 = (System.currentTimeMillis() + v0_0.d);
            com.yunke.rpa.business.newinteraction.model.CommentData v30 = new com.yunke.rpa.business.newinteraction.model.CommentData;
            v30(v19, v10_1, 0, d4.a.d(v1_0.getId()), 0, 0, 4, 0);
            String v10_5 = v19;
            v5_13(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.COMMENT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_NOT_MATCH, 0, v8_10, 0, 0, v30, 105, 0);
            v2_13.invoke(v5_13);
            v0_0.f = System.currentTimeMillis();
            Boolean v0_17 = timber.log.Timber.a.v("BarrageLLMReply");
            String v1_13 = v1_0.getNickname();
            Object[] v2_16 = new StringBuilder();
            v2_16.append("大模型回复已入队: ");
            v2_16.append(v1_13);
            v2_16.append(" -> ");
            v2_16.append(v10_5);
            Object[] v2_17 = new Object[0];
            v0_17.a(v2_16.toString(), v2_17);
            return d4.a.a(1);
        } else {
            return d4.a.a(0);
        }
    }
}
