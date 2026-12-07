package com.yunke.live.business.command;
final class CommandHandler$popGoods$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $msg;
    private synthetic Object L$0;
    int label;

    public CommandHandler$popGoods$1(String p1, kotlin.coroutines.c p2)
    {
        this.$msg = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.live.business.command.CommandHandler$popGoods$1 v0_1 = new com.yunke.live.business.command.CommandHandler$popGoods$1(this.$msg, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.command.CommandHandler$popGoods$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p19)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.e.b(p19);
            Object v0_16 = com.android.lib.base.utils.e.e(this.$msg, "data");
            if (v0_16 != null) {
                if (v0_16.length() != 0) {
                    Object[] v2_7 = com.android.lib.base.utils.e.e(v0_16, "taskId");
                    if (v2_7 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_7);
                        int v3_5 = com.yunke.live.YKLiveService.Companion.getInstance().getLivingInfo();
                        if (v3_5 != 0) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(v3_5.getLiveTaskId(), v2_7)) {
                                Object[] v2_10 = com.android.lib.base.utils.e.f(v0_16, "name", 0);
                                Object v0_18 = com.android.lib.base.utils.e.c(v0_16, "index", 1);
                                if ((v0_18 < null) || (v0_18 >= 201)) {
                                    int v3_11 = new StringBuilder();
                                    v3_11.append("popGoods：index invalid: ");
                                    v3_11.append(v0_18);
                                    int v3_12 = new Object[0];
                                    timber.log.Timber.a.r(v3_11.toString(), v3_12);
                                    return kotlin.l.a;
                                } else {
                                    int v3_13 = timber.log.Timber.a;
                                    long v4_3 = new StringBuilder();
                                    v4_3.append("popGoods：index=");
                                    v4_3.append(v0_18);
                                    com.yunke.rpa.business.newinteraction.model.InteractionTask v5_1 = new Object[0];
                                    v3_13.a(v4_3.toString(), v5_1);
                                    if ((System.currentTimeMillis() - com.yunke.live.business.command.CommandHandler.a()) >= 20000) {
                                        com.yunke.live.business.command.CommandHandler.c(System.currentTimeMillis());
                                        com.yunke.rpa.business.newinteraction.model.InteractionTask v5_3 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.GOODS_CHANGE, 0, 0, 9223372036854775807, 0, 0, new com.yunke.rpa.business.newinteraction.model.ChangeGoods(0, v0_18, -1, v2_10), 109, 0);
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_3, "interactionTask");
                                        com.yunke.rpa.business.newinteraction.b.a.setValue(v5_3);
                                        Object v0_2 = kotlin.Result.constructor-impl(kotlin.l.a);
                                        Object v0_13 = kotlin.Result.exceptionOrNull-impl(v0_2);
                                        if (v0_13 != null) {
                                            Object[] v1_1 = new Object[0];
                                            timber.log.Timber.a.t(v0_13, "popGoods 处理异常", v1_1);
                                        }
                                        return kotlin.l.a;
                                    } else {
                                        Object[] v2_0 = new Object[0];
                                        v3_13.r("popGoods 太频繁 小于30秒, 忽略", v2_0);
                                        return kotlin.l.a;
                                    }
                                }
                            } else {
                                int v3_0 = new Object[0];
                                timber.log.Timber.a.r("popGoods：liveTaskId error", v3_0);
                                return kotlin.l.a;
                            }
                        } else {
                            int v3_1 = new Object[0];
                            timber.log.Timber.a.r("popGoods：liveInfo null", v3_1);
                            return kotlin.l.a;
                        }
                    } else {
                        return kotlin.l.a;
                    }
                } else {
                }
            }
            return kotlin.l.a;
        }
    }
}
