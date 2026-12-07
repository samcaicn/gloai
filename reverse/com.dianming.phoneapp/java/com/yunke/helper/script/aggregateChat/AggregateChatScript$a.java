package com.yunke.helper.script.aggregateChat;
final class AggregateChatScript$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.repository.db.table.AggregateChatModel b;

    AggregateChatScript$a(com.yunke.repository.db.table.AggregateChatModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.aggregateChat.AggregateChatScript$a(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.aggregateChat.AggregateChatScript$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p8);
            com.yunke.repository.db.table.AggregateChatModel v8_2 = 0;
            try {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b.getPushType(), "message_aggregate_chat")) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b.getPushType(), "message_reply_whatsapp")) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b.getPushType(), "message_reply_ajkm")) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b.getPushType(), "message_reply_wechat_video")) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.b.getPushType(), "message_reply_qw")) {
                                    String v2_4 = com.yunke.helper.UiApp.mContext;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "mContext");
                                    v8_2 = com.yunke.repository.db.AppDB.Companion.get(v2_4).getAggregateChatDao().getAggregateChatNotSend(com.yunke.helper.script.aggregateChat.AggregateChatScript.a(), "message_reply_qw");
                                }
                            } else {
                                String v2_6 = com.yunke.helper.UiApp.mContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "mContext");
                                v8_2 = com.yunke.repository.db.AppDB.Companion.get(v2_6).getAggregateChatDao().getAggregateChatNotSend(com.yunke.helper.script.aggregateChat.AggregateChatScript.a(), "message_reply_wechat_video");
                                return v8_2;
                            }
                        } else {
                            com.yunke.repository.db.dao.AggregateChatDao v1_8 = com.yunke.helper.UiApp.mContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "mContext");
                            v8_2 = com.yunke.repository.db.AppDB.Companion.get(v1_8).getAggregateChatDao().getAggregateChatNotSend(com.yunke.helper.script.aggregateChat.AggregateChatScript.a(), "message_reply_ajkm");
                            return v8_2;
                        }
                    } else {
                        com.yunke.repository.db.dao.AggregateChatDao v1_10 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "mContext");
                        v8_2 = com.yunke.repository.db.AppDB.Companion.get(v1_10).getAggregateChatDao().getAggregateChatNotSend(com.yunke.helper.script.aggregateChat.AggregateChatScript.a(), "message_reply_whatsapp");
                        return v8_2;
                    }
                } else {
                    com.yunke.repository.db.dao.AggregateChatDao v1_12 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_12, "mContext");
                    v8_2 = com.yunke.repository.db.AppDB.Companion.get(v1_12).getAggregateChatDao().getAggregateChatNotSend(com.yunke.helper.script.aggregateChat.AggregateChatScript.a(), "message_aggregate_chat");
                    return v8_2;
                }
            } catch (Exception) {
            }
            return v8_2;
        }
    }
}
