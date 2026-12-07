package com.yunke.helper.ui.databinding;
public final class ItemAiFileDetialsBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout item;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvContent;

    private ItemAiFileDetialsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.item = p2;
        this.tvContent = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAiFileDetialsBinding bind(android.view.View p3)
    {
        android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131365207));
        if (v2_1 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(2131365207)));
        } else {
            return new com.yunke.helper.ui.databinding.ItemAiFileDetialsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), ((androidx.constraintlayout.widget.ConstraintLayout) p3), v2_1);
        }
    }

    public static com.yunke.helper.ui.databinding.ItemAiFileDetialsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAiFileDetialsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAiFileDetialsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAiFileDetialsBinding v2_1 = p2.inflate(2131559522, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAiFileDetialsBinding.bind(v2_1);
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
