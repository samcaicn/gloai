package com.yunke.lib_call.window;
public final class AICallFloatingWindow extends com.yunke.lib_call.window.BaseWindow {
    private com.yunke.lib_call.window.AICallFloatingWindow$OnClickListener mListener;

    public AICallFloatingWindow(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    public static synthetic void c(com.yunke.lib_call.window.AICallFloatingWindow p0, android.view.View p1)
    {
        com.yunke.lib_call.window.AICallFloatingWindow.setListener$lambda$0(p0, p1);
        return;
    }

    private static final void setListener$lambda$0(com.yunke.lib_call.window.AICallFloatingWindow p0, android.view.View p1)
    {
        p1 = p0.mListener;
        if (p1 != null) {
            p1.onClick();
        }
        p0.dismiss();
        return;
    }

    public void initData()
    {
        android.content.Context v1 = this.getContext();
        v1.getClass();
        this.setWindow(com.yunke.lib_call.window.WindowManage.INSTANCE.aiFloating(v1));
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
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = ((com.yunke.module_call.databinding.WindowCallAiBinding) this.getMViewBinding());
        if (v0_1 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = v0_1.getRoot();
            if (v0_2 != null) {
                v0_2.setOnClickListener(new i(this, 0));
            }
        }
        return;
    }

    public final void setListener(com.yunke.lib_call.window.AICallFloatingWindow$OnClickListener p1)
    {
        p1.getClass();
        this.mListener = p1;
        return;
    }
}
