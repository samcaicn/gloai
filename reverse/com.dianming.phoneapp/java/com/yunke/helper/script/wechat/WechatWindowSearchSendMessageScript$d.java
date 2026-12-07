package com.yunke.helper.script.wechat;
final class WechatWindowSearchSendMessageScript$d extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    long c;
    int d;
    int e;

    WechatWindowSearchSendMessageScript$d(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$d(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$d) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p17)
    {
        String v3_1;
        com.yunke.repository.db.table.NotificationMessagePendingReplyModel v2_5;
        com.yunke.repository.db.table.NotificationMessagePendingReplyModel v2_0;
        int v1_3;
        com.yunke.repository.db.table.NotificationMessagePendingReplyModel v0_8;
        com.yunke.repository.db.table.NotificationMessagePendingReplyModel v0_5;
        com.yunke.repository.db.table.NotificationMessagePendingReplyModel v2_11;
        Object v8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.repository.db.table.NotificationMessagePendingReplyModel v0_6 = this.e;
        int v9 = 0;
        if (v0_6 == null) {
            kotlin.ResultKt.throwOnFailure(p17);
            v1_3 = com.yunke.login.l0.C().userId;
            v3_1 = System.currentTimeMillis();
            com.yunke.repository.db.table.NotificationMessagePendingReplyModel v2_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
            v0_5 = com.yunke.repository.db.AppDB.Companion.get(v2_1).getNotificationMessagePendingReplyDao();
            com.yunke.repository.db.table.NotificationMessagePendingReplyModel v2_3 = com.yunke.helper.script.Script.a.n();
            long v5_1 = com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.d();
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("---getNewMsg--");
            v6_1.append(v5_1);
            com.yunke.util.j.c(v2_3, v6_1.toString());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "userId");
            com.yunke.repository.db.table.NotificationMessagePendingReplyModel v2_4 = com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.d();
            this.a = v1_3;
            this.b = v0_5;
            this.c = v3_1;
            this.e = 1;
            v2_5 = v0_5.findOneOlderThanMinutes(v1_3, v2_4, v3_1, ((long) com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.a()), this);
            if (v2_5 != v8) {
                v2_0 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v2_5);
                if (v2_0 == null) {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getNewMsg--当前微信已经查找完毕了，查找另一个微信");
                    v2_11 = (com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.d() ^ 1);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "userId");
                    this.a = 0;
                    this.b = 0;
                    this.d = v2_11;
                    this.e = 2;
                    v0_8 = v0_5.findOneOlderThanMinutes(v1_3, v2_11, v3_1, ((long) com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.a()), this);
                    if (v0_8 != v8) {
                        com.yunke.repository.db.table.NotificationMessagePendingReplyModel v0_12 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v0_8);
                        if (v0_12 != null) {
                            int v1_5;
                            if (v2_11 == null) {
                                v1_5 = 0;
                            } else {
                                v1_5 = 1;
                            }
                            com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.e(v1_5);
                        }
                        v2_0 = v0_12;
                    } else {
                        return v8;
                    }
                }
            }
        } else {
            if (v0_6 == 1) {
                com.yunke.repository.db.table.NotificationMessagePendingReplyModel v0_7 = this.c;
                com.yunke.repository.db.table.NotificationMessagePendingReplyModel v2_7 = ((com.yunke.repository.db.dao.NotificationMessagePendingReplyDao) this.b);
                String v3_3 = ((String) this.a);
                kotlin.ResultKt.throwOnFailure(p17);
                v1_3 = v3_3;
                v3_1 = v0_7;
                v0_5 = v2_7;
                v2_5 = p17;
            } else {
                if (v0_6 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    com.yunke.repository.db.table.NotificationMessagePendingReplyModel v0_11 = this.d;
                    kotlin.ResultKt.throwOnFailure(p17);
                    v2_11 = v0_11;
                    v0_8 = p17;
                }
            }
        }
        com.yunke.repository.db.table.NotificationMessagePendingReplyModel v0_1 = com.yunke.helper.script.Script.a.n();
        if (v2_0 != null) {
            v9 = 1;
        }
        int v1_1 = new StringBuilder();
        v1_1.append("---getNewMsg--最终结果--");
        v1_1.append(v9);
        com.yunke.util.j.c(v0_1, v1_1.toString());
        return v2_0;
    }
}
