package com.yunke.lib_call.earphone;
public final class EarphoneWearGuide$WearGuideDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int a;

    public EarphoneWearGuide$WearGuideDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    public final void initData()
    {
        android.widget.TextView v0_1 = ((com.yunke.module_call.databinding.DialogEarphoneWearGuideBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvConfirm;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new t01(this, 4));
            }
        }
        return;
    }
}
