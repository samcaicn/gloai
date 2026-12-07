package com.yunke.home.databinding;
public final class WidgetEmptyTaskBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivEmpty;
    private final android.view.View rootView;
    public final android.widget.TextView tvDescribe;

    private WidgetEmptyTaskBinding(android.view.View p1, android.widget.ImageView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.ivEmpty = p2;
        this.tvDescribe = p3;
        return;
    }

    public static com.yunke.home.databinding.WidgetEmptyTaskBinding bind(android.view.View p3)
    {
        com.yunke.home.databinding.WidgetEmptyTaskBinding v0_0 = com.yunke.home.R$id.iv_empty;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.tv_describe;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
            if (v2_1 != null) {
                return new com.yunke.home.databinding.WidgetEmptyTaskBinding(p3, v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.WidgetEmptyTaskBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            throw new NullPointerException("parent");
        } else {
            p1.inflate(com.yunke.home.R$layout.widget_empty_task, p2);
            return com.yunke.home.databinding.WidgetEmptyTaskBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
