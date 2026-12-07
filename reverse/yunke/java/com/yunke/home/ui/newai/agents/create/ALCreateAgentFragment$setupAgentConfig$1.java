package com.yunke.home.ui.newai.agents.create;
public final class ALCreateAgentFragment$setupAgentConfig$1 implements com.yunke.home.view.AgentConfigView$a {
    public final synthetic com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment a;

    public ALCreateAgentFragment$setupAgentConfig$1(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.home.view.AgentConfigView p12)
    {
        int v3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "view");
        if ((p12.getReplyCoolingTimeValue() != -1) && (p12.getReplyCoolingTimeValue() != 2147483647)) {
            v3 = (p12.getReplyCoolingTimeValue() / 10);
        } else {
            v3 = 0;
        }
        new com.yunke.home.ui.liveStream.interactivestrategy.CoolingTimeSettingAiFragment(v3, 0, 40, 1, 0, new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$setupAgentConfig$1$onReplyConfigClick$1(p12, 0), 16, 0).show(this.a.getChildFragmentManager(), "CoolTimeSettingFragment");
        return;
    }

    public void b(com.yunke.home.view.AgentConfigView p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "view");
        new com.yunke.home.ui.liveStream.interactivestrategy.MultiItemSettingFragment(kotlin.collections.i.I(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment.G(this.a), p6.getLocale()), com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment.G(this.a), new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$setupAgentConfig$1$onSelectLanguage$1(p6, this.a)).show(this.a.getChildFragmentManager(), "MultiTypeSettingFragment");
        return;
    }

    public void c(com.yunke.home.view.AgentConfigView p10)
    {
        int v3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "view");
        if (p10.getTimerCoolingTimeValue() != -1) {
            v3 = p10.getTimerCoolingTimeValue();
        } else {
            v3 = 0;
        }
        new com.yunke.home.ui.liveStream.interactivestrategy.CoolingTimeSettingAiFragment(v3, 0, 90, 1, 1, new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$setupAgentConfig$1$onTimerClick$1(p10, 0)).show(this.a.getChildFragmentManager(), "CoolTimeSettingFragment");
        return;
    }

    public void d(com.yunke.home.view.AgentConfigView p12)
    {
        int v3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "view");
        if ((p12.getWarmUpCoolingTimeValue() != -1) && (p12.getWarmUpCoolingTimeValue() != 2147483647)) {
            v3 = (p12.getWarmUpCoolingTimeValue() / 10);
        } else {
            v3 = 2;
        }
        new com.yunke.home.ui.liveStream.interactivestrategy.CoolingTimeSettingAiFragment(v3, 2, 40, 1, 0, new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$setupAgentConfig$1$onWarmUpClick$1(p12, 2), 16, 0).show(this.a.getChildFragmentManager(), "CoolTimeSettingFragment");
        return;
    }
}
