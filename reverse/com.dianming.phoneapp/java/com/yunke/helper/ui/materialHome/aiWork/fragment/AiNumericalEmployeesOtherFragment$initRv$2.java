package com.yunke.helper.ui.materialHome.aiWork.fragment;
final class AiNumericalEmployeesOtherFragment$initRv$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment a;

    AiNumericalEmployeesOtherFragment$initRv$2(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.GetEnterpriseBodyDetailsModel p6)
    {
        android.content.Context v0_0 = com.yunke.util.GsonUtils.a;
        com.yunke.util.j.a("enterpriseDetailsSettingBean====111", v0_0.d(p6));
        int v1_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
        com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity v3_0 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
        if (!android.text.TextUtils.isEmpty(v1_5)) {
            int v1_0 = v0_0.a(v1_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            v3_0 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) v1_0);
        }
        v3_0.o(p6);
        com.yunke.common.utils.b0.s("key_custody_time", v0_0.d(v3_0));
        android.content.Context v0_2 = this.a.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext()");
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.n(v0_2, 0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
