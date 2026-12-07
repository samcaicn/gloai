package com.yunke.aioutbound.dialog;
public final class ImportTipDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int c;
    public fj2 a;
    public boolean b;

    public ImportTipDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    public static void c(com.yunke.aioutbound.dialog.ImportTipDialog p4)
    {
        com.yunke.aioutbound.view.task.select.SelectCustomerActivity v0_0 = p4.a;
        if (v0_0 != null) {
            java.util.List v2_1 = ((java.util.List) v0_0.c);
            com.yunke.aioutbound.view.task.select.SelectCustomerActivity v0_2 = ((com.yunke.aioutbound.view.task.select.SelectCustomerActivity) v0_0.b);
            if (!p4.b) {
                com.yunke.aioutbound.view.task.select.SelectCustomerActivity.access$toBack(v0_2, v2_1.subList(0, com.yunke.aioutbound.view.task.select.SelectCustomerActivity.access$getMaxSize$p(v0_2)));
            } else {
                com.yunke.aioutbound.view.task.select.SelectCustomerActivity.access$toBack(v0_2, v2_1);
            }
        }
        super.dismiss();
        return;
    }

    public final void initData()
    {
        android.widget.RadioGroup v0_4 = ((com.yunke.aioutbound.databinding.DialogImportTipBinding) this.getMViewBinding());
        if (v0_4 != null) {
            android.widget.RadioGroup v0_7 = v0_4.rb1;
            if (v0_7 != null) {
                v0_7.setChecked(1);
            }
        }
        android.widget.RadioGroup v0_1 = ((com.yunke.aioutbound.databinding.DialogImportTipBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.RadioGroup v0_2 = v0_1.tvConfirm;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new t01(this, 7));
            }
        }
        android.widget.RadioGroup v0_5 = ((com.yunke.aioutbound.databinding.DialogImportTipBinding) this.getMViewBinding());
        if (v0_5 != null) {
            android.widget.RadioGroup v0_6 = v0_5.rgSelect;
            if (v0_6 != null) {
                v0_6.setOnCheckedChangeListener(new ph(this, 2));
            }
        }
        return;
    }
}
