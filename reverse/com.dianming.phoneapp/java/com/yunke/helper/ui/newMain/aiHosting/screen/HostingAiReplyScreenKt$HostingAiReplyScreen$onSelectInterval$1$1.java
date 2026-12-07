package com.yunke.helper.ui.newMain.aiHosting.screen;
final synthetic class HostingAiReplyScreenKt$HostingAiReplyScreen$onSelectInterval$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    HostingAiReplyScreenKt$HostingAiReplyScreen$onSelectInterval$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel) this.receiver).A(p2);
        return;
    }

    public final String getName()
    {
        return "selectCheckInterval";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel);
    }

    public final String getSignature()
    {
        return "selectCheckInterval(Lcom/yunke/helper/ui/newMain/aiHosting/model/ReplyCheckInterval;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval) p1));
        return kotlin.Unit.INSTANCE;
    }
}
