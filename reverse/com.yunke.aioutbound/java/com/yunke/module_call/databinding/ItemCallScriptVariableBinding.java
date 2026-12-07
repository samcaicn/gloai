package com.yunke.module_call.databinding;
public final class ItemCallScriptVariableBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etVariableValue;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvVariableName;

    private ItemCallScriptVariableBinding(android.widget.LinearLayout p1, android.widget.EditText p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.etVariableValue = p2;
        this.tvVariableName = p3;
        return;
    }

    public static com.yunke.module_call.databinding.ItemCallScriptVariableBinding bind(android.view.View p3)
    {
        com.yunke.module_call.databinding.ItemCallScriptVariableBinding v0_0 = com.yunke.module_call.R$id.etVariableValue;
        android.widget.EditText v1_1 = ((android.widget.EditText) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = com.yunke.module_call.R$id.tvVariableName;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.module_call.databinding.ItemCallScriptVariableBinding(((android.widget.LinearLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.ItemCallScriptVariableBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.ItemCallScriptVariableBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.ItemCallScriptVariableBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.ItemCallScriptVariableBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.item_call_script_variable, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.ItemCallScriptVariableBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
