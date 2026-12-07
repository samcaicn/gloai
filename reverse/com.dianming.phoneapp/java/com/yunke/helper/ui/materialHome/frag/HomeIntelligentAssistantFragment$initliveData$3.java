package com.yunke.helper.ui.materialHome.frag;
final class HomeIntelligentAssistantFragment$initliveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment a;

    HomeIntelligentAssistantFragment$initliveData$3(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.GetChooseEnterpriseBodyModel p6)
    {
        if (p6 != null) {
            if ((!android.text.TextUtils.isEmpty(p6.getRobotName())) && (!android.text.TextUtils.isEmpty(p6.getRobotId()))) {
                com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.q(this.a, p6.getRobotName());
            }
            com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.C(this.a, p6);
            com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.F(this.a, p6.getHours());
            int v1_2 = 2;
            if ((p6.getStatus() == 2) || (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.x(this.a, 0))) {
                if (p6.getStatus() != 2) {
                    com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.f0(this.a, 0, 1, 0);
                    String v0_9 = this.a;
                    v0_9.S(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.v(v0_9));
                    if (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.z(this.a)) {
                        com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.E(this.a, 0);
                        String v0_15 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.w(this.a);
                        String v2_1 = p6.getRobotId();
                        String v6_2 = kotlin.text.StringsKt.toIntOrNull(p6.getRobotType());
                        if (v6_2 != null) {
                            v1_2 = v6_2.intValue();
                        }
                        v0_15.M(v2_1, v1_2);
                        com.yunke.util.j.a("getChooseEnterpriseBean====", "");
                    }
                } else {
                    com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.G(this.a);
                    String v6_5 = this.a;
                    v6_5.Q(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.v(v6_5));
                    return;
                }
            } else {
                if (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.u(this.a).P().getValue() != null) {
                    if ((android.os.SystemClock.uptimeMillis() - com.yunke.helper.UiApp.PROCESS_START_UPTIME) >= 60000) {
                        com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.u(this.a).e0(0);
                        com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.u(this.a).a0(0);
                        return;
                    } else {
                        com.yunke.util.j.d("--forceStopWork--skip, app just restarted");
                        return;
                    }
                } else {
                    com.yunke.util.j.d("--forceStopWork--skip, vipInfo not ready");
                    return;
                }
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
