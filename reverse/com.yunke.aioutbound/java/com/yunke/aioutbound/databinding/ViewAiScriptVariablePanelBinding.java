package com.yunke.aioutbound.databinding;
public final class ViewAiScriptVariablePanelBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.GridLayout gridChips;
    public final android.widget.LinearLayout layoutVariableType;
    private final android.view.View rootView;
    public final android.widget.TextView tvVariable;
    public final android.widget.TextView tvVariableRemark;

    private ViewAiScriptVariablePanelBinding(android.view.View p1, android.widget.GridLayout p2, android.widget.LinearLayout p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.gridChips = p2;
        this.layoutVariableType = p3;
        this.tvVariable = p4;
        this.tvVariableRemark = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ViewAiScriptVariablePanelBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.gridChips;
        android.widget.GridLayout v4_1 = ((android.widget.GridLayout) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.layoutVariableType;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tvVariable;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tvVariableRemark;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.ViewAiScriptVariablePanelBinding(p8, v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ViewAiScriptVariablePanelBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            mv4.b("parent");
            return 0;
        } else {
            p1.inflate(ap3.view_ai_script_variable_panel, p2);
            return com.yunke.aioutbound.databinding.ViewAiScriptVariablePanelBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
