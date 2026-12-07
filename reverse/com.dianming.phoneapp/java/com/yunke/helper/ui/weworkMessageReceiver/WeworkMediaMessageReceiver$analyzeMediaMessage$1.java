package com.yunke.helper.ui.weworkMessageReceiver;
final class WeworkMediaMessageReceiver$analyzeMediaMessage$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo b;

    WeworkMediaMessageReceiver$analyzeMediaMessage$1(com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageReceiver$analyzeMediaMessage$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageReceiver$analyzeMediaMessage$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.a;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p11);
                String v1_5 = this.b;
                this.a = 1;
                p11 = com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader.a.e(v1_5, this);
                if (p11 != v0_0) {
                    if (((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p11) != null) {
                        com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.a.g(this.b.K(), ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p11), this.b.q0(), this.b.L(), this.b.N());
                        String v0_7 = this.b.N();
                        String v1_2 = this.b.Z();
                        String v2_2 = this.b.K();
                        String v4_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p11).getType();
                        StringBuilder v5_2 = new StringBuilder();
                        v5_2.append("媒体消息已入队: dedupKey=");
                        v5_2.append(v0_7);
                        v5_2.append(", category=");
                        v5_2.append(v1_2);
                        v5_2.append(", conversationId=");
                        v5_2.append(v2_2);
                        v5_2.append(", type=");
                        v5_2.append(v4_1);
                        com.yunke.util.j.c("WeworkMediaMessageReceiver", v5_2.toString());
                    } else {
                        String v0_9 = this.b.N();
                        String v1_4 = this.b.Z();
                        String v2_4 = new StringBuilder();
                        v2_4.append("媒体处理失败，丢弃: dedupKey=");
                        v2_4.append(v0_9);
                        v2_4.append(", category=");
                        v2_4.append(v1_4);
                        com.yunke.util.j.c("WeworkMediaMessageReceiver", v2_4.toString());
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p11);
                }
            }
        } catch (String v0_10) {
            kotlin.Unit v11_11 = v0_10;
            String v0_12 = this.b.N();
            kotlin.Unit v11_12 = v11_11.getMessage();
            String v1_7 = new StringBuilder();
            v1_7.append("媒体处理协程异常，丢弃: dedupKey=");
            v1_7.append(v0_12);
            v1_7.append(", ");
            v1_7.append(v11_12);
            com.yunke.util.j.c("WeworkMediaMessageReceiver", v1_7.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
