package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
final class AiKnowledgeBaseChooseActivity$initView$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity a;

    AiKnowledgeBaseChooseActivity$initView$4(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.GetWorksBackListModel p3)
    {
        if (p3 == 0) {
            int v3_3 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity.L(this.a);
            if (v3_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_3 = 0;
            }
            v3_3.setNewInstance(0);
            return;
        } else {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity.N(this.a, p3.getList(), com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity.K(this.a));
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.GetWorksBackListModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
