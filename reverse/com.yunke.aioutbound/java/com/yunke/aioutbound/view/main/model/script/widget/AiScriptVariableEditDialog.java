package com.yunke.aioutbound.view.main.model.script.widget;
public final class AiScriptVariableEditDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int h;
    public us2 a;
    public final boolean b;
    public final int c;
    public final int d;
    public String e;
    public String f;
    public String g;

    public AiScriptVariableEditDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        super.b = 1;
        super.c = 20;
        super.d = 20;
        return;
    }

    public final void initData()
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.DialogAiScriptVariableEditBinding) this.getMViewBinding());
        if (v0_1 != null) {
            v0_1.etName.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(this.c)})));
            v0_1.etValue.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(this.d)})));
            v0_1.tvCancel.setOnClickListener(new y9(this, 0));
            v0_1.tvConfirm.setOnClickListener(new y9(this, 1));
            android.widget.EditText v1_3 = this.e;
            if (v1_3 != null) {
                v0_1.tvTitle.setText(v1_3);
            }
            android.widget.EditText v1_4 = this.f;
            if (v1_4 != null) {
                v0_1.etName.setText(v1_4);
            }
            android.widget.EditText v1_5 = this.g;
            if (v1_5 != null) {
                v0_1.etValue.setText(v1_5);
            }
            android.widget.TextView v0_4 = ((com.yunke.aioutbound.databinding.DialogAiScriptVariableEditBinding) this.getMViewBinding());
            if (v0_4 != null) {
                int v4_2;
                int v4_1 = this.b;
                v0_4.etName.setEnabled(v4_1);
                v0_4.etName.setFocusable(v4_1);
                v0_4.etName.setFocusableInTouchMode(v4_1);
                if (v4_1 == 0) {
                    v4_2 = 1056964608;
                } else {
                    v4_2 = 1065353216;
                }
                v0_4.tvNameLabel.setAlpha(v4_2);
            }
        }
        return;
    }
}
