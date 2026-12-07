package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
final class AiFileDetailsActivity$initLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity a;

    AiFileDetailsActivity$initLiveData$3(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.ChunksListEntity p2)
    {
        if ((p2 != null) && (p2.getDocument_chunks() != null)) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity.J(this.a, p2.getDocument_chunks());
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.ChunksListEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
