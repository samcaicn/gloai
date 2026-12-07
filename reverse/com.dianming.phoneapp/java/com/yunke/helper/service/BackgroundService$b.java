package com.yunke.helper.service;
final class BackgroundService$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.service.BackgroundService b;

    BackgroundService$b(com.yunke.helper.service.BackgroundService p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.service.BackgroundService$b(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.service.BackgroundService$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p20)
    {
        Object v2_3;
        kotlin.Unit v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_5 = this.a;
        if (v2_5 == null) {
            kotlin.ResultKt.throwOnFailure(p20);
            Object v2_1 = com.yunke.repository.db.AppDB.Companion.get(this.b).getNotificationMessagePendingReplyDao();
            java.util.ArrayList v5_1 = com.yunke.login.l0.C().userId;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "getNotNullAPPUser().userId");
            this.a = 1;
            v2_3 = v2_1.getAllPendingReply(v5_1, this);
            if (v2_3 != v1_3) {
                Object v2_4 = ((java.util.List) v2_3);
                if (!v2_4.isEmpty()) {
                    com.yunke.repository.db.dao.NotificationMessagePendingReplyDao v4_1 = v2_4.size();
                    java.util.ArrayList v5_3 = new StringBuilder();
                    v5_3.append("----上传记录并且删除---");
                    v5_3.append(v4_1);
                    v5_3.append("-");
                    com.yunke.util.j.c("BackgroundService", v5_3.toString());
                    com.yunke.repository.db.dao.NotificationMessagePendingReplyDao v4_5 = new java.util.ArrayList();
                    java.util.ArrayList v5_5 = v2_4.iterator();
                    while (v5_5.hasNext()) {
                        int v6_13 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v5_5.next());
                        com.yunke.common.net.request.AutoReplyMatchingContentBody v7_1 = new com.yunke.common.net.request.AutoReplyMatchingContentBody();
                        v7_1.setNickName(v6_13.getSenderName());
                        v7_1.setSource(4);
                        v7_1.setMsgCount(v6_13.getMsgCount());
                        if (v6_13.isMatchKeyword()) {
                            if (!v6_13.getFuzzyKeywords().isEmpty()) {
                                String v8_1 = kotlin.collections.CollectionsKt.joinToString$default(v6_13.getFuzzyKeywords(), ",", 0, 0, 0, 0, 0, 62, 0);
                                if (v8_1 == null) {
                                    v8_1 = "";
                                }
                                v7_1.setFuzzyKeywords(v8_1);
                            }
                            if (!v6_13.getExactKeywords().isEmpty()) {
                                String v8_4 = kotlin.collections.CollectionsKt.joinToString$default(v6_13.getExactKeywords(), ",", 0, 0, 0, 0, 0, 62, 0);
                                if (v8_4 == null) {
                                    v8_4 = "";
                                }
                                v7_1.setExactKeywords(v8_4);
                            }
                        }
                        int v6_0;
                        if (!v6_13.isMatchKeyword()) {
                            v6_0 = v6_13.getDefReplyId();
                        } else {
                            v6_0 = v6_13.getReplyId();
                        }
                        v7_1.setReplyId(v6_0);
                        v7_1.setSendStatus(0);
                        v7_1.setSendReason("");
                        v4_5.add(v7_1);
                    }
                    this.b.h(v4_5);
                    com.yunke.repository.db.dao.NotificationMessagePendingReplyDao v4_9 = com.yunke.repository.db.AppDB.Companion.get(this.b).getNotificationMessagePendingReplyDao();
                    java.util.ArrayList v5_9 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_4, 10));
                    Object v2_6 = v2_4.iterator();
                    while (v2_6.hasNext()) {
                        v5_9.add(kotlin.coroutines.jvm.internal.Boxing.boxInt(((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v2_6.next()).getId()));
                    }
                    this.a = 2;
                    if (v4_9.deleteByIds(v5_9, this) == v1_3) {
                        return v1_3;
                    }
                }
            }
        } else {
            if (v2_5 == 1) {
                kotlin.ResultKt.throwOnFailure(p20);
                v2_3 = p20;
            } else {
                if (v2_5 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p20);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
