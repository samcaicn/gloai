package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingEmployeeEditViewModel$save$1$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic Throwable a;

    HostingEmployeeEditViewModel$save$1$4(Throwable p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel a(com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "it");
        String v0_2 = this.a.getMessage();
        if (v0_2 == null) {
            v0_2 = "";
        }
        return com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel.j(p13, 0, 0, 0, 0, 0, 0, 1, v0_2, 31, 0);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) p1));
    }
}
