package com.yunke.helper.ui.materialHome.frag;
final class HomeIntelligentAssistantFragment$onViewCreated$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment a;

    HomeIntelligentAssistantFragment$onViewCreated$1(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        android.content.Context v1_2 = this.a.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext()");
        com.yunke.util.TaskAutoManager.a.q(v1_2);
        com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment v0_2 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
        android.content.Context v1_1 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_2.tvOpenMsg.getText().toString(), "开启中")) {
            if (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.x(this.a, 1)) {
                if (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.r(this.a) != null) {
                    com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment v0_12 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.r(this.a);
                    if (v0_12 != null) {
                        v1_1 = v0_12.getRobotId();
                    }
                    if (!android.text.TextUtils.isEmpty(v1_1)) {
                        com.yunke.util.j.a("enterpriseBean", String.valueOf(com.yunke.util.GsonUtils.a.d(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.r(this.a))));
                        com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.D(this.a, 1);
                        com.yunke.common.utils.b0.s("KEY_CUSTODY_CLOSED_TYPE", "");
                        com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.B(this.a, 1);
                        com.yunke.util.TaskGlobalTimesManager.a.l("key_start_time");
                        android.content.Context v1_8 = this.a.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "requireContext()");
                        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.n(v1_8, 0);
                        com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.A(this.a);
                        return;
                    }
                }
                com.yunke.common.util.a.b(this.a.requireContext(), "请先选择数智员工");
                return;
            } else {
                return;
            }
        } else {
            com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.D(this.a, 0);
            com.yunke.common.utils.b0.s("KEY_CUSTODY_CLOSED_TYPE", "true");
            com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.o(this.a);
            com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.B(this.a, 0);
            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.b(com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a, 0, 1, 0);
            return;
        }
    }
}
