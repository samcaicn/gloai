package com.yunke.helper.compose.components;
final class FunctionStartIndexKt$e extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic kotlinx.coroutines.CoroutineScope a;
    final synthetic androidx.compose.runtime.MutableState b;
    final synthetic androidx.compose.ui.focus.FocusRequester c;
    final synthetic android.view.View d;
    final synthetic android.content.Context e;
    final synthetic androidx.compose.runtime.MutableState f;
    final synthetic androidx.compose.runtime.MutableState g;

    FunctionStartIndexKt$e(kotlinx.coroutines.CoroutineScope p1, androidx.compose.runtime.MutableState p2, androidx.compose.ui.focus.FocusRequester p3, android.view.View p4, android.content.Context p5, androidx.compose.runtime.MutableState p6, androidx.compose.runtime.MutableState p7)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        com.yunke.helper.compose.components.FunctionStartIndexKt.access$FunctionStartIndex$lambda$10(this.b, 1);
        kotlinx.coroutines.BuildersKt.launch$default(this.a, 0, 0, new com.yunke.helper.compose.components.FunctionStartIndexKt$e$a(this.c, this.d, this.e, this.f, this.g, 0), 3, 0);
        return;
    }
}
