package com.yunke.helper.compose.components;
final class FunctionStartIndexKt$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic androidx.compose.runtime.MutableState c;

    FunctionStartIndexKt$a(String p1, androidx.compose.runtime.MutableState p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.compose.components.FunctionStartIndexKt$a(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.compose.components.FunctionStartIndexKt$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p8);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b, com.yunke.helper.compose.components.FunctionStartIndexKt.access$FunctionStartIndex$lambda$5(this.c).getText())) {
                kotlin.Unit v8_2 = this.c;
                String v1 = this.b;
                com.yunke.helper.compose.components.FunctionStartIndexKt.access$FunctionStartIndex$lambda$6(v8_2, androidx.compose.ui.text.input.TextFieldValue.copy-3r_uNRQ$default(com.yunke.helper.compose.components.FunctionStartIndexKt.access$FunctionStartIndex$lambda$5(v8_2), v1, androidx.compose.ui.text.TextRangeKt.TextRange(v1.length()), 0, 4, 0));
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
