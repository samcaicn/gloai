package com.yunke.helper.ui.function.fragment;
public final class FunctionSendMessageFragment$onClick$5 implements com.yunke.helper.dialog.AiDefaultDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment a;

    FunctionSendMessageFragment$onClick$5(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        return;
    }

    public void b()
    {
        int v0_9 = ((com.yunke.repository.model.TabItem) com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.w(this.a).g().getValue());
        if (v0_9 != 0) {
            int v0_6;
            com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment v1 = this.a;
            String v3_0 = com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.s(v1);
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("---current--");
            v4_1.append(v3_0);
            com.yunke.util.LogUtils.a.c(v4_1.toString());
            com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.y(v1, v0_9, com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.s(v1));
            com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.C(v1, com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.s(v1));
            int v0_5 = ((com.yunke.helper.ui.function.SendMessageTabSetting) com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.w(v1).h(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.s(v1)));
            if (v0_5 == 0) {
                v0_6 = 0;
            } else {
                v0_6 = v0_5.x();
            }
            com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.A(v1, v0_6);
        }
        return;
    }
}
