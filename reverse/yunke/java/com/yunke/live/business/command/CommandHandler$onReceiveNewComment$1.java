package com.yunke.live.business.command;
final class CommandHandler$onReceiveNewComment$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $msg;
    private synthetic Object L$0;
    int label;

    public CommandHandler$onReceiveNewComment$1(String p1, kotlin.coroutines.c p2)
    {
        this.$msg = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.live.business.command.CommandHandler$onReceiveNewComment$1 v0_1 = new com.yunke.live.business.command.CommandHandler$onReceiveNewComment$1(this.$msg, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.command.CommandHandler$onReceiveNewComment$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p19)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.e.b(p19);
            try {
                kotlin.l v0_12 = com.android.lib.base.utils.e.e(this.$msg, "data");
            } catch (kotlin.l v0_8) {
                kotlin.Result.constructor-impl(kotlin.e.a(v0_8));
                return kotlin.l.a;
            }
            if (v0_12 != null) {
                if (v0_12.length() != 0) {
                    long v1_6 = com.android.lib.base.utils.e.e(v0_12, "taskId");
                    if (v1_6 != 0) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_6);
                        com.yunke.rpa.business.newinteraction.model.CommentData v2_4 = com.yunke.live.YKLiveService.Companion.getInstance().getLivingInfo();
                        if (v2_4 != null) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(v2_4.getLiveTaskId(), v1_6)) {
                                String v3_1 = com.android.lib.base.utils.e.e(v0_12, "content");
                                if (v3_1 != null) {
                                    com.yunke.rpa.business.newinteraction.model.CommentData v2_6;
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
                                    String v4 = com.android.lib.base.utils.e.e(v0_12, "nickname");
                                    kotlin.l v0_14 = com.android.lib.base.utils.e.b(v0_12, "kind");
                                    if (v0_14 == 1) {
                                        v2_6 = com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_MATCH;
                                    } else {
                                        if (v0_14 == 2) {
                                            v2_6 = com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.USER_ACTION_ENTER;
                                        } else {
                                            if (v0_14 == 3) {
                                                v2_6 = com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.USER_ACTION_FOLLOW;
                                            } else {
                                                if (v0_14 == 5) {
                                                    v2_6 = com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.USER_ACTION_LIKE;
                                                } else {
                                                    return kotlin.l.a;
                                                }
                                            }
                                        }
                                    }
                                    com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType v11 = v2_6;
                                    kotlin.l v0_16;
                                    if (v0_14 != 1) {
                                        v0_16 = com.yunke.rpa.business.newinteraction.model.RPAInteractionType.USER_ACTION;
                                    } else {
                                        v0_16 = com.yunke.rpa.business.newinteraction.model.RPAInteractionType.COMMENT;
                                    }
                                    long v13_0 = (System.currentTimeMillis() + ((long) 120000));
                                    com.yunke.rpa.business.newinteraction.model.CommentData v15 = new com.yunke.rpa.business.newinteraction.model.CommentData;
                                    v15(v3_1, v4, 0, 0, 0, 0, 12, 0);
                                    com.yunke.rpa.business.newinteraction.model.InteractionTask v5_4 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, v0_16, v11, 0, v13_0, 0, 0, v15, 105, 0);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_4, "interactionTask");
                                    com.yunke.rpa.business.newinteraction.b.a.setValue(v5_4);
                                    kotlin.Result.constructor-impl(kotlin.l.a);
                                    return kotlin.l.a;
                                } else {
                                    return kotlin.l.a;
                                }
                            } else {
                                com.yunke.rpa.business.newinteraction.model.CommentData v2_0 = new Object[0];
                                timber.log.Timber.a.r("popGoods：liveTaskId error", v2_0);
                                return kotlin.l.a;
                            }
                        } else {
                            com.yunke.rpa.business.newinteraction.model.CommentData v2_1 = new Object[0];
                            timber.log.Timber.a.r("popGoods：liveInfo null", v2_1);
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
