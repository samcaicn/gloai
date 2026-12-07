package com.yunke.lib_call.window;
public final class RiskCheckWindow extends com.yunke.lib_call.window.BaseWindow {
    private final kotlin.jvm.functions.Function0 onAbort;

    public RiskCheckWindow(android.content.Context p1, kotlin.jvm.functions.Function0 p2)
    {
        p1.getClass();
        p2.getClass();
        super(p1);
        super.onAbort = p2;
        return;
    }

    public static synthetic void c(com.yunke.lib_call.window.RiskCheckWindow p0, android.view.View p1)
    {
        com.yunke.lib_call.window.RiskCheckWindow.setListener$lambda$0(p0, p1);
        return;
    }

    private static final void setListener$lambda$0(com.yunke.lib_call.window.RiskCheckWindow p0, android.view.View p1)
    {
        p0.onAbort.invoke();
        return;
    }

    public void initData()
    {
        this.setWindow(com.yunke.lib_call.window.WindowManage.INSTANCE.translucent());
        return;
    }

    public void onDismiss()
    {
        return;
    }

    public void onShow()
    {
        return;
    }

    public void setListener()
    {
        android.widget.TextView v0_1 = ((com.yunke.module_call.databinding.WindowRiskCheckBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.btnAbort;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new t01(this, 16));
            }
        }
        return;
    }
}
