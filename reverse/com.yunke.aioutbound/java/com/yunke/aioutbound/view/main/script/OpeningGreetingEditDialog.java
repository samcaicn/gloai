package com.yunke.aioutbound.view.main.script;
public final class OpeningGreetingEditDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int d;
    public xs3 a;
    public final int b;
    public boolean c;

    public OpeningGreetingEditDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        super.b = 500;
        return;
    }

    public static void c(android.widget.EditText p3, String p4)
    {
        if (p4.length() != 0) {
            int v0_3 = kotlin.ranges.RangesKt.coerceAtLeast(p3.getSelectionStart(), 0);
            int v1_0 = kotlin.ranges.RangesKt.coerceAtLeast(p3.getSelectionEnd(), 0);
            android.text.Editable v3_1 = p3.getText();
            if (v3_1 != null) {
                v3_1.replace(Math.min(v0_3, v1_0), Math.max(v0_3, v1_0), p4);
            }
        }
        return;
    }

    public final void d(android.widget.EditText p7, android.widget.TextView p8)
    {
        int v7_4;
        int v7_1 = p7.getText();
        if (v7_1 == 0) {
            v7_4 = 0;
        } else {
            v7_4 = v7_1.length();
        }
        android.widget.TextView v1_3 = new StringBuilder();
        v1_3.append(v7_4);
        v1_3.append("/");
        v1_3.append(this.b);
        com.yunke.lib_common.util.StringUtil.INSTANCE.setTextStyle(p8, v1_3.toString(), String.valueOf(v7_4), fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_748194), fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
        return;
    }

    public final void initData()
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.DialogOpeningGreetingEditBinding) this.getMViewBinding());
        if (v0_1 != null) {
            i53 v1_3 = v0_1.etDefault;
            v1_3.getClass();
            i53 v2_9 = v0_1.tvDefaultCount;
            v2_9.getClass();
            android.text.InputFilter[] v4_1 = this.b;
            android.text.InputFilter[] v6 = new android.text.InputFilter[1];
            int v7 = 0;
            v6[0] = new android.text.InputFilter$LengthFilter(v4_1);
            v1_3.setFilters(v6);
            v1_3.addTextChangedListener(new j53(this, v1_3, v2_9));
            this.d(v1_3, v2_9);
            i53 v1_0 = v0_1.etCustom;
            v1_0.getClass();
            i53 v2_0 = v0_1.tvCustomCount;
            v2_0.getClass();
            android.text.InputFilter[] v4_0 = new android.text.InputFilter[1];
            v4_0[0] = new android.text.InputFilter$LengthFilter(v4_1);
            v1_0.setFilters(v4_0);
            v1_0.addTextChangedListener(new j53(this, v1_0, v2_0));
            this.d(v1_0, v2_0);
            v0_1.chipCustomerName.setOnClickListener(new h53(this, v0_1, 0));
            v0_1.chipCustomerRemark.setOnClickListener(new h53(this, v0_1, 1));
            v0_1.chipCompanyName.setOnClickListener(new h53(this, v0_1, 2));
            v0_1.tvCancel.setOnClickListener(new i53(this, 0));
            v0_1.tvConfirm.setOnClickListener(new i53(this, 1));
            if (this.c) {
                v7 = 8;
            }
            android.widget.FrameLayout v8_2 = ((com.yunke.aioutbound.databinding.DialogOpeningGreetingEditBinding) this.getMViewBinding());
            if (v8_2 != null) {
                v8_2.tvDefaultLabel.setVisibility(v7);
                v8_2.defaultEtLayout.setVisibility(v7);
            }
        }
        return;
    }
}
