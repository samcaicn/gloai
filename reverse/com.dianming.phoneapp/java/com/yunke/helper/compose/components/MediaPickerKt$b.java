package com.yunke.helper.compose.components;
final class MediaPickerKt$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlinx.coroutines.CoroutineScope a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic android.content.Context d;

    MediaPickerKt$b(kotlinx.coroutines.CoroutineScope p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function1 p3, android.content.Context p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(2);
        return;
    }

    public final void a(android.net.Uri p10, com.yunke.helper.compose.components.MediaKind p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "uri");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "kind");
        kotlinx.coroutines.BuildersKt.launch$default(this.a, 0, 0, new com.yunke.helper.compose.components.MediaPickerKt$b$a(this.b, p11, this.c, this.d, p10, 0), 3, 0);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((android.net.Uri) p1), ((com.yunke.helper.compose.components.MediaKind) p2));
        return kotlin.Unit.INSTANCE;
    }
}
