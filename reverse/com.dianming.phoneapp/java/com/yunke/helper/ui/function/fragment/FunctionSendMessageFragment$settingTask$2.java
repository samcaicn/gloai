package com.yunke.helper.ui.function.fragment;
public final class FunctionSendMessageFragment$settingTask$2 implements com.yunke.service.FilesCopyCallBack {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment a;
    final synthetic String b;
    final synthetic java.util.List c;

    FunctionSendMessageFragment$settingTask$2(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p1, String p2, java.util.List p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p4)
    {
        if (this.a.isAdded()) {
            if (p4 == null) {
                p4 = "素材保存异常";
            }
            com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.B(this.a, p4, 2500);
        }
        return;
    }

    public void b()
    {
        if (this.a.isAdded()) {
            this.a.f0(this.b, this.c);
        }
        return;
    }
}
