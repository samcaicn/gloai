package com.yunke.helper.ui.databinding;
public final class WidgetEmptyRvOperationBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivEmpty;
    private final android.view.View rootView;
    public final android.widget.TextView tvDescribe;

    private WidgetEmptyRvOperationBinding(android.view.View p1, android.widget.ImageView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.ivEmpty = p2;
        this.tvDescribe = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.WidgetEmptyRvOperationBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.WidgetEmptyRvOperationBinding v0_0 = 2131363541;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363541));
        if (v1_2 != null) {
            v0_0 = 2131365281;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131365281));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.WidgetEmptyRvOperationBinding(p3, v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WidgetEmptyRvOperationBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            throw new NullPointerException("parent");
        } else {
            p1.inflate(2131560508, p2);
            return com.yunke.helper.ui.databinding.WidgetEmptyRvOperationBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
