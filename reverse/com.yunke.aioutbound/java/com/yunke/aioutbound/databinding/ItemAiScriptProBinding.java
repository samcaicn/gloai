package com.yunke.aioutbound.databinding;
public final class ItemAiScriptProBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibNext;
    public final android.widget.Switch mSwitch;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.ImageView tvIcon;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvValue;

    private ItemAiScriptProBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, android.widget.Switch p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.ImageView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView_ = p1;
        this.ibNext = p2;
        this.mSwitch = p3;
        this.rootView = p4;
        this.tvIcon = p5;
        this.tvTitle = p6;
        this.tvValue = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemAiScriptProBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.ibNext;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.mSwitch;
            android.widget.Switch v5_0 = ((android.widget.Switch) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.tvIcon;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) ww4.a(v0_0, p10));
                if (v7_1 != null) {
                    v0_0 = jo3.tvTitle;
                    android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v8_1 != null) {
                        v0_0 = jo3.tvValue;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v9_1 != null) {
                            return new com.yunke.aioutbound.databinding.ItemAiScriptProBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p10), v7_1, v8_1, v9_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemAiScriptProBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemAiScriptProBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemAiScriptProBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemAiScriptProBinding v2_1 = p2.inflate(ap3.item_ai_script_pro, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemAiScriptProBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView_;
    }
}
