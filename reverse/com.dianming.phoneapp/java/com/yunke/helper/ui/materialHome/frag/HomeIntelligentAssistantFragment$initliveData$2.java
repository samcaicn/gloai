package com.yunke.helper.ui.materialHome.frag;
final class HomeIntelligentAssistantFragment$initliveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment a;

    HomeIntelligentAssistantFragment$initliveData$2(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.GetEnterpriseBodyDetailsModel p7)
    {
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v0_0 = com.yunke.util.GsonUtils.a;
        com.yunke.util.j.a("enterpriseDetailsSettingBean====", v0_0.d(p7));
        android.content.Context v1_11 = com.yunke.common.utils.b0.h("key_custody_time", "");
        int v3_0 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
        if (!android.text.TextUtils.isEmpty(v1_11)) {
            android.content.Context v1_0 = v0_0.a(v1_11, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            v3_0 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) v1_0);
        }
        v3_0.o(p7);
        com.yunke.common.utils.b0.s("key_custody_time", v0_0.d(v3_0));
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v0_2 = com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a;
        android.content.Context v1_3 = this.a.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext()");
        v0_2.n(v1_3, 0);
        android.content.Context v1_5 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.u(this.a);
        boolean v4_2 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
        if (!v4_2) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        v1_5.u(kotlin.jvm.internal.Intrinsics.areEqual(v4_2.tvOpenMsg.getText().toString(), "开启中"), p7.getHostingFuncs());
        if (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.y(this.a)) {
            android.content.Context v1_10 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "requireContext()");
            v0_2.f(p7, v1_10, 0);
        }
        com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.D(this.a, 0);
        com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.t(this.a);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
