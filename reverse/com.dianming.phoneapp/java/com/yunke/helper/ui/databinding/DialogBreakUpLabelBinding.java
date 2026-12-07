package com.yunke.helper.ui.databinding;
public final class DialogBreakUpLabelBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btn;
    public final android.widget.RelativeLayout cancel;
    public final android.widget.EditText etSearch;
    public final android.widget.ImageView ivLableSearchCancel;
    public final android.widget.TextView ok;
    private final android.widget.LinearLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final android.widget.TextView tvTitle;

    private DialogBreakUpLabelBinding(android.widget.LinearLayout p1, android.widget.Button p2, android.widget.RelativeLayout p3, android.widget.EditText p4, android.widget.ImageView p5, android.widget.TextView p6, androidx.recyclerview.widget.RecyclerView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.btn = p2;
        this.cancel = p3;
        this.etSearch = p4;
        this.ivLableSearchCancel = p5;
        this.ok = p6;
        this.rv = p7;
        this.tvTitle = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogBreakUpLabelBinding bind(android.view.View p11)
    {
        int v0_0 = 2131361952;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131362037;
            android.widget.RelativeLayout v5_0 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362037));
            if (v5_0 != null) {
                v0_0 = 2131363104;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363104));
                if (v6_1 != null) {
                    v0_0 = 2131363610;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363610));
                    if (v7_1 != null) {
                        v0_0 = 2131364194;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364194));
                        if (v8_1 != null) {
                            v0_0 = 2131364389;
                            androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364389));
                            if (v9_1 != null) {
                                v0_0 = 2131366050;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366050));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.DialogBreakUpLabelBinding(((android.widget.LinearLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogBreakUpLabelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogBreakUpLabelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogBreakUpLabelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogBreakUpLabelBinding v2_1 = p2.inflate(2131559091, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogBreakUpLabelBinding.bind(v2_1);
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
