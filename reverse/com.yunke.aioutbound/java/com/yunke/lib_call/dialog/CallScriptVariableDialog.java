package com.yunke.lib_call.dialog;
public final class CallScriptVariableDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public java.util.List a;
    public com.yunke.lib_call.task.CallVariablePrepareHelper$showDialog$show$1$1 b;
    public boolean c;
    public final java.util.ArrayList d;

    public CallScriptVariableDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        super.a = kotlin.collections.CollectionsKt.emptyList();
        super.d = new java.util.ArrayList();
        return;
    }

    public final void c()
    {
        android.widget.LinearLayout v0_1 = ((com.yunke.module_call.databinding.DialogCallScriptVariableBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.LinearLayout v0_2 = v0_1.llVariables;
            if (v0_2 != null) {
                v0_2.removeAllViews();
                java.util.ArrayList v1 = this.d;
                v1.clear();
                android.view.LayoutInflater v2_1 = android.view.LayoutInflater.from(this.getContext());
                android.text.InputFilter$LengthFilter v3_1 = new android.text.InputFilter$LengthFilter(20);
                java.util.Iterator v11_3 = ((Iterable) this.a).iterator();
                while (v11_3.hasNext()) {
                    kotlin.Pair v5_2 = ((x60) v11_3.next());
                    android.widget.LinearLayout$LayoutParams v7_0 = 0;
                    android.view.View v6_1 = v2_1.inflate(com.yunke.module_call.R$layout.item_call_script_variable, v0_2, 0);
                    ((android.widget.TextView) v6_1.findViewById(com.yunke.module_call.R$id.tvVariableName)).setText(v5_2.c);
                    android.widget.EditText v8_5 = ((android.widget.EditText) v6_1.findViewById(com.yunke.module_call.R$id.etVariableValue));
                    v8_5.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {v3_1})));
                    int v9_4 = y60.e(v5_2.d);
                    if (v9_4.length() > 20) {
                        v9_4 = v9_4.substring(0, 20);
                    }
                    v8_5.setText(v9_4);
                    int v9_5 = v8_5.getText();
                    if (v9_5 != 0) {
                        v7_0 = v9_5.length();
                    }
                    v8_5.setSelection(v7_0);
                    v0_2.addView(v6_1, new android.widget.LinearLayout$LayoutParams(-1, -2));
                    v1.add(kotlin.TuplesKt.to(v5_2.b, v8_5));
                }
            }
        }
        return;
    }

    public final void initData()
    {
        dx v0_4 = ((com.yunke.module_call.databinding.DialogCallScriptVariableBinding) this.getMViewBinding());
        if (v0_4 != null) {
            dx v0_10 = v0_4.tvTitle;
            if (v0_10 != null) {
                v0_10.setText("请填写话术变量");
            }
        }
        this.c();
        dx v0_2 = ((com.yunke.module_call.databinding.DialogCallScriptVariableBinding) this.getMViewBinding());
        if (v0_2 != null) {
            dx v0_3 = v0_2.tvConfirm;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new n60(this, 0));
            }
        }
        dx v0_6 = ((com.yunke.module_call.databinding.DialogCallScriptVariableBinding) this.getMViewBinding());
        if (v0_6 != null) {
            dx v0_7 = v0_6.tvCancel;
            if (v0_7 != null) {
                v0_7.setOnClickListener(new n60(this, 1));
            }
        }
        this.setOnDismissListener(new dx(this, 2));
        return;
    }
}
