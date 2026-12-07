package com.yunke.aioutbound.databinding;
public final class ItemAiScriptVariableBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivDelete;
    public final android.widget.ImageView ivEdit;
    private final android.view.View rootView;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvValue;

    private ItemAiScriptVariableBinding(android.view.View p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.ivDelete = p2;
        this.ivEdit = p3;
        this.tvTitle = p4;
        this.tvValue = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemAiScriptVariableBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.ivDelete;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.ivEdit;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tvTitle;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tvValue;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.ItemAiScriptVariableBinding(p8, v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemAiScriptVariableBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            mv4.b("parent");
            return 0;
        } else {
            p1.inflate(ap3.item_ai_script_variable, p2);
            return com.yunke.aioutbound.databinding.ItemAiScriptVariableBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
