package com.yunke.helper.ui.databinding;
public final class ActivityTaskTreeSearchBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText edit;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.lihang.ShadowLayout slBtn;
    public final com.lihang.ShadowLayout slSearch;
    public final com.yunke.view.TitlebarUI titleBar;

    private ActivityTaskTreeSearchBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, androidx.recyclerview.widget.RecyclerView p3, com.lihang.ShadowLayout p4, com.lihang.ShadowLayout p5, com.yunke.view.TitlebarUI p6)
    {
        this.rootView = p1;
        this.edit = p2;
        this.rv = p3;
        this.slBtn = p4;
        this.slSearch = p5;
        this.titleBar = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskTreeSearchBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362946;
        android.widget.EditText v4_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362946));
        if (v4_1 != null) {
            v0_0 = 2131364389;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364389));
            if (v5_0 != null) {
                v0_0 = 2131364582;
                com.lihang.ShadowLayout v6_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364582));
                if (v6_1 != null) {
                    v0_0 = 2131364640;
                    com.lihang.ShadowLayout v7_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364640));
                    if (v7_1 != null) {
                        v0_0 = 2131364887;
                        com.yunke.view.TitlebarUI v8_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364887));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.ActivityTaskTreeSearchBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskTreeSearchBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityTaskTreeSearchBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskTreeSearchBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityTaskTreeSearchBinding v2_1 = p2.inflate(2131558679, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityTaskTreeSearchBinding.bind(v2_1);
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
