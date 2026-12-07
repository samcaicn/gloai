package com.yunke.helper.ui.materialHome.aiWork;
final class AiWeChatAutoFriendVerificationActivity$openWxSearchNickNameMore$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.repository.db.table.AppInstanceModel b;
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity c;
    final synthetic String d;

    AiWeChatAutoFriendVerificationActivity$openWxSearchNickNameMore$1(com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity p2, String p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity$openWxSearchNickNameMore$1(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity$openWxSearchNickNameMore$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        kotlin.Unit v9_4;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_3 = this.a;
        if (v1_3 == 0) {
            kotlin.ResultKt.throwOnFailure(p9);
            com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
            com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("微信", this.b.getIndex());
            int v1_2 = this.b;
            com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity v7_1 = this.c;
            this.a = 1;
            p9 = com.yunke.helper.script.CheckAppInfoScriptSuspend.a.d(v1_2, 1, v7_1, this);
            if (p9 != v0_0) {
                v9_4 = ((String) p9);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((String) p9), "主动中断")) {
                    if (android.text.TextUtils.isEmpty(((String) p9))) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("----当前异常，重启一次");
                        com.yunke.util.j.c("AutoTaskQueueService", "----当前异常，重启一次");
                        int v1_7 = this.b;
                        com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity v7_2 = this.c;
                        this.a = 2;
                        p9 = com.yunke.helper.script.CheckAppInfoScriptSuspend.a.d(v1_7, 1, v7_2, this);
                        if (p9 != v0_0) {
                            v9_4 = ((String) p9);
                        } else {
                            return v0_0;
                        }
                    }
                } else {
                    com.yunke.util.j.c("AutoTaskQueueService", "----主动中断");
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v1_3 == 1) {
                kotlin.ResultKt.throwOnFailure(p9);
            } else {
                if (v1_3 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p9);
                }
            }
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_4, "主动中断")) {
            this.c.Q();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_4, "未登录")) {
                com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.O(this.c, this.d, 0);
            } else {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("当前未登录");
            }
            return kotlin.Unit.INSTANCE;
        } else {
            com.yunke.util.j.c("AutoTaskQueueService", "----主动中断");
            return kotlin.Unit.INSTANCE;
        }
    }
}
