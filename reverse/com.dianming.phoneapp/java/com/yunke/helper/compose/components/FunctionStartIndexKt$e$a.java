package com.yunke.helper.compose.components;
final class FunctionStartIndexKt$e$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic androidx.compose.ui.focus.FocusRequester b;
    final synthetic android.view.View c;
    final synthetic android.content.Context d;
    final synthetic androidx.compose.runtime.MutableState e;
    final synthetic androidx.compose.runtime.MutableState f;

    FunctionStartIndexKt$e$a(androidx.compose.ui.focus.FocusRequester p1, android.view.View p2, android.content.Context p3, androidx.compose.runtime.MutableState p4, androidx.compose.runtime.MutableState p5, kotlin.coroutines.Continuation p6)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p8, kotlin.coroutines.Continuation p9)
    {
        return new com.yunke.helper.compose.components.FunctionStartIndexKt$e$a(this.b, this.c, this.d, this.e, this.f, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.compose.components.FunctionStartIndexKt$e$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        android.view.View v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1 = this.a;
        if (v1 == 0) {
            kotlin.ResultKt.throwOnFailure(p11);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(200, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p11);
            }
        }
        this.b.requestFocus();
        kotlin.Unit v11_4 = this.e;
        com.yunke.helper.compose.components.FunctionStartIndexKt.access$FunctionStartIndex$lambda$6(v11_4, androidx.compose.ui.text.input.TextFieldValue.copy-3r_uNRQ$default(com.yunke.helper.compose.components.FunctionStartIndexKt.access$FunctionStartIndex$lambda$5(v11_4), 0, androidx.compose.ui.text.TextRangeKt.TextRange(com.yunke.helper.compose.components.FunctionStartIndexKt.access$FunctionStartIndex$lambda$5(this.e).getText().length()), 0, 5, 0));
        com.yunke.helper.compose.components.FunctionStartIndexKt.access$findScrollViewAndScroll(this.c, com.yunke.helper.compose.components.FunctionStartIndexKt.access$FunctionStartIndex$lambda$2(this.f));
        kotlin.Unit v11_7 = this.d.getSystemService("input_method");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v11_7, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((android.view.inputmethod.InputMethodManager) v11_7).showSoftInput(this.c, 1);
        return kotlin.Unit.INSTANCE;
    }
}
