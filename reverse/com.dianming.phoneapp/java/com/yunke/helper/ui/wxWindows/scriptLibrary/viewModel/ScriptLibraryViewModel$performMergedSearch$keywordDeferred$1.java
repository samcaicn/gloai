package com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel;
final class ScriptLibraryViewModel$performMergedSearch$keywordDeferred$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel b;
    final synthetic String c;

    ScriptLibraryViewModel$performMergedSearch$keywordDeferred$1(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$performMergedSearch$keywordDeferred$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$performMergedSearch$keywordDeferred$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.request.ScriptLibraryBody v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            IllegalStateException v5_4 = this.b;
            com.yunke.common.net.request.ScriptLibraryBody v1_4 = new com.yunke.common.net.request.ScriptLibraryBody().setPageNum(1).setPageSize(this.b.getPageSize()).setGroupId(this.c).setKeyword(this.b.k());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "ScriptLibraryBody()\n    …etKeyword(currentKeyword)");
            this.a = 1;
            IllegalStateException v5_1 = com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel.a(v5_4, v1_4, this);
            if (v5_1 != v0_0) {
                return v5_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_3 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
                return p5;
            }
        }
    }
}
