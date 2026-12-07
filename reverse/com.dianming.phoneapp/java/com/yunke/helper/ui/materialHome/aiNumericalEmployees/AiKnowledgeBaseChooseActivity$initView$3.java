package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
final class AiKnowledgeBaseChooseActivity$initView$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity a;

    AiKnowledgeBaseChooseActivity$initView$3(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.CompanyDatasetsListEntity p3)
    {
        if ((p3 == null) || (p3.getDocuments() == null)) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity v3_1 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity.L(this.a);
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_1 = 0;
            }
            v3_1.setNewInstance(0);
            return;
        } else {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity.M(this.a, p3.getDocuments(), com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity.K(this.a));
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.CompanyDatasetsListEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
