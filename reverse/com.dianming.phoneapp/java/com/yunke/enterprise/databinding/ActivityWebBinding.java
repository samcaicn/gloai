package com.yunke.enterprise.databinding;
public final class ActivityWebBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout llParent;
    private final android.widget.LinearLayout rootView;
    public final androidx.appcompat.widget.Toolbar toolbar;

    private ActivityWebBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, androidx.appcompat.widget.Toolbar p3)
    {
        this.rootView = p1;
        this.llParent = p2;
        this.toolbar = p3;
        return;
    }

    public static com.yunke.enterprise.databinding.ActivityWebBinding bind(android.view.View p3)
    {
        String v1_1 = com.yunke.enterprise.R$id.toolbar;
        androidx.appcompat.widget.Toolbar v2_1 = ((androidx.appcompat.widget.Toolbar) androidx.viewbinding.ViewBindings.findChildViewById(p3, v1_1));
        if (v2_1 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v1_1)));
        } else {
            return new com.yunke.enterprise.databinding.ActivityWebBinding(((android.widget.LinearLayout) p3), ((android.widget.LinearLayout) p3), v2_1);
        }
    }

    public static com.yunke.enterprise.databinding.ActivityWebBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.enterprise.databinding.ActivityWebBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.enterprise.databinding.ActivityWebBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.enterprise.databinding.ActivityWebBinding v2_1 = p2.inflate(com.yunke.enterprise.R$layout.activity_web, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.enterprise.databinding.ActivityWebBinding.bind(v2_1);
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
