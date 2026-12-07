package com.yunke.lib_call.ble;
public final class UsbBulkTestDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int f;
    public final ou4 a;
    public final StringBuilder b;
    public boolean c;
    public boolean d;
    public boolean e;

    public UsbBulkTestDialog(android.content.Context p2)
    {
        p2.getClass();
        super(p2);
        super.a = new ou4(p2);
        super.b = new StringBuilder();
        return;
    }

    public final void c(String p3)
    {
        ie4 v0_0 = this.b;
        v0_0.append(p3);
        v0_0.append(10);
        android.widget.ScrollView v3_6 = ((com.yunke.module_call.databinding.DialogUsbBulkTestBinding) this.getMViewBinding());
        if (v3_6 != null) {
            android.widget.ScrollView v3_7 = v3_6.tvLog;
            if (v3_7 != null) {
                v3_7.setText(v0_0);
            }
        }
        android.widget.ScrollView v3_2 = ((com.yunke.module_call.databinding.DialogUsbBulkTestBinding) this.getMViewBinding());
        if (v3_2 != null) {
            android.widget.ScrollView v3_3 = v3_2.scrollLog;
            if (v3_3 != null) {
                v3_3.post(new ie4(this, 4));
            }
        }
        return;
    }

    public final void initData()
    {
        String v0_4 = ((com.yunke.module_call.databinding.DialogUsbBulkTestBinding) this.getMViewBinding());
        if (v0_4 != null) {
            String v0_8 = v0_4.tvConfirm;
            if (v0_8 != null) {
                v0_8.setOnClickListener(new ku4(this, 0));
            }
        }
        String v0_2 = ((com.yunke.module_call.databinding.DialogUsbBulkTestBinding) this.getMViewBinding());
        if (v0_2 != null) {
            String v0_3 = v0_2.tvCancel;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new ku4(this, 1));
            }
        }
        this.setCanceledOnTouchOutside(0);
        this.setOnDismissListener(new dx(this, 9));
        this.c("点「开始测试」运行。请确保外呼宝已插上 USB，且当前不在通话中。");
        return;
    }
}
