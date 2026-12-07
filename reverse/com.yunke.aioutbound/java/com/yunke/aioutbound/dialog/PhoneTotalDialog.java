package com.yunke.aioutbound.dialog;
public final class PhoneTotalDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public wb3 a;

    public PhoneTotalDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    public static void c(com.yunke.aioutbound.dialog.PhoneTotalDialog p1)
    {
        wb3 v0 = p1.a;
        if (v0 != null) {
            v0.onConfirm();
        }
        super.dismiss();
        return;
    }

    public final void d(com.yunke.module_api.bean.PhotoListBean p6)
    {
        p6.getClass();
        StringBuilder v0_4 = ((com.yunke.aioutbound.databinding.DialogPhoneTotalBinding) this.getMViewBinding());
        if (v0_4 != null) {
            StringBuilder v0_9 = v0_4.tvSuccess;
            if (v0_9 != null) {
                String v2_6 = p6.getValidCount();
                StringBuilder v3_1 = new StringBuilder("成功录入:              ");
                v3_1.append(v2_6);
                v3_1.append("条");
                v0_9.setText(v3_1.toString());
            }
        }
        StringBuilder v0_2 = ((com.yunke.aioutbound.databinding.DialogPhoneTotalBinding) this.getMViewBinding());
        if (v0_2 != null) {
            StringBuilder v0_3 = v0_2.tvError;
            if (v0_3 != null) {
                String v2_1 = p6.getInvalidCount();
                StringBuilder v3_3 = new StringBuilder("失败数量:              ");
                v3_3.append(v2_1);
                v3_3.append("条");
                v0_3.setText(v3_3.toString());
            }
        }
        StringBuilder v0_6 = ((com.yunke.aioutbound.databinding.DialogPhoneTotalBinding) this.getMViewBinding());
        if (v0_6 != null) {
            StringBuilder v0_7 = v0_6.tvRepeat;
            if (v0_7 != null) {
                String v2_3 = p6.getDuplicateCount();
                StringBuilder v3_5 = new StringBuilder("过滤重复号码:       ");
                v3_5.append(v2_3);
                v3_5.append("条");
                v0_7.setText(v3_5.toString());
            }
        }
        android.widget.TextView v5_2 = ((com.yunke.aioutbound.databinding.DialogPhoneTotalBinding) this.getMViewBinding());
        if (v5_2 != null) {
            android.widget.TextView v5_3 = v5_2.tvTotal;
            if (v5_3 != null) {
                String v6_1 = p6.getTotalImported();
                StringBuilder v0_10 = new StringBuilder("导入总数:               ");
                v0_10.append(v6_1);
                v0_10.append("条");
                v5_3.setText(v0_10.toString());
            }
        }
        return;
    }

    public final void initData()
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.DialogPhoneTotalBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvConfirm;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new t01(this, 14));
            }
        }
        return;
    }
}
