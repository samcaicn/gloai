package com.yunke.helper.ui.databinding;
public final class WidgetEmptyLodingBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivEmpty;
    public final android.widget.ImageView ivEmptyIng;
    private final android.view.View rootView;
    public final android.widget.TextView tvDescribe;

    private WidgetEmptyLodingBinding(android.view.View p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.ivEmpty = p2;
        this.ivEmptyIng = p3;
        this.tvDescribe = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.WidgetEmptyLodingBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.WidgetEmptyLodingBinding v0_0 = 2131363541;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363541));
        if (v1_2 != null) {
            v0_0 = 2131363542;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363542));
            if (v2_1 != null) {
                v0_0 = 2131365281;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365281));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.WidgetEmptyLodingBinding(p4, v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WidgetEmptyLodingBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            throw new NullPointerException("parent");
        } else {
            p1.inflate(2131560506, p2);
            return com.yunke.helper.ui.databinding.WidgetEmptyLodingBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
