package com.yunke.home.databinding;
public final class DialogThreeItemEditBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvDelete;
    public final android.widget.TextView tvImportTxt;
    public final android.widget.TextView tvModify;

    private DialogThreeItemEditBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.tvDelete = p2;
        this.tvImportTxt = p3;
        this.tvModify = p4;
        return;
    }

    public static com.yunke.home.databinding.DialogThreeItemEditBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.DialogThreeItemEditBinding v0_0 = com.yunke.home.R$id.tv_delete;
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.tv_import_txt;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.tv_modify;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.home.databinding.DialogThreeItemEditBinding(((android.widget.LinearLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogThreeItemEditBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogThreeItemEditBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogThreeItemEditBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogThreeItemEditBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_three_item_edit, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogThreeItemEditBinding.bind(v2_1);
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
