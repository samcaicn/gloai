package com.yunke.helper.ui.materialHome.frag;
final class HomeIntelligentAssistantFragment$onViewCreated$2 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment a;

    HomeIntelligentAssistantFragment$onViewCreated$2(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(Boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p7, "it");
        com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantNewBinding v5 = 0;
        if (!p7.booleanValue()) {
            com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment v7_2 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
            if (v7_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_2 = 0;
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(v7_2.tvOpenMsg.getText().toString(), "开启中")) {
                com.yunke.common.utils.b0.s("KEY_CUSTODY_CLOSED_TYPE", "true");
                com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.D(this.a, 0);
                com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.o(this.a);
                com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.B(this.a, 0);
                com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.b(com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a, 0, 1, 0);
                return;
            }
        } else {
            if (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.x(this.a, 1)) {
                if (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.r(this.a) != null) {
                    com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment v7_19;
                    com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment v7_18 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.r(this.a);
                    if (v7_18 == null) {
                        v7_19 = 0;
                    } else {
                        v7_19 = v7_18.getRobotId();
                    }
                    if (!android.text.TextUtils.isEmpty(v7_19)) {
                        com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment v7_22 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
                        if (v7_22 != null) {
                            v5 = v7_22;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v5.tvOpenMsg.getText().toString(), "开启中")) {
                            com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.D(this.a, 1);
                            com.yunke.common.utils.b0.s("KEY_CUSTODY_CLOSED_TYPE", "");
                            com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.B(this.a, 1);
                            android.content.Context v0_3 = this.a.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "requireContext()");
                            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.n(v0_3, 0);
                            com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.A(this.a);
                            return;
                        } else {
                            return;
                        }
                    }
                }
                com.yunke.common.util.a.b(this.a.requireContext(), "请先选择数智员工");
                return;
            }
        }
        return;
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((Boolean) p1));
        return;
    }
}
