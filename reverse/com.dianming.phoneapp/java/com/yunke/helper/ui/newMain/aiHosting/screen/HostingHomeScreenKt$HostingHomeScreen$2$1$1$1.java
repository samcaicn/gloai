package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingHomeScreenKt$HostingHomeScreen$2$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.paging.compose.LazyPagingItems a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic kotlin.jvm.functions.Function0 e;
    final synthetic kotlin.jvm.functions.Function1 f;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState g;
    final synthetic kotlin.jvm.functions.Function0 h;
    final synthetic int i;

    HostingHomeScreenKt$HostingHomeScreen$2$1$1$1(androidx.paging.compose.LazyPagingItems p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function0 p5, kotlin.jvm.functions.Function1 p6, com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState p7, kotlin.jvm.functions.Function0 p8, int p9)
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
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.foundation.lazy.LazyListScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.lazy.LazyListScope p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "$this$LazyColumn");
        p11.item("status_card", "statusCard", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(497153639, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreen$2$1$1$1$1(this.g, this.h, this.i)));
        p11.item("log_top_gap", "logGap", com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingHomeScreenKt.INSTANCE.getLambda-1$ui_yxz_dRelease());
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.hostingLogSection(p11, this.a, this.b, this.c, this.d, this.e, this.f);
        return;
    }
}
