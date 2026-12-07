package com.yunke.helper.ui.newMain.aiHosting.screen;
final synthetic class HostingAiReplyScreenKt$HostingAiReplyScreen$onCustomInput$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    HostingAiReplyScreenKt$HostingAiReplyScreen$onCustomInput$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel) this.receiver).D(p2);
        return;
    }

    public final String getName()
    {
        return "updateCustomMinutes";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel);
    }

    public final String getSignature()
    {
        return "updateCustomMinutes(Ljava/lang/String;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((String) p1));
        return kotlin.Unit.INSTANCE;
    }
}
