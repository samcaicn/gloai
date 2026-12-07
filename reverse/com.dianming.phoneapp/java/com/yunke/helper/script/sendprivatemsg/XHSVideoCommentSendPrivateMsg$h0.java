package com.yunke.helper.script.sendprivatemsg;
final class XHSVideoCommentSendPrivateMsg$h0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    int b;
    final synthetic com.yunke.repository.db.table.AppInstanceModel c;

    XHSVideoCommentSendPrivateMsg$h0(com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$h0(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg$h0) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        Object v1_2;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = this.b;
        if (v1_1 == null) {
            kotlin.Unit v9_4;
            kotlin.ResultKt.throwOnFailure(p9);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动小红书中，请稍等...");
            kotlin.Unit v9_3 = this.c;
            if (v9_3 == null) {
                v9_4 = 0;
            } else {
                v9_4 = v9_3.getIndex();
            }
            v1_2 = v9_4;
            com.yunke.helper.utils.AppUtils.a.n("com.xingin.xhs");
            this.a = v1_2;
            this.b = 1;
            if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.J(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a, 1000, this) != v0_0) {
                this.b = 2;
                if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("小红书", v1_2, this) != v0_0) {
                    this.b = 3;
                    if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.J(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a, 3000, this) != v0_0) {
                        if (this.c != null) {
                            this.b = 5;
                            if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.n(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a, this) == v0_0) {
                                return v0_0;
                            }
                        } else {
                            com.yunke.helper.utils.AppUtils.a.A();
                            this.b = 4;
                            if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.J(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a, 2000, this) != v0_0) {
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_2 = this.a;
                kotlin.ResultKt.throwOnFailure(p9);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(p9);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(p9);
                    } else {
                        if (v1_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(p9);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(p9);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
