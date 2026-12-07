package com.yunke.helper.ui.newMain.screen;
final class TaskRecordScreenKt$TaskRecordScreen$10$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic androidx.compose.foundation.lazy.LazyListState b;
    final synthetic androidx.compose.runtime.MutableState c;

    TaskRecordScreenKt$TaskRecordScreen$10$1(androidx.compose.foundation.lazy.LazyListState p1, androidx.compose.runtime.MutableState p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$10$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$10$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$10$1$2 v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            kotlin.Unit v5_1 = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$10$1$1(this.b));
            com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$10$1$2 v1_1 = new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$10$1$2(this.c);
            this.a = 1;
            if (v5_1.collect(v1_1, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
