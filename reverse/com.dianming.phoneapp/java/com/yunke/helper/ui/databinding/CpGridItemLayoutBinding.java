package com.yunke.helper.ui.databinding;
public final class CpGridItemLayoutBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView cpGirdItemName;
    public final android.widget.FrameLayout cpGridItemLayout;
    private final android.widget.FrameLayout rootView;

    private CpGridItemLayoutBinding(android.widget.FrameLayout p1, android.widget.TextView p2, android.widget.FrameLayout p3)
    {
        this.rootView = p1;
        this.cpGirdItemName = p2;
        this.cpGridItemLayout = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.CpGridItemLayoutBinding bind(android.view.View p2)
    {
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131362855));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131362855)));
        } else {
            return new com.yunke.helper.ui.databinding.CpGridItemLayoutBinding(((android.widget.FrameLayout) p2), v1_2, ((android.widget.FrameLayout) p2));
        }
    }

    public static com.yunke.helper.ui.databinding.CpGridItemLayoutBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.CpGridItemLayoutBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.CpGridItemLayoutBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.CpGridItemLayoutBinding v2_1 = p2.inflate(2131559052, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.CpGridItemLayoutBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView;
    }
}
