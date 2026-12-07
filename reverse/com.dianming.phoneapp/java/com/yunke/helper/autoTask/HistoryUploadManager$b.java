package com.yunke.helper.autoTask;
final class HistoryUploadManager$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic java.util.List b;

    HistoryUploadManager$b(java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.autoTask.HistoryUploadManager$b(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.HistoryUploadManager$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p10);
            String v0_6 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "mContext");
            IllegalStateException v10_3 = com.yunke.repository.db.AppDB.Companion.get(v0_6).getAiAnalysisHistoryChatsDao().deleteByIds(this.b);
            String v0_3 = kotlin.collections.CollectionsKt.joinToString$default(this.b, ",", 0, 0, 10, 0, 0, 54, 0);
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("删除已上传记录: ");
            v1_3.append(v10_3);
            v1_3.append(" 条，ID: ");
            v1_3.append(v0_3);
            com.yunke.util.j.c("HistoryUploadManager", v1_3.toString());
            return kotlin.Unit.INSTANCE;
        }
    }
}
