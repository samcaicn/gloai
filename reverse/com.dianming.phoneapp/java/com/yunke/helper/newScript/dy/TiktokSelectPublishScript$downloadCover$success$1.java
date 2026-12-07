package com.yunke.helper.newScript.dy;
final class TiktokSelectPublishScript$downloadCover$success$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic com.yunke.helper.newScript.dy.TiktokSelectPublishScript c;

    TiktokSelectPublishScript$downloadCover$success$1(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$downloadCover$success$1(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$downloadCover$success$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = this.b;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p11);
            IllegalStateException v11_6 = this.c;
            this.a = v11_6;
            this.b = 1;
            Object v1_0 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(this), 1);
            v1_0.initCancellability();
            android.app.Application v5 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "mContext");
            com.yunke.service.DownloadResourcesService.e.g(v5, 0, kotlin.collections.CollectionsKt.arrayListOf(new com.yunke.common.net.entity.DownloadModel[] {new com.yunke.common.net.entity.DownloadModel(com.yunke.helper.newScript.dy.TiktokSelectPublishScript.Y(v11_6), "image")})), 0, new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$downloadCover$success$1$1$1(v1_0));
            IllegalStateException v11_3 = v1_0.getResult();
            if (v11_3 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (v11_3 != v0_0) {
                return v11_3;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p11);
                return p11;
            }
        }
    }
}
