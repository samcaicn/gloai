package com.yunke.helper.ui.newMain.aiHosting;
final class HostingEmployeeEditActivity$cloudLauncher$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity a;

    HostingEmployeeEditActivity$cloudLauncher$1(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p18)
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v0_0 = p18.getData();
        if (v0_0 != null) {
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v0_6 = v0_0.getStringExtra("chooseBeanJson");
            if (v0_6 != null) {
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v0_2 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_6, new com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity$cloudLauncher$1$onActivityResult$files$1().getType()));
                if (v0_2 == null) {
                    v0_2 = kotlin.collections.CollectionsKt.emptyList();
                }
                java.util.ArrayList v1_1 = new java.util.ArrayList();
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v0_3 = v0_2.iterator();
                while (v0_3.hasNext()) {
                    String v2_5 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_3.next());
                    String v3_0 = v2_5.getFileId();
                    com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel v4 = 0;
                    if (v3_0 != null) {
                        int v8;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "fileId");
                        if (v3_0.length() <= 0) {
                            v8 = 0;
                        } else {
                            v8 = v3_0;
                        }
                        if (v8 != 0) {
                            String v2_6 = v2_5.getFileName();
                            if (v2_6 != null) {
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "bean.fileName ?: \"\"");
                            } else {
                                v2_6 = "";
                            }
                            v4 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel(v2_6, v8, 0, 0, 0, 0, 0, 0, 252, 0);
                        }
                    }
                    if (v4 != null) {
                        v1_1.add(v4);
                    }
                }
                com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.O(this.a).z(v1_1);
            }
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
