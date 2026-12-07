package com.yunke.module_call.databinding;
public final class DialogCallScriptVariableBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout llVariables;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.ScrollView svVariables;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvTitle;

    private DialogCallScriptVariableBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.LinearLayout p2, android.widget.ScrollView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.llVariables = p2;
        this.svVariables = p3;
        this.tvCancel = p4;
        this.tvConfirm = p5;
        this.tvTitle = p6;
        return;
    }

    public static com.yunke.module_call.databinding.DialogCallScriptVariableBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.module_call.R$id.llVariables;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_call.R$id.svVariables;
            android.widget.ScrollView v5_0 = ((android.widget.ScrollView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_call.R$id.tvCancel;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = com.yunke.module_call.R$id.tvConfirm;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.module_call.R$id.tvTitle;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.module_call.databinding.DialogCallScriptVariableBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.DialogCallScriptVariableBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.DialogCallScriptVariableBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.DialogCallScriptVariableBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.DialogCallScriptVariableBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.dialog_call_script_variable, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.DialogCallScriptVariableBinding.bind(v2_1);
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
