package com.yunke.helper.compose.components;
final class MediaPickerKt$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.compose.runtime.MutableState a;
    final synthetic kotlin.jvm.functions.Function2 b;
    final synthetic kotlin.jvm.functions.Function1 c;

    MediaPickerKt$c(androidx.compose.runtime.MutableState p1, kotlin.jvm.functions.Function2 p2, kotlin.jvm.functions.Function1 p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(1);
        return;
    }

    public final void a(android.net.Uri p4)
    {
        com.yunke.helper.compose.components.MediaPickerKt.access$rememberMediaPicker$dispatch(this.a, this.b, this.c, p4);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((android.net.Uri) p1));
        return kotlin.Unit.INSTANCE;
    }
}
