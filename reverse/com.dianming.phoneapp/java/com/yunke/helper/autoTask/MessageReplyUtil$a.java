package com.yunke.helper.autoTask;
final class MessageReplyUtil$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic android.content.Context b;
    final synthetic com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity c;
    final synthetic Boolean d;

    MessageReplyUtil$a(android.content.Context p1, com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity p2, Boolean p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.autoTask.MessageReplyUtil$a(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.MessageReplyUtil$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.autoTask.MessageReplyUtil$a$a v1_0 = this.a;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p10);
                if (com.yunke.common.utils.b0.e("key_ydjjr_message_head", 0) != 1) {
                    if (com.yunke.common.utils.b0.e("key_ydjjr_message_head", 0) != 2) {
                        com.yunke.util.j.c("MessageReplyUtil", "-----不正常的都等待脚本唤起--");
                        Object v10_6 = kotlinx.coroutines.Dispatchers.getMain();
                        com.yunke.helper.autoTask.MessageReplyUtil$a$a v1_2 = new com.yunke.helper.autoTask.MessageReplyUtil$a$a(this.d, 0);
                        this.a = 2;
                        if (kotlinx.coroutines.BuildersKt.withContext(v10_6, v1_2, this) == v0_0) {
                            return v0_0;
                        }
                    } else {
                        com.yunke.util.j.c("MessageReplyUtil", "-----当前正常，直接发送消息--");
                        com.yunke.helper.script.util.AjkScriptUtil.a.h(this.b, this.c.getText(), this.c.getThirdFriendId());
                        String v0_2 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "mContext");
                        com.yunke.repository.db.AppDB.Companion.get(v0_2).getAggregateChatDao().deleteTask(this.c.getLogId());
                    }
                } else {
                    com.yunke.util.j.c("MessageReplyUtil", "-----等待1.5秒---");
                    this.a = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1500, this) != v0_0) {
                    } else {
                        return v0_0;
                    }
                }
            } else {
                if (v1_0 == 1) {
                    kotlin.ResultKt.throwOnFailure(p10);
                } else {
                    if (v1_0 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p10);
                    }
                }
            }
        } catch (Object v10_15) {
            Object v10_16 = v10_15.getMessage();
            String v0_7 = new StringBuilder();
            v0_7.append("处理YDJJR消息失败----");
            v0_7.append(v10_16);
            com.yunke.util.j.c("MessageReplyUtil", v0_7.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
