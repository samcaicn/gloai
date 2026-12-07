package com.yunke.helper.ui.databinding;
public final class DialogSelectLabelBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btn;
    public final android.widget.RelativeLayout cancel;
    public final android.widget.CheckBox checkbox;
    public final android.widget.EditText etSearch;
    public final android.widget.LinearLayout item;
    public final android.widget.ImageView ivLableSearchCancel;
    public final android.widget.TextView ok;
    private final android.widget.LinearLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final android.widget.TextView tvGroupCount;
    public final android.widget.TextView tvTitle;

    private DialogSelectLabelBinding(android.widget.LinearLayout p1, android.widget.Button p2, android.widget.RelativeLayout p3, android.widget.CheckBox p4, android.widget.EditText p5, android.widget.LinearLayout p6, android.widget.ImageView p7, android.widget.TextView p8, androidx.recyclerview.widget.RecyclerView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.btn = p2;
        this.cancel = p3;
        this.checkbox = p4;
        this.etSearch = p5;
        this.item = p6;
        this.ivLableSearchCancel = p7;
        this.ok = p8;
        this.rv = p9;
        this.tvGroupCount = p10;
        this.tvTitle = p11;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogSelectLabelBinding bind(android.view.View p14)
    {
        int v0_0 = 2131361952;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131362037;
            android.widget.RelativeLayout v5_0 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362037));
            if (v5_0 != null) {
                v0_0 = 2131362078;
                android.widget.CheckBox v6_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362078));
                if (v6_1 != null) {
                    v0_0 = 2131363104;
                    android.widget.EditText v7_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363104));
                    if (v7_1 != null) {
                        v0_0 = 2131363389;
                        android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363389));
                        if (v8_1 != null) {
                            v0_0 = 2131363610;
                            android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363610));
                            if (v9_1 != null) {
                                v0_0 = 2131364194;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364194));
                                if (v10_1 != null) {
                                    v0_0 = 2131364389;
                                    androidx.recyclerview.widget.RecyclerView v11_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364389));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365380;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365380));
                                        if (v12_1 != null) {
                                            v0_0 = 2131366050;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131366050));
                                            if (v13_1 != null) {
                                                return new com.yunke.helper.ui.databinding.DialogSelectLabelBinding(((android.widget.LinearLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogSelectLabelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogSelectLabelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogSelectLabelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogSelectLabelBinding v2_1 = p2.inflate(2131559131, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogSelectLabelBinding.bind(v2_1);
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
