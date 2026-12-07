package com.yunke.home.ui.newai.agents.create;
final class ALCreateAgentFragment$setupAgentConfig$1$onSelectLanguage$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.view.AgentConfigView $view;
    final synthetic com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment this$0;

    public ALCreateAgentFragment$setupAgentConfig$1$onSelectLanguage$1(com.yunke.home.view.AgentConfigView p1, com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p2)
    {
        this.$view = p1;
        this.this$0 = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p2)
    {
        this.$view.setLanguage(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment.G(this.this$0)[p2]);
        return;
    }
}
