package com.yunke.lib_call.ble;
public final class ConnectOutbotHfpDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int b;
    public kotlin.jvm.functions.Function0 a;

    public ConnectOutbotHfpDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    public final void c(String p1)
    {
        p1.getClass();
        android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.DialogConnectOutbotHfpBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvContent;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return;
    }

    public final void d(String p1)
    {
        p1.getClass();
        android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.DialogConnectOutbotHfpBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvDeviceName;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return;
    }

    public final void e(String p1)
    {
        p1.getClass();
        android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.DialogConnectOutbotHfpBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvHint;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return;
    }

    public final void f(String p1)
    {
        p1.getClass();
        android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.DialogConnectOutbotHfpBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvTitle;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return;
    }

    public final void initData()
    {
        android.widget.TextView v0_4 = ((com.yunke.module_call.databinding.DialogConnectOutbotHfpBinding) this.getMViewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_5 = v0_4.tvCancel;
            if (v0_5 != null) {
                v0_5.setOnClickListener(new kk0(this, 0));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.DialogConnectOutbotHfpBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvConfirm;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new kk0(this, 1));
            }
        }
        return;
    }
}
