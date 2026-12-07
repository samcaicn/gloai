package com.yunke.helper.script.socialMedia;
final class XhsSocialMediaSendScript$j extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.repository.db.table.AppInstanceModel b;

    XhsSocialMediaSendScript$j(com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$j(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$j) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.MultipleAccountSelectionUtil v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.Unit v7_2;
            kotlin.ResultKt.throwOnFailure(p7);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动小红书中，请稍等...");
            kotlin.Unit v7_1 = this.b;
            if (v7_1 == null) {
                v7_2 = 0;
            } else {
                v7_2 = v7_1.getIndex();
            }
            String v4_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "mContext");
            com.yunke.helper.script.util.XhsScriptUtil.a.i(v4_0);
            com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", v7_2);
            this.a = 1;
            if (com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.b(com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.a, this) != v0_0) {
                this.a = 2;
                if (com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.d(com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.a, 3000, this) == v0_0) {
                    return v0_0;
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.ResultKt.throwOnFailure(p7);
            } else {
                if (v1_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p7);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
