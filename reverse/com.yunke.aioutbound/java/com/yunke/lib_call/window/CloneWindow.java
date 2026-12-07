package com.yunke.lib_call.window;
public final class CloneWindow extends com.yunke.lib_call.window.BaseWindow {

    public CloneWindow(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    public static synthetic void c(com.yunke.lib_call.window.CloneWindow p0, android.view.View p1)
    {
        com.yunke.lib_call.window.CloneWindow.setListener$lambda$0(p0, p1);
        return;
    }

    private static final void setListener$lambda$0(com.yunke.lib_call.window.CloneWindow p0, android.view.View p1)
    {
        p0.dismiss();
        return;
    }

    public void initData()
    {
        this.setWindow(com.yunke.lib_call.window.WindowManage.INSTANCE.translucent());
        android.widget.SeekBar v1_2 = ((com.yunke.module_call.databinding.WindowCloneBinding) this.getMViewBinding());
        if (v1_2 != null) {
            android.widget.SeekBar v1_3 = v1_2.progressBar;
            if (v1_3 != null) {
                v1_3.setEnabled(0);
            }
        }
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

    public final void setContent(String p1)
    {
        android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.WindowCloneBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvTips;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return;
    }

    public void setListener()
    {
        android.widget.TextView v0_1 = ((com.yunke.module_call.databinding.WindowCloneBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvGone;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new i(this, 14));
            }
        }
        return;
    }

    public final void setProgress(int p2, int p3)
    {
        android.widget.SeekBar v0_1 = ((com.yunke.module_call.databinding.WindowCloneBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.SeekBar v0_2 = v0_1.progressBar;
            if (v0_2 != null) {
                v0_2.setMax(p3);
            }
        }
        android.widget.SeekBar v1_3 = ((com.yunke.module_call.databinding.WindowCloneBinding) this.getMViewBinding());
        if (v1_3 != null) {
            android.widget.SeekBar v1_1 = v1_3.progressBar;
            if (v1_1 != null) {
                v1_1.setProgress(p2);
            }
        }
        return;
    }
}
