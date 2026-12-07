package com.yunke.helper.assistreply.screen;
final class AssistPanelScreenKt$i extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic java.util.List b;
    final synthetic androidx.compose.foundation.ScrollState c;
    final synthetic androidx.compose.runtime.MutableState d;
    final synthetic androidx.compose.runtime.MutableState e;

    AssistPanelScreenKt$i(java.util.List p1, androidx.compose.foundation.ScrollState p2, androidx.compose.runtime.MutableState p3, androidx.compose.runtime.MutableState p4, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$i(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.screen.AssistPanelScreenKt$i) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        androidx.compose.runtime.MutableState v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.ResultKt.throwOnFailure(p10);
            if (!this.b.isEmpty()) {
                Object v10_3;
                if (this.b.size() == com.yunke.helper.assistreply.screen.AssistPanelScreenKt.access$AssistSuggestionList$lambda$7(this.d)) {
                    v10_3 = 0;
                } else {
                    v10_3 = 1;
                }
                com.yunke.helper.assistreply.screen.AssistPanelScreenKt.access$AssistSuggestionList$lambda$8(this.d, this.b.size());
                if (v10_3 != null) {
                    com.yunke.helper.assistreply.screen.AssistPanelScreenKt.access$AssistSuggestionList$lambda$11(this.e, 1);
                }
                if (!this.c.isScrollInProgress()) {
                    if (com.yunke.helper.assistreply.screen.AssistPanelScreenKt.access$AssistSuggestionList$lambda$10(this.e)) {
                        androidx.compose.foundation.ScrollState v3_2 = this.c;
                        int v4 = v3_2.getMaxValue();
                        this.a = 1;
                        if (androidx.compose.foundation.ScrollState.animateScrollTo$default(v3_2, v4, 0, this, 2, 0) == v0_0) {
                            return v0_0;
                        }
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v1_3 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p10);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
