package com.yunke.helper.autoTask;
final class AiAutoDBUtil$getNotReplyMessage$1$1$1$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.entity.YunkeDataListEntity b;
    final synthetic java.util.List c;
    final synthetic com.yunke.repository.db.dao.MessageReplyDao d;

    AiAutoDBUtil$getNotReplyMessage$1$1$1$a(com.yunke.entity.YunkeDataListEntity p1, java.util.List p2, com.yunke.repository.db.dao.MessageReplyDao p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.autoTask.AiAutoDBUtil$getNotReplyMessage$1$1$1$a(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiAutoDBUtil$getNotReplyMessage$1$1$1$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p15)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p15);
            com.yunke.helper.autoTask.AiAutoDBUtil.b();
            String v1_0 = this.c;
            java.util.Set v2_1 = this.d;
            kotlin.Unit v0_7 = this.b.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "body.data");
            kotlin.Unit v0_9 = v0_7.iterator();
            while (v0_9.hasNext()) {
                String v3_8 = ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) v0_9.next());
                String v4_7 = com.yunke.util.GsonUtils.a;
                String v5_5 = v4_7.d(v3_8);
                String v6_2 = new StringBuilder();
                v6_2.append("---当前操作数据--");
                v6_2.append(v5_5);
                com.yunke.util.j.d(v6_2.toString());
                if (v3_8.getStatus() == 1) {
                    String v9 = v4_7.d(v3_8);
                    String v4_8 = v3_8.getPushType();
                    String v5_8 = v4_8.hashCode();
                    if (v5_8 == -1019892097) {
                        if (v4_8.equals("message_reply_whatsapp")) {
                            android.app.Application v8_0 = com.yunke.helper.UiApp.mContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_0, "mContext");
                            com.yunke.helper.autoTask.MessageReplyUtil.j(com.yunke.helper.autoTask.MessageReplyUtil.a, v8_0, v9, v3_8.getPushType(), 0, 8, 0);
                            com.yunke.helper.autoTask.AiAutoDBUtil.f().remove(v3_8.getMsgId());
                            if ((v3_8.getStatus() != 0) && (v3_8.getStatus() != 5)) {
                                String v3_2 = v3_8.getMsgId();
                                String v4_5 = com.yunke.login.l0.C().userId;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "getNotNullAPPUser().userId");
                                String v3_4 = v2_1.delete(v3_2, v4_5);
                                String v5_4 = new StringBuilder();
                                v5_4.append("删除结果: ");
                                v5_4.append(v3_4);
                                com.yunke.util.j.c("getNotReplyMessage", v5_4.toString());
                            }
                        }
                    } else {
                        if (v5_8 == -332761416) {
                            if (v4_8.equals("message_reply_ajkm")) {
                                android.app.Application v8_1 = com.yunke.helper.UiApp.mContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "mContext");
                                com.yunke.helper.autoTask.MessageReplyUtil.d(com.yunke.helper.autoTask.MessageReplyUtil.a, v8_1, v9, v3_8.getPushType(), 0, 8, 0);
                            } else {
                            }
                        } else {
                            if (v5_8 == 960547027) {
                                if (v4_8.equals("message_reply_qw")) {
                                    android.app.Application v8_2 = com.yunke.helper.UiApp.mContext;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "mContext");
                                    com.yunke.helper.autoTask.MessageReplyUtil.f(com.yunke.helper.autoTask.MessageReplyUtil.a, v8_2, v9, v3_8.getPushType(), 0, 8, 0);
                                } else {
                                }
                            } else {
                            }
                        }
                    }
                    android.app.Application v8_3 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "mContext");
                    com.yunke.helper.autoTask.MessageReplyUtil.h(com.yunke.helper.autoTask.MessageReplyUtil.a, v8_3, v9, v3_8.getPushType(), 0, 8, 0);
                }
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
