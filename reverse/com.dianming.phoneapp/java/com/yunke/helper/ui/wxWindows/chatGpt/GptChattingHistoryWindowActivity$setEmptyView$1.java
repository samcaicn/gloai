package com.yunke.helper.ui.wxWindows.chatGpt;
final class GptChattingHistoryWindowActivity$setEmptyView$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity b;

    GptChattingHistoryWindowActivity$setEmptyView$1(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity$setEmptyView$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity$setEmptyView$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        int v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_1 = this.a;
        String v4 = 0;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p6);
            kotlin.Unit v6_1 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.N(this.b);
            if (v6_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_1 = 0;
            }
            v6_1.srl.setRefreshing(1);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        kotlin.Unit v6_7 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.N(this.b);
        if (v6_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_7 = 0;
        }
        v6_7.srl.setRefreshing(0);
        kotlin.Unit v6_10 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.N(this.b);
        if (v6_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_10 = 0;
        }
        v6_10.srl.setVisibility(8);
        kotlin.Unit v6_13 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.N(this.b);
        if (v6_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_13 = 0;
        }
        v6_13.clNull.setVisibility(0);
        kotlin.Unit v6_16 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.O(this.b);
        if (v6_16 != null) {
            v4 = v6_16;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v4.getLoadMoreModule().setEnableLoadMore(0);
        return kotlin.Unit.INSTANCE;
    }
}
