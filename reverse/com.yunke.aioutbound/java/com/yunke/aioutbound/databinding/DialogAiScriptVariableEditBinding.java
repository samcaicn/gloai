package com.yunke.aioutbound.databinding;
public final class DialogAiScriptVariableEditBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etName;
    public final android.widget.EditText etValue;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvNameLabel;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvValueLabel;

    private DialogAiScriptVariableEditBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, android.widget.EditText p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.etName = p2;
        this.etValue = p3;
        this.tvCancel = p4;
        this.tvConfirm = p5;
        this.tvNameLabel = p6;
        this.tvTitle = p7;
        this.tvValueLabel = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogAiScriptVariableEditBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.etName;
        android.widget.EditText v4_1 = ((android.widget.EditText) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.etValue;
            android.widget.EditText v5_0 = ((android.widget.EditText) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.tvCancel;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                if (v6_1 != null) {
                    v0_0 = jo3.tvConfirm;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvNameLabel;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvTitle;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvValueLabel;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                                if (v10_1 != null) {
                                    return new com.yunke.aioutbound.databinding.DialogAiScriptVariableEditBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogAiScriptVariableEditBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogAiScriptVariableEditBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogAiScriptVariableEditBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogAiScriptVariableEditBinding v2_1 = p2.inflate(ap3.dialog_ai_script_variable_edit, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogAiScriptVariableEditBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
