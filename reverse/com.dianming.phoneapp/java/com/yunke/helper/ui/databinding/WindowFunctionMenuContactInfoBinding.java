package com.yunke.helper.ui.databinding;
public final class WindowFunctionMenuContactInfoBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivContactInfoMove;
    public final android.widget.LinearLayout llContainer;
    private final android.widget.LinearLayout rootView;

    private WindowFunctionMenuContactInfoBinding(android.widget.LinearLayout p1, android.widget.ImageView p2, android.widget.LinearLayout p3)
    {
        this.rootView = p1;
        this.ivContactInfoMove = p2;
        this.llContainer = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowFunctionMenuContactInfoBinding bind(android.view.View p2)
    {
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131363510));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131363510)));
        } else {
            return new com.yunke.helper.ui.databinding.WindowFunctionMenuContactInfoBinding(((android.widget.LinearLayout) p2), v1_2, ((android.widget.LinearLayout) p2));
        }
    }

    public static com.yunke.helper.ui.databinding.WindowFunctionMenuContactInfoBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowFunctionMenuContactInfoBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowFunctionMenuContactInfoBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowFunctionMenuContactInfoBinding v2_1 = p2.inflate(2131560532, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowFunctionMenuContactInfoBinding.bind(v2_1);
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
