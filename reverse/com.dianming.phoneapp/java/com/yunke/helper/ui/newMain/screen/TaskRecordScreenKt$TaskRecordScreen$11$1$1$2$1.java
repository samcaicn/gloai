package com.yunke.helper.ui.newMain.screen;
final class TaskRecordScreenKt$TaskRecordScreen$11$1$1$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic androidx.compose.foundation.lazy.LazyListState b;
    final synthetic com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState c;

    TaskRecordScreenKt$TaskRecordScreen$11$1$1$2$1(androidx.compose.foundation.lazy.LazyListState p1, com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$1$2$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$1$2$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        androidx.compose.foundation.lazy.LazyListState v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p8);
            androidx.compose.foundation.lazy.LazyListState v1_1 = this.b;
            kotlin.Unit v8_6 = com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.access$calendarItemIndex(this.c);
            this.a = 1;
            if (androidx.compose.foundation.lazy.LazyListState.animateScrollToItem$default(v1_1, v8_6, 0, this, 2, 0) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p8);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
