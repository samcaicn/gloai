package com.yunke.rpa.business.newinteraction.producer.old;
final class OldAIInteractionProducer$onNewNotMatchComment$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.db.BarrageEntity $barrageEntity;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.producer.old.a this$0;

    public OldAIInteractionProducer$onNewNotMatchComment$1(com.yunke.rpa.business.newinteraction.producer.old.a p1, com.yunke.rpa.model.db.BarrageEntity p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$barrageEntity = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$onNewNotMatchComment$1(this.this$0, this.$barrageEntity, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$onNewNotMatchComment$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p34)
    {
        kotlin.text.Regex v13_0;
        String v2_2;
        Object[] v4_1;
        StringBuilder v5_0;
        String v3_0;
        int v15_1;
        String v2_0;
        int v14_0;
        int v15_2;
        com.yunke.rpa.business.newinteraction.model.InteractionTask v1_0;
        com.yunke.rpa.business.newinteraction.model.InteractionTask v1_2 = kotlin.coroutines.intrinsics.a.e();
        String v2_14 = this.label;
        if (v2_14 == null) {
            String v3_3;
            kotlin.e.b(p34);
            String v2_1 = com.yunke.rpa.business.d.h;
            String v3_2 = this.this$0;
            v15_1 = v3_2.b.l;
            if ((v2_1 == null) && (v15_1 == 0)) {
                v3_3 = com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.SCREEN;
            } else {
                v3_3 = com.yunke.live.interaction.InteractionReplyDecider.a.a(v3_2.a.getInteractionReplyVoiceRatio());
            }
            if ((v3_3 != com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.VOICE) && (v3_3 != com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH)) {
                kotlin.text.Regex v13_7 = 0;
            } else {
                v13_7 = 1;
            }
            int v14_8;
            Object[] v4_23 = kotlin.text.StringsKt__StringsKt.m0(this.$barrageEntity.getNickname(), "* ");
            if (v13_7 == null) {
                int v14_6;
                if (v4_23.length() <= 0) {
                    v14_6 = 0;
                } else {
                    v14_6 = (v4_23.length() + 2);
                }
                StringBuilder v5_28;
                StringBuilder v5_25 = this.this$0.a.getTaskInfo().getLivePlatform();
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_25, "livePlatform");
                StringBuilder v5_27 = i.a.a[v5_25.ordinal()];
                if ((v5_27 == 1) || (v5_27 == 2)) {
                    v5_28 = 49;
                } else {
                    if ((v5_27 == 3) || (v5_27 == 5)) {
                        v5_28 = 39;
                    } else {
                        v5_28 = 149;
                    }
                }
                v14_8 = kotlin.ranges.a.d((v5_28 - v14_6), 0);
            } else {
                v14_8 = 180;
            }
            StringBuilder v5_31;
            if (v13_7 == null) {
                v5_31 = this.this$0.e(v14_8);
            } else {
                v5_31 = this.this$0.f(v14_8);
            }
            String v19_2 = v5_31;
            StringBuilder v5_33 = this.this$0;
            com.yunke.rpa.business.newinteraction.model.InteractionTask v20_3 = this.$barrageEntity.getMsg();
            com.yunke.rpa.business.newinteraction.model.CommentData v18_2 = this.$barrageEntity.getNickname();
            this.L$0 = v2_1;
            this.L$1 = v15_1;
            this.L$2 = v3_3;
            this.L$3 = v4_23;
            this.I$0 = v13_7;
            this.label = 1;
            v5_33.getClass();
            v5_0 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$getReplyByAgent$2(v5_33, v18_2, v19_2, v20_3, 0), this);
            if (v5_0 != v1_2) {
                v14_0 = v3_3;
                v3_0 = v2_1;
                v2_0 = v13_7;
                v13_0 = v4_23;
                StringBuilder v5_1 = ((String) v5_0);
                if ((v5_1 != null) && (v5_1.length() != 0)) {
                    if (v2_0 == null) {
                        v4_1 = v5_1;
                    } else {
                        Class vtmp22 = this.this$0.getClass();
                        v4_1 = kotlin.text.StringsKt__StringsKt.T0(new kotlin.text.Regex("[\\r\\n]{3,}").replace(new kotlin.text.Regex("(\\d+)").replace(new kotlin.text.Regex("([。！？，；：])([^\\s])").replace(new kotlin.text.Regex("[ ]+").replace(new kotlin.text.Regex("[…]+").replace(kotlin.text.t.B(new kotlin.text.Regex("[<>(){}\\[\\]~^]").replace(v5_1, ""), "——", "，", 0, 4, 0), "，"), " "), "$1 $2"), com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$optimizeForTTS$1.INSTANCE), "\n\n")).toString();
                    }
                    if ((v2_0 != null) && (v15_1 != 0)) {
                        this.L$0 = v3_0;
                        this.L$1 = v14_0;
                        this.L$2 = v13_0;
                        this.L$3 = v4_1;
                        this.I$0 = v2_0;
                        this.label = 2;
                        if (v15_1.a(v4_1, this) != v1_2) {
                            v1_0 = v2_0;
                            v15_2 = v3_0;
                            v2_2 = v4_1;
                            Object[] v4_14 = this.$barrageEntity.getNickname();
                            StringBuilder v5_14 = this.$barrageEntity.getMsg();
                            String v6_13 = new StringBuilder();
                            v6_13.append("生成ai语音回复（数字人）：");
                            v6_13.append(v4_14);
                            v6_13.append(", ");
                            v6_13.append(v5_14);
                            StringBuilder v5_15 = new Object[0];
                            timber.log.Timber.a.k(v6_13.toString(), v5_15);
                            this.this$0.g = System.currentTimeMillis();
                            if (v14_0 == com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH) {
                                v4_1 = v2_2;
                                v3_0 = v15_2;
                                v2_0 = v1_0;
                            } else {
                                return kotlin.l.a;
                            }
                        } else {
                            return v1_2;
                        }
                    }
                } else {
                    String v2_4 = this.$barrageEntity.getNickname();
                    kotlin.l v0_2 = this.$barrageEntity.getMsg();
                    String v3_5 = new StringBuilder();
                    v3_5.append("生成ai回复失败：");
                    v3_5.append(v2_4);
                    v3_5.append(", ");
                    v3_5.append(v0_2);
                    String v2_5 = new Object[0];
                    timber.log.Timber.a.k(v3_5.toString(), v2_5);
                    return kotlin.l.a;
                }
            }
        } else {
            if (v2_14 == 1) {
                v2_0 = this.I$0;
                v13_0 = ((String) this.L$3);
                v14_0 = ((com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel) this.L$2);
                v15_1 = ((com.yunke.rpa.business.newinteraction.producer.d) this.L$1);
                v3_0 = ((com.yunke.live.business.director.studio.engine.script.InteractiveSpeechManager) this.L$0);
                kotlin.e.b(p34);
                v5_0 = p34;
            } else {
                if (v2_14 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_0 = this.I$0;
                    v2_2 = ((String) this.L$3);
                    v13_0 = ((String) this.L$2);
                    v14_0 = ((com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel) this.L$1);
                    v15_2 = ((com.yunke.live.business.director.studio.engine.script.InteractiveSpeechManager) this.L$0);
                    kotlin.e.b(p34);
                }
            }
        }
        if ((v2_0 != null) && ((v3_0 != null) && (v3_0.d() == 1))) {
            v3_0.g(v4_1, v13_0);
            String v2_8 = this.$barrageEntity.getNickname();
            String v3_12 = this.$barrageEntity.getMsg();
            StringBuilder v5_17 = new StringBuilder();
            v5_17.append("生成ai语音回复（口播）：");
            v5_17.append(v2_8);
            v5_17.append(", ");
            v5_17.append(v3_12);
            String v3_13 = new Object[0];
            timber.log.Timber.a.k(v5_17.toString(), v3_13);
            this.this$0.g = System.currentTimeMillis();
            if (v14_0 != com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH) {
                return kotlin.l.a;
            }
        }
        if (v14_0 != com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.VOICE) {
            String v3_14;
            com.yunke.rpa.business.newinteraction.model.InteractionTask v1_12 = this.this$0.a.getTaskInfo().getLivePlatform();
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v4_1, "content");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_12, "livePlatform");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_12, "livePlatform");
            com.yunke.rpa.business.newinteraction.model.InteractionTask v1_14 = i.a.a[v1_12.ordinal()];
            if ((v1_14 == 1) || (v1_14 == 2)) {
                v3_14 = 49;
            } else {
                if ((v1_14 == 3) || (v1_14 == 5)) {
                    v3_14 = 39;
                } else {
                    v3_14 = 149;
                }
            }
            com.yunke.rpa.business.newinteraction.model.InteractionTask v1_15;
            if (v13_0 == null) {
                v1_15 = 0;
            } else {
                v1_15 = v13_0.length();
            }
            if (v1_15 > null) {
                v1_15 += 2;
            }
            String v2_17 = kotlin.ranges.a.d((v3_14 - v1_15), 0);
            if ((v4_1.length() + v1_15) > v3_14) {
                v4_1 = kotlin.text.v.d1(v4_1, v2_17);
            }
            String v19_1 = v4_1;
            com.yunke.rpa.business.newinteraction.model.InteractionTask v1_16 = new com.yunke.rpa.business.newinteraction.model.InteractionTask;
            Object[] v4_18 = (System.currentTimeMillis() + ((long) 120000));
            com.yunke.rpa.business.newinteraction.model.CommentData v30 = new com.yunke.rpa.business.newinteraction.model.CommentData;
            v30(v19_1, v13_0, 0, 0, 0, 0, 12, 0);
            v1_16(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.COMMENT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_NOT_MATCH, 0, v4_18, 0, 0, v30, 105, 0);
            this.this$0.g = System.currentTimeMillis();
            String v3_18 = this.$barrageEntity.getNickname();
            Object[] v4_21 = this.$barrageEntity.getMsg();
            StringBuilder v5_21 = new StringBuilder();
            v5_21.append("生成ai公屏回复：");
            v5_21.append(v3_18);
            v5_21.append(", ");
            v5_21.append(v4_21);
            Object[] v4_22 = new Object[0];
            timber.log.Timber.a.k(v5_21.toString(), v4_22);
            kotlin.l v0_8 = this.this$0.b;
            v0_8.getClass();
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_16, "interactionTask");
            v0_8.b.offer(v1_16);
            return kotlin.l.a;
        } else {
            return kotlin.l.a;
        }
    }
}
