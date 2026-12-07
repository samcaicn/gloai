package com.yunke.helper.ui.function;
public final class FunctionActivity$initView$2 implements com.hjq.bar.b {
    final synthetic com.yunke.helper.ui.function.FunctionActivity a;

    FunctionActivity$initView$2(com.yunke.helper.ui.function.FunctionActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.hjq.bar.TitleBar p3)
    {
        super.a(p3);
        com.yunke.helper.ui.function.ActivityButtonClickReceiver v3_4 = this.a.getSupportFragmentManager();
        com.yunke.util.LogUtils v0_0 = com.yunke.helper.ui.function.FunctionActivity.J(this.a);
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.helper.ui.function.ActivityButtonClickReceiver v3_2 = v3_4.findFragmentById(v0_0.fragment.getId());
        if ((v3_2 instanceof com.yunke.helper.ui.function.ActivityButtonClickReceiver)) {
            com.yunke.util.LogUtils.a.c("---sss---ssss--");
            ((com.yunke.helper.ui.function.ActivityButtonClickReceiver) v3_2).k();
        }
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p1)
    {
        super.onLeftClick(p1);
        this.a.finish();
        return;
    }
}
