package com.yunke.helper.ui.databinding;
public final class WindowContactInfoPageWxBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.core.widget.NestedScrollView rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;

    private WindowContactInfoPageWxBinding(androidx.core.widget.NestedScrollView p1, androidx.recyclerview.widget.RecyclerView p2)
    {
        this.rootView = p1;
        this.rv = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowContactInfoPageWxBinding bind(android.view.View p2)
    {
        String v1_2 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131364389));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131364389)));
        } else {
            return new com.yunke.helper.ui.databinding.WindowContactInfoPageWxBinding(((androidx.core.widget.NestedScrollView) p2), v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.WindowContactInfoPageWxBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowContactInfoPageWxBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowContactInfoPageWxBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowContactInfoPageWxBinding v2_1 = p2.inflate(2131560524, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowContactInfoPageWxBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.core.widget.NestedScrollView getRoot()
    {
        return this.rootView;
    }
}
