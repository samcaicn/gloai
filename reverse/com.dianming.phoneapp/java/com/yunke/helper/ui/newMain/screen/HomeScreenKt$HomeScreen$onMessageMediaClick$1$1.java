package com.yunke.helper.ui.newMain.screen;
final class HomeScreenKt$HomeScreen$onMessageMediaClick$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.compose.runtime.MutableState a;
    final synthetic androidx.compose.runtime.MutableState b;
    final synthetic androidx.compose.runtime.MutableState c;

    HomeScreenKt$HomeScreen$onMessageMediaClick$1$1(androidx.compose.runtime.MutableState p1, androidx.compose.runtime.MutableState p2, androidx.compose.runtime.MutableState p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msg");
        androidx.compose.runtime.MutableState v0_6 = com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$onMessageMediaClick$1$1$WhenMappings.a[p3.p().ordinal()];
        if (v0_6 == 1) {
            com.yunke.helper.ui.newMain.screen.HomeScreenKt.access$HomeScreen$lambda$11(this.a, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel(p3.m())));
            com.yunke.helper.ui.newMain.screen.HomeScreenKt.access$HomeScreen$lambda$14(this.b, 0);
            return;
        } else {
            if (v0_6 == 2) {
                com.yunke.helper.ui.newMain.screen.HomeScreenKt.access$HomeScreen$lambda$17(this.c, new com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel(p3.m()));
                return;
            } else {
                return;
            }
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
