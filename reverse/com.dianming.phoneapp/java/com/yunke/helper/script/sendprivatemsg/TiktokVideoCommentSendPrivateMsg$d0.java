package com.yunke.helper.script.sendprivatemsg;
final class TiktokVideoCommentSendPrivateMsg$d0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    int b;
    final synthetic com.yunke.repository.db.table.AppInstanceModel c;

    TiktokVideoCommentSendPrivateMsg$d0(com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$d0(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$d0) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        long v1_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_2 = this.b;
        if (v1_2 == 0) {
            Object v8_3;
            kotlin.ResultKt.throwOnFailure(p8);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动抖音中，请稍等...");
            Object v8_2 = this.c;
            if (v8_2 == null) {
                v8_3 = 0;
            } else {
                v8_3 = v8_2.getIndex();
            }
            v1_1 = v8_3;
            com.yunke.helper.utils.AppUtils.a.C();
            this.a = v1_1;
            this.b = 1;
            if (com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.D(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.a, 1000, this) != v0_0) {
                this.b = 2;
                if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("抖音", v1_1, this) != v0_0) {
                    this.b = 3;
                    if (com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.D(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.a, 3000, this) != v0_0) {
                        if (this.c == null) {
                            com.yunke.helper.utils.AppUtils.a.u();
                            this.b = 4;
                            if (com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.D(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.a, 2000, this) == v0_0) {
                                return v0_0;
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_2 == 1) {
                v1_1 = this.a;
                kotlin.ResultKt.throwOnFailure(p8);
            } else {
                if (v1_2 == 2) {
                    kotlin.ResultKt.throwOnFailure(p8);
                } else {
                    if (v1_2 == 3) {
                        kotlin.ResultKt.throwOnFailure(p8);
                    } else {
                        if (v1_2 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(p8);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
