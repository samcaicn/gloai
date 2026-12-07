package com.yunke.helper.ui.databinding;
public final class ViewVideoItemGridviewBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView icon;
    public final android.widget.TextView name;
    private final android.widget.LinearLayout rootView;

    private ViewVideoItemGridviewBinding(android.widget.LinearLayout p1, android.widget.ImageView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.icon = p2;
        this.name = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewVideoItemGridviewBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.ViewVideoItemGridviewBinding v0_0 = 2131363333;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363333));
        if (v1_2 != null) {
            v0_0 = 2131364149;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131364149));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.ViewVideoItemGridviewBinding(((android.widget.LinearLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewVideoItemGridviewBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ViewVideoItemGridviewBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ViewVideoItemGridviewBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ViewVideoItemGridviewBinding v2_1 = p2.inflate(2131560490, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ViewVideoItemGridviewBinding.bind(v2_1);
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
