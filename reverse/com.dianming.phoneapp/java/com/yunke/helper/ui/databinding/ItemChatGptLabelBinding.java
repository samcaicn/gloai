package com.yunke.helper.ui.databinding;
public final class ItemChatGptLabelBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout item;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;

    private ItemChatGptLabelBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.item = p2;
        this.tvName = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemChatGptLabelBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.ItemChatGptLabelBinding v0_0 = 2131363389;
        String v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363389));
        if (v1_2 != null) {
            v0_0 = 2131365595;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131365595));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.ItemChatGptLabelBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemChatGptLabelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemChatGptLabelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemChatGptLabelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemChatGptLabelBinding v2_1 = p2.inflate(2131559567, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemChatGptLabelBinding.bind(v2_1);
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
