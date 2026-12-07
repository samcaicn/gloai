package com.yunke.home.ui.newai.agents.create;
final class ALCreateAgentFragment$setupAgentConfig$1$onReplyConfigClick$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic int $minValue;
    final synthetic com.yunke.home.view.AgentConfigView $view;

    public ALCreateAgentFragment$setupAgentConfig$1$onReplyConfigClick$1(com.yunke.home.view.AgentConfigView p1, int p2)
    {
        this.$view = p1;
        this.$minValue = p2;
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
        int v1_2;
        if (p2 != this.$minValue) {
            v1_2 = (p2 * 10);
        } else {
            v1_2 = -1;
        }
        this.$view.setReply(v1_2);
        return;
    }
}
