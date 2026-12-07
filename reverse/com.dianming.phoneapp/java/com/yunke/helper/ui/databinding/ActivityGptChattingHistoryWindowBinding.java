package com.yunke.helper.ui.databinding;
public final class ActivityGptChattingHistoryWindowBinding implements androidx.viewbinding.ViewBinding {
    public final com.lihang.ShadowLayout btn;
    public final androidx.constraintlayout.widget.ConstraintLayout clData;
    public final androidx.constraintlayout.widget.ConstraintLayout clNull;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.yunke.view.PTRefresh srl;
    public final com.hjq.bar.TitleBar titleBar;

    private ActivityGptChattingHistoryWindowBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.lihang.ShadowLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.recyclerview.widget.RecyclerView p5, com.yunke.view.PTRefresh p6, com.hjq.bar.TitleBar p7)
    {
        this.rootView = p1;
        this.btn = p2;
        this.clData = p3;
        this.clNull = p4;
        this.rv = p5;
        this.srl = p6;
        this.titleBar = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityGptChattingHistoryWindowBinding bind(android.view.View p10)
    {
        int v0_0 = 2131361952;
        com.lihang.ShadowLayout v4_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131362340;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362340));
            if (v5_0 != null) {
                v0_0 = 2131362524;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362524));
                if (v6_1 != null) {
                    v0_0 = 2131364389;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364389));
                    if (v7_1 != null) {
                        v0_0 = 2131364694;
                        com.yunke.view.PTRefresh v8_1 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364694));
                        if (v8_1 != null) {
                            v0_0 = 2131364887;
                            com.hjq.bar.TitleBar v9_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364887));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ActivityGptChattingHistoryWindowBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityGptChattingHistoryWindowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityGptChattingHistoryWindowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityGptChattingHistoryWindowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityGptChattingHistoryWindowBinding v2_1 = p2.inflate(2131558560, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityGptChattingHistoryWindowBinding.bind(v2_1);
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
