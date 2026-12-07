package com.yunke.helper.ui.materialHome.screen;
final class MsgScreenKt$MsgList$stableClick$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function1 a;

    MsgScreenKt$MsgList$stableClick$1$1(kotlin.jvm.functions.Function1 p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        this.a.invoke(new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$Intent$ClickMsg(p3));
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
