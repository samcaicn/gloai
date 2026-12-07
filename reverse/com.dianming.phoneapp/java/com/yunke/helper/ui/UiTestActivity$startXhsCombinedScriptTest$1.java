package com.yunke.helper.ui;
final class UiTestActivity$startXhsCombinedScriptTest$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.common.net.entity.TaskEntity b;

    UiTestActivity$startXhsCombinedScriptTest$1(com.yunke.common.net.entity.TaskEntity p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(1, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.UiTestActivity$startXhsCombinedScriptTest$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.UiTestActivity$startXhsCombinedScriptTest$1) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p9);
            com.yunke.common.net.entity.TaskEntity v2_1 = this.b;
            this.a = 1;
            p9 = com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.a.I(v2_1, 0, 30, 1800000, this);
            if (p9 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p9);
            }
        }
        if (!((Boolean) p9).booleanValue()) {
            return "失败";
        } else {
            return "";
        }
    }
}
