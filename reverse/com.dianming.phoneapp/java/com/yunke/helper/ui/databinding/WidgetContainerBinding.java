package com.yunke.helper.ui.databinding;
public final class WidgetContainerBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout groupsContainer;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvHeader;
    public final android.widget.LinearLayout widgetRoot;

    private WidgetContainerBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, android.widget.TextView p3, android.widget.LinearLayout p4)
    {
        this.rootView = p1;
        this.groupsContainer = p2;
        this.tvHeader = p3;
        this.widgetRoot = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.WidgetContainerBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.WidgetContainerBinding v0_0 = 2131363312;
        String v1_2 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363312));
        if (v1_2 != null) {
            v0_0 = 2131365395;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131365395));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.WidgetContainerBinding(((android.widget.LinearLayout) p3), v1_2, v2_1, ((android.widget.LinearLayout) p3));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WidgetContainerBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WidgetContainerBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WidgetContainerBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WidgetContainerBinding v2_1 = p2.inflate(2131560498, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WidgetContainerBinding.bind(v2_1);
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
