package com.yunke.live.interaction;
final class LiveInteractionService$onBarrageReceived$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.db.BarrageEntity $barrage;
    int label;
    final synthetic com.yunke.live.interaction.LiveInteractionService this$0;

    public LiveInteractionService$onBarrageReceived$1(com.yunke.rpa.model.db.BarrageEntity p1, com.yunke.live.interaction.LiveInteractionService p2, kotlin.coroutines.c p3)
    {
        this.$barrage = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.interaction.LiveInteractionService$onBarrageReceived$1(this.$barrage, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.interaction.LiveInteractionService$onBarrageReceived$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        String v1_4 = kotlin.coroutines.intrinsics.a.e();
        StringBuilder v2_1 = this.label;
        try {
            if (v2_1 == null) {
                kotlin.e.b(p12);
                timber.log.Timber$b v12_1 = timber.log.Timber.a;
                StringBuilder v2_0 = v12_1.v("LiveInteractionService");
                com.yunke.rpa.model.db.BarrageEntity v7_1 = this.$barrage.getNickname();
                com.yunke.rpa.model.db.BarrageEntity v8_1 = this.$barrage.getMsg();
                StringBuilder v9_1 = new StringBuilder();
                v9_1.append("进入管道: ");
                v9_1.append(v7_1);
                v9_1.append(" ");
                v9_1.append(v8_1);
                com.yunke.rpa.model.db.BarrageEntity v8_2 = new Object[0];
                v2_0.a(v9_1.toString(), v8_2);
                if (com.yunke.live.interaction.LiveInteractionService.b(this.this$0).filterBarrage(com.yunke.live.interaction.LiveInteractionService.e(this.this$0), this.$barrage)) {
                    if (com.yunke.live.interaction.LiveInteractionService.c(this.this$0).a(this.$barrage)) {
                        timber.log.Timber$b v12_23 = com.yunke.live.interaction.LiveInteractionService.d(this.this$0);
                        Object[] v0_16 = this.$barrage;
                        this.label = 1;
                        p12 = v12_23.e(v0_16, this);
                        if (p12 != v1_4) {
                            if (!((Boolean) p12).booleanValue()) {
                                if (com.yunke.live.interaction.LiveInteractionService.a(this.this$0) == null) {
                                    timber.log.Timber$b v12_6 = com.yunke.live.interaction.LiveInteractionService.f(this.this$0);
                                    Object[] v0_1 = this.$barrage;
                                    this.label = 2;
                                    p12 = v12_6.l(v0_1, this);
                                    if (p12 != v1_4) {
                                        if (!((Boolean) p12).booleanValue()) {
                                            timber.log.Timber$b v12_17 = timber.log.Timber.a.v("LiveInteractionService");
                                            kotlin.l v11_11 = this.$barrage.getNickname();
                                            Object[] v0_10 = new StringBuilder();
                                            v0_10.append("不处理: ");
                                            v0_10.append(v11_11);
                                            Object[] v0_11 = new Object[0];
                                            v12_17.a(v0_10.toString(), v0_11);
                                        } else {
                                            timber.log.Timber$b v12_19 = timber.log.Timber.a.v("LiveInteractionService");
                                            kotlin.l v11_14 = this.$barrage.getNickname();
                                            Object[] v0_13 = new StringBuilder();
                                            v0_13.append("已由大模型回复: ");
                                            v0_13.append(v11_14);
                                            Object[] v0_14 = new Object[0];
                                            v12_19.a(v0_13.toString(), v0_14);
                                            return kotlin.l.a;
                                        }
                                    } else {
                                        return v1_4;
                                    }
                                } else {
                                    timber.log.Timber$b v12_8 = com.yunke.live.interaction.LiveInteractionService.a(this.this$0);
                                    if (v12_8 != null) {
                                        v12_8.d(this.$barrage);
                                    }
                                    timber.log.Timber$b v12_10 = timber.log.Timber.a.v("LiveInteractionService");
                                    kotlin.l v11_2 = this.$barrage.getNickname();
                                    Object[] v0_4 = new StringBuilder();
                                    v0_4.append("已由数字人回复: ");
                                    v0_4.append(v11_2);
                                    Object[] v0_5 = new Object[0];
                                    v12_10.a(v0_4.toString(), v0_5);
                                    return kotlin.l.a;
                                }
                            } else {
                                timber.log.Timber$b v12_12 = timber.log.Timber.a.v("LiveInteractionService");
                                kotlin.l v11_6 = this.$barrage.getNickname();
                                Object[] v0_7 = new StringBuilder();
                                v0_7.append("已由关键词回复: ");
                                v0_7.append(v11_6);
                                Object[] v0_8 = new Object[0];
                                v12_12.a(v0_7.toString(), v0_8);
                                return kotlin.l.a;
                            }
                        } else {
                            return v1_4;
                        }
                    } else {
                        timber.log.Timber$b v12_24 = v12_1.v("LiveInteractionService");
                        String v1_7 = this.$barrage.getNickname();
                        kotlin.l v11_20 = this.$barrage.getMsg();
                        StringBuilder v2_9 = new StringBuilder();
                        v2_9.append("频率控制拦截: ");
                        v2_9.append(v1_7);
                        v2_9.append(" ");
                        v2_9.append(v11_20);
                        Object[] v0_17 = new Object[0];
                        v12_24.a(v2_9.toString(), v0_17);
                        return kotlin.l.a;
                    }
                } else {
                    timber.log.Timber$b v12_25 = v12_1.v("LiveInteractionService");
                    String v1_9 = this.$barrage.getNickname();
                    kotlin.l v11_24 = this.$barrage.getMsg();
                    StringBuilder v2_11 = new StringBuilder();
                    v2_11.append("前置过滤拦截: ");
                    v2_11.append(v1_9);
                    v2_11.append(" ");
                    v2_11.append(v11_24);
                    Object[] v0_18 = new Object[0];
                    v12_25.a(v2_11.toString(), v0_18);
                    return kotlin.l.a;
                }
            } else {
                if (v2_1 == 1) {
                    kotlin.e.b(p12);
                } else {
                    if (v2_1 != 2) {
                        kotlin.l v11_9 = new IllegalStateException;
                        v11_9("call to \'resume\' before \'invoke\' with coroutine");
                        throw v11_9;
                    } else {
                        kotlin.e.b(p12);
                    }
                }
            }
        } catch (kotlin.l v11_17) {
            Object[] v0_15 = new Object[0];
            timber.log.Timber.a.v("LiveInteractionService").t(v11_17, "processBarrage error", v0_15);
        }
        return kotlin.l.a;
    }
}
