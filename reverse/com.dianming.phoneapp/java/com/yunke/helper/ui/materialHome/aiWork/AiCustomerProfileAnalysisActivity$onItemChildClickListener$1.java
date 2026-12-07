package com.yunke.helper.ui.materialHome.aiWork;
public final class AiCustomerProfileAnalysisActivity$onItemChildClickListener$1 implements com.chad.library.adapter.base.listener.OnItemChildClickListener {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity a;

    AiCustomerProfileAnalysisActivity$onItemChildClickListener$1(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        if ((p4.getId() != 2131364611) && (p4.getId() != 2131364581)) {
            return;
        } else {
            com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity v3_1 = this.a;
            android.content.Intent v4_3 = new android.content.Intent();
            com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity v0_1 = this.a;
            String v1_0 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.L(v0_1);
            if (v1_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v1_0 = 0;
            }
            v4_3.putExtra("id", ((com.yunke.common.net.entity.CustomerProfileInfoEntity) v1_0.getData().get(p5)).getId());
            v4_3.setClass(v0_1, com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity);
            v3_1.startActivity(v4_3);
            return;
        }
    }
}
