package com.yunke.helper.script.notification;
final class WechatSendSmallRoutineNineManager$getAppData$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.common.net.entity.FriendVerificationTemplateModel $data;
    final synthetic com.yunke.repository.db.table.NotificationMessagePendingReplyModel $model;
    private synthetic Object L$0;
    Object L$1;
    Object L$2;
    int label;

    WechatSendSmallRoutineNineManager$getAppData$2(com.yunke.common.net.entity.FriendVerificationTemplateModel p1, com.yunke.repository.db.table.NotificationMessagePendingReplyModel p2, kotlin.coroutines.Continuation p3)
    {
        this.$data = p1;
        this.$model = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getAppData$2 v0_1 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getAppData$2(this.$data, this.$model, p5);
        v0_1.L$0 = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getAppData$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v2_2;
        String v0_8;
        String v2_6;
        String v0_0 = "";
        StringBuilder v1_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_7 = this.label;
        try {
            if (v2_7 == null) {
                kotlin.ResultKt.throwOnFailure(p10);
                String v10_1 = ((kotlinx.coroutines.CoroutineScope) this.L$0);
                v2_2 = new kotlin.jvm.internal.Ref$ObjectRef();
                v2_2.element = "";
                boolean v6_0 = this.$data;
                if (!v6_0) {
                    boolean v6_1 = this.$model;
                    if (!v6_1) {
                        StringBuilder v1_5 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "mContext");
                        String v10_20 = com.yunke.repository.db.AppDB.Companion.get(v1_5).getAppInstanceDao().getAccountsByCategory("微信");
                        if (v10_20 != null) {
                            if (!v10_20.isEmpty()) {
                                StringBuilder v1_8 = v10_20.size();
                                int v3_0 = 0;
                                while (v3_0 < v1_8) {
                                    com.yunke.repository.db.table.AppInstanceModel v4_5 = ((com.yunke.repository.db.table.AppInstanceModel) v10_20.get(v3_0));
                                    if ((v4_5 == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, v4_5.getAccount())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v2_2.element, v4_5.getName())))) {
                                        v3_0++;
                                    } else {
                                        String v10_3 = com.yunke.helper.script.Script.a.n();
                                        String v0_2 = com.yunke.util.GsonUtils.a.d(v4_5);
                                        StringBuilder v1_1 = new StringBuilder();
                                        v1_1.append("找到匹配的微信账号: ");
                                        v1_1.append(v0_2);
                                        com.yunke.util.j.a(v10_3, v1_1.toString());
                                        return v4_5;
                                    }
                                }
                            } else {
                            }
                        }
                        return 0;
                    } else {
                        this.L$0 = v10_1;
                        this.L$1 = "";
                        this.L$2 = v2_2;
                        this.label = 1;
                        p10 = com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.getAppDataItem(v6_1, this);
                        if (p10 != v1_4) {
                            v2_6 = "";
                            v0_8 = v2_2;
                            String v10_14;
                            if (((com.yunke.repository.db.table.AppInstanceModel) p10) == null) {
                                v10_14 = 0;
                            } else {
                                v0_8.element = ((com.yunke.repository.db.table.AppInstanceModel) p10).getName();
                                String v10_15 = com.yunke.util.GsonUtils.a.d(((com.yunke.repository.db.table.AppInstanceModel) p10));
                                boolean v6_4 = new StringBuilder();
                                v6_4.append("it=");
                                v6_4.append(v10_15);
                                com.yunke.util.j.a("WechatSendSmallRoutineManager", v6_4.toString());
                                v10_14 = kotlin.Unit.INSTANCE;
                            }
                            if (v10_14 != null) {
                                v2_2 = v0_8;
                                v0_0 = v2_6;
                            } else {
                                String v10_4 = this.$model;
                                String v0_4 = kotlinx.coroutines.Dispatchers.getMain();
                                String v2_4 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getAppData$2$2$1(v10_4, 0);
                                this.L$0 = 0;
                                this.L$1 = 0;
                                this.L$2 = 0;
                                this.label = 2;
                                if (kotlinx.coroutines.BuildersKt.withContext(v0_4, v2_4, this) != v1_4) {
                                    return 0;
                                } else {
                                    return v1_4;
                                }
                            }
                        } else {
                            return v1_4;
                        }
                    }
                } else {
                    v0_0 = v6_0.getThirdUserId();
                    v2_2.element = this.$data.getThirdUserName();
                }
            } else {
                if (v2_7 == 1) {
                    v0_8 = ((kotlin.jvm.internal.Ref$ObjectRef) this.L$2);
                    v2_6 = ((String) this.L$1);
                    kotlin.ResultKt.throwOnFailure(p10);
                } else {
                    if (v2_7 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p10);
                        return 0;
                    }
                }
            }
        } catch (String v10_8) {
            String v0_7 = com.yunke.helper.script.Script.a.n();
            String v10_9 = v10_8.getMessage();
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("获取应用数据失败: ");
            v1_3.append(v10_9);
            com.yunke.util.j.c(v0_7, v1_3.toString());
        }
        return 0;
    }
}
