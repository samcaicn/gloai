package com.yunke.helper.ui.newMain.aiHosting;
final class HostingEmployeeEditActivity$setContentId$view$1$1$onOpenFileDetails$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity a;

    HostingEmployeeEditActivity$setContentId$view$1$1$onOpenFileDetails$1$1(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "file");
        if (p6.n().length() > 0) {
            com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity v0_3 = this.a;
            android.content.Intent v1_1 = new android.content.Intent();
            com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity v2 = this.a;
            v1_1.putExtra("fileId", p6.n());
            v1_1.putExtra("fileName", p6.o());
            v1_1.putExtra("robotType", com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.O(v2).F());
            String v3_5 = com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.O(v2).n(p6);
            if (v3_5 != null) {
                v1_1.putExtra("datasetId", v3_5);
            }
            if (p6.l().length() > 0) {
                v1_1.putExtra("document_id", p6.l());
            }
            v1_1.setClass(v2, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity);
            v0_3.startActivity(v1_1);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
