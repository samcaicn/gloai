package com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel;
final class ScriptLibraryFragmentViewModel$persistNetworkEntitiesToLocal$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic android.app.Application b;
    final synthetic java.util.List c;
    final synthetic String d;

    ScriptLibraryFragmentViewModel$persistNetworkEntitiesToLocal$1(android.app.Application p1, java.util.List p2, String p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryFragmentViewModel$persistNetworkEntitiesToLocal$1(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryFragmentViewModel$persistNetworkEntitiesToLocal$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p8);
            try {
                StringBuilder v1_0 = System.currentTimeMillis();
                long v3_0 = this.b;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "appContext");
                java.util.List v4_1 = this.c;
                String v5 = this.d;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "userId");
                com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a.b(v3_0, v4_1, v5);
                kotlin.Unit v8_3 = this.c.size();
                long v3_2 = (System.currentTimeMillis() - v1_0);
                StringBuilder v1_3 = new StringBuilder();
                v1_3.append("---FragmentViewModel--persistNetworkEntitiesToLocal--END--写入完成 ");
                v1_3.append(v8_3);
                v1_3.append(" 条，耗时=");
                v1_3.append(v3_2);
                v1_3.append("ms");
                com.yunke.util.j.c("ScriptLibrary", v1_3.toString());
            } catch (kotlin.Unit v8_7) {
                kotlin.Unit v8_9 = v8_7.getMessage();
                StringBuilder v1_5 = new StringBuilder();
                v1_5.append("---FragmentViewModel--persistNetworkEntitiesToLocal--异常--");
                v1_5.append(v8_9);
                com.yunke.util.j.c("ScriptLibrary", v1_5.toString());
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
