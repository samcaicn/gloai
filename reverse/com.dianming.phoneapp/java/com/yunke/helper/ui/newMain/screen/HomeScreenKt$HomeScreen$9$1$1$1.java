package com.yunke.helper.ui.newMain.screen;
final class HomeScreenKt$HomeScreen$9$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.model.HomeHeaderUiState a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic kotlin.jvm.functions.Function2 e;
    final synthetic kotlin.jvm.functions.Function0 f;
    final synthetic kotlin.jvm.functions.Function0 g;
    final synthetic kotlin.jvm.functions.Function0 h;
    final synthetic int i;
    final synthetic int j;

    HomeScreenKt$HomeScreen$9$1$1$1(com.yunke.helper.ui.newMain.model.HomeHeaderUiState p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function2 p5, kotlin.jvm.functions.Function0 p6, kotlin.jvm.functions.Function0 p7, kotlin.jvm.functions.Function0 p8, int p9, int p10)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        this.i = p9;
        this.j = p10;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p13, androidx.compose.runtime.Composer p14, int p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "$this$item");
        if (((p15 & 81) == 16) && (p14.getSkipping())) {
            p14.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(413225489, p15, -1, "com.yunke.helper.ui.newMain.screen.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:238)");
            }
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeHeaderScreen(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, p14, ((this.i & 4194302) | ((this.j << 9) & 29360128)));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
